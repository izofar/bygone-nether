package com.izofar.bygonenether.forge;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.client.BygoneNetherClient;
import com.izofar.bygonenether.item.ModShieldItem;
import com.izofar.bygonenether.platform.Platform;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.RecordItem;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.DeferredRegister;

public final class ForgePlatform implements Platform {
    private static final Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> REGISTERS = new LinkedHashMap<>();

    /** Attaches every deferred register created during bootstrap to the mod event bus. */
    static void registerAll(IEventBus modEventBus) {
        REGISTERS.values().forEach(register -> register.register(modEventBus));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory) {
        DeferredRegister<T> register = (DeferredRegister<T>) REGISTERS.computeIfAbsent(
                registryKey,
                key -> DeferredRegister.create((ResourceKey<Registry<T>>) registryKey, BygoneNether.MODID));
        return new RegistryObjectHolder<>(register.register(path, factory));
    }

    @Override
    @SuppressWarnings("unchecked")
    public Item createSpawnEgg(
            Holder<? extends EntityType<? extends Mob>> entityType,
            int backgroundColor,
            int highlightColor,
            Item.Properties properties) {
        return new ForgeSpawnEggItem(() -> (EntityType<? extends Mob>) entityType.value(), backgroundColor, highlightColor, properties);
    }

    @Override
    public Item createShieldItem(Item.Properties properties) {
        return new ModShieldItem(properties) {
            @Override
            public void initializeClient(Consumer<IClientItemExtensions> consumer) {
                consumer.accept(new IClientItemExtensions() {
                    private BlockEntityWithoutLevelRenderer renderer;

                    @Override
                    public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                        if (this.renderer == null) {
                            Minecraft minecraft = Minecraft.getInstance();
                            this.renderer = new BlockEntityWithoutLevelRenderer(minecraft.getBlockEntityRenderDispatcher(), minecraft.getEntityModels()) {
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
                });
            }
        };
    }

    @Override
    public Item createRecordItem(int comparatorValue, Holder<SoundEvent> sound, Item.Properties properties, int lengthInSeconds) {
        return new RecordItem(comparatorValue, sound::value, properties, lengthInSeconds);
    }

    @Override
    public CreativeModeTab.Builder creativeModeTabBuilder() {
        return CreativeModeTab.builder();
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isPiglinCurrency(ItemStack itemStack) {
        return itemStack.isPiglinCurrency();
    }

    @Override
    public boolean canDisableShield(ItemStack itemStack, ItemStack shieldItemStack, LivingEntity livingEntity, LivingEntity attacker) {
        return itemStack.canDisableShield(shieldItemStack, livingEntity, attacker);
    }

    @Override
    public boolean canMobGrief(Level level, Entity entity) {
        return ForgeEventFactory.getMobGriefingEvent(level, entity);
    }
}
