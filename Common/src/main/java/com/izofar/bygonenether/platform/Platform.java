package com.izofar.bygonenether.platform;

import java.util.function.Supplier;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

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

    Item createSpawnEgg(
            Holder<? extends EntityType<? extends Mob>> entityType,
            int backgroundColor,
            int highlightColor,
            Item.Properties properties);

    Item createShieldItem(Item.Properties properties);

    /** The sound event may not be registered yet when the item is created (Forge registers items first). */
    Item createRecordItem(int comparatorValue, Holder<SoundEvent> sound, Item.Properties properties, int lengthInSeconds);

    CreativeModeTab.Builder creativeModeTabBuilder();

    /** Used to gate optional compatibility content, such as Quark vertical slabs and Create items. */
    boolean isModLoaded(String modId);

    boolean isPiglinCurrency(ItemStack itemStack);

    boolean canDisableShield(ItemStack itemStack, ItemStack shieldItemStack, LivingEntity livingEntity, LivingEntity attacker);

    boolean canMobGrief(Level level, Entity entity);
}
