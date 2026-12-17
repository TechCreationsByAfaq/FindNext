package com.mapbox.maps;

import o5.InterfaceC1501a;

@InterfaceC1501a
/* loaded from: classes.dex */
public final class MapboxTracing {
    public static final MapboxTracing INSTANCE = null;
    private static final com.mapbox.common.MapboxTracing impl = null;

    static {
        INSTANCE = new MapboxTracing();
        impl = com.mapbox.common.MapboxTracing.INSTANCE;
    }

    private MapboxTracing() {
    }

    public final void disableAll() {
        impl.disableAll();
    }

    public final void enableAll() {
        impl.enableAll();
    }

    public final void enableCore() {
        impl.enableCore();
    }

    public final void enablePlatform() {
        impl.enablePlatform();
    }
}
