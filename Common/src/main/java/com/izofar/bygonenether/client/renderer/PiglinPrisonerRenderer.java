package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.ModModelLayers;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.PiglinRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

public class PiglinPrisonerRenderer extends PiglinRenderer {
    private static final ResourceLocation TEXTURE_LOCATION = BygoneNether
            .id("textures/entity/piglin/piglin_prisoner.png");

    public PiglinPrisonerRenderer(EntityRendererProvider.Context context) {
        super(context, ModModelLayers.PIGLIN_PRISONER, ModModelLayers.PIGLIN_PRISONER_INNER_ARMOR,
                ModModelLayers.PIGLIN_PRISONER_OUTER_ARMOR, false);
    }

    @Override
    public ResourceLocation getTextureLocation(Mob mob) {
        return TEXTURE_LOCATION;
    }
}
