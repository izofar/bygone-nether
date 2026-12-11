package com.izofar.bygonenether.entity;

import com.izofar.bygonenether.init.ModEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.skeleton.WitherSkeleton;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.scores.PlayerTeam;

public class Wraither extends WitherSkeleton {

    private static final EntityDataAccessor<Boolean> DATA_IS_POSSESSED = SynchedEntityData.defineId(Wraither.class, EntityDataSerializers.BOOLEAN);
    // the wex escapes once the wraither drops below this share of its health; the freed body gets faster
    private static final float DISPOSSESS_HEALTH_FRACTION = 0.35F;
    private static final double DISPOSSESSED_SPEED = 0.45D;

    public Wraither(EntityType<? extends WitherSkeleton> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.MAX_HEALTH, 24.0D);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putBoolean("Possessed", this.isPossessed());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        // wraithers from commands or structures have no tag yet and stay possessed
        this.setPossessed(input.getBooleanOr("Possessed", true));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_IS_POSSESSED, true);
    }

    public boolean isPossessed() {
        return this.entityData.get(DATA_IS_POSSESSED);
    }

    private void setPossessed(boolean possessed) {
        this.entityData.set(DATA_IS_POSSESSED, possessed);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        boolean ret = super.hurtServer(level, source, amount);
        if (ret && this.isPossessed() && this.getHealth() < this.getMaxHealth() * DISPOSSESS_HEALTH_FRACTION) {
            this.dispossess();
        }
        return ret;
    }

    private void dispossess() {
        this.setPossessed(false);
        this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(DISPOSSESSED_SPEED);
        if (this.level() instanceof ServerLevel serverLevel) {
            Wex wex = ModEntityTypes.WEX.value().create(serverLevel, EntitySpawnReason.MOB_SUMMONED);
            if (wex != null) {
                BlockPos above = this.blockPosition().above();
                wex.snapTo(above, this.yBodyRot, this.xRotO);
                wex.finalizeSpawn(
                        serverLevel,
                        serverLevel.getCurrentDifficultyAt(this.blockPosition()),
                        EntitySpawnReason.MOB_SUMMONED,
                        null);
                // the freed wex serves the wraither, stays near it and fades after 30 to 120 seconds like a vex
                wex.setOwner(this);
                wex.setBoundOrigin(above);
                wex.setLimitedLife((30 + this.random.nextInt(91)) * 20);
                PlayerTeam team = this.getTeam();
                if (team != null) {
                    serverLevel.getScoreboard().addPlayerToTeam(wex.getScoreboardName(), team);
                }
                serverLevel.addFreshEntity(wex);
            }
        }
    }
}
