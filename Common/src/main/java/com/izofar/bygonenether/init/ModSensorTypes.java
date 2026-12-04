package com.izofar.bygonenether.init;

import com.izofar.bygonenether.entity.ai.sensing.PiglinBruteSpecificSensor;
import com.izofar.bygonenether.entity.ai.sensing.PiglinPrisonerSpecificSensor;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.sensing.SensorType;

public abstract class ModSensorTypes {

    public static final Holder<SensorType<PiglinBruteSpecificSensor>> PIGLIN_BRUTE_SPECIFIC_SENSOR = ModRegistry.register(
            Registries.SENSOR_TYPE,
            "piglin_brute_specific_sensor",
            () -> new SensorType<>(PiglinBruteSpecificSensor::new));
    public static final Holder<SensorType<PiglinPrisonerSpecificSensor>> PIGLIN_PRISONER_SPECIFIC_SENSOR = ModRegistry.register(
            Registries.SENSOR_TYPE,
            "piglin_prisoner_specific_sensor",
            () -> new SensorType<>(PiglinPrisonerSpecificSensor::new));

    public static void register() {}
}
