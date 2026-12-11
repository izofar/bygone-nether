package com.izofar.bygonenether.client.renderer.layers;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.renderer.state.WraitherRenderState;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;

public class WitherGlowLayer<S extends WraitherRenderState, M extends EntityModel<S>> extends EyesLayer<S, M> {
    private static final RenderType RENDER_TYPE = RenderTypes.eyes(BygoneNether.id("textures/entity/wither/wraither_eyes.png"));

    public WitherGlowLayer(RenderLayerParent<S, M> layer) {
        super(layer);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, S renderState, float yRot, float xRot) {
        if (renderState.isPossessed) {
            super.submit(poseStack, nodeCollector, packedLight, renderState, yRot, xRot);
        }
    }

    @Override
    public RenderType renderType() {
        return RENDER_TYPE;
    }
}
