package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.renderer.layers.WitherGlowLayer;
import com.izofar.bygonenether.client.renderer.state.WraitherRenderState;
import com.izofar.bygonenether.entity.Wraither;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.monster.skeleton.SkeletonModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Items;

public class WraitherRenderer extends MobRenderer<Wraither, WraitherRenderState, SkeletonModel<WraitherRenderState>> {

    private static final Identifier POSSESSED_SKELETON_LOCATION = BygoneNether.id("textures/entity/wither/wraither.png");
    private static final Identifier WITHER_SKELETON_LOCATION = Identifier.withDefaultNamespace("textures/entity/skeleton/wither_skeleton.png");

    public WraitherRenderer(EntityRendererProvider.Context context) {
        super(context, new SkeletonModel<>(SkeletonModel.createBodyLayer().bakeRoot()), 0.5F);
        this.addLayer(new WitherGlowLayer<>(this));
        this.addLayer(new ItemInHandLayer<>(this));
    }

    @Override
    public WraitherRenderState createRenderState() {
        return new WraitherRenderState();
    }

    @Override
    public void extractRenderState(Wraither wraither, WraitherRenderState renderState, float partialTicks) {
        super.extractRenderState(wraither, renderState, partialTicks);
        HumanoidMobRenderer.extractHumanoidRenderState(wraither, renderState, partialTicks, this.itemModelResolver);
        renderState.isAggressive = wraither.isAggressive();
        renderState.isHoldingBow = wraither.getMainHandItem().is(Items.BOW);
        HumanoidModel.ArmPose bowPose = renderState.isAggressive && renderState.isHoldingBow ? HumanoidModel.ArmPose.BOW_AND_ARROW : HumanoidModel.ArmPose.EMPTY;
        renderState.rightArmPose = wraither.getMainArm() == HumanoidArm.RIGHT ? bowPose : HumanoidModel.ArmPose.EMPTY;
        renderState.leftArmPose = wraither.getMainArm() == HumanoidArm.LEFT ? bowPose : HumanoidModel.ArmPose.EMPTY;
        renderState.isPossessed = wraither.isPossessed();
    }

    @Override
    public Identifier getTextureLocation(WraitherRenderState renderState) {
        return renderState.isPossessed ? POSSESSED_SKELETON_LOCATION : WITHER_SKELETON_LOCATION;
    }

    @Override
    protected void scale(WraitherRenderState renderState, PoseStack poseStack) {
        poseStack.scale(1.2F, 1.2F, 1.2F);
    }
}
