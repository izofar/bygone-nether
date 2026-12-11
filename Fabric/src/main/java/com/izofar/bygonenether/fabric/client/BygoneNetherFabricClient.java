package com.izofar.bygonenether.fabric.client;

import com.izofar.bygonenether.client.BygoneNetherClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.special.SpecialModelRenderers;

public class BygoneNetherFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        BygoneNetherClient.registerEntityRenderers(EntityRendererRegistry::register);
        BygoneNetherClient.registerBlockEntityRenderers(BlockEntityRenderers::register);
        // Fabric API has no hook for item special model renderers, so the codec goes straight into the vanilla id mapper (opened by the access widener)
        BygoneNetherClient.registerSpecialModelRenderers(SpecialModelRenderers.ID_MAPPER::put);
    }
}
