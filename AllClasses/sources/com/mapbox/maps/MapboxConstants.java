package com.mapbox.maps;

import java.util.Locale;

/* loaded from: classes.dex */
public final class MapboxConstants {
    public static final String CORE_SHARED_LIBRARY_NAME = "mapbox-common";
    private static final Locale MAPBOX_LOCALE = null;
    public static final String MAP_SHARED_LIBRARY_NAME = "mapbox-maps";
    public static final double MAXIMUM_BEARING = 360.0d;
    public static final float MAXIMUM_ZOOM = 25.5f;
    public static final double MINIMUM_BEARING = 0.0d;
    public static final float MINIMUM_ZOOM = 0.0f;

    static {
        Locale r02 = Locale.US;
        kotlin.jvm.internal.l.f(r02, "US");
        MAPBOX_LOCALE = r02;
    }

    public static final Locale getMAPBOX_LOCALE() {
        return MAPBOX_LOCALE;
    }
}
