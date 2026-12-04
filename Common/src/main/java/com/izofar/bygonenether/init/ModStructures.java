package com.izofar.bygonenether.init;

import com.izofar.bygonenether.world.processor.FoundationProcessor;
import com.izofar.bygonenether.world.processor.SwapProcessor;
import com.izofar.bygonenether.world.structure.BunkerStructure;
import com.izofar.bygonenether.world.structure.CatacombStructure;
import com.izofar.bygonenether.world.structure.CitadelStructure;
import com.izofar.bygonenether.world.structure.PiglinManorStructure;
import com.izofar.bygonenether.world.structure.PortletStructure;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

public abstract class ModStructures {

    public static final Holder<StructureType<CatacombStructure>> CATACOMB = ModRegistry.register(Registries.STRUCTURE_TYPE, "catacomb", () -> () -> CatacombStructure.CODEC);
    public static final Holder<StructureType<CitadelStructure>> CITADEL = ModRegistry.register(Registries.STRUCTURE_TYPE, "citadel", () -> () -> CitadelStructure.CODEC);
    public static final Holder<StructureType<PiglinManorStructure>> PIGLIN_MANOR = ModRegistry.register(Registries.STRUCTURE_TYPE, "piglin_manor", () -> () -> PiglinManorStructure.CODEC);
    public static final Holder<StructureType<BunkerStructure>> BUNKER = ModRegistry.register(Registries.STRUCTURE_TYPE, "bunker", () -> () -> BunkerStructure.CODEC);
    public static final Holder<StructureType<PortletStructure>> PORTLET = ModRegistry.register(Registries.STRUCTURE_TYPE, "portlet", () -> () -> PortletStructure.CODEC);

    public static final Holder<StructureProcessorType<FoundationProcessor>> FOUNDATION_PROCESSOR = ModRegistry.register(Registries.STRUCTURE_PROCESSOR, "foundation", () -> () -> FoundationProcessor.CODEC);
    public static final Holder<StructureProcessorType<SwapProcessor>> SWAP_PROCESSOR = ModRegistry.register(Registries.STRUCTURE_PROCESSOR, "swap", () -> () -> SwapProcessor.CODEC);

    public static void register() {}
}
