package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import java.util.Objects;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.equipment.ShieldModel;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.MaterialSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.jspecify.annotations.Nullable;

/**
 * The vanilla shield renderer with the gilded netherite textures. The textures sit in the shield atlas, which loads every texture under textures/entity/shield.
 */
public class ModShieldRenderer extends ShieldSpecialRenderer {
    public static final Identifier ID = BygoneNether.id("gilded_netherite_shield");

    private static final Material GILDED_NETHERITE_SHIELD_BASE_LOCATION = new Material(Sheets.SHIELD_SHEET, BygoneNether.id("entity/shield/gilded_netherite_shield_base"));
    private static final Material GILDED_NETHERITE_SHIELD_BASE_NOPATTERN_LOCATION = new Material(Sheets.SHIELD_SHEET, BygoneNether.id("entity/shield/gilded_netherite_shield_base_nopattern"));

    private final MaterialSet materials;
    private final ShieldModel model;

    public ModShieldRenderer(MaterialSet materials, ShieldModel model) {
        super(materials, model);
        this.materials = materials;
        this.model = model;
    }

    @Override
    public void submit(@Nullable DataComponentMap components, ItemDisplayContext displayContext, PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, int packedOverlay, boolean hasFoil, int outlineColor) {
        BannerPatternLayers patterns = components != null ? components.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY) : BannerPatternLayers.EMPTY;
        DyeColor baseColor = components != null ? components.get(DataComponents.BASE_COLOR) : null;
        boolean flag = !patterns.layers().isEmpty() || baseColor != null;
        Material material = flag ? GILDED_NETHERITE_SHIELD_BASE_LOCATION : GILDED_NETHERITE_SHIELD_BASE_NOPATTERN_LOCATION;

        poseStack.pushPose();
        poseStack.scale(1.0F, -1.0F, -1.0F);
        nodeCollector.submitModelPart(this.model.handle(), poseStack, this.model.renderType(material.atlasLocation()), packedLight, packedOverlay, this.materials.get(material), false, false, -1, null, outlineColor);
        if (flag) {
            BannerRenderer.submitPatterns(this.materials, poseStack, nodeCollector, packedLight, packedOverlay, this.model, Unit.INSTANCE, material, false, Objects.requireNonNullElse(baseColor, DyeColor.WHITE), patterns, hasFoil, null, outlineColor);
        } else {
            nodeCollector.submitModelPart(this.model.plate(), poseStack, this.model.renderType(material.atlasLocation()), packedLight, packedOverlay, this.materials.get(material), false, hasFoil, -1, null, outlineColor);
        }
        poseStack.popPose();
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked {
        public static final ModShieldRenderer.Unbaked INSTANCE = new ModShieldRenderer.Unbaked();
        public static final MapCodec<ModShieldRenderer.Unbaked> MAP_CODEC = MapCodec.unit(INSTANCE);

        @Override
        public MapCodec<ModShieldRenderer.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public SpecialModelRenderer<?> bake(SpecialModelRenderer.BakingContext context) {
            return new ModShieldRenderer(context.materials(), new ShieldModel(context.entityModelSet().bakeLayer(ModelLayers.SHIELD)));
        }
    }
}
