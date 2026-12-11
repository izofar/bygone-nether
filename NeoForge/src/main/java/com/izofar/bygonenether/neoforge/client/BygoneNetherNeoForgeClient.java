package com.izofar.bygonenether.neoforge.client;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.BygoneNetherClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;

@Mod(value = BygoneNether.MODID, dist = Dist.CLIENT)
public class BygoneNetherNeoForgeClient {

    public BygoneNetherNeoForgeClient(IEventBus modEventBus) {
        modEventBus.addListener(BygoneNetherNeoForgeClient::onRegisterRenderers);
        modEventBus.addListener((RegisterSpecialModelRendererEvent event) -> BygoneNetherClient.registerSpecialModelRenderers(event::register));
    }

    private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BygoneNetherClient.registerEntityRenderers(event::registerEntityRenderer);
        BygoneNetherClient.registerBlockEntityRenderers(event::registerBlockEntityRenderer);
    }
}
