package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.model.PiglinHunterModel;
import com.izofar.bygonenether.client.renderer.state.PiglinHunterRenderState;
import com.izofar.bygonenether.entity.PiglinHunter;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.piglin.AdultPiglinModel;
import net.minecraft.client.model.monster.piglin.PiglinModel;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.PiglinRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.PiglinRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CrossbowItem;

public class PiglinHunterRenderer extends HumanoidMobRenderer<PiglinHunter, PiglinRenderState, PiglinModel> {
    private static final Identifier PIGLIN_HUNTER_LOCATION = BygoneNether.id("textures/entity/piglin/piglin_hunter.png");

    public PiglinHunterRenderer(EntityRendererProvider.Context context) {
        this(context, new PiglinHunterModel(PiglinHunterModel.createBodyLayer().bakeRoot()));
    }

    private PiglinHunterRenderer(EntityRendererProvider.Context context, PiglinModel model) {
        super(context, model, model, 0.5F, PiglinRenderer.PIGLIN_CUSTOM_HEAD_TRANSFORMS);
        this.addLayer(new HumanoidArmorLayer<>(this, ArmorModelSet.bake(ModelLayers.PIGLIN_ARMOR, context.getModelSet(), AdultPiglinModel::new), context.getEquipmentRenderer()));
    }

    @Override
    public PiglinRenderState createRenderState() {
        return new PiglinHunterRenderState();
    }

    @Override
    public void extractRenderState(PiglinHunter piglinHunter, PiglinRenderState renderState, float partialTicks) {
        super.extractRenderState(piglinHunter, renderState, partialTicks);
        renderState.armPose = piglinHunter.getArmPose();
        renderState.maxCrossbowChageDuration = CrossbowItem.getChargeDuration(piglinHunter.getUseItem(), piglinHunter);
        renderState.isConverting = piglinHunter.isConverting();
        if (renderState instanceof PiglinHunterRenderState hunterState) {
            hunterState.isUsingShield = piglinHunter.isAlive() && piglinHunter.isUsingShield();
            hunterState.shieldHand = piglinHunter.getShieldHand();
        }
    }

    @Override
    public Identifier getTextureLocation(PiglinRenderState renderState) {
        return PIGLIN_HUNTER_LOCATION;
    }

    @Override
    protected boolean isShaking(PiglinRenderState renderState) {
        return super.isShaking(renderState) || renderState.isConverting;
    }
}
