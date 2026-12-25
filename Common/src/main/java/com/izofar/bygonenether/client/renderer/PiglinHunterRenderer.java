package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.ModModelLayers;
import com.izofar.bygonenether.client.model.PiglinHunterModel;
import com.izofar.bygonenether.entity.PiglinHunter;

import net.minecraft.client.model.HumanoidArmorModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;

public class PiglinHunterRenderer extends HumanoidMobRenderer<PiglinHunter, PiglinHunterModel> {
    private static final ResourceLocation PIGLIN_HUNTER_LOCATION = BygoneNether
            .id("textures/entity/piglin/piglin_hunter.png");

    public PiglinHunterRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new PiglinHunterModel(context.bakeLayer(ModModelLayers.PIGLIN_HUNTER)),
                0.5F,
                1.0019531F,
                1.0F,
                1.0019531F);
        this.addLayer(new HumanoidArmorLayer<>(
                this,
                new HumanoidArmorModel<>(context.bakeLayer(ModModelLayers.PIGLIN_HUNTER_INNER_ARMOR)),
                new HumanoidArmorModel<>(context.bakeLayer(ModModelLayers.PIGLIN_HUNTER_OUTER_ARMOR)),
                context.getModelManager()));
    }

    @Override
    public ResourceLocation getTextureLocation(PiglinHunter piglinHunter) {
        return PIGLIN_HUNTER_LOCATION;
    }

    @Override
    protected boolean isShaking(PiglinHunter piglinHunter) {
        return super.isShaking(piglinHunter) || piglinHunter.isConverting();
    }
}
