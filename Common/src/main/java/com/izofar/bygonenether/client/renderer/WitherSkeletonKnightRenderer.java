package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.model.WitherSkeletonKnightModel;
import com.izofar.bygonenether.client.renderer.state.WitherSkeletonKnightRenderState;
import com.izofar.bygonenether.entity.WitherSkeletonKnight;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Items;

public class WitherSkeletonKnightRenderer extends HumanoidMobRenderer<WitherSkeletonKnight, WitherSkeletonKnightRenderState, WitherSkeletonKnightModel> {
    private static final Identifier TEXTURE_LOCATION = BygoneNether.id("textures/entity/wither/wither_skeleton_knight.png");
    private static final Identifier DISARMORED_TEXTURE_LOCATION = BygoneNether.id("textures/entity/wither/wither_skeleton_knight_disarmored.png");

    public WitherSkeletonKnightRenderer(EntityRendererProvider.Context context) {
        super(context, new WitherSkeletonKnightModel(WitherSkeletonKnightModel.createBodyLayer().bakeRoot()), 0.5F);
    }

    @Override
    public WitherSkeletonKnightRenderState createRenderState() {
        return new WitherSkeletonKnightRenderState();
    }

    @Override
    public void extractRenderState(WitherSkeletonKnight witherSkeletonKnight, WitherSkeletonKnightRenderState renderState, float partialTicks) {
        super.extractRenderState(witherSkeletonKnight, renderState, partialTicks);
        renderState.isAggressive = witherSkeletonKnight.isAggressive();
        renderState.isHoldingBow = witherSkeletonKnight.getMainHandItem().is(Items.BOW);
        renderState.isDisarmored = witherSkeletonKnight.isDisarmored();
        renderState.isUsingShield = witherSkeletonKnight.isAlive() && witherSkeletonKnight.isUsingShield();
        renderState.shieldHand = witherSkeletonKnight.getShieldHand();
    }

    @Override
    protected HumanoidModel.ArmPose getArmPose(WitherSkeletonKnight witherSkeletonKnight, HumanoidArm arm) {
        return witherSkeletonKnight.getMainArm() == arm && witherSkeletonKnight.isAggressive() && witherSkeletonKnight.getMainHandItem().is(Items.BOW) ? HumanoidModel.ArmPose.BOW_AND_ARROW : super.getArmPose(witherSkeletonKnight, arm);
    }

    @Override
    public Identifier getTextureLocation(WitherSkeletonKnightRenderState renderState) {
        return renderState.isDisarmored ? DISARMORED_TEXTURE_LOCATION : TEXTURE_LOCATION;
    }

    @Override
    protected void scale(WitherSkeletonKnightRenderState renderState, PoseStack poseStack) {
        poseStack.scale(1.2F, 1.2F, 1.2F);
    }
}
