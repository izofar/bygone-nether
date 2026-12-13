package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.block.entity.NetheriteBellBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.bell.BellModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BellRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class NetheriteBellRenderer implements BlockEntityRenderer<NetheriteBellBlockEntity, BellRenderState> {
    public static final Identifier BELL_TEXTURE = BygoneNether.id("textures/entity/netherite_bell/netherite_bell_body.png");

    private final BellModel model;

    public NetheriteBellRenderer(BlockEntityRendererProvider.Context context) {
        this.model = new BellModel(context.bakeLayer(ModelLayers.BELL));
    }

    @Override
    public BellRenderState createRenderState() {
        return new BellRenderState();
    }

    @Override
    public void extractRenderState(NetheriteBellBlockEntity blockEntity, BellRenderState renderState, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTicks, cameraPosition, crumblingOverlay);
        renderState.ticks = blockEntity.ticks + partialTicks;
        renderState.shakeDirection = blockEntity.shaking ? blockEntity.clickDirection : null;
    }

    @Override
    public void submit(BellRenderState renderState, PoseStack poseStack, SubmitNodeCollector nodeCollector, CameraRenderState cameraRenderState) {
        BellModel.State state = new BellModel.State(renderState.ticks, renderState.shakeDirection);
        this.model.setupAnim(state);
        nodeCollector.submitModel(this.model, state, poseStack, RenderTypes.entitySolid(BELL_TEXTURE), renderState.lightCoords, OverlayTexture.NO_OVERLAY, -1, null, 0, renderState.breakProgress);
    }
}
