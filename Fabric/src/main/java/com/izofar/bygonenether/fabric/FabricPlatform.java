package com.izofar.bygonenether.fabric;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.item.ModShieldItem;
import com.izofar.bygonenether.platform.Platform;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.gamerules.GameRules;

public final class FabricPlatform implements Platform {

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory) {
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.getValue(registryKey.identifier());
        if (registry == null) {
            throw new IllegalArgumentException("Unknown registry " + registryKey.identifier());
        }
        return Registry.registerForHolder(registry, BygoneNether.id(path), factory.get());
    }

    @Override
    public Item createShieldItem(Item.Properties properties) {
        return new ModShieldItem(properties);
    }

    @Override
    public CreativeModeTab.Builder creativeModeTabBuilder() {
        return FabricCreativeModeTab.builder();
    }

    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isPiglinCurrency(ItemStack itemStack) {
        return itemStack.is(Items.GOLD_INGOT);
    }

    @Override
    public boolean canMobGrief(ServerLevel level, Entity entity) {
        return level.getGameRules().get(GameRules.MOB_GRIEFING);
    }
}
