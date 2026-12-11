package com.izofar.bygonenether.forge;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.item.ModShieldItem;
import com.izofar.bygonenether.platform.Platform;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.DeferredRegister;

public final class ForgePlatform implements Platform {
    private static final Map<ResourceKey<? extends Registry<?>>, DeferredRegister<?>> REGISTERS = new LinkedHashMap<>();

    /** Attaches every deferred register created during bootstrap to the mod event bus. */
    static void registerAll(BusGroup modBusGroup) {
        REGISTERS.values().forEach(register -> register.register(modBusGroup));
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
    public boolean canMobGrief(ServerLevel level, Entity entity) {
        return ForgeEventFactory.getMobGriefingEvent(level, entity);
    }
}
