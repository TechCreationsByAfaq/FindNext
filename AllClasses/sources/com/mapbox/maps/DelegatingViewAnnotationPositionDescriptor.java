package com.mapbox.maps;

import com.mapbox.geojson.Point;

/* loaded from: classes.dex */
public final class DelegatingViewAnnotationPositionDescriptor extends ViewAnnotationPositionDescriptor {
    public DelegatingViewAnnotationPositionDescriptor(String r22, double r32, double r52, ScreenCoordinate r7, Point r8, ViewAnnotationAnchorConfig r9) {
        kotlin.jvm.internal.l.g(r22, "identifier");
        kotlin.jvm.internal.l.g(r7, "leftTopCoordinate");
        kotlin.jvm.internal.l.g(r8, "anchorCoordinate");
        kotlin.jvm.internal.l.g(r9, "anchorConfig");
        super(r22, r32, r52, r7, r8, r9);
    }
}
