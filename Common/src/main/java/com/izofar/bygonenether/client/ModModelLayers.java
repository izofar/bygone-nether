package com.izofar.bygonenether.client;

import java.util.function.Supplier;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.model.CorporModel;
import com.izofar.bygonenether.client.model.PiglinHunterModel;
import com.izofar.bygonenether.client.model.PiglinSkeletonModel;
import com.izofar.bygonenether.client.model.PixlinModel;
import com.izofar.bygonenether.client.model.WarpedEndermanModel;
import com.izofar.bygonenether.client.model.WexModel;
import com.izofar.bygonenether.client.model.WitherSkeletonKnightModel;

import net.minecraft.client.model.HorseModel;
import net.minecraft.client.model.HumanoidArmorModel;
import net.minecraft.client.model.PiglinModel;
import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;

public final class ModModelLayers {
    public static final ModelLayerLocation PIGLIN_PRISONER = layer("piglin_prisoner", "main");
    public static final ModelLayerLocation PIGLIN_PRISONER_INNER_ARMOR = layer("piglin_prisoner", "inner_armor");
    public static final ModelLayerLocation PIGLIN_PRISONER_OUTER_ARMOR = layer("piglin_prisoner", "outer_armor");
    public static final ModelLayerLocation PIGLIN_HUNTER = layer("piglin_hunter", "main");
    public static final ModelLayerLocation PIGLIN_HUNTER_INNER_ARMOR = layer("piglin_hunter", "inner_armor");
    public static final ModelLayerLocation PIGLIN_HUNTER_OUTER_ARMOR = layer("piglin_hunter", "outer_armor");
    public static final ModelLayerLocation WEX = layer("wex", "main");
    public static final ModelLayerLocation PIXLIN = layer("pixlin", "main");
    public static final ModelLayerLocation WARPED_ENDERMAN = layer("warped_enderman", "main");
    public static final ModelLayerLocation WRAITHER = layer("wraither", "main");
    public static final ModelLayerLocation WITHER_SKELETON_KNIGHT = layer("wither_skeleton_knight", "main");
    public static final ModelLayerLocation CORPOR = layer("corpor", "main");
    public static final ModelLayerLocation PIGLIN_SKELETON = layer("piglin_skeleton", "main");
    public static final ModelLayerLocation WITHER_SKELETON_HORSE = layer("wither_skeleton_horse", "main");

    private ModModelLayers() {
    }

    private static ModelLayerLocation layer(String name, String layer) {
        return new ModelLayerLocation(BygoneNether.id(name), layer);
    }

    public static void register(ModelLayerRegistrar registrar) {
        registrar.register(PIGLIN_PRISONER,
                () -> LayerDefinition.create(PiglinModel.createMesh(CubeDeformation.NONE), 64, 64));
        registrar.register(PIGLIN_PRISONER_INNER_ARMOR,
                () -> LayerDefinition.create(HumanoidArmorModel.createBodyLayer(new CubeDeformation(0.5F)), 64, 32));
        registrar.register(PIGLIN_PRISONER_OUTER_ARMOR,
                () -> LayerDefinition.create(HumanoidArmorModel.createBodyLayer(new CubeDeformation(1.02F)), 64, 32));
        registrar.register(PIGLIN_HUNTER, PiglinHunterModel::createBodyLayer);
        registrar.register(PIGLIN_HUNTER_INNER_ARMOR,
                () -> LayerDefinition.create(HumanoidArmorModel.createBodyLayer(new CubeDeformation(0.5F)), 64, 32));
        registrar.register(PIGLIN_HUNTER_OUTER_ARMOR,
                () -> LayerDefinition.create(HumanoidArmorModel.createBodyLayer(new CubeDeformation(1.02F)), 64, 32));
        registrar.register(WEX, WexModel::createBodyLayer);
        registrar.register(PIXLIN, PixlinModel::createBodyLayer);
        registrar.register(WARPED_ENDERMAN, WarpedEndermanModel::createBodyLayer);
        registrar.register(WRAITHER, SkeletonModel::createBodyLayer);
        registrar.register(WITHER_SKELETON_KNIGHT, WitherSkeletonKnightModel::createBodyLayer);
        registrar.register(CORPOR, CorporModel::createBodyLayer);
        registrar.register(PIGLIN_SKELETON, PiglinSkeletonModel::createBodyLayer);
        registrar.register(WITHER_SKELETON_HORSE,
                () -> LayerDefinition.create(HorseModel.createBodyMesh(CubeDeformation.NONE), 64, 64));
    }

    @FunctionalInterface
    public interface ModelLayerRegistrar {
        void register(ModelLayerLocation layer, Supplier<LayerDefinition> definition);
    }
}
