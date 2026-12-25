package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.ModModelLayers;
import com.izofar.bygonenether.client.model.WexModel;
import com.izofar.bygonenether.entity.Wex;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;

public class WexRenderer extends MobRenderer<Wex, WexModel> {
    private static final ResourceLocation TEXTURE_LOCATION = BygoneNether.id("textures/entity/wex/wex.png");
    private static final ResourceLocation CHARGING_TEXTURE_LOCATION = BygoneNether
            .id("textures/entity/wex/wex_charging.png");

    public WexRenderer(Context context) {
        super(context, new WexModel(context.bakeLayer(ModModelLayers.WEX)), 0.3F);
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    protected int getBlockLightLevel(Wex wex, BlockPos blockPos) {
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(Wex wex) {
        return wex.isCharging() ? CHARGING_TEXTURE_LOCATION : TEXTURE_LOCATION;
    }

    @Override
    protected void scale(Wex wex, PoseStack poseStack, float partialTicks) {
        poseStack.scale(0.4F, 0.4F, 0.4F);
    }
}
