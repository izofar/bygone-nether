package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.UndeadHorseRenderer;
import net.minecraft.client.renderer.entity.state.EquineRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;

public class WitherSkeletonHorseRenderer extends UndeadHorseRenderer {
    private static final Identifier TEXTURE_LOCATION = BygoneNether.id("textures/entity/wither/wither_skeleton_horse.png");

    public WitherSkeletonHorseRenderer(EntityRendererProvider.Context context) {
        // the horse never spawns as a baby, so the adult model stands in for the 26.1 baby model and its separate texture layout
        super(context, EquipmentClientInfo.LayerType.SKELETON_HORSE_SADDLE, ModelLayers.SKELETON_HORSE_SADDLE, UndeadHorseRenderer.Type.SKELETON, UndeadHorseRenderer.Type.SKELETON);
    }

    @Override
    public Identifier getTextureLocation(EquineRenderState renderState) {
        return TEXTURE_LOCATION;
    }
}
