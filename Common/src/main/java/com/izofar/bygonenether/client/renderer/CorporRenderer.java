package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.model.CorporModel;
import com.izofar.bygonenether.entity.Corpor;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Items;

public class CorporRenderer extends HumanoidMobRenderer<Corpor, SkeletonRenderState, CorporModel> {
    private static final Identifier TEXTURE_LOCATION = BygoneNether.id("textures/entity/wither/corpor.png");

    public CorporRenderer(EntityRendererProvider.Context context) {
        super(context, new CorporModel(CorporModel.createBodyLayer().bakeRoot()), 0.5F);
    }

    @Override
    public SkeletonRenderState createRenderState() {
        return new SkeletonRenderState();
    }

    @Override
    public void extractRenderState(Corpor corpor, SkeletonRenderState renderState, float partialTicks) {
        super.extractRenderState(corpor, renderState, partialTicks);
        renderState.isAggressive = corpor.isAggressive();
        renderState.isHoldingBow = corpor.getMainHandItem().is(Items.BOW);
    }

    @Override
    protected HumanoidModel.ArmPose getArmPose(Corpor corpor, HumanoidArm arm) {
        return corpor.getMainArm() == arm && corpor.isAggressive() && corpor.getMainHandItem().is(Items.BOW) ? HumanoidModel.ArmPose.BOW_AND_ARROW : super.getArmPose(corpor, arm);
    }

    @Override
    public Identifier getTextureLocation(SkeletonRenderState renderState) {
        return TEXTURE_LOCATION;
    }

    @Override
    protected void scale(SkeletonRenderState renderState, PoseStack poseStack) {
        poseStack.scale(1.2F, 1.2F, 1.2F);
    }
}
