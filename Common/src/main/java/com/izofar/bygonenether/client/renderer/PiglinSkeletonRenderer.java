package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.model.PiglinSkeletonModel;
import com.izofar.bygonenether.client.renderer.state.PiglinSkeletonRenderState;
import com.izofar.bygonenether.entity.PiglinSkeleton;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Items;

public class PiglinSkeletonRenderer extends HumanoidMobRenderer<PiglinSkeleton, PiglinSkeletonRenderState, PiglinSkeletonModel> {
    private static final Identifier TEXTURE_LOCATION = BygoneNether.id("textures/entity/piglin/piglin_skeleton.png");

    public PiglinSkeletonRenderer(EntityRendererProvider.Context context) {
        super(context, new PiglinSkeletonModel(PiglinSkeletonModel.createBodyLayer().bakeRoot()), 0.5F);
    }

    @Override
    public PiglinSkeletonRenderState createRenderState() {
        return new PiglinSkeletonRenderState();
    }

    @Override
    public void extractRenderState(PiglinSkeleton piglinSkeleton, PiglinSkeletonRenderState renderState, float partialTicks) {
        super.extractRenderState(piglinSkeleton, renderState, partialTicks);
        renderState.isAggressive = piglinSkeleton.isAggressive();
        renderState.isHoldingCrossbow = piglinSkeleton.getMainHandItem().is(Items.CROSSBOW);
    }

    @Override
    protected HumanoidModel.ArmPose getArmPose(PiglinSkeleton piglinSkeleton, HumanoidArm arm) {
        if (piglinSkeleton.getMainArm() == arm && piglinSkeleton.isAggressive() && piglinSkeleton.getMainHandItem().is(Items.CROSSBOW)) {
            return piglinSkeleton.isChargingCrossbow() ? HumanoidModel.ArmPose.CROSSBOW_CHARGE : HumanoidModel.ArmPose.CROSSBOW_HOLD;
        }
        return super.getArmPose(piglinSkeleton, arm);
    }

    @Override
    public Identifier getTextureLocation(PiglinSkeletonRenderState renderState) {
        return TEXTURE_LOCATION;
    }
}
