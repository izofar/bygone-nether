package com.izofar.bygonenether.neoforge;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.item.ModShieldItem;
import com.izofar.bygonenether.platform.Platform;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class NeoForgePlatform implements Platform {
    private static final Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> REGISTERS = new LinkedHashMap<>();

    /** Attaches every deferred register created during bootstrap to the mod event bus. */
    static void registerAll(IEventBus modEventBus) {
        REGISTERS.values().forEach(register -> register.register(modEventBus));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory) {
        DeferredRegister<T> register = (DeferredRegister<T>)
                REGISTERS.computeIfAbsent(registryKey, key -> DeferredRegister.create(registryKey, BygoneNether.MODID));
        return register.register(path, factory);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Item createSpawnEgg(
            Holder<? extends EntityType<? extends Mob>> entityType,
            int backgroundColor,
            int highlightColor,
            Item.Properties properties) {
        return new DeferredSpawnEggItem(() -> (EntityType<? extends Mob>) entityType.value(), backgroundColor, highlightColor, properties);
    }

    @Override
    public Item createShieldItem(Item.Properties properties) {
        return new ModShieldItem(properties);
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
        return EventHooks.canEntityGrief(level, entity);
    }
}
