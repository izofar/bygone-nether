package com.izofar.bygonenether;

import com.izofar.bygonenether.entity.Corpor;
import com.izofar.bygonenether.entity.PiglinPrisoner;
import com.izofar.bygonenether.entity.PiglinSkeleton;
import com.izofar.bygonenether.entity.Pixlin;
import com.izofar.bygonenether.entity.WarpedEnderMan;
import com.izofar.bygonenether.entity.Wex;
import com.izofar.bygonenether.entity.WitherSkeletonHorse;
import com.izofar.bygonenether.entity.WitherSkeletonKnight;
import com.izofar.bygonenether.entity.Wraither;
import com.izofar.bygonenether.entity.ai.PiglinPrisonerAi;
import com.izofar.bygonenether.init.ModEntityTypes;
import com.izofar.bygonenether.init.ModRegistry;
import com.izofar.bygonenether.init.ModTags;
import com.izofar.bygonenether.util.ModStructureUtils;
import java.util.function.BiConsumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Shared mod setup. The Fabric, NeoForge and Forge entry points call into this from their own events.
 */
public final class BygoneNether {
    public static final String MODID = "bygonenether";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    private BygoneNether() {}

    public static void init() {
        ModRegistry.bootstrap();
    }

    public static void commonSetup() {
        ModStructureUtils.addBasaltRestrictions();
        ModEntityTypes.modifyPiglinMemoryAndSensors();
    }

    public static void onEntityAttributeCreation(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier> event) {
        event.accept(
                ModEntityTypes.PIGLIN_PRISONER.value(),
                PiglinPrisoner.createAttributes().build());
        event.accept(
                ModEntityTypes.PIGLIN_HUNTER.value(),
                PiglinBrute.createAttributes().build());
        event.accept(ModEntityTypes.WEX.value(), Wex.createAttributes().build());
        event.accept(ModEntityTypes.PIXLIN.value(), Pixlin.createAttributes().build());
        event.accept(
                ModEntityTypes.WARPED_ENDERMAN.value(),
                WarpedEnderMan.createAttributes().build());
        event.accept(ModEntityTypes.WRAITHER.value(), Wraither.createAttributes().build());
        event.accept(
                ModEntityTypes.WITHER_SKELETON_KNIGHT.value(),
                WitherSkeletonKnight.createAttributes().build());
        event.accept(ModEntityTypes.CORPOR.value(), Corpor.createAttributes().build());
        event.accept(
                ModEntityTypes.PIGLIN_SKELETON.value(),
                PiglinSkeleton.createAttributes().build());
        event.accept(
                ModEntityTypes.WITHER_SKELETON_HORSE.value(),
                WitherSkeletonHorse.createAttributes().build());
    }

    /** Ground mobs need a floor to spawn on inside structures; the wex flies, so it may spawn anywhere. */
    public static void onSpawnPlacementRegister(SpawnPlacementEvent event) {
        Heightmap.Types surface = Heightmap.Types.MOTION_BLOCKING_NO_LEAVES;
        event.register(
                ModEntityTypes.WEX.value(),
                SpawnPlacementTypes.NO_RESTRICTIONS,
                surface,
                Monster::checkMonsterSpawnRules);
        event.register(
                ModEntityTypes.PIXLIN.value(),
                SpawnPlacementTypes.NO_RESTRICTIONS,
                surface,
                Pixlin::checkPixlinSpawnRules);
        event.register(
                ModEntityTypes.PIGLIN_PRISONER.value(),
                SpawnPlacementTypes.ON_GROUND,
                surface,
                PiglinPrisoner::checkPiglinSpawnRules);
        event.register(
                ModEntityTypes.PIGLIN_HUNTER.value(),
                SpawnPlacementTypes.ON_GROUND,
                surface,
                PiglinPrisoner::checkPiglinSpawnRules);
        event.register(
                ModEntityTypes.WARPED_ENDERMAN.value(),
                SpawnPlacementTypes.ON_GROUND,
                surface,
                Monster::checkMonsterSpawnRules);
        event.register(
                ModEntityTypes.WRAITHER.value(),
                SpawnPlacementTypes.ON_GROUND,
                surface,
                Monster::checkMonsterSpawnRules);
        event.register(
                ModEntityTypes.WITHER_SKELETON_KNIGHT.value(),
                SpawnPlacementTypes.ON_GROUND,
                surface,
                Monster::checkMonsterSpawnRules);
        event.register(ModEntityTypes.CORPOR.value(), SpawnPlacementTypes.ON_GROUND, surface, Monster::checkMonsterSpawnRules);
        event.register(
                ModEntityTypes.PIGLIN_SKELETON.value(),
                SpawnPlacementTypes.ON_GROUND,
                surface,
                Monster::checkMonsterSpawnRules);
        event.register(
                ModEntityTypes.WITHER_SKELETON_HORSE.value(),
                SpawnPlacementTypes.ON_GROUND,
                surface,
                SkeletonHorse::checkSkeletonHorseSpawnRules);
    }

    /** Withered stone can only be broken with netherite tools; anything else can't even start mining it. */
    public static boolean enforceNetheriteToBreakWitheredStone(Player player, BlockState state) {
        return !player.isCreative()
                && state.is(ModTags.WITHERED_BLOCKS)
                && !player.getMainHandItem().isCorrectToolForDrops(state);
    }

    public static void onIronBarsBroken(Player player, BlockState state) {
        if (state.is(Blocks.IRON_BARS)) {
            PiglinPrisonerAi.exciteNearbyPiglins(player, false);
        }
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    @FunctionalInterface
    public interface SpawnPlacementEvent {
        <T extends Mob> void register(
                EntityType<T> entityType,
                SpawnPlacementType placementType,
                Heightmap.Types heightmap,
                SpawnPlacements.SpawnPredicate<T> predicate);
    }
}
