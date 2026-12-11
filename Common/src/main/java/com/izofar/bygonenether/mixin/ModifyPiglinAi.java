package com.izofar.bygonenether.mixin;

import com.izofar.bygonenether.entity.ai.ModPiglinBruteAi;
import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.monster.piglin.PiglinBruteAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PiglinAi.class)
public class ModifyPiglinAi {

    @Inject(method = "angerNearbyPiglins", at = @At(value = "RETURN"))
    private static void bygonenether_angerNearbyPiglins(ServerLevel level, Player player, boolean requireVisibility, CallbackInfo ci) {
        List<PiglinBrute> list = level.getEntitiesOfClass(PiglinBrute.class, player.getBoundingBox().inflate(16.0D));
        list.stream()
                .filter(PiglinAi::isIdle)
                .filter((piglinBrute) -> !requireVisibility || BehaviorUtils.canSee(piglinBrute, player))
                .forEach((piglinBrute) -> {
                    if (level.getGameRules().get(GameRules.UNIVERSAL_ANGER)) {
                        ModPiglinBruteAi.setAngerTargetToNearestTargetablePlayerIfFound(piglinBrute, player);
                    } else {
                        PiglinBruteAi.setAngerTarget(piglinBrute, player);
                    }
                });
    }

    @Inject(method = "isWearingSafeArmor", at = @At(value = "RETURN"), cancellable = true)
    private static void bygonenether_isWearingSafeArmor(LivingEntity wearer, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && ModPiglinBruteAi.armorIsGoldTrim(wearer.getItemBySlot(slot))) {
                    cir.setReturnValue(true);
                    return;
                }
            }
        }
    }
}
