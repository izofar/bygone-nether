package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.ModModelLayers;
import com.izofar.bygonenether.client.renderer.layers.WitherGlowLayer;
import com.izofar.bygonenether.entity.Wraither;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;

public class WraitherRenderer extends MobRenderer<Wraither, SkeletonModel<Wraither>> {

    private static final ResourceLocation POSSESSED_SKELETON_LOCATION = BygoneNether
            .id("textures/entity/wither/wraither.png");
    private static final ResourceLocation WITHER_SKELETON_LOCATION = ResourceLocation
            .withDefaultNamespace("textures/entity/skeleton/wither_skeleton.png");

    public WraitherRenderer(EntityRendererProvider.Context context) {
        super(context, new SkeletonModel<>(context.bakeLayer(ModModelLayers.WRAITHER)), 0.5F);
        this.addLayer(new WitherGlowLayer<>(this));
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(Wraither wraither) {
        return wraither.isPossessed() ? POSSESSED_SKELETON_LOCATION : WITHER_SKELETON_LOCATION;
    }

    @Override
    protected void scale(Wraither wraither, PoseStack poseStack, float partialTicks) {
        poseStack.scale(1.2F, 1.2F, 1.2F);
    }
}
