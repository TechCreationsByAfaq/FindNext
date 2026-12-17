package com.mapbox.module;

import com.mapbox.common.logger.MapboxLogger;

/* loaded from: classes.dex */
public final class Mapbox_LoggerModuleConfiguration {
    public static final Mapbox_LoggerModuleConfiguration INSTANCE = null;
    private static final boolean enableConfiguration = false;
    private static final Class<MapboxLogger> implClass = null;

    static {
        INSTANCE = new Mapbox_LoggerModuleConfiguration();
        implClass = MapboxLogger.class;
    }

    private Mapbox_LoggerModuleConfiguration() {
    }

    public static final boolean getEnableConfiguration() {
        return enableConfiguration;
    }

    public static /* synthetic */ void getEnableConfiguration$annotations() {
    }

    public static final Class<MapboxLogger> getImplClass() {
        return implClass;
    }

    public static /* synthetic */ void getImplClass$annotations() {
    }
}
