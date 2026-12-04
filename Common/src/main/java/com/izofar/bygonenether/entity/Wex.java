package com.izofar.bygonenether.entity;

import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableMap;
import com.izofar.bygonenether.init.ModSounds;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Wex extends Vex {

    // looked up lazily, the sound events aren't bound yet when this class loads
    private static final Supplier<Map<SoundEvent, SoundEvent>> SOUND_MAP = Suppliers.memoize(() -> ImmutableMap.of(
            SoundEvents.VEX_AMBIENT, ModSounds.WEX_AMBIENT.value(),
            SoundEvents.VEX_DEATH, ModSounds.WEX_DEATH.value(),
            SoundEvents.VEX_HURT, ModSounds.WEX_HURT.value(),
            SoundEvents.VEX_CHARGE, ModSounds.WEX_CHARGE.value()));

    public Wex(EntityType<? extends Vex> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficultyInstance) {
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.NETHERITE_AXE));
        this.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 14.0D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D);
    }

    @Override
    public void playSound(SoundEvent event, float volume, float pitch) {
        super.playSound(SOUND_MAP.get().getOrDefault(event, event), volume, pitch);
    }
}
