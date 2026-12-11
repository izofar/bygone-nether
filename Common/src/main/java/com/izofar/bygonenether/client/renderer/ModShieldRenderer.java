package com.izofar.bygonenether.client.renderer;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.init.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ShieldModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.resources.model.Material;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BannerPattern;

/**
 * Draws the gilded netherite shield like a vanilla shield, but with its own base textures. Each loader plugs
 * {@link #renderByItem} into its item renderer hook.
 */
public class ModShieldRenderer implements ResourceManagerReloadListener {

    private static final Material GILDED_NETHERITE_SHIELD_BASE_LOCATION = new Material(InventoryMenu.BLOCK_ATLAS, BygoneNether.id("entity/shield/gilded_netherite_shield_base"));
    private static final Material GILDED_NETHERITE_SHIELD_BASE_NOPATTERN_LOCATION = new Material(InventoryMenu.BLOCK_ATLAS, BygoneNether.id("entity/shield/gilded_netherite_shield_base_nopattern"));

    private static final ClampedItemPropertyFunction isBlocking = (stack, world, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F;

    private ShieldModel shieldModel;

    public static void addShieldPropertyOverrides() {
        ItemProperties.register(ModItems.GILDED_NETHERITE_SHIELD.value(), BygoneNether.id("blocking"), isBlocking);
    }

    public void renderByItem(
            ItemStack stack,
            ItemDisplayContext displayContext,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            int packedOverlay) {
        boolean flag = BlockItem.getBlockEntityData(stack) != null;
        Material rendermaterial = flag ? GILDED_NETHERITE_SHIELD_BASE_LOCATION : GILDED_NETHERITE_SHIELD_BASE_NOPATTERN_LOCATION;

        poseStack.pushPose();
        poseStack.scale(1, -1, -1);
        ShieldModel model = this.shieldModel();
        VertexConsumer vertexConsumer = rendermaterial
                .sprite()
                .wrap(ItemRenderer.getFoilBufferDirect(buffer, model.renderType(rendermaterial.atlasLocation()), true, stack.hasFoil()));
        model.handle().render(poseStack, vertexConsumer, packedLight, packedOverlay);
        if (flag) {
            List<Pair<Holder<BannerPattern>, DyeColor>> patterns = BannerBlockEntity.createPatterns(ShieldItem.getColor(stack), BannerBlockEntity.getItemPatterns(stack));
            BannerRenderer.renderPatterns(
                    poseStack,
                    buffer,
                    packedLight,
                    packedOverlay,
                    model.plate(),
                    rendermaterial,
                    false,
                    patterns,
                    stack.hasFoil());
        } else {
            model.plate().render(poseStack, vertexConsumer, packedLight, packedOverlay);
        }
        poseStack.popPose();
    }

    private ShieldModel shieldModel() {
        // built on first use after each resource reload, once the entity models have been loaded
        if (this.shieldModel == null) {
            this.shieldModel = new ShieldModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.SHIELD));
        }
        return this.shieldModel;
    }

    @Override
    public void onResourceManagerReload(ResourceManager resourceManager) {
        this.shieldModel = null;
    }
}
