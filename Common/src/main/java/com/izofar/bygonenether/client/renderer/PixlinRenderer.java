package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.model.PixlinModel;
import com.izofar.bygonenether.client.renderer.state.PixlinRenderState;
import com.izofar.bygonenether.entity.Pixlin;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

public class PixlinRenderer extends MobRenderer<Pixlin, PixlinRenderState, PixlinModel> {
    private static final Identifier TEXTURE_LOCATION = BygoneNether.id("textures/entity/piglin/pixlin.png");

    public PixlinRenderer(Context context) {
        super(context, new PixlinModel(PixlinModel.createBodyLayer().bakeRoot()), 0.3F);
        this.addLayer(new ItemInHandLayer<>(this));
    }

    @Override
    protected int getBlockLightLevel(Pixlin pixlin, BlockPos blockPos) {
        return 15;
    }

    @Override
    public PixlinRenderState createRenderState() {
        return new PixlinRenderState();
    }

    @Override
    public void extractRenderState(Pixlin pixlin, PixlinRenderState renderState, float partialTicks) {
        super.extractRenderState(pixlin, renderState, partialTicks);
        ArmedEntityRenderState.extractArmedEntityRenderState(pixlin, renderState, this.itemModelResolver, partialTicks);
        renderState.isCharging = pixlin.isCharging();
    }

    @Override
    public Identifier getTextureLocation(PixlinRenderState renderState) {
        return TEXTURE_LOCATION;
    }
}
