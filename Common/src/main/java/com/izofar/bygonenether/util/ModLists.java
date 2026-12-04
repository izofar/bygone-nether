package com.izofar.bygonenether.util;

import com.google.common.collect.ImmutableList;
import com.izofar.bygonenether.init.ModBlocks;
import com.izofar.bygonenether.init.ModEntityTypes;
import com.izofar.bygonenether.init.ModSensorTypes;
import com.izofar.bygonenether.util.random.ModWeightedEntry;
import java.util.function.Supplier;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.monster.WitherSkeleton;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class ModLists {

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends AbstractPiglin>>>>
            PIGLIN_MANOR_MOBS = WeightedRandomList.create(
                    new ModWeightedEntry<>(() -> ModEntityTypes.PIGLIN_HUNTER.value(), 1),
                    new ModWeightedEntry<>(() -> EntityType.PIGLIN, 3));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends AbstractPiglin>>>>
            BUNKER_PIGLIN_MOBS = WeightedRandomList.create(
                    new ModWeightedEntry<>(() -> ModEntityTypes.PIGLIN_HUNTER.value(), 1),
                    new ModWeightedEntry<>(() -> EntityType.PIGLIN, 3),
                    new ModWeightedEntry<>(() -> EntityType.PIGLIN_BRUTE, 1));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends WitherSkeleton>>>>
            CATACOMB_MOBS = WeightedRandomList.create(
                    new ModWeightedEntry<>(() -> ModEntityTypes.CORPOR.value(), 1),
                    new ModWeightedEntry<>(() -> ModEntityTypes.WITHER_SKELETON_KNIGHT.value(), 2),
                    new ModWeightedEntry<>(() -> ModEntityTypes.WRAITHER.value(), 3),
                    new ModWeightedEntry<>(() -> EntityType.WITHER_SKELETON, 1));

    public static final WeightedRandomList<ModWeightedEntry<Supplier<EntityType<? extends AbstractPiglin>>>>
            PIGLIN_PRISONER_CONVERSIONS = WeightedRandomList.create(
                    new ModWeightedEntry<>(() -> EntityType.PIGLIN, 4),
                    new ModWeightedEntry<>(() -> ModEntityTypes.PIGLIN_HUNTER.value(), 3),
                    new ModWeightedEntry<>(() -> EntityType.PIGLIN_BRUTE, 1));

    // the lists below contain registered objects, so they're built on demand once registration has finished

    public static ImmutableList<Block> deltalessBlocks() {
        return ImmutableList.of(
                // Default
                Blocks.LAVA,
                Blocks.BEDROCK,
                Blocks.MAGMA_BLOCK,
                Blocks.SOUL_SAND,
                Blocks.NETHER_BRICKS,
                Blocks.NETHER_BRICK_FENCE,
                Blocks.NETHER_BRICK_STAIRS,
                Blocks.NETHER_WART,
                Blocks.CHEST,
                Blocks.SPAWNER,
                // New Fortresses:
                Blocks.NETHER_BRICK_SLAB,
                Blocks.CRACKED_NETHER_BRICKS,
                Blocks.CHISELED_NETHER_BRICKS,
                Blocks.RED_NETHER_BRICKS,
                Blocks.RED_NETHER_BRICK_STAIRS,
                Blocks.RED_NETHER_BRICK_SLAB,
                Blocks.CRIMSON_TRAPDOOR,
                // Wither Forts:
                ModBlocks.COBBLED_BLACKSTONE.value(),
                ModBlocks.WITHERED_BLACKSTONE.value(),
                ModBlocks.CHISELED_WITHERED_BLACKSTONE.value(),
                ModBlocks.CRACKED_WITHERED_BLACKSTONE.value(),
                ModBlocks.WITHERED_DEBRIS.value(),
                Blocks.IRON_BARS,
                Blocks.COAL_BLOCK,
                // Bunkers:
                Blocks.POLISHED_BLACKSTONE_BRICKS,
                Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS,
                Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS,
                Blocks.POLISHED_BLACKSTONE_BRICK_SLAB,
                Blocks.POLISHED_BLACKSTONE_BRICK_WALL,
                Blocks.BLACKSTONE_SLAB,
                Blocks.CRIMSON_PLANKS,
                Blocks.CRIMSON_SLAB,
                Blocks.STRIPPED_CRIMSON_STEM,
                Blocks.LADDER,
                Blocks.POLISHED_BLACKSTONE,
                Blocks.CHISELED_POLISHED_BLACKSTONE,
                Blocks.GILDED_BLACKSTONE,
                Blocks.POLISHED_BASALT,
                Blocks.SMOOTH_BASALT,
                Blocks.BLACKSTONE_STAIRS,
                Blocks.CRIMSON_STAIRS,
                Blocks.STRIPPED_CRIMSON_HYPHAE,
                Blocks.CRIMSON_FENCE,
                Blocks.BARREL,
                Blocks.SKELETON_SKULL,
                Blocks.LAVA_CAULDRON,
                Blocks.CHAIN,
                ModBlocks.NETHERITE_BELL.value());
    }

    public static ImmutableList<SensorType<? extends Sensor<? super PiglinBrute>>> piglinBruteSensorTypes() {
        return ImmutableList.of(
                SensorType.NEAREST_LIVING_ENTITIES,
                SensorType.NEAREST_PLAYERS,
                SensorType.NEAREST_ITEMS,
                SensorType.HURT_BY,
                ModSensorTypes.PIGLIN_BRUTE_SPECIFIC_SENSOR.value());
    }

    public static final ImmutableList<MemoryModuleType<?>> PIGLIN_BRUTE_MEMORY_TYPES = ImmutableList.of(
            MemoryModuleType.LOOK_TARGET,
            MemoryModuleType.DOORS_TO_CLOSE,
            MemoryModuleType.NEAREST_LIVING_ENTITIES,
            MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES,
            MemoryModuleType.NEAREST_VISIBLE_PLAYER,
            MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER,
            MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLINS,
            MemoryModuleType.NEARBY_ADULT_PIGLINS,
            MemoryModuleType.HURT_BY,
            MemoryModuleType.HURT_BY_ENTITY,
            MemoryModuleType.WALK_TARGET,
            MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE,
            MemoryModuleType.ATTACK_TARGET,
            MemoryModuleType.ATTACK_COOLING_DOWN,
            MemoryModuleType.INTERACTION_TARGET,
            MemoryModuleType.PATH,
            MemoryModuleType.ANGRY_AT,
            MemoryModuleType.NEAREST_VISIBLE_NEMESIS,
            MemoryModuleType.HOME,
            MemoryModuleType.UNIVERSAL_ANGER,
            MemoryModuleType.NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD);
}
