package com.izofar.bygonenether.forge.client;

import com.izofar.bygonenether.client.BygoneNetherClient;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraftforge.client.event.EntityRenderersEvent;

public final class BygoneNetherForgeClient {

    private BygoneNetherForgeClient() {}

    public static void init() {
        EntityRenderersEvent.RegisterRenderers.BUS.addListener(BygoneNetherForgeClient::onRegisterRenderers);
        // Forge has no hook for item special model renderers, so the codec goes straight into the vanilla id mapper (opened by the access widener)
        BygoneNetherClient.registerSpecialModelRenderers(SpecialModelRenderers.ID_MAPPER::put);
    }

    private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BygoneNetherClient.registerEntityRenderers(event::registerEntityRenderer);
        BygoneNetherClient.registerBlockEntityRenderers(event::registerBlockEntityRenderer);
    }
}
