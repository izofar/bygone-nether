package com.izofar.bygonenether.world.structure;

import com.izofar.bygonenether.init.ModStructures;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasLookup;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;

public class PortletStructure extends Structure {
    public static final MapCodec<PortletStructure> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            PortletStructure.settingsCodec(instance),
            StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(structure -> structure.startPool),
            Identifier.CODEC.optionalFieldOf("start_jigsaw_name").forGetter(structure -> structure.startJigsawName),
            Codec.intRange(0, 30).fieldOf("size").forGetter(structure -> structure.size),
            HeightProvider.CODEC.fieldOf("start_height").forGetter(structure -> structure.startHeight),
            Heightmap.Types.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(structure -> structure.projectStartToHeightmap),
            Codec.intRange(1, 128).fieldOf("max_distance_from_center").forGetter(structure -> structure.maxDistanceFromCenter)
    ).apply(instance, PortletStructure::new));

    private final Holder<StructureTemplatePool> startPool;
    private final Optional<Identifier> startJigsawName;
    private final int size;
    private final HeightProvider startHeight;
    private final Optional<Heightmap.Types> projectStartToHeightmap;
    private final int maxDistanceFromCenter;

    public PortletStructure(
            Structure.StructureSettings config,
            Holder<StructureTemplatePool> startPool,
            Optional<Identifier> startJigsawName,
            int size,
            HeightProvider startHeight,
            Optional<Heightmap.Types> projectStartToHeightmap,
            int maxDistanceFromCenter) {
        super(config);
        this.startPool = startPool;
        this.startJigsawName = startJigsawName;
        this.size = size;
        this.startHeight = startHeight;
        this.projectStartToHeightmap = projectStartToHeightmap;
        this.maxDistanceFromCenter = maxDistanceFromCenter;
    }

    @Override
    public GenerationStep.Decoration step() {
        return GenerationStep.Decoration.SURFACE_STRUCTURES;
    }

    /** Radii (in blocks) at which the shoreline around the start is sampled. */
    private static final int[] SHORE_RADII = {18, 30};

    private static boolean isAir(BlockState state) {
        return state.isAir();
    }

    private static boolean isLavaSea(NoiseColumn column, int seaLevel) {
        if (!column.getBlock(seaLevel - 1).getFluidState().is(FluidTags.LAVA)) {
            return false;
        }
        for (int y = seaLevel; y < seaLevel + 14; y++) {
            if (!isAir(column.getBlock(y))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isShore(NoiseColumn column, int seaLevel) {
        for (int y = seaLevel; y < seaLevel + 8; y++) {
            BlockState state = column.getBlock(y);
            if (!isAir(state) && state.getFluidState().isEmpty() && isAir(column.getBlock(y + 1))) {
                return true;
            }
        }
        return false;
    }

    /** The start must sit on open lava sea, with land at sea level somewhere around it: a shoreline. */
    private static boolean checkLocation(Structure.GenerationContext context, int seaLevel) {
        BlockPos center = context.chunkPos().getMiddleBlockPosition(seaLevel);
        if (!context.validBiome()
                .test(context.chunkGenerator()
                        .getBiomeSource()
                        .getNoiseBiome(
                                QuartPos.fromBlock(center.getX()),
                                QuartPos.fromBlock(seaLevel),
                                QuartPos.fromBlock(center.getZ()),
                                context.randomState().sampler()))) {
            return false;
        }
        if (!isLavaSea(column(context, center.getX(), center.getZ()), seaLevel)) {
            return false;
        }
        int shore = 0;
        int sea = 0;
        for (int radius : SHORE_RADII) {
            for (int i = 0; i < 8; i++) {
                double angle = Math.PI / 4.0 * i;
                NoiseColumn column = column(
                        context,
                        center.getX() + (int) Math.round(Math.cos(angle) * radius),
                        center.getZ() + (int) Math.round(Math.sin(angle) * radius));
                if (isShore(column, seaLevel)) {
                    shore++;
                } else if (isLavaSea(column, seaLevel)) {
                    sea++;
                }
            }
        }
        return shore >= 2 && sea >= 4;
    }

    private static NoiseColumn column(Structure.GenerationContext context, int x, int z) {
        return context.chunkGenerator().getBaseColumn(x, z, context.heightAccessor(), context.randomState());
    }

    @Override
    public Optional<Structure.GenerationStub> findGenerationPoint(Structure.GenerationContext context) {
        int seaLevel = context.chunkGenerator().getSeaLevel();
        if (!checkLocation(context, seaLevel)) {
            return Optional.empty();
        }
        // the start jigsaw (the main floor) lands one block below this position: one block above the lava surface
        BlockPos blockPos = context.chunkPos().getMiddleBlockPosition(seaLevel + 2);
        return JigsawPlacement.addPieces(
                context,
                this.startPool,
                this.startJigsawName,
                this.size,
                blockPos,
                false,
                this.projectStartToHeightmap,
                new JigsawStructure.MaxDistance(this.maxDistanceFromCenter),
                PoolAliasLookup.create(List.of(), blockPos, context.seed()),
                JigsawStructure.DEFAULT_DIMENSION_PADDING,
                JigsawStructure.DEFAULT_LIQUID_SETTINGS);
    }

    @Override
    public StructureType<?> type() {
        return ModStructures.PORTLET.value();
    }
}
