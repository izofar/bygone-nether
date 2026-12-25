package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.ModModelLayers;
import com.izofar.bygonenether.client.model.CorporModel;
import com.izofar.bygonenether.entity.Corpor;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CorporRenderer extends HumanoidMobRenderer<Corpor, CorporModel> {
    private static final ResourceLocation TEXTURE_LOCATION = BygoneNether.id("textures/entity/wither/corpor.png");

    public CorporRenderer(EntityRendererProvider.Context context) {
        super(context, new CorporModel(context.bakeLayer(ModModelLayers.CORPOR)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(Corpor corpor) {
        return TEXTURE_LOCATION;
    }

    @Override
    protected void scale(Corpor corpor, PoseStack poseStack, float partialTicks) {
        poseStack.scale(1.2F, 1.2F, 1.2F);
    }
}
