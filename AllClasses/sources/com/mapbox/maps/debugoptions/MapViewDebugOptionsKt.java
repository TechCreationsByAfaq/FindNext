package com.mapbox.maps.debugoptions;

import com.mapbox.maps.MapDebugOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.l;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class MapViewDebugOptionsKt {
    public static final Set<MapDebugOptions> getNativeDebugOptions(Set<MapViewDebugOptions> r22) {
        l.g(r22, "<this>");
        ArrayList r02 = new ArrayList();
        Iterator<T> r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L12;
        MapDebugOptions r12 = MapDebugOptions.valueOf(((MapViewDebugOptions) r23.next()).getName$maps_sdk_release());     // Catch: Exception -> L8
    L9:
        if (r12 == null) goto L4;
        r02.add(r12);
    L8:
        r12 = null;
        goto L9
    L12:
        return AbstractC1545k.N0(r02);
    }
}
