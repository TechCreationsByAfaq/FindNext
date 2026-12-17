package com.mapbox.maps;

import com.mapbox.common.TileStore;

/* loaded from: classes.dex */
public final class MapboxMapsOptions {
    public static final MapboxMapsOptions INSTANCE = null;

    static {
        INSTANCE = new MapboxMapsOptions();
    }

    private MapboxMapsOptions() {
    }

    public static final String getBaseUrl() {
        String r02 = MapsResourceOptions.getBaseURL();
        kotlin.jvm.internal.l.f(r02, "getBaseURL()");
        return r02;
    }

    public static /* synthetic */ void getBaseUrl$annotations() {
    }

    public static final String getDataPath() {
        String r02 = MapsResourceOptions.getDataPath();
        kotlin.jvm.internal.l.f(r02, "getDataPath()");
        return r02;
    }

    public static /* synthetic */ void getDataPath$annotations() {
    }

    public static final TileStore getTileStore() {
        return MapsResourceOptions.getTileStore();
    }

    public static /* synthetic */ void getTileStore$annotations() {
    }

    public static final TileStoreUsageMode getTileStoreUsageMode() {
        TileStoreUsageMode r02 = MapsResourceOptions.getTileStoreUsageMode();
        kotlin.jvm.internal.l.f(r02, "getTileStoreUsageMode()");
        return r02;
    }

    public static /* synthetic */ void getTileStoreUsageMode$annotations() {
    }

    public static final void setBaseUrl(String r12) {
        kotlin.jvm.internal.l.g(r12, "value");
        MapsResourceOptions.setBaseURL(r12);
    }

    public static final void setDataPath(String r12) {
        kotlin.jvm.internal.l.g(r12, "value");
        MapsResourceOptions.setDataPath(r12);
    }

    public static final void setTileStore(TileStore r02) {
        MapsResourceOptions.setTileStore(r02);
    }

    public static final void setTileStoreUsageMode(TileStoreUsageMode r12) {
        kotlin.jvm.internal.l.g(r12, "value");
        MapsResourceOptions.setTileStoreUsageMode(r12);
    }
}
