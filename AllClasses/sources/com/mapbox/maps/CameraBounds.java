package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CameraBounds implements Serializable {
    private final CoordinateBounds bounds;
    private final double maxPitch;
    private final double maxZoom;
    private final double minPitch;
    private final double minZoom;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CameraBounds(CoordinateBounds r12, double r22, double r42, double r6, double r8) {
        this.bounds = r12;
        this.maxZoom = r22;
        this.minZoom = r42;
        this.maxPitch = r6;
        this.minPitch = r8;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L26:
        return false;
    L8:
        if (CameraBounds.class != r7.getClass()) goto L26;
        CameraBounds r72 = (CameraBounds) r7;
        if (Objects.equals(this.bounds, r72.bounds) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.maxZoom, r72.maxZoom) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.minZoom, r72.minZoom) == true) goto L20;
        return false;
    L20:
        if (PartialEq.compare(this.maxPitch, r72.maxPitch) == true) goto L23;
        return false;
    L23:
        if (PartialEq.compare(this.minPitch, r72.minPitch) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public CoordinateBounds getBounds() {
        return this.bounds;
    }

    public double getMaxPitch() {
        return this.maxPitch;
    }

    public double getMaxZoom() {
        return this.maxZoom;
    }

    public double getMinPitch() {
        return this.minPitch;
    }

    public double getMinZoom() {
        return this.minZoom;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.bounds, Double.valueOf(this.maxZoom), Double.valueOf(this.minZoom), Double.valueOf(this.maxPitch), Double.valueOf(this.minPitch)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[bounds: ");
        r02.append(RecordUtils.fieldToString(this.bounds));
        r02.append(", maxZoom: ");
        r.x(this.maxZoom, r02, ", minZoom: ");
        r.x(this.minZoom, r02, ", maxPitch: ");
        r.x(this.maxPitch, r02, ", minPitch: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.minPitch)));
        r02.append("]");
        return r02.toString();
    }
}
