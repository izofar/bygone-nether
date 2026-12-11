package com.izofar.bygonenether.client.renderer.layers;

import com.izofar.bygonenether.BygoneNether;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.state.EndermanRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;

public class ModEnderEyesLayer<S extends EndermanRenderState, M extends EntityModel<S>> extends EyesLayer<S, M> {
    private static final RenderType RENDER_TYPE = RenderTypes.eyes(BygoneNether.id("textures/entity/warped_enderman/warped_enderman_eyes.png"));

    public ModEnderEyesLayer(RenderLayerParent<S, M> layer) {
        super(layer);
    }

    @Override
    public RenderType renderType() {
        return RENDER_TYPE;
    }
}
