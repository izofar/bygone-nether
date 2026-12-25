package com.izofar.bygonenether.forge.client;

import com.izofar.bygonenether.client.BygoneNetherClient;
import com.izofar.bygonenether.client.ModModelLayers;

import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public final class BygoneNetherForgeClient {

    private BygoneNetherForgeClient() {
    }

    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(BygoneNetherForgeClient::onRegisterRenderers);
        modEventBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) -> ModModelLayers
                .register(event::registerLayerDefinition));
        modEventBus.addListener(
                (FMLClientSetupEvent event) -> event.enqueueWork(BygoneNetherClient::registerItemProperties));
        modEventBus.addListener((RegisterClientReloadListenersEvent event) -> event
                .registerReloadListener(BygoneNetherClient.GILDED_NETHERITE_SHIELD_RENDERER));
    }

    private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BygoneNetherClient.registerEntityRenderers(event::registerEntityRenderer);
        BygoneNetherClient.registerBlockEntityRenderers(event::registerBlockEntityRenderer);
    }
}
