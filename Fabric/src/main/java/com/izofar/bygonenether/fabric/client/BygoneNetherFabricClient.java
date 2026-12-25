package com.izofar.bygonenether.fabric.client;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.BygoneNetherClient;
import com.izofar.bygonenether.client.ModModelLayers;
import com.izofar.bygonenether.init.ModItems;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;

public class BygoneNetherFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModModelLayers
                .register((layer, definition) -> EntityModelLayerRegistry.registerModelLayer(layer, definition::get));
        BygoneNetherClient.registerEntityRenderers(EntityRendererRegistry::register);
        BygoneNetherClient.registerBlockEntityRenderers(BlockEntityRenderers::register);
        BygoneNetherClient.registerItemProperties();
        BuiltinItemRendererRegistry.INSTANCE.register(
                ModItems.GILDED_NETHERITE_SHIELD.value(),
                BygoneNetherClient.GILDED_NETHERITE_SHIELD_RENDERER::renderByItem);
        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES)
                .registerReloadListener(new SimpleSynchronousResourceReloadListener() {
                    @Override
                    public ResourceLocation getFabricId() {
                        return BygoneNether.id("gilded_netherite_shield_renderer");
                    }

                    @Override
                    public void onResourceManagerReload(ResourceManager resourceManager) {
                        BygoneNetherClient.GILDED_NETHERITE_SHIELD_RENDERER.onResourceManagerReload(resourceManager);
                    }
                });
    }
}
