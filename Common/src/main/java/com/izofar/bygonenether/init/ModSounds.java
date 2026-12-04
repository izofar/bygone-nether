package com.izofar.bygonenether.init;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

    public static final Holder<SoundEvent> WITHER_WALTZ = register("wither_waltz");
    public static final Holder<SoundEvent> PIGLIN_PAVANE = register("piglin_pavane");

    public static final Holder<SoundEvent> WEX_CHARGE = register("entity.wex.charge");
    public static final Holder<SoundEvent> WEX_DEATH = register("entity.wex.death");
    public static final Holder<SoundEvent> WEX_HURT = register("entity.wex.hurt");
    public static final Holder<SoundEvent> WEX_AMBIENT = register("entity.wex.ambient");

    public static final Holder<SoundEvent> WARPED_ENDERMAN_DEATH = register("entity.warped_enderman.death");
    public static final Holder<SoundEvent> WARPED_ENDERMAN_HURT = register("entity.warped_enderman.hurt");
    public static final Holder<SoundEvent> WARPED_ENDERMAN_AMBIENT = register("entity.warped_enderman.ambient");
    public static final Holder<SoundEvent> WARPED_ENDERMAN_TELEPORT = register("entity.warped_enderman.teleport");
    public static final Holder<SoundEvent> WARPED_ENDERMAN_SCREAM = register("entity.warped_enderman.scream");
    public static final Holder<SoundEvent> WARPED_ENDERMAN_STARE = register("entity.warped_enderman.stare");

    private static Holder<SoundEvent> register(String name) {
        return ModRegistry.soundEvent(name);
    }

    public static void register() {}
}
