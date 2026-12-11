package com.izofar.bygonenether.init;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.platform.Platform;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModRegistry {
    private ModRegistry() {}

    public static void bootstrap() {
        ModBlocks.register();
        ModEntityTypes.register();
        ModItems.register();
        ModFeatures.register();
        ModSensorTypes.register();
        ModSounds.register();
        ModStructures.register();
        ModCreativeModeTabs.register();
    }

    public static <T> ResourceKey<T> key(ResourceKey<? extends Registry<T>> registryKey, String path) {
        return ResourceKey.create(registryKey, BygoneNether.id(path));
    }

    /**
     * Registers a value and returns a holder typed to the concrete value, e.g. {@code Holder<Feature<NoneFeatureConfiguration>>}
     * for the {@code Feature<?>} registry.
     */
    @SuppressWarnings("unchecked")
    public static <T, R extends T> Holder<R> register(ResourceKey<? extends Registry<T>> registryKey, String path, Supplier<R> factory) {
        return (Holder<R>) Platform.INSTANCE.register(registryKey, path, factory);
    }

    /** Registers a block, handing the factory properties that already carry the block's registry id. */
    public static Holder<Block> block(String path, Function<BlockBehaviour.Properties, ? extends Block> factory, Supplier<BlockBehaviour.Properties> properties) {
        return Platform.INSTANCE.register(Registries.BLOCK, path, () -> factory.apply(properties.get().setId(key(Registries.BLOCK, path))));
    }

    /** Registers an item, handing the factory properties that already carry the item's registry id. */
    public static Holder<Item> item(String path, Function<Item.Properties, ? extends Item> factory, Supplier<Item.Properties> properties) {
        return Platform.INSTANCE.register(Registries.ITEM, path, () -> factory.apply(properties.get().setId(key(Registries.ITEM, path))));
    }

    public static Holder<Item> item(String path, Supplier<Item.Properties> properties) {
        return item(path, Item::new, properties);
    }

    public static Holder<Item> blockItem(Holder<Block> block) {
        return blockItem(block, Item.Properties::new);
    }

    public static Holder<Item> blockItem(Holder<Block> block, Supplier<Item.Properties> properties) {
        String path = block.unwrapKey().orElseThrow().identifier().getPath();
        return item(path, itemProperties -> new BlockItem(block.value(), itemProperties), () -> properties.get().useBlockDescriptionPrefix());
    }

    public static Holder<Item> spawnEgg(Holder<? extends EntityType<? extends Mob>> entityType) {
        String path = entityType.unwrapKey().orElseThrow().identifier().getPath() + "_spawn_egg";
        return item(path, SpawnEggItem::new, () -> new Item.Properties().spawnEgg(entityType.value()));
    }

    @SuppressWarnings("unchecked")
    public static <T extends Entity> Holder<EntityType<T>> entityType(String path, Supplier<EntityType.Builder<T>> builder) {
        return (Holder<EntityType<T>>) (Holder<?>) Platform.INSTANCE.register(Registries.ENTITY_TYPE, path, () -> builder.get().build(key(Registries.ENTITY_TYPE, path)));
    }

    @SuppressWarnings("unchecked")
    public static <T extends BlockEntity> Holder<BlockEntityType<T>> blockEntityType(String path, BlockEntityType.BlockEntitySupplier<T> factory, Holder<Block> block) {
        return (Holder<BlockEntityType<T>>) (Holder<?>) Platform.INSTANCE.register(Registries.BLOCK_ENTITY_TYPE, path, () -> new BlockEntityType<>(factory, Set.of(block.value())));
    }

    public static Holder<SoundEvent> soundEvent(String path) {
        return Platform.INSTANCE.register(Registries.SOUND_EVENT, path, () -> SoundEvent.createVariableRangeEvent(BygoneNether.id(path)));
    }
}
