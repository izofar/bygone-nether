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
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.jspecify.annotations.Nullable;

/**
 * The vanilla shield renderer with the gilded netherite textures. The textures sit in the shield atlas, which loads every texture under textures/entity/shield.
 */
public class ModShieldRenderer extends ShieldSpecialRenderer {
    public static final Identifier ID = BygoneNether.id("gilded_netherite_shield");

    private static final SpriteId GILDED_NETHERITE_SHIELD_BASE = new SpriteId(Sheets.SHIELD_SHEET, BygoneNether.id("entity/shield/gilded_netherite_shield_base"));
    private static final SpriteId GILDED_NETHERITE_SHIELD_BASE_NOPATTERN = new SpriteId(Sheets.SHIELD_SHEET, BygoneNether.id("entity/shield/gilded_netherite_shield_base_nopattern"));

    private final SpriteGetter sprites;
    private final ShieldModel model;

    public ModShieldRenderer(SpriteGetter sprites, ShieldModel model) {
        super(sprites, model);
        this.sprites = sprites;
        this.model = model;
    }

    @Override
    public void submit(@Nullable DataComponentMap components, PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, int packedOverlay, boolean hasFoil, int outlineColor) {
        BannerPatternLayers patterns = components != null ? components.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY) : BannerPatternLayers.EMPTY;
        DyeColor baseColor = components != null ? components.get(DataComponents.BASE_COLOR) : null;
        boolean hasPatterns = !patterns.layers().isEmpty() || baseColor != null;
        SpriteId base = hasPatterns ? GILDED_NETHERITE_SHIELD_BASE : GILDED_NETHERITE_SHIELD_BASE_NOPATTERN;
        nodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, packedLight, packedOverlay, -1, base, this.sprites, outlineColor, null);
        if (hasPatterns) {
            BannerRenderer.submitPatterns(this.sprites, poseStack, nodeCollector, packedLight, packedOverlay, this.model, Unit.INSTANCE, false, Objects.requireNonNullElse(baseColor, DyeColor.WHITE), patterns, null);
        }
        if (hasFoil) {
            nodeCollector.submitModel(this.model, Unit.INSTANCE, poseStack, RenderTypes.entityGlint(), packedLight, packedOverlay, -1, this.sprites.get(base), 0, null);
        }
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<DataComponentMap> {
        public static final ModShieldRenderer.Unbaked INSTANCE = new ModShieldRenderer.Unbaked();
        public static final MapCodec<ModShieldRenderer.Unbaked> MAP_CODEC = MapCodec.unit(INSTANCE);

        @Override
        public MapCodec<ModShieldRenderer.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public ModShieldRenderer bake(SpecialModelRenderer.BakingContext context) {
            return new ModShieldRenderer(context.sprites(), new ShieldModel(context.entityModelSet().bakeLayer(ModelLayers.SHIELD)));
        }
    }
}
