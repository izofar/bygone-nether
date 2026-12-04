package com.izofar.bygonenether.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;

public final class ShieldHelper {
    /** Convention tag shared by Fabric, NeoForge and Forge for shield-like items. */
    private static final TagKey<Item> SHIELD_TOOLS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/shield"));

    private ShieldHelper() {}

    public static boolean isShield(ItemStack itemStack) {
        return itemStack.getItem() instanceof ShieldItem || itemStack.is(SHIELD_TOOLS);
    }
}
