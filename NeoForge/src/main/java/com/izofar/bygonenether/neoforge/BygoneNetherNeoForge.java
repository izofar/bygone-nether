package com.izofar.bygonenether.neoforge;

import com.izofar.bygonenether.BygoneNether;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

@Mod(BygoneNether.MODID)
public class BygoneNetherNeoForge {

    public BygoneNetherNeoForge(IEventBus modEventBus) {
        BygoneNether.init();
        NeoForgePlatform.registerAll(modEventBus);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(BygoneNether::commonSetup));
        modEventBus.addListener((EntityAttributeCreationEvent event) -> BygoneNether.onEntityAttributeCreation(event::put));
        modEventBus.addListener(BygoneNetherNeoForge::onRegisterSpawnPlacements);
        // the soul stone blob feature is added through data/bygonenether/neoforge/biome_modifier
        NeoForge.EVENT_BUS.addListener((PlayerInteractEvent.LeftClickBlock event) -> {
            if (BygoneNether.enforceNetheriteToBreakWitheredStone(event.getEntity(), event.getLevel().getBlockState(event.getPos()))) {
                event.setCanceled(true);
            }
        });
        NeoForge.EVENT_BUS.addListener((BreakBlockEvent event) -> BygoneNether.onIronBarsBroken(event.getPlayer(), event.getState()));
    }

    private static void onRegisterSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        BygoneNether.onSpawnPlacementRegister(new BygoneNether.SpawnPlacementEvent() {
            @Override
            public <T extends Mob> void register(
                    EntityType<T> entityType,
                    SpawnPlacementType placementType,
                    Heightmap.Types heightmap,
                    SpawnPlacements.SpawnPredicate<T> predicate) {
                event.register(
                        entityType,
                        placementType,
                        heightmap,
                        predicate,
                        RegisterSpawnPlacementsEvent.Operation.REPLACE);
            }
        });
    }
}
