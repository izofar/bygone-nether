package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.UndeadHorseRenderer;
import net.minecraft.client.renderer.entity.state.EquineRenderState;
import net.minecraft.resources.Identifier;

public class WitherSkeletonHorseRenderer extends UndeadHorseRenderer {
    private static final Identifier TEXTURE_LOCATION = BygoneNether.id("textures/entity/wither/wither_skeleton_horse.png");

    public WitherSkeletonHorseRenderer(EntityRendererProvider.Context context) {
        super(context, UndeadHorseRenderer.Type.SKELETON);
    }

    @Override
    public Identifier getTextureLocation(EquineRenderState renderState) {
        return TEXTURE_LOCATION;
    }
}
