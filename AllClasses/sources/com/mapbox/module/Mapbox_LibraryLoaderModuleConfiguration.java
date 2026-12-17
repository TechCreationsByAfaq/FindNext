package com.mapbox.module;

import com.mapbox.common.loader.MapboxLibraryLoader;

/* loaded from: classes.dex */
public final class Mapbox_LibraryLoaderModuleConfiguration {
    public static final Mapbox_LibraryLoaderModuleConfiguration INSTANCE = null;
    private static final boolean enableConfiguration = false;
    private static final Class<MapboxLibraryLoader> implClass = null;

    static {
        INSTANCE = new Mapbox_LibraryLoaderModuleConfiguration();
        implClass = MapboxLibraryLoader.class;
    }

    private Mapbox_LibraryLoaderModuleConfiguration() {
    }

    public static final boolean getEnableConfiguration() {
        return enableConfiguration;
    }

    public static /* synthetic */ void getEnableConfiguration$annotations() {
    }

    public static final Class<MapboxLibraryLoader> getImplClass() {
        return implClass;
    }

    public static /* synthetic */ void getImplClass$annotations() {
    }
}
