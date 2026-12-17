package com.mapbox.common.geofencing;

import B5.c;
import com.mapbox.common.geofencing.GeofencingError;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GeofencingErrorKt {
    public static final /* synthetic */ GeofencingError geofencingError(c r12) {
        l.g(r12, "initializer");
        GeofencingError.Builder r02 = new GeofencingError.Builder();
        r12.invoke(r02);
        return r02.build();
    }
}
