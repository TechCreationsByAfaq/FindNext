package com.mapbox.maps.util;

import com.mapbox.maps.CameraOptions;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CameraOptionsUtils {
    public static final boolean isEmpty(CameraOptions r22) {
        l.g(r22, "<this>");
        if (r22.getCenter() == null) goto L6;
        return false;
    L6:
        if (r22.getPadding() == null) goto L9;
        return false;
    L9:
        if (r22.getAnchor() == null) goto L12;
        return false;
    L12:
        if (r22.getZoom() == null) goto L15;
        return false;
    L15:
        if (r22.getBearing() == null) goto L18;
        return false;
    L18:
        if (r22.getPitch() == null) goto L20;
        return false;
    L20:
        return true;
    }
}
