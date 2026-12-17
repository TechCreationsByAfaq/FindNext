package com.mapbox.module;

import com.mapbox.maps.module.telemetry.MapTelemetryImpl;

/* loaded from: classes.dex */
public final class Mapbox_MapTelemetryModuleConfiguration {
    public static final Mapbox_MapTelemetryModuleConfiguration INSTANCE = null;
    private static final boolean enableConfiguration = false;
    private static final Class<MapTelemetryImpl> implClass = null;

    static {
        INSTANCE = new Mapbox_MapTelemetryModuleConfiguration();
        implClass = MapTelemetryImpl.class;
    }

    private Mapbox_MapTelemetryModuleConfiguration() {
    }

    public static final boolean getEnableConfiguration() {
        return enableConfiguration;
    }

    public static /* synthetic */ void getEnableConfiguration$annotations() {
    }

    public static final Class<MapTelemetryImpl> getImplClass() {
        return implClass;
    }

    public static /* synthetic */ void getImplClass$annotations() {
    }
}
