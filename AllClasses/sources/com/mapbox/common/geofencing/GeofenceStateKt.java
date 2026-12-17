package com.mapbox.common.geofencing;

import B5.c;
import com.mapbox.common.geofencing.GeofenceState;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GeofenceStateKt {
    public static final /* synthetic */ GeofenceState geofenceState(c r12) {
        l.g(r12, "initializer");
        GeofenceState.Builder r02 = new GeofenceState.Builder();
        r12.invoke(r02);
        return r02.build();
    }
}
