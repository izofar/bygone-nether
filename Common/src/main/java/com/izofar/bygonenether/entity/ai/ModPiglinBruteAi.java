package com.izofar.bygonenether.entity.ai;

import java.util.Optional;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.monster.piglin.PiglinBruteAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.armortrim.TrimMaterials;

public class ModPiglinBruteAi {

    public static void setAngerTargetToNearestTargetablePlayerIfFound(PiglinBrute piglinBrute, LivingEntity defaultEntity) {
        Optional<Player> optional = piglinBrute.getBrain().hasMemoryValue(MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER)
                ? piglinBrute.getBrain().getMemory(MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER)
                : Optional.empty();
        PiglinBruteAi.setAngerTarget(piglinBrute, optional.isPresent() ? optional.get() : defaultEntity);
    }

    /** Gold-trimmed netherite ("gilded" armor) keeps piglin brutes neutral. */
    public static boolean isWearingGild(LivingEntity entity) {
        for (ItemStack itemstack : entity.getArmorSlots()) {
            if (makesPiglinBrutesNeutral(entity.level().registryAccess(), itemstack)) {
                return true;
            }
        }
        return false;
    }

    private static boolean makesPiglinBrutesNeutral(RegistryAccess registryAccess, ItemStack stack) {
        return stack.getItem() instanceof ArmorItem armorItem
                && armorItem.getMaterial() == ArmorMaterials.NETHERITE
                && armorIsGoldTrim(registryAccess, stack);
    }

    public static boolean armorIsGoldTrim(RegistryAccess registryAccess, ItemStack stack) {
        return ArmorTrim.getTrim(registryAccess, stack).filter(armorTrim -> armorTrim.material().is(TrimMaterials.GOLD)).isPresent();
    }
}
