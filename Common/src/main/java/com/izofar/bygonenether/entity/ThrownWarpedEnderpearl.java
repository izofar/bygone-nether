package com.izofar.bygonenether.entity;

import com.izofar.bygonenether.init.ModEntityTypes;
import com.izofar.bygonenether.init.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

public class ThrownWarpedEnderpearl extends ThrowableItemProjectile {

    public ThrownWarpedEnderpearl(EntityType<? extends ThrownWarpedEnderpearl> entityType, Level level) {
        super(entityType, level);
    }

    public ThrownWarpedEnderpearl(Level level, LivingEntity entity, ItemStack itemStack) {
        super(ModEntityTypes.WARPED_ENDER_PEARL.value(), entity, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.WARPED_ENDER_PEARL.value();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        result.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 0.0F);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);

        for (int i = 0; i < 32; ++i) {
            this.level()
                    .addParticle(
                            ParticleTypes.PORTAL,
                            this.getX(),
                            this.getY() + this.random.nextDouble() * 2.0D,
                            this.getZ(),
                            this.random.nextGaussian(),
                            0.0D,
                            this.random.nextGaussian());
        }

        if (this.level() instanceof ServerLevel serverLevel && !this.isRemoved()) {
            Entity entity = this.getOwner();
            if (entity instanceof ServerPlayer serverplayer) {
                if (serverplayer.connection.isAcceptingMessages()
                        && serverplayer.level() == this.level()
                        && !serverplayer.isSleeping()) {
                    if (this.random.nextFloat() < 0.05F
                            && serverLevel.getGameRules().get(GameRules.SPAWN_MOBS)) {
                        Endermite endermite = EntityTypes.ENDERMITE.create(serverLevel, EntitySpawnReason.TRIGGERED);
                        if (endermite != null) {
                            endermite.snapTo(entity.getX(), entity.getY(), entity.getZ(), entity.getYRot(), entity.getXRot());
                            this.level().addFreshEntity(endermite);
                        }
                    }

                    if (entity.isPassenger()) {
                        serverplayer.dismountTo(this.getX(), this.getY(), this.getZ());
                    }

                    // unlike a regular ender pearl, a warped pearl never hurts its thrower
                    entity.teleportTo(this.getX(), this.getY(), this.getZ());
                    entity.resetFallDistance();

                    if (this.level().getBlockState(this.blockPosition()).is(Blocks.WATER)) {
                        serverplayer.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 300));
                    } else if (entity.isInLava()
                            || this.level().getBlockState(this.blockPosition()).is(Blocks.LAVA)) {
                        serverplayer.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 900));
                    } else if (!this.onGround()) {
                        serverplayer.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 160));
                        serverplayer.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 300, 1));
                    }
                }
            } else if (entity != null) {
                entity.teleportTo(this.getX(), this.getY(), this.getZ());
                entity.resetFallDistance();
            }

            this.discard();
        }
    }

    @Override
    public void tick() {
        Entity entity = this.getOwner();
        if (entity instanceof Player && !entity.isAlive()) {
            this.discard();
        } else {
            super.tick();
        }
    }

    @Nullable
    @Override
    public Entity teleport(TeleportTransition transition) {
        Entity entity = this.getOwner();
        if (entity != null
                && entity.level().dimension() != transition.newLevel().dimension()) {
            this.setOwner((Entity) null);
        }
        return super.teleport(transition);
    }
}
