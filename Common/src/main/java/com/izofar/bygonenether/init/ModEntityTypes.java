package com.izofar.bygonenether.init;

import com.izofar.bygonenether.block.entity.NetheriteBellBlockEntity;
import com.izofar.bygonenether.entity.Corpor;
import com.izofar.bygonenether.entity.PiglinHunter;
import com.izofar.bygonenether.entity.PiglinPrisoner;
import com.izofar.bygonenether.entity.PiglinSkeleton;
import com.izofar.bygonenether.entity.Pixlin;
import com.izofar.bygonenether.entity.ThrownWarpedEnderpearl;
import com.izofar.bygonenether.entity.WarpedEnderMan;
import com.izofar.bygonenether.entity.Wex;
import com.izofar.bygonenether.entity.WitherSkeletonHorse;
import com.izofar.bygonenether.entity.WitherSkeletonKnight;
import com.izofar.bygonenether.entity.Wraither;
import com.izofar.bygonenether.util.ModLists;
import net.minecraft.core.Holder;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.level.block.entity.BlockEntityType;

public abstract class ModEntityTypes {

    // eye heights, attachment points and peaceful despawning follow the vanilla mobs each one is based on (vex,
    // enderman, piglin, wither skeleton, skeleton, skeleton horse), which are declared on the builder

    public static final Holder<EntityType<Wex>> WEX = ModRegistry.entityType("wex", () -> EntityType.Builder.of(Wex::new, MobCategory.MONSTER)
            .fireImmune()
            .sized(0.4F, 0.8F)
            .eyeHeight(0.51875F)
            .passengerAttachments(0.7375F)
            .ridingOffset(0.04F)
            .clientTrackingRange(8)
            .notInPeaceful());
    public static final Holder<EntityType<Pixlin>> PIXLIN = ModRegistry.entityType("pixlin", () -> EntityType.Builder.of(Pixlin::new, MobCategory.MONSTER)
            .fireImmune()
            .sized(0.4F, 0.8F)
            .eyeHeight(0.51875F)
            .passengerAttachments(0.7375F)
            .ridingOffset(0.04F)
            .clientTrackingRange(8)
            .notInPeaceful());
    public static final Holder<EntityType<WarpedEnderMan>> WARPED_ENDERMAN = ModRegistry.entityType("warped_enderman", () -> EntityType.Builder.of(WarpedEnderMan::new, MobCategory.MONSTER)
            .fireImmune()
            .sized(0.6F, 2.9F)
            .eyeHeight(2.55F)
            .passengerAttachments(2.80625F)
            .clientTrackingRange(8)
            .notInPeaceful());

    public static final Holder<EntityType<PiglinPrisoner>> PIGLIN_PRISONER = ModRegistry.entityType("piglin_prisoner", () -> EntityType.Builder.of(PiglinPrisoner::new, MobCategory.MONSTER)
            .sized(0.6F, 1.95F)
            .eyeHeight(1.79F)
            .passengerAttachments(2.0125F)
            .ridingOffset(-0.7F)
            .clientTrackingRange(8));
    public static final Holder<EntityType<PiglinHunter>> PIGLIN_HUNTER = ModRegistry.entityType("piglin_hunter", () -> EntityType.Builder.of(PiglinHunter::new, MobCategory.MONSTER)
            .sized(0.6F, 1.95F)
            .eyeHeight(1.79F)
            .passengerAttachments(2.0125F)
            .ridingOffset(-0.7F)
            .clientTrackingRange(8));

    public static final Holder<EntityType<Wraither>> WRAITHER = ModRegistry.entityType("wraither", () -> EntityType.Builder.of(Wraither::new, MobCategory.MONSTER)
            .fireImmune()
            .immuneTo(BlockTags.WITHER_SKELETON_IMMUNE_TO)
            .sized(0.7F, 2.4F)
            .eyeHeight(2.1F)
            .ridingOffset(-0.875F)
            .clientTrackingRange(8)
            .notInPeaceful());
    public static final Holder<EntityType<WitherSkeletonKnight>> WITHER_SKELETON_KNIGHT = ModRegistry.entityType("wither_skeleton_knight", () -> EntityType.Builder.of(WitherSkeletonKnight::new, MobCategory.MONSTER)
            .fireImmune()
            .immuneTo(BlockTags.WITHER_SKELETON_IMMUNE_TO)
            .sized(0.7F, 2.4F)
            .eyeHeight(2.1F)
            .ridingOffset(-0.875F)
            .clientTrackingRange(8)
            .notInPeaceful());
    public static final Holder<EntityType<Corpor>> CORPOR = ModRegistry.entityType("corpor", () -> EntityType.Builder.of(Corpor::new, MobCategory.MONSTER)
            .fireImmune()
            .immuneTo(BlockTags.WITHER_SKELETON_IMMUNE_TO)
            .sized(0.7F, 2.4F)
            .eyeHeight(2.1F)
            .ridingOffset(-0.875F)
            .clientTrackingRange(8)
            .notInPeaceful());

    public static final Holder<EntityType<PiglinSkeleton>> PIGLIN_SKELETON = ModRegistry.entityType("piglin_skeleton", () -> EntityType.Builder.of(PiglinSkeleton::new, MobCategory.MONSTER)
            .sized(0.6F, 1.95F)
            .eyeHeight(1.79F)
            .ridingOffset(-0.7F)
            .clientTrackingRange(8)
            .notInPeaceful());

    public static final Holder<EntityType<WitherSkeletonHorse>> WITHER_SKELETON_HORSE = ModRegistry.entityType("wither_skeleton_horse", () -> EntityType.Builder.of(WitherSkeletonHorse::new, MobCategory.CREATURE)
            .fireImmune()
            .sized(1.3964844F, 1.6F)
            .eyeHeight(1.52F)
            .passengerAttachments(1.31875F)
            .clientTrackingRange(10));

    public static final Holder<EntityType<ThrownWarpedEnderpearl>> WARPED_ENDER_PEARL = ModRegistry.entityType("warped_ender_pearl", () -> EntityType.Builder.<ThrownWarpedEnderpearl>of(ThrownWarpedEnderpearl::new, MobCategory.MISC)
            .sized(0.25F, 0.25F)
            .clientTrackingRange(4)
            .updateInterval(10));

    public static final Holder<BlockEntityType<NetheriteBellBlockEntity>> NETHERITE_BELL = ModRegistry.blockEntityType("netherite_bell", NetheriteBellBlockEntity::new, ModBlocks.NETHERITE_BELL);

    public static void register() {}

    public static void modifyPiglinMemoryAndSensors() {
        PiglinBrute.BRAIN_PROVIDER.sensorTypes = ModLists.piglinBruteSensorTypes();
        PiglinBrute.BRAIN_PROVIDER.memoryTypes = ModLists.PIGLIN_BRUTE_MEMORY_TYPES;
    }
}
