package com.izofar.bygonenether.neoforge.client;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.BygoneNetherClient;
import com.izofar.bygonenether.client.ModModelLayers;
import com.izofar.bygonenether.init.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@Mod(value = BygoneNether.MODID, dist = Dist.CLIENT)
public class BygoneNetherNeoForgeClient {

    public BygoneNetherNeoForgeClient(IEventBus modEventBus) {
        modEventBus.addListener(BygoneNetherNeoForgeClient::onRegisterRenderers);
        modEventBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) -> ModModelLayers
                .register(event::registerLayerDefinition));
        modEventBus.addListener(
                (FMLClientSetupEvent event) -> event.enqueueWork(BygoneNetherClient::registerItemProperties));
        modEventBus.addListener((RegisterClientReloadListenersEvent event) -> event
                .registerReloadListener(BygoneNetherClient.GILDED_NETHERITE_SHIELD_RENDERER));
        modEventBus.addListener(BygoneNetherNeoForgeClient::onRegisterClientExtensions);
    }

    private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BygoneNetherClient.registerEntityRenderers(event::registerEntityRenderer);
        BygoneNetherClient.registerBlockEntityRenderers(event::registerBlockEntityRenderer);
    }

    private static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(
                new IClientItemExtensions() {
                    private BlockEntityWithoutLevelRenderer renderer;

                    @Override
                    public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        if (this.renderer == null) {
                            Minecraft minecraft = Minecraft.getInstance();
                            this.renderer = new BlockEntityWithoutLevelRenderer(
                                    minecraft.getBlockEntityRenderDispatcher(), minecraft.getEntityModels()) {
                                @Override
                                public void renderByItem(
                                        ItemStack itemStack,
                                        ItemDisplayContext displayContext,
                                        PoseStack poseStack,
                                        MultiBufferSource bufferSource,
                                        int packedLight,
                                        int packedOverlay) {
                                    BygoneNetherClient.GILDED_NETHERITE_SHIELD_RENDERER.renderByItem(
                                            itemStack,
                                            displayContext,
                                            poseStack,
                                            bufferSource,
                                            packedLight,
                                            packedOverlay);
                                }
                            };
                        }
                        return this.renderer;
                    }
                },
                ModItems.GILDED_NETHERITE_SHIELD.value());
    }
}
