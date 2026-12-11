package com.izofar.bygonenether.entity.ai;

import java.util.Optional;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.monster.piglin.PiglinBruteAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimMaterials;

public class ModPiglinBruteAi {

    public static void setAngerTargetToNearestTargetablePlayerIfFound(PiglinBrute piglinBrute, LivingEntity defaultEntity) {
        Optional<Player> optional = piglinBrute.getBrain().hasMemoryValue(MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER)
                ? piglinBrute.getBrain().getMemory(MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER)
                : Optional.empty();
        PiglinBruteAi.setAngerTarget(piglinBrute, optional.isPresent() ? optional.get() : defaultEntity);
    }

    /** Gold-trimmed netherite ("gilded" armor) keeps piglin brutes neutral. */
    public static boolean isWearingGild(LivingEntity entity) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && makesPiglinBrutesNeutral(entity.getItemBySlot(slot))) {
                return true;
            }
        }
        return false;
    }

    private static boolean makesPiglinBrutesNeutral(ItemStack stack) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable != null
                && equippable.slot().getType() == EquipmentSlot.Type.HUMANOID_ARMOR
                && equippable.assetId().filter(EquipmentAssets.NETHERITE::equals).isPresent()
                && armorIsGoldTrim(stack);
    }

    public static boolean armorIsGoldTrim(ItemStack stack) {
        ArmorTrim armorTrim = stack.get(DataComponents.TRIM);
        return armorTrim != null && armorTrim.material().is(TrimMaterials.GOLD);
    }
}
