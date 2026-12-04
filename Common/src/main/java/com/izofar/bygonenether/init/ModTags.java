package com.izofar.bygonenether.init;

import com.izofar.bygonenether.BygoneNether;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static final TagKey<Block> WITHERED_BLOCKS = TagKey.create(Registries.BLOCK, BygoneNether.id("withered"));
    public static final TagKey<Biome> HAS_CATACOMB = TagKey.create(Registries.BIOME, BygoneNether.id("has_structure/catacomb"));
    public static final TagKey<Biome> SPAWNS_PIGLIN_SKELETON = TagKey.create(Registries.BIOME, BygoneNether.id("spawns/piglin_skeleton"));
    public static final TagKey<Biome> SPAWNS_PIXLIN = TagKey.create(Registries.BIOME, BygoneNether.id("spawns/pixlin"));
}
