package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.ModModelLayers;
import com.izofar.bygonenether.client.model.PiglinSkeletonModel;
import com.izofar.bygonenether.entity.PiglinSkeleton;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PiglinSkeletonRenderer extends HumanoidMobRenderer<PiglinSkeleton, PiglinSkeletonModel> {
    private static final ResourceLocation TEXTURE_LOCATION = BygoneNether
            .id("textures/entity/piglin/piglin_skeleton.png");

    public PiglinSkeletonRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new PiglinSkeletonModel(context.bakeLayer(ModModelLayers.PIGLIN_SKELETON)),
                0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(PiglinSkeleton piglinSkeleton) {
        return TEXTURE_LOCATION;
    }
}
