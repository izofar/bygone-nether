package com.izofar.bygonenether.world.processor;

import com.izofar.bygonenether.init.ModStructures;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.Nullable;

/**
 * Randomly swaps one block for another, keeping every block state property the two blocks share (a skull keeps its
 * rotation when it becomes a wither skull). The chances of all rules for the same input block add up: with rules
 * {@code skull -> wither skull (0.1)} and {@code skull -> cave air (0.3)} a skull stays a skull 60% of the time.
 */
public class SwapProcessor extends StructureProcessor {
    public record Rule(Block input, Block output, float probability) {
        public static final Codec<Rule> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("input").forGetter(Rule::input),
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("output").forGetter(Rule::output),
                Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(Rule::probability)
        ).apply(instance, Rule::new));
    }

    public static final MapCodec<SwapProcessor> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Rule.CODEC.listOf().fieldOf("rules").forGetter(processor -> processor.rules)
    ).apply(instance, SwapProcessor::new));

    private final List<Rule> rules;

    public SwapProcessor(List<Rule> rules) {
        this.rules = rules;
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(
            LevelReader level,
            BlockPos offset,
            BlockPos pos,
            StructureTemplate.StructureBlockInfo blockInfo,
            StructureTemplate.StructureBlockInfo relativeBlockInfo,
            StructurePlaceSettings settings) {
        BlockState state = relativeBlockInfo.state();
        float roll = -1.0F;
        for (Rule rule : this.rules) {
            if (!state.is(rule.input())) continue;
            if (roll < 0.0F) {
                // seeded by world position, like the vanilla rule processor, so a structure always rolls the same
                RandomSource random = RandomSource.create(Mth.getSeed(relativeBlockInfo.pos()));
                roll = random.nextFloat();
            }
            if (roll < rule.probability()) {
                return new StructureTemplate.StructureBlockInfo(
                        relativeBlockInfo.pos(),
                        copyProperties(state, rule.output().defaultBlockState()),
                        rule.output().defaultBlockState().hasBlockEntity() ? relativeBlockInfo.nbt() : null);
            }
            roll -= rule.probability();
        }
        return relativeBlockInfo;
    }

    private static BlockState copyProperties(BlockState from, BlockState to) {
        for (Property<?> property : from.getProperties()) {
            if (to.hasProperty(property)) {
                to = copy(from, to, property);
            }
        }
        return to;
    }

    private static <T extends Comparable<T>> BlockState copy(BlockState from, BlockState to, Property<T> property) {
        return to.setValue(property, from.getValue(property));
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModStructures.SWAP_PROCESSOR.value();
    }
}
