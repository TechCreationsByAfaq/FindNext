package com.mapbox.maps;

import com.mapbox.maps.MapPlayerOptions;
import com.mapbox.maps.MapRecorderOptions;

/* loaded from: classes.dex */
public final class MapboxMapRecorderKt {
    public static final MapPlayerOptions mapPlayerOptions(B5.c r12) {
        kotlin.jvm.internal.l.g(r12, "block");
        MapPlayerOptions.Builder r02 = new MapPlayerOptions.Builder();
        r12.invoke(r02);
        MapPlayerOptions r13 = r02.build();
        kotlin.jvm.internal.l.f(r13, "mapPlayerOptions");
        return r13;
    }

    public static final MapRecorderOptions mapRecorderOptions(B5.c r12) {
        kotlin.jvm.internal.l.g(r12, "block");
        MapRecorderOptions.Builder r02 = new MapRecorderOptions.Builder();
        r12.invoke(r02);
        MapRecorderOptions r13 = r02.build();
        kotlin.jvm.internal.l.f(r13, "Builder().apply(block).build()");
        return r13;
    }
}
