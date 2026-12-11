package com.izofar.bygonenether.client.model;

import com.izofar.bygonenether.client.renderer.state.WitherSkeletonKnightRenderState;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.monster.skeleton.SkeletonModel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

/** Uses the vanilla skeleton bow and melee poses, which match the knight's, and adds the shield pose. */
public class WitherSkeletonKnightModel extends SkeletonModel<WitherSkeletonKnightRenderState> {

    public WitherSkeletonKnightModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition partdefinition = meshdefinition.getRoot();
        // the hat is a child of the head, so the knight's helmet follows the head's pose
        partdefinition.getChild("head").addOrReplaceChild(
                "hat",
                CubeListBuilder.create()
                        .texOffs(32, 0)
                        .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F)),
                PartPose.ZERO);

        partdefinition
                .getChild("body")
                .addOrReplaceChild(
                        "bodywear",
                        CubeListBuilder.create()
                                .texOffs(16, 32)
                                .addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)),
                        PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition rightArm = partdefinition.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition leftArm = partdefinition.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition rightLeg = partdefinition.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(0, 16).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                PartPose.offset(-2.0F, 12.0F, 0.0F));
        PartDefinition leftLeg = partdefinition.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F),
                PartPose.offset(2.0F, 12.0F, 0.0F));

        leftArm.addOrReplaceChild(
                "left_armwear",
                CubeListBuilder.create()
                        .texOffs(40, 32)
                        .mirror()
                        .addBox(3.0F, -4.0F, -1.5F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4F))
                        .mirror(false),
                PartPose.offset(-3.0F, 2.0F, 0.0F));
        rightArm.addOrReplaceChild(
                "right_armwear",
                CubeListBuilder.create()
                        .texOffs(40, 32)
                        .addBox(-9.0F, -4.0F, -1.5F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4F)),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        leftLeg.addOrReplaceChild(
                "left_legwear",
                CubeListBuilder.create()
                        .texOffs(0, 32)
                        .mirror()
                        .addBox(0.0F, -12.0F, -2.1F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.1F))
                        .mirror(false),
                PartPose.offset(-2.0F, 12.0F, 0.1F));
        rightLeg.addOrReplaceChild(
                "right_legwear",
                CubeListBuilder.create()
                        .texOffs(0, 32)
                        .addBox(-4.0F, -12.0F, -2.1F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.1F)),
                PartPose.offset(2.0F, 12.0F, 0.1F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(WitherSkeletonKnightRenderState renderState) {
        super.setupAnim(renderState);
        if (renderState.isUsingShield) {
            boolean flag = renderState.mainArm == HumanoidArm.RIGHT;
            if ((renderState.shieldHand == InteractionHand.MAIN_HAND) == flag) {
                this.poseRightArmShield();
            } else if ((renderState.shieldHand == InteractionHand.OFF_HAND) == flag) {
                this.poseLeftArmShield();
            }
        }
    }

    private void poseRightArmShield() {
        this.rightArm.xRot = this.rightArm.xRot * 0.5F - 0.9424779F + ((float) Math.PI / 4F);
        this.rightArm.yRot = (-(float) Math.PI / 6F);
    }

    private void poseLeftArmShield() {
        this.leftArm.xRot = this.leftArm.xRot * 0.5F - 0.9424779F + ((float) Math.PI / 4F);
        this.leftArm.yRot = ((float) Math.PI / 6F);
    }
}
