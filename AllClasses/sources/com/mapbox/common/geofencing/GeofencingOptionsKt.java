package com.mapbox.common.geofencing;

import B5.c;
import com.mapbox.common.geofencing.GeofencingOptions;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GeofencingOptionsKt {
    public static final /* synthetic */ GeofencingOptions geofencingOptions(c r12) {
        l.g(r12, "initializer");
        GeofencingOptions.Builder r02 = new GeofencingOptions.Builder();
        r12.invoke(r02);
        return r02.build();
    }
}
