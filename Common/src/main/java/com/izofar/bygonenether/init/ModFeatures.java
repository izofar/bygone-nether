package com.izofar.bygonenether.init;

import com.izofar.bygonenether.util.ModLists;
import com.izofar.bygonenether.world.feature.MobFeature;
import com.izofar.bygonenether.world.feature.MobPassengerFeature;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public abstract class ModFeatures {

    public static final ResourceKey<PlacedFeature> SOUL_STONE_BLOBS = ModRegistry.key(Registries.PLACED_FEATURE, "soul_stone_blobs");

    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_PIGLIN_PRISONER = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_piglin_prisoner",
            () -> new MobFeature<>(() -> ModEntityTypes.PIGLIN_PRISONER.value()));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_PIGLIN_MANOR_INSIDE = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_piglin_manor_inside",
            () -> new MobFeature<>(ModLists.PIGLIN_MANOR_MOBS));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_PIGLIN_MANOR_OUTSIDE = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_piglin_manor_outside",
            () -> new MobPassengerFeature<>(
                    () -> ModEntityTypes.PIGLIN_HUNTER.value(),
                    () -> ModEntityTypes.WITHER_SKELETON_HORSE.value()));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_BUNKER_PIGLIN = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_bunker_piglin",
            () -> new MobFeature<>(ModLists.BUNKER_PIGLIN_MOBS));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_PIGLIN_SKELETON = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_piglin_skeleton",
            () -> new MobFeature<>(() -> ModEntityTypes.PIGLIN_SKELETON.value()));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_STRIDER = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_strider",
            () -> new MobFeature<>(() -> EntityTypes.STRIDER));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_WITHER_SKELETON_HORSE = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_wither_skeleton_horse",
            () -> new MobFeature<>(() -> ModEntityTypes.WITHER_SKELETON_HORSE.value()));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_WITHER_SKELETON = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_wither_skeleton",
            () -> new MobFeature<>(() -> EntityTypes.WITHER_SKELETON));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_CATACOMB = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_catacomb",
            () -> new MobFeature<>(ModLists.CATACOMB_MOBS));
    public static final Holder<Feature<NoneFeatureConfiguration>> MOB_FEATURE_WARPED_ENDERMAN = ModRegistry.register(
            Registries.FEATURE,
            "mob_feature_warped_enderman",
            () -> new MobFeature<>(() -> ModEntityTypes.WARPED_ENDERMAN.value()));

    public static void register() {}
}
