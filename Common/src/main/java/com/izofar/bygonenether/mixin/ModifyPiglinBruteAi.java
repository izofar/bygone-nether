package com.izofar.bygonenether.mixin;

import java.util.Optional;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.monster.piglin.PiglinBruteAi;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PiglinBruteAi.class)
public class ModifyPiglinBruteAi {

    @Inject(method = "findNearestValidAttackTarget", at = @At(value = "RETURN"), cancellable = true)
    private static void bygonenether_findNearestValidAttackTarget(ServerLevel level, AbstractPiglin piglin, CallbackInfoReturnable<Optional<? extends LivingEntity>> cir) {
        Brain<?> brain = piglin.getBrain();
        Optional<LivingEntity> optional = BehaviorUtils.getLivingEntityFromUUIDMemory(piglin, MemoryModuleType.ANGRY_AT);

        if (optional.isPresent() && Sensor.isEntityAttackableIgnoringLineOfSight(level, piglin, optional.get())) {
            cir.setReturnValue(optional);
            return;
        }

        if (brain.hasMemoryValue(MemoryModuleType.UNIVERSAL_ANGER)) {
            Optional<? extends LivingEntity> optional1 = getTargetIfWithinRange(piglin, MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER);
            if (optional1.isPresent()) {
                cir.setReturnValue(optional1);
                return;
            }
        }

        Optional<Mob> optional3 = brain.getMemory(MemoryModuleType.NEAREST_VISIBLE_NEMESIS);
        if (optional3.isPresent()) {
            cir.setReturnValue(optional3);
            return;
        }

        // players not wearing gold-trimmed netherite, within the same range vanilla brutes use
        Optional<? extends LivingEntity> optional2 = getTargetIfWithinRange(piglin, MemoryModuleType.NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD);
        cir.setReturnValue(optional2.isPresent() && Sensor.isEntityAttackable(level, piglin, optional2.get()) ? optional2 : Optional.empty());
    }

    @Inject(method = "setAngerTarget", at = @At(value = "RETURN"))
    private static void bygonenether_setAngerTarget(PiglinBrute piglin, LivingEntity entity, CallbackInfo ci) {
        if (entity.getType() == EntityTypes.PLAYER
                && piglin.level() instanceof ServerLevel level
                && level.getGameRules().get(GameRules.UNIVERSAL_ANGER)) {
            piglin.getBrain().setMemoryWithExpiry(MemoryModuleType.UNIVERSAL_ANGER, true, 600L);
        }
    }

    /** The 12 block reach vanilla brutes had for player targets up to 1.21.1. */
    private static Optional<? extends LivingEntity> getTargetIfWithinRange(AbstractPiglin piglin, MemoryModuleType<? extends LivingEntity> memoryType) {
        return piglin.getBrain().getMemory(memoryType).filter(target -> target.closerThan(piglin, 12.0));
    }
}
