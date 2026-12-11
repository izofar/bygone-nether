package com.izofar.bygonenether.platform;

import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Everything Common needs from the mod loader. Implemented once per loader module.
 */
public interface Platform {
    Platform INSTANCE = Services.load(Platform.class);

    /**
     * Registers a value. On Fabric this happens immediately; on NeoForge and Forge the supplier runs during the
     * registry event, so it must stay lazy.
     */
    <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory);

    Item createShieldItem(Item.Properties properties);

    CreativeModeTab.Builder creativeModeTabBuilder();

    /** Used to gate optional compatibility content, such as Quark vertical slabs and Create items. */
    boolean isModLoaded(String modId);

    boolean isPiglinCurrency(ItemStack itemStack);

    boolean canMobGrief(ServerLevel level, Entity entity);
}
