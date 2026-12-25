package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.ModModelLayers;
import com.izofar.bygonenether.client.model.PixlinModel;
import com.izofar.bygonenether.entity.Pixlin;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;

public class PixlinRenderer extends MobRenderer<Pixlin, PixlinModel> {
    private static final ResourceLocation TEXTURE_LOCATION = BygoneNether.id("textures/entity/piglin/pixlin.png");

    public PixlinRenderer(Context context) {
        super(context, new PixlinModel(context.bakeLayer(ModModelLayers.PIXLIN)), 0.3F);
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    protected int getBlockLightLevel(Pixlin pixlin, BlockPos blockPos) {
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(Pixlin pixlin) {
        return TEXTURE_LOCATION;
    }
}
