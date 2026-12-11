package com.izofar.bygonenether.world.feature;

import com.izofar.bygonenether.util.random.ModWeightedEntry;
import com.mojang.datafixers.util.Pair;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class MobPassengerFeature<P extends Mob, V extends Mob> extends Feature<NoneFeatureConfiguration> {

    private final WeightedRandomList<ModWeightedEntry<Pair<Supplier<EntityType<? extends P>>, Supplier<EntityType<? extends V>>>>> entityTypes;

    public MobPassengerFeature(Supplier<EntityType<? extends P>> passenger, Supplier<EntityType<? extends V>> vehicle) {
        super(NoneFeatureConfiguration.CODEC);
        this.entityTypes = WeightedRandomList.create(new ModWeightedEntry<>(Pair.of(passenger, vehicle), 1));
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        Pair<Supplier<EntityType<? extends P>>, Supplier<EntityType<? extends V>>> pair = this.entityTypes.getRandom(context.random()).get().getData();

        P passenger = this.create(context, pair.getFirst());
        V vehicle = this.create(context, pair.getSecond());
        if (passenger == null || vehicle == null) {
            return false;
        }

        passenger.startRiding(vehicle);
        context.level().addFreshEntityWithPassengers(vehicle);
        return true;
    }

    private <T extends Mob> T create(FeaturePlaceContext<NoneFeatureConfiguration> context, Supplier<EntityType<? extends T>> type) {
        BlockPos position = context.origin().below();
        T mob = type.get().create(context.level().getLevel());
        if (mob != null) {
            // centered on the block so the mob doesn't spawn half inside a wall
            mob.setPos(position.getX() + 0.5, position.getY(), position.getZ() + 0.5);
            mob.finalizeSpawn(context.level(), context.level().getCurrentDifficultyAt(position), MobSpawnType.SPAWNER, null, null);
            mob.setPersistenceRequired();
        }
        return mob;
    }
}
