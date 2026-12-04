package com.izofar.bygonenether.util;

import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.BasaltColumnsFeature;
import net.minecraft.world.level.levelgen.feature.DeltaFeature;
import net.minecraft.world.level.levelgen.structure.Structure;

public abstract class ModStructureUtils {

    private static final Predicate<Block> isAir = (block) -> block == Blocks.AIR || block == Blocks.CAVE_AIR;

    public static boolean isLavaLake(NoiseColumn blockReader) {
        boolean isLake = true;
        if (blockReader.getBlock(31).getBlock() != Blocks.LAVA) {
            isLake = false;
        } else {
            for (int i = 32; i < 70; i++) {
                isLake = isLake && (isAir.test(blockReader.getBlock(i).getBlock()));
            }
        }
        return isLake;
    }

    public static boolean isBuried(NoiseColumn blockReader, int min, int max) {
        boolean found = false;
        for (int i = min; i < max; i++) {
            if (isAir.test(blockReader.getBlock(i + 1).getBlock())
                    && !isAir.test(blockReader.getBlock(i).getBlock())) {
                found = true;
            }
        }
        return !found;
    }

    public static boolean verticalSpace(NoiseColumn blockReader, int min, int max, int height) {
        int height_tracked = 0;
        for (int i = max; i >= min && height_tracked < height; i--) {
            if (isAir.test(blockReader.getBlock(i).getBlock())) {
                height_tracked++;
            } else {
                height_tracked = 0;
            }
        }
        return height_tracked == height;
    }

    public static BlockPos getElevation(Structure.GenerationContext context, int min, int max) {
        BlockPos blockpos = context.chunkPos().getMiddleBlockPosition(0);
        NoiseColumn blockReader = context.chunkGenerator().getBaseColumn(blockpos.getX(), blockpos.getZ(), context.heightAccessor(), context.randomState());

        boolean found = false;
        for (int i = min; i < max; i++) {
            if (isAir.test(blockReader.getBlock(i + 1).getBlock())
                    && !isAir.test(blockReader.getBlock(i).getBlock())) {
                blockpos = new BlockPos(blockpos.getX(), i, blockpos.getZ());
                found = true;
            }
        }
        if (!found) {
            blockpos = new BlockPos(blockpos.getX(), new Random(context.seed()).nextInt(Math.max(1, max - min)) + min, blockpos.getZ());
        }
        return blockpos;
    }

    /** Scales a height in the vanilla 128 block tall nether to the generator's actual depth (e.g. amplified nethers). */
    public static int getScaledNetherHeight(Structure.GenerationContext context, int vanillaHeight) {
        return (int) (vanillaHeight / 128.0F * context.chunkGenerator().getGenDepth());
    }

    public static void addBasaltRestrictions() {
        BasaltColumnsFeature.CANNOT_PLACE_ON = ModLists.deltalessBlocks();
        DeltaFeature.CANNOT_REPLACE = ModLists.deltalessBlocks();
    }
}
