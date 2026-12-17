package com.mapbox.common.geofencing;

import B5.c;
import com.mapbox.common.geofencing.GeofencingEvent;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GeofencingEventKt {
    public static final /* synthetic */ GeofencingEvent geofencingEvent(c r12) {
        l.g(r12, "initializer");
        GeofencingEvent.Builder r02 = new GeofencingEvent.Builder();
        r12.invoke(r02);
        return r02.build();
    }
}
