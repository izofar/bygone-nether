package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.PiglinRenderer;
import net.minecraft.client.renderer.entity.state.PiglinRenderState;
import net.minecraft.resources.Identifier;

public class PiglinPrisonerRenderer extends PiglinRenderer {
    private static final Identifier TEXTURE_LOCATION = BygoneNether.id("textures/entity/piglin/piglin_prisoner.png");

    public PiglinPrisonerRenderer(EntityRendererProvider.Context context) {
        super(context, ModelLayers.PIGLIN, ModelLayers.PIGLIN_BABY, ModelLayers.PIGLIN_ARMOR, ModelLayers.PIGLIN_BABY_ARMOR);
    }

    @Override
    public Identifier getTextureLocation(PiglinRenderState renderState) {
        return TEXTURE_LOCATION;
    }
}
