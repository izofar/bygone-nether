package com.izofar.bygonenether.forge;

import com.mojang.datafixers.util.Either;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraftforge.registries.RegistryObject;

/**
 * Forge's {@link RegistryObject} is not a {@link Holder}, unlike NeoForge's {@code DeferredHolder}. This adapter lets
 * Common code use plain holders on every loader; it resolves the registry holder on first use. {@link Holder} is
 * sealed, so it extends {@link Holder.Reference} and overrides every method to delegate.
 */
final class RegistryObjectHolder<T> extends Holder.Reference<T> {
    private final RegistryObject<T> registryObject;

    RegistryObjectHolder(RegistryObject<T> registryObject) {
        super(Type.STAND_ALONE, new HolderOwner<>() {}, registryObject.getKey(), null);
        this.registryObject = registryObject;
    }

    private Holder<T> delegate() {
        return this.registryObject
                .getHolder()
                .orElseThrow(() -> new IllegalStateException("Registry object not bound yet: " + this.registryObject.getId()));
    }

    @Override
    public ResourceKey<T> key() {
        return this.registryObject.getKey();
    }

    @Override
    public T value() {
        return this.registryObject.get();
    }

    @Override
    public boolean isBound() {
        return this.registryObject.isPresent();
    }

    @Override
    public boolean is(Identifier location) {
        return this.registryObject.getId().equals(location);
    }

    @Override
    public boolean is(ResourceKey<T> resourceKey) {
        return resourceKey.equals(this.registryObject.getKey());
    }

    @Override
    public boolean is(Predicate<ResourceKey<T>> predicate) {
        return predicate.test(this.registryObject.getKey());
    }

    @Override
    public boolean is(TagKey<T> tagKey) {
        return this.delegate().is(tagKey);
    }

    @Override
    public boolean is(Holder<T> holder) {
        return holder.is(this.registryObject.getKey());
    }

    @Override
    public Stream<TagKey<T>> tags() {
        return this.delegate().tags();
    }

    @Override
    public Either<ResourceKey<T>, T> unwrap() {
        return Either.left(this.registryObject.getKey());
    }

    @Override
    public Optional<ResourceKey<T>> unwrapKey() {
        return Optional.of(this.registryObject.getKey());
    }

    @Override
    public Kind kind() {
        return Kind.REFERENCE;
    }

    @Override
    public boolean areComponentsBound() {
        return this.registryObject.getHolder().map(Holder::areComponentsBound).orElse(false);
    }

    @Override
    public DataComponentMap components() {
        return this.delegate().components();
    }

    @Override
    public boolean canSerializeIn(HolderOwner<T> owner) {
        return this.delegate().canSerializeIn(owner);
    }

    @Override
    public boolean equals(Object other) {
        return this == other
                || other instanceof Holder<?> holder
                        && holder.unwrapKey().equals(Optional.of(this.registryObject.getKey()));
    }

    @Override
    public int hashCode() {
        return this.registryObject.getKey().hashCode();
    }

    @Override
    public String toString() {
        return "RegistryObjectHolder{" + this.registryObject.getKey() + "}";
    }
}
