package com.izofar.bygonenether.client.renderer;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.model.WarpedEndermanModel;
import com.izofar.bygonenether.client.renderer.layers.ModCarriedBlockLayer;
import com.izofar.bygonenether.client.renderer.layers.ModEnderEyesLayer;
import com.izofar.bygonenether.client.renderer.state.WarpedEndermanRenderState;
import com.izofar.bygonenether.entity.WarpedEnderMan;
import java.util.Map;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.entity.EndermanRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class WarpedEnderManRenderer extends MobRenderer<WarpedEnderMan, WarpedEndermanRenderState, WarpedEndermanModel> {
    private static final Map<WarpedEnderMan.WarpedEnderManVariant, Identifier> TEXTURE_LOCATIONS = Maps.immutableEnumMap(ImmutableMap.of(
            WarpedEnderMan.WarpedEnderManVariant.FRESH,
            BygoneNether.id("textures/entity/warped_enderman/warped_enderman_fresh.png"),
            WarpedEnderMan.WarpedEnderManVariant.SHORT_VINE,
            BygoneNether.id("textures/entity/warped_enderman/warped_enderman_short_vine.png"),
            WarpedEnderMan.WarpedEnderManVariant.LONG_VINE,
            BygoneNether.id("textures/entity/warped_enderman/warped_enderman_long_vine.png")));

    private final RandomSource random = RandomSource.create();
    private final BlockModelResolver blockModelResolver;

    public WarpedEnderManRenderer(Context context) {
        super(context, new WarpedEndermanModel(WarpedEndermanModel.createBodyLayer().bakeRoot()), 0.5F);
        this.blockModelResolver = context.getBlockModelResolver();
        this.addLayer(new ModEnderEyesLayer<>(this));
        this.addLayer(new ModCarriedBlockLayer<>(this));
    }

    @Override
    public WarpedEndermanRenderState createRenderState() {
        return new WarpedEndermanRenderState();
    }

    @Override
    public void extractRenderState(WarpedEnderMan warpedEnderMan, WarpedEndermanRenderState renderState, float partialTicks) {
        super.extractRenderState(warpedEnderMan, renderState, partialTicks);
        HumanoidMobRenderer.extractHumanoidRenderState(warpedEnderMan, renderState, partialTicks, this.itemModelResolver);
        renderState.isCreepy = warpedEnderMan.isCreepy();
        BlockState carriedBlock = warpedEnderMan.getCarriedBlock();
        if (carriedBlock != null) {
            this.blockModelResolver.update(renderState.carriedBlock, carriedBlock, EndermanRenderer.BLOCK_DISPLAY_CONTEXT);
        } else {
            renderState.carriedBlock.clear();
        }
        renderState.variant = warpedEnderMan.getVariant();
    }

    @Override
    public Vec3 getRenderOffset(WarpedEndermanRenderState renderState) {
        return renderState.isCreepy
                ? new Vec3(this.random.nextGaussian() * 0.02D, 0.0D, this.random.nextGaussian() * 0.02D)
                : super.getRenderOffset(renderState);
    }

    @Override
    public Identifier getTextureLocation(WarpedEndermanRenderState renderState) {
        return TEXTURE_LOCATIONS.get(renderState.variant);
    }
}
