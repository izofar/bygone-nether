package com.izofar.bygonenether.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Vanilla always puts the plain shield on cooldown when a shield gets disabled. Put the shield that was actually in use
 * on cooldown instead, so modded shields work (NeoForge and Forge already patch this).
 */
@Mixin(Player.class)
public class ModShieldCooldownMixin {

    @WrapOperation(
            method = "disableShield",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemCooldowns;addCooldown(Lnet/minecraft/world/item/Item;I)V"))
    private void bygonenether_addCooldown(ItemCooldowns cooldowns, Item item, int ticks, Operation<Void> original) {
        original.call(cooldowns, ((Player) (Object) this).getUseItem().getItem(), ticks);
    }
}
