package com.izofar.bygonenether.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;

public final class ShieldHelper {
    /** Convention tags for shield-like items: Fabric uses {@code c:shields}, Forge {@code forge:tools/shields}. */
    private static final TagKey<Item> FABRIC_SHIELDS = TagKey.create(Registries.ITEM, new ResourceLocation("c", "shields"));
    private static final TagKey<Item> FORGE_SHIELDS = TagKey.create(Registries.ITEM, new ResourceLocation("forge", "tools/shields"));

    private ShieldHelper() {}

    public static boolean isShield(ItemStack itemStack) {
        return itemStack.getItem() instanceof ShieldItem || itemStack.is(FABRIC_SHIELDS) || itemStack.is(FORGE_SHIELDS);
    }
}
