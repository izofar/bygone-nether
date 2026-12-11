package com.izofar.bygonenether.fabric;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.item.ModShieldItem;
import com.izofar.bygonenether.platform.Platform;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.RecordItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;

public final class FabricPlatform implements Platform {

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<T> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<? extends T> factory) {
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.get(registryKey.location());
        if (registry == null) {
            throw new IllegalArgumentException("Unknown registry " + registryKey.location());
        }
        return Registry.registerForHolder(registry, BygoneNether.id(path), factory.get());
    }

    @Override
    public Item createSpawnEgg(
            Holder<? extends EntityType<? extends Mob>> entityType,
            int backgroundColor,
            int highlightColor,
            Item.Properties properties) {
        return new SpawnEggItem(entityType.value(), backgroundColor, highlightColor, properties);
    }

    @Override
    public Item createShieldItem(Item.Properties properties) {
        return new ModShieldItem(properties);
    }

    @Override
    public Item createRecordItem(int comparatorValue, Holder<SoundEvent> sound, Item.Properties properties, int lengthInSeconds) {
        return new RecordItem(comparatorValue, sound.value(), properties, lengthInSeconds);
    }

    @Override
    public CreativeModeTab.Builder creativeModeTabBuilder() {
        return FabricItemGroup.builder();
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
    public boolean canDisableShield(ItemStack itemStack, ItemStack shieldItemStack, LivingEntity livingEntity, LivingEntity attacker) {
        return itemStack.getItem() instanceof AxeItem;
    }

    @Override
    public boolean canMobGrief(Level level, Entity entity) {
        return level.getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING);
    }
}
