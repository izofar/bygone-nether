package com.izofar.bygonenether.world.processor;

import com.izofar.bygonenether.init.ModStructures;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

/**
 * Extends the solid blocks of a template's bottom layer straight down through air and fluids until they meet the
 * ground, so foundations, piers and pilings reach the terrain or the lava sea floor instead of floating.
 */
public class FoundationProcessor extends StructureProcessor {
    public static final MapCodec<FoundationProcessor> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.intRange(1, 64).fieldOf("max_depth").forGetter(processor -> processor.maxDepth)
    ).apply(instance, FoundationProcessor::new));

    private final int maxDepth;

    public FoundationProcessor(int maxDepth) {
        this.maxDepth = maxDepth;
    }

    @Override
    public List<StructureTemplate.StructureBlockInfo> finalizeProcessing(
            ServerLevelAccessor level,
            BlockPos offset,
            BlockPos pos,
            List<StructureTemplate.StructureBlockInfo> originalBlockInfos,
            List<StructureTemplate.StructureBlockInfo> processedBlockInfos,
            StructurePlaceSettings settings) {
        BoundingBox box = settings.getBoundingBox();
        List<StructureTemplate.StructureBlockInfo> result = new ArrayList<>(processedBlockInfos);
        int count = Math.min(originalBlockInfos.size(), processedBlockInfos.size());
        for (int i = 0; i < count; i++) {
            if (originalBlockInfos.get(i).pos().getY() != 0) continue;
            StructureTemplate.StructureBlockInfo info = processedBlockInfos.get(i);
            BlockState state = info.state();
            if (!state.canOcclude() || state.hasBlockEntity()) continue;
            BlockPos.MutableBlockPos cursor = info.pos().mutable();
            for (int depth = 0; depth < this.maxDepth; depth++) {
                cursor.move(Direction.DOWN);
                if (cursor.getY() <= level.getMinBuildHeight() || (box != null && !box.isInside(cursor))) break;
                BlockState existing = level.getBlockState(cursor);
                if (!existing.isAir()
                        && !existing.canBeReplaced()
                        && existing.getFluidState().isEmpty()) break;
                result.add(new StructureTemplate.StructureBlockInfo(cursor.immutable(), state, null));
            }
        }
        return result;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModStructures.FOUNDATION_PROCESSOR.value();
    }
}
