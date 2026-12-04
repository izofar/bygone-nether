package com.izofar.bygonenether.platform;

import java.util.ServiceLoader;

public final class Services {

    private Services() {}

    /**
     * Loads the single implementation of a service interface provided by the active loader module through
     * {@code META-INF/services}.
     */
    public static <T> T load(Class<T> clazz) {
        return ServiceLoader.load(clazz, clazz.getClassLoader())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No implementation found for " + clazz.getName()));
    }
}
