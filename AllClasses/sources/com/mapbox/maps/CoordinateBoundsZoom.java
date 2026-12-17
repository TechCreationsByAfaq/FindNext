package com.mapbox.maps;

import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CoordinateBoundsZoom implements Serializable {
    private final CoordinateBounds bounds;
    private final double zoom;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CoordinateBoundsZoom(CoordinateBounds r12, double r22) {
        this.bounds = r12;
        this.zoom = r22;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (CoordinateBoundsZoom.class != r7.getClass()) goto L17;
        CoordinateBoundsZoom r72 = (CoordinateBoundsZoom) r7;
        if (Objects.equals(this.bounds, r72.bounds) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.zoom, r72.zoom) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public CoordinateBounds getBounds() {
        return this.bounds;
    }

    public double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.bounds, Double.valueOf(this.zoom)});
    }

    public String toString() {
        return "[bounds: " + RecordUtils.fieldToString(this.bounds) + ", zoom: " + RecordUtils.fieldToString(Double.valueOf(this.zoom)) + "]";
    }
}
