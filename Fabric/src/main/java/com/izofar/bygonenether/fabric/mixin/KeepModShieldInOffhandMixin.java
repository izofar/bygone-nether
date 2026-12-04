package com.izofar.bygonenether.fabric.mixin;

import com.izofar.bygonenether.util.ShieldHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.monster.piglin.StopHoldingItemIfNoLongerAdmiring;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Vanilla only keeps {@code Items.SHIELD} in a piglin's offhand; NeoForge and Forge patch this to any shield. The check
 * lives in a compiler-generated lambda, so the wildcard selector avoids depending on its synthetic name (which differs
 * between mappings and is not remapped for production).
 */
@Mixin(StopHoldingItemIfNoLongerAdmiring.class)
abstract class KeepModShieldInOffhandMixin {

    @WrapOperation(
            method = "*",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z"),
            require = 1,
            allow = 1)
    private static boolean isShield(ItemStack itemStack, Item item, Operation<Boolean> original) {
        return original.call(itemStack, item) || ShieldHelper.isShield(itemStack);
    }
}
