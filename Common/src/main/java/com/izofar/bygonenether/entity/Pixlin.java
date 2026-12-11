package com.izofar.bygonenether.entity;

import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

/**
 * A piglin spirit. Always hostile to players, but like the piglins it once was it cannot resist gold: dropped gold
 * pulls every pix nearby into a swarm circling it, though a spirit can never pick anything up.
 */
public class Pixlin extends Vex {
    private static final int GOLD_SEARCH_RANGE = 12;
    private static final int FOSSIL_SEARCH_RANGE = 6;

    public Pixlin(EntityType<? extends Vex> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        // above the charge attack (4), which needs the same MOVE flag, so the lure wins while gold is around
        this.goalSelector.addGoal(1, new SwarmGoldGoal(this));
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficultyInstance) {
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.NETHERITE_SWORD));
        this.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(
            ServerLevelAccessor level,
            DifficultyInstance difficulty,
            MobSpawnType spawnType,
            @Nullable SpawnGroupData spawnGroupData,
            @Nullable CompoundTag dataTag) {
        SpawnGroupData data = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData, dataTag);
        // a spirit haunts the place it appeared (a spawner, a fossil) instead of drifting off through the walls
        if (this.getBoundOrigin() == null) {
            this.setBoundOrigin(this.blockPosition());
        }
        return data;
    }

    @Override
    public boolean wantsToPickUp(ItemStack stack) {
        return false;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 14.0D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D);
    }

    /** Spawners always work; natural spawns need the dark and the bones of a fossil nearby. */
    public static boolean checkPixlinSpawnRules(
            EntityType<? extends Monster> type,
            ServerLevelAccessor level,
            MobSpawnType spawnType,
            BlockPos pos,
            RandomSource random) {
        if (spawnType == MobSpawnType.SPAWNER) {
            return true;
        }
        return Monster.checkMonsterSpawnRules(type, level, spawnType, pos, random)
                && BlockPos.findClosestMatch(pos, FOSSIL_SEARCH_RANGE, FOSSIL_SEARCH_RANGE, candidate -> level.getBlockState(candidate).is(Blocks.BONE_BLOCK)).isPresent();
    }

    /** Circles the nearest dropped gold, ignoring its target while it does. */
    static class SwarmGoldGoal extends Goal {
        private final Pixlin pixlin;
        private final float phase;
        private final float radius;

        @Nullable
        private ItemEntity gold;

        private int cooldown;

        SwarmGoldGoal(Pixlin pixlin) {
            this.pixlin = pixlin;
            this.phase = pixlin.getRandom().nextFloat() * Mth.TWO_PI;
            this.radius = 1.2F + pixlin.getRandom().nextFloat() * 1.3F;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (this.cooldown > 0) {
                this.cooldown--;
                return false;
            }
            this.cooldown = reducedTickDelay(10);
            this.gold = this.findGold();
            return this.gold != null;
        }

        @Override
        public boolean canContinueToUse() {
            return this.gold != null
                    && this.gold.isAlive()
                    && this.pixlin.distanceToSqr(this.gold) < GOLD_SEARCH_RANGE * GOLD_SEARCH_RANGE * 1.5D;
        }

        @Override
        public void start() {
            this.pixlin.setIsCharging(false);
        }

        @Override
        public void stop() {
            this.gold = null;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            if (this.gold == null) return;
            float t = this.pixlin.tickCount * 0.12F + this.phase;
            double x = this.gold.getX() + Mth.cos(t) * this.radius;
            double z = this.gold.getZ() + Mth.sin(t) * this.radius;
            double y = this.gold.getY() + 0.8D + Mth.sin(t * 1.7F) * 0.35D;
            this.pixlin.getMoveControl().setWantedPosition(x, y, z, 0.7D);
            this.pixlin.getLookControl().setLookAt(this.gold);
        }

        @Nullable
        private ItemEntity findGold() {
            return this.pixlin
                    .level()
                    .getEntitiesOfClass(
                            ItemEntity.class,
                            this.pixlin.getBoundingBox().inflate(GOLD_SEARCH_RANGE),
                            item -> item.isAlive() && item.getItem().is(ItemTags.PIGLIN_LOVED))
                    .stream()
                    .min(Comparator.comparingDouble(this.pixlin::distanceToSqr))
                    .orElse(null);
        }
    }
}
