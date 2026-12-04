package com.izofar.bygonenether.forge;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.forge.client.BygoneNetherForgeClient;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(BygoneNether.MODID)
public class BygoneNetherForge {

    public BygoneNetherForge(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        BygoneNether.init();
        ForgePlatform.registerAll(modEventBus);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(BygoneNether::commonSetup));
        modEventBus.addListener((EntityAttributeCreationEvent event) -> BygoneNether.onEntityAttributeCreation(event::put));
        modEventBus.addListener(BygoneNetherForge::onRegisterSpawnPlacements);
        // the soul stone blob feature is added through data/bygonenether/forge/biome_modifier
        MinecraftForge.EVENT_BUS.addListener((PlayerInteractEvent.LeftClickBlock event) -> {
            if (BygoneNether.enforceNetheriteToBreakWitheredStone(event.getEntity(), event.getLevel().getBlockState(event.getPos()))) {
                event.setCanceled(true);
            }
        });
        MinecraftForge.EVENT_BUS.addListener((BlockEvent.BreakEvent event) -> BygoneNether.onIronBarsBroken(event.getPlayer(), event.getState()));
        if (FMLEnvironment.dist.isClient()) {
            BygoneNetherForgeClient.init(modEventBus);
        }
    }

    private static void onRegisterSpawnPlacements(SpawnPlacementRegisterEvent event) {
        BygoneNether.onSpawnPlacementRegister(new BygoneNether.SpawnPlacementEvent() {
            @Override
            public <T extends Mob> void register(
                    EntityType<T> entityType,
                    SpawnPlacementType placementType,
                    Heightmap.Types heightmap,
                    SpawnPlacements.SpawnPredicate<T> predicate) {
                event.register(entityType, placementType, heightmap, predicate, SpawnPlacementRegisterEvent.Operation.REPLACE);
            }
        });
    }
}
