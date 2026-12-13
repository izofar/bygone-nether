package com.izofar.bygonenether.client.model;

import com.izofar.bygonenether.client.renderer.state.PiglinHunterRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.monster.piglin.AbstractPiglinModel;
import net.minecraft.client.model.monster.piglin.AdultPiglinModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.PiglinRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

public class PiglinHunterModel extends AdultPiglinModel {
    private final ModelPart hoglinSkull;

    public PiglinHunterModel(ModelPart root) {
        super(root);
        this.hoglinSkull = root.getChild("hoglin_skull");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = PlayerModel.createMesh(CubeDeformation.NONE, false);
        PartDefinition partdefinition = meshdefinition.getRoot();
        partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F), PartPose.ZERO);
        AbstractPiglinModel.addHead(CubeDeformation.NONE, meshdefinition).clearChild("hat");

        partdefinition.addOrReplaceChild(
                "hoglin_skull",
                CubeListBuilder.create()
                        .texOffs(61, 1)
                        .addBox(-7.0F, 16.5F, 0.0F, 14.0F, 6.0F, 19.0F, new CubeDeformation(-0.9F))
                        .texOffs(61, 3)
                        .addBox(5.0F, 11.5F, 0.0F, 2.0F, 11.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(70, 3)
                        .addBox(-7.0F, 11.5F, 0.0F, 2.0F, 11.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 15.5F, 25.0F, -1.6581F, 0.0F, 3.1416F));
        return LayerDefinition.create(meshdefinition, 128, 64);
    }

    @Override
    public void setupAnim(PiglinRenderState renderState) {
        super.setupAnim(renderState);
        if (renderState.isPassenger) {
            this.hoglinSkull.y = 10.5F;
        } else {
            this.hoglinSkull.y = 15.5F;
        }

        if (renderState instanceof PiglinHunterRenderState hunterState && hunterState.isUsingShield) {
            boolean flag = hunterState.mainArm == HumanoidArm.RIGHT;
            if ((hunterState.shieldHand == InteractionHand.MAIN_HAND) == flag) {
                this.poseRightArmShield();
            } else if ((hunterState.shieldHand == InteractionHand.OFF_HAND) == flag) {
                this.poseLeftArmShield();
            }
        }
    }

    private void poseRightArmShield() {
        this.rightArm.xRot = (-(float) Math.PI / 2F) * 0.5F - 0.9424779F + ((float) Math.PI / 4F);
        this.rightArm.yRot = (-(float) Math.PI / 6F);
    }

    private void poseLeftArmShield() {
        this.leftArm.xRot = (-(float) Math.PI / 2F) * 0.5F - 0.9424779F + ((float) Math.PI / 4F);
        this.leftArm.yRot = ((float) Math.PI / 6F);
    }
}
