package com.izofar.bygonenether.client;

import com.izofar.bygonenether.client.renderer.CorporRenderer;
import com.izofar.bygonenether.client.renderer.ModShieldRenderer;
import com.izofar.bygonenether.client.renderer.NetheriteBellRenderer;
import com.izofar.bygonenether.client.renderer.PiglinHunterRenderer;
import com.izofar.bygonenether.client.renderer.PiglinPrisonerRenderer;
import com.izofar.bygonenether.client.renderer.PiglinSkeletonRenderer;
import com.izofar.bygonenether.client.renderer.PixlinRenderer;
import com.izofar.bygonenether.client.renderer.WarpedEnderManRenderer;
import com.izofar.bygonenether.client.renderer.WexRenderer;
import com.izofar.bygonenether.client.renderer.WitherSkeletonHorseRenderer;
import com.izofar.bygonenether.client.renderer.WitherSkeletonKnightRenderer;
import com.izofar.bygonenether.client.renderer.WraitherRenderer;
import com.izofar.bygonenether.init.ModEntityTypes;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

/**
 * Loader-independent client entry point. Each loader module calls these hooks from its own client events.
 */
public final class BygoneNetherClient {
    private BygoneNetherClient() {}

    public static void registerEntityRenderers(EntityRendererRegistrar registrar) {
        registrar.register(ModEntityTypes.PIGLIN_PRISONER.value(), PiglinPrisonerRenderer::new);
        registrar.register(ModEntityTypes.PIGLIN_HUNTER.value(), PiglinHunterRenderer::new);
        registrar.register(ModEntityTypes.WEX.value(), WexRenderer::new);
        registrar.register(ModEntityTypes.PIXLIN.value(), PixlinRenderer::new);
        registrar.register(ModEntityTypes.WARPED_ENDERMAN.value(), WarpedEnderManRenderer::new);
        registrar.register(ModEntityTypes.WRAITHER.value(), WraitherRenderer::new);
        registrar.register(ModEntityTypes.WITHER_SKELETON_KNIGHT.value(), WitherSkeletonKnightRenderer::new);
        registrar.register(ModEntityTypes.CORPOR.value(), CorporRenderer::new);
        registrar.register(ModEntityTypes.PIGLIN_SKELETON.value(), PiglinSkeletonRenderer::new);
        registrar.register(ModEntityTypes.WITHER_SKELETON_HORSE.value(), WitherSkeletonHorseRenderer::new);
        registrar.register(ModEntityTypes.WARPED_ENDER_PEARL.value(), ThrownItemRenderer::new);
    }

    public static void registerBlockEntityRenderers(BlockEntityRendererRegistrar registrar) {
        registrar.register(ModEntityTypes.NETHERITE_BELL.value(), NetheriteBellRenderer::new);
    }

    public static void registerSpecialModelRenderers(SpecialModelRendererRegistrar registrar) {
        registrar.register(ModShieldRenderer.ID, ModShieldRenderer.Unbaked.MAP_CODEC);
    }

    public interface EntityRendererRegistrar {
        <T extends Entity> void register(EntityType<? extends T> entityType, EntityRendererProvider<T> provider);
    }

    public interface BlockEntityRendererRegistrar {
        <T extends BlockEntity, S extends BlockEntityRenderState> void register(BlockEntityType<? extends T> blockEntityType, BlockEntityRendererProvider<T, S> provider);
    }

    public interface SpecialModelRendererRegistrar {
        void register(Identifier id, MapCodec<? extends SpecialModelRenderer.Unbaked<?>> codec);
    }
}
