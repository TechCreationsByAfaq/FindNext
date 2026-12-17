package com.mapbox.maps;

import java.util.ConcurrentModificationException;

/* loaded from: classes.dex */
public final class MapboxConcurrentGeometryModificationException extends ConcurrentModificationException {
    public MapboxConcurrentGeometryModificationException(String r22, String r32) {
        kotlin.jvm.internal.l.g(r22, "exceptionText");
        kotlin.jvm.internal.l.g(r32, "sourceId");
        super(r22);
    }
}
