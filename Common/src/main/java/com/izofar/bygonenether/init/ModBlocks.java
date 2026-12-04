package com.izofar.bygonenether.init;

import com.izofar.bygonenether.block.NetheriteBellBlock;
import com.izofar.bygonenether.block.VerticalSlabBlock;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public abstract class ModBlocks {

    public static final Holder<Block> COBBLED_BLACKSTONE = ModRegistry.block(
            "cobbled_blackstone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)));

    public static final Holder<Block> WITHERED_BLACKSTONE = ModRegistry.block(
            "withered_blackstone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .requiresCorrectToolForDrops()
                    .strength(2.5F, 1200.0F)
                    .sound(SoundType.DEEPSLATE)));
    public static final Holder<Block> WITHERED_BLACKSTONE_STAIRS = ModRegistry.block(
            "withered_blackstone_stairs",
            () -> new StairBlock(
                    WITHERED_BLACKSTONE.value().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE.value())));
    public static final Holder<Block> WITHERED_BLACKSTONE_SLAB = ModRegistry.block(
            "withered_blackstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE.value())));
    public static final Holder<Block> WITHERED_BLACKSTONE_WALL = ModRegistry.block(
            "withered_blackstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE.value())
                    .forceSolidOn()));

    public static final Holder<Block> CRACKED_WITHERED_BLACKSTONE = ModRegistry.block(
            "cracked_withered_blackstone",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE.value())));
    public static final Holder<Block> CRACKED_WITHERED_BLACKSTONE_STAIRS = ModRegistry.block(
            "cracked_withered_blackstone_stairs",
            () -> new StairBlock(
                    CRACKED_WITHERED_BLACKSTONE.value().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE.value())));
    public static final Holder<Block> CRACKED_WITHERED_BLACKSTONE_SLAB = ModRegistry.block(
            "cracked_withered_blackstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE.value())));
    public static final Holder<Block> CRACKED_WITHERED_BLACKSTONE_WALL = ModRegistry.block(
            "cracked_withered_blackstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE.value())
                    .forceSolidOn()));

    public static final Holder<Block> CHISELED_WITHERED_BLACKSTONE = ModRegistry.block(
            "chiseled_withered_blackstone",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE.value())));

    public static final Holder<Block> WITHERED_BASALT = ModRegistry.block("withered_basalt", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BASALT)));
    public static final Holder<Block> WITHERED_COAL_BLOCK = ModRegistry.block("withered_coal_block", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_BLOCK)));
    public static final Holder<Block> WITHERED_QUARTZ_BLOCK = ModRegistry.block("withered_quartz_block", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)));

    public static final Holder<Block> WITHERED_DEBRIS = ModRegistry.block(
            "withered_debris",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .requiresCorrectToolForDrops()
                    .strength(30.0F, 1200.0F)
                    .sound(SoundType.ANCIENT_DEBRIS)));
    public static final Holder<Block> SOUL_STONE = ModRegistry.block(
            "soul_stone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)));

    public static final Holder<Block> WARPED_NETHER_BRICKS = ModRegistry.block(
            "warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NETHER)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)));
    public static final Holder<Block> CHISELED_WARPED_NETHER_BRICKS = ModRegistry.block(
            "chiseled_warped_nether_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(WARPED_NETHER_BRICKS.value())));
    public static final Holder<Block> WARPED_NETHER_BRICK_STAIRS = ModRegistry.block(
            "warped_nether_brick_stairs",
            () -> new StairBlock(
                    WARPED_NETHER_BRICKS.value().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(WARPED_NETHER_BRICKS.value())));
    public static final Holder<Block> WARPED_NETHER_BRICK_SLAB = ModRegistry.block(
            "warped_nether_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(WARPED_NETHER_BRICKS.value())));
    public static final Holder<Block> WARPED_NETHER_BRICK_WALL = ModRegistry.block(
            "warped_nether_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(WARPED_NETHER_BRICKS.value())
                    .forceSolidOn()));

    public static final Holder<Block> NETHERITE_BELL = ModRegistry.block(
            "netherite_bell",
            () -> new NetheriteBellBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(50.0F, 1200.0F)
                    .sound(SoundType.ANVIL)
                    .forceSolidOn()
                    .pushReaction(PushReaction.DESTROY)));

    // Quark compatibility: always registered so placed slabs survive Quark being removed, but only craftable and
    // listed in the creative tab with Quark installed
    public static final Holder<Block> WITHERED_BLACKSTONE_VERTICAL_SLAB = ModRegistry.block(
            "withered_blackstone_vertical_slab",
            () -> new VerticalSlabBlock(BlockBehaviour.Properties.ofFullCopy(WITHERED_BLACKSTONE_SLAB.value())));
    public static final Holder<Block> CRACKED_WITHERED_BLACKSTONE_VERTICAL_SLAB = ModRegistry.block(
            "cracked_withered_blackstone_vertical_slab",
            () -> new VerticalSlabBlock(
                    BlockBehaviour.Properties.ofFullCopy(CRACKED_WITHERED_BLACKSTONE_SLAB.value())));
    public static final Holder<Block> WARPED_NETHER_BRICK_VERTICAL_SLAB = ModRegistry.block(
            "warped_nether_brick_vertical_slab",
            () -> new VerticalSlabBlock(BlockBehaviour.Properties.ofFullCopy(WARPED_NETHER_BRICK_SLAB.value())));

    public static void register() {}
}
