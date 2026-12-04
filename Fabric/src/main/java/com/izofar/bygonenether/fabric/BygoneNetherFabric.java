package com.izofar.bygonenether.fabric;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.init.ModEntityTypes;
import com.izofar.bygonenether.init.ModFeatures;
import com.izofar.bygonenether.init.ModTags;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;

public class BygoneNetherFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        BygoneNether.init();
        BygoneNether.onEntityAttributeCreation(FabricDefaultAttributeRegistry::register);
        BygoneNether.onSpawnPlacementRegister(new BygoneNether.SpawnPlacementEvent() {
            @Override
            public <T extends Mob> void register(
                    EntityType<T> entityType,
                    SpawnPlacementType placementType,
                    Heightmap.Types heightmap,
                    SpawnPlacements.SpawnPredicate<T> predicate) {
                SpawnPlacements.register(entityType, placementType, heightmap, predicate);
            }
        });
        BiomeModifications.addFeature(
                BiomeSelectors.tag(ModTags.HAS_CATACOMB),
                GenerationStep.Decoration.UNDERGROUND_DECORATION,
                ModFeatures.SOUL_STONE_BLOBS);
        BiomeModifications.addSpawn(
                BiomeSelectors.tag(ModTags.SPAWNS_PIGLIN_SKELETON),
                MobCategory.MONSTER,
                ModEntityTypes.PIGLIN_SKELETON.value(),
                3,
                1,
                2);
        BiomeModifications.addSpawn(BiomeSelectors.tag(ModTags.SPAWNS_PIXLIN), MobCategory.MONSTER, ModEntityTypes.PIXLIN.value(), 6, 1, 3);
        AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> BygoneNether.enforceNetheriteToBreakWitheredStone(player, level.getBlockState(pos))
                ? InteractionResult.FAIL
                : InteractionResult.PASS);
        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
            BygoneNether.onIronBarsBroken(player, state);
            return true;
        });
        BygoneNether.commonSetup();
    }
}
