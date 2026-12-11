package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.model.WexModel;
import com.izofar.bygonenether.client.renderer.state.WexRenderState;
import com.izofar.bygonenether.entity.Wex;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

public class WexRenderer extends MobRenderer<Wex, WexRenderState, WexModel> {
    private static final Identifier TEXTURE_LOCATION = BygoneNether.id("textures/entity/wex/wex.png");
    private static final Identifier CHARGING_TEXTURE_LOCATION = BygoneNether.id("textures/entity/wex/wex_charging.png");

    public WexRenderer(Context context) {
        super(context, new WexModel(WexModel.createBodyLayer().bakeRoot()), 0.3F);
        this.addLayer(new ItemInHandLayer<>(this));
    }

    @Override
    protected int getBlockLightLevel(Wex wex, BlockPos blockPos) {
        return 15;
    }

    @Override
    public WexRenderState createRenderState() {
        return new WexRenderState();
    }

    @Override
    public void extractRenderState(Wex wex, WexRenderState renderState, float partialTicks) {
        super.extractRenderState(wex, renderState, partialTicks);
        HumanoidMobRenderer.extractHumanoidRenderState(wex, renderState, partialTicks, this.itemModelResolver);
        renderState.isCharging = wex.isCharging();
    }

    @Override
    public Identifier getTextureLocation(WexRenderState renderState) {
        return renderState.isCharging ? CHARGING_TEXTURE_LOCATION : TEXTURE_LOCATION;
    }

    @Override
    protected void scale(WexRenderState renderState, PoseStack poseStack) {
        poseStack.scale(0.4F, 0.4F, 0.4F);
    }
}
