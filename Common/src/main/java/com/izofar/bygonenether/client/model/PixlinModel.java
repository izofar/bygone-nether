package com.izofar.bygonenether.client.model;

import com.izofar.bygonenether.entity.Pixlin;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;

public class PixlinModel extends EntityModel<Pixlin> implements ArmedModel {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart rightArm;
    private final ModelPart rightArmRaised;
    private final ModelPart leftArm;
    private final ModelPart leftArmRaised;
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public PixlinModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.rightArm = root.getChild("right_arm");
        this.rightArmRaised = root.getChild("right_arm2");
        this.leftArm = root.getChild("left_arm");
        this.leftArmRaised = root.getChild("left_arm2");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-2.5F, -5.0F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 18.0F, 0.0F));
        head.addOrReplaceChild(
                "head2",
                CubeListBuilder.create()
                        .texOffs(7, 4)
                        .addBox(-1.0F, -2.0F, -3.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "head3",
                CubeListBuilder.create()
                        .texOffs(15, 2)
                        .addBox(0.0F, -2.0F, -3.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.0F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "head4",
                CubeListBuilder.create()
                        .texOffs(15, 2)
                        .addBox(0.0F, -2.0F, -3.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-3.0F, 0.0F, 0.0F));

        partdefinition.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 10)
                        .addBox(-1.5F, 0.0F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 16)
                        .addBox(-1.5F, 1.0F, -1.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F)),
                PartPose.offset(0.0F, 18.0F, 0.0F));

        partdefinition.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(23, 0)
                        .addBox(-1.5F, -0.5F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-2.0F, 18.5F, 0.0F));
        PartDefinition rightArm2 = partdefinition.addOrReplaceChild("right_arm2", CubeListBuilder.create(), PartPose.offset(-2.0F, 14.5F, 0.0F));
        rightArm2.addOrReplaceChild(
                "right_arm_r1",
                CubeListBuilder.create()
                        .texOffs(24, 0)
                        .addBox(-0.5F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.0F, 0.4363F));

        partdefinition.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(23, 6)
                        .addBox(-0.5F, -0.5F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.0F, 18.5F, 0.0F));
        PartDefinition leftArm2 = partdefinition.addOrReplaceChild("left_arm2", CubeListBuilder.create(), PartPose.offset(2.0F, 14.5F, 0.0F));
        leftArm2.addOrReplaceChild(
                "left_arm_r1",
                CubeListBuilder.create()
                        .texOffs(24, 6)
                        .addBox(-0.5F, 0.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.0F, -0.4363F));

        partdefinition.addOrReplaceChild(
                "left_wing",
                CubeListBuilder.create()
                        .texOffs(16, 14)
                        .addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.5F, 19.0F, 1.0F));
        partdefinition.addOrReplaceChild(
                "right_wing",
                CubeListBuilder.create()
                        .texOffs(16, 14)
                        .addBox(0.0F, 0.0F, 0.0F, 0.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-0.5F, 19.0F, 1.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(
            Pixlin pixlin,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);

        // the angled arm pieces replace the resting arms while the pixlin charges
        boolean charging = pixlin.isCharging();
        this.rightArm.visible = !charging;
        this.leftArm.visible = !charging;
        this.rightArmRaised.visible = charging;
        this.leftArmRaised.visible = charging;

        float flap = 0.3F + Mth.cos(ageInTicks * 45.836624F * ((float) Math.PI / 180F)) * 0.25F;
        this.rightWing.zRot = flap;
        this.leftWing.zRot = -flap;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void translateToHand(HumanoidArm side, PoseStack poseStack) {
        ModelPart arm = side == HumanoidArm.RIGHT ? this.rightArm : this.leftArm;
        arm.translateAndRotate(poseStack);
        // the wex gets this scale from its renderer, which keeps its held item the same size
        poseStack.scale(0.4F, 0.4F, 0.4F);
    }
}
