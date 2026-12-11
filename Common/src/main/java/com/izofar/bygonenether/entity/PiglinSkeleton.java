package com.izofar.bygonenether.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RangedCrossbowAttackGoal;
import net.minecraft.world.entity.monster.CrossbowAttackMob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.level.Level;

public class PiglinSkeleton extends Skeleton implements CrossbowAttackMob {
    private static final EntityDataAccessor<Boolean> DATA_IS_CHARGING_CROSSBOW = SynchedEntityData.defineId(PiglinSkeleton.class, EntityDataSerializers.BOOLEAN);

    // assigned after super(): the superclass constructor already calls reassessWeaponGoal()
    private RangedCrossbowAttackGoal<PiglinSkeleton> crossbowGoal;
    private MeleeAttackGoal piglinMeleeGoal;

    public PiglinSkeleton(EntityType<? extends PiglinSkeleton> entityType, Level level) {
        super(entityType, level);
        this.crossbowGoal = new RangedCrossbowAttackGoal<>(this, 1.0D, 15.0F);
        this.piglinMeleeGoal = new MeleeAttackGoal(this, 1.2D, false) {
            @Override
            public void stop() {
                super.stop();
                PiglinSkeleton.this.setAggressive(false);
            }

            @Override
            public void start() {
                super.start();
                PiglinSkeleton.this.setAggressive(true);
            }
        };
        this.reassessWeaponGoal();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_IS_CHARGING_CROSSBOW, false);
    }

    /** Piglin sized, so it uses the piglin eye height rather than the skeleton one. */
    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 1.79F;
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.CROSSBOW));
    }

    @Override
    public void reassessWeaponGoal() {
        if (this.crossbowGoal == null || this.piglinMeleeGoal == null) {
            return;
        }
        if (this.level() != null && !this.level().isClientSide) {
            this.goalSelector.removeGoal(this.piglinMeleeGoal);
            this.goalSelector.removeGoal(this.crossbowGoal);
            ItemStack weapon = this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, Items.CROSSBOW));
            if (weapon.is(Items.CROSSBOW)) {
                this.goalSelector.addGoal(4, this.crossbowGoal);
            } else {
                this.goalSelector.addGoal(4, this.piglinMeleeGoal);
            }
        }
    }

    public boolean isChargingCrossbow() {
        return this.entityData.get(DATA_IS_CHARGING_CROSSBOW);
    }

    @Override
    public void setChargingCrossbow(boolean charging) {
        this.entityData.set(DATA_IS_CHARGING_CROSSBOW, charging);
    }

    @Override
    public void onCrossbowAttackPerformed() {
        this.noActionTime = 0;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float velocity) {
        this.performCrossbowAttack(this, 1.6F);
    }

    @Override
    public void shootCrossbowProjectile(LivingEntity target, ItemStack crossbow, Projectile projectile, float projectileAngle) {
        this.shootCrossbowProjectile(this, target, projectile, projectileAngle, 1.6F);
    }

    @Override
    public boolean canFireProjectileWeapon(ProjectileWeaponItem item) {
        return item == Items.CROSSBOW;
    }

    /** Piglin skeletons do not freeze into strays. */
    @Override
    protected void doFreezeConversion() {
        this.setFreezeConverting(false);
    }
}
