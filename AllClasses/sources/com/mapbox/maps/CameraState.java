package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CameraState implements Serializable {
    private final double bearing;
    private final Point center;
    private final EdgeInsets padding;
    private final double pitch;
    private final double zoom;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CameraState(Point r12, EdgeInsets r22, double r32, double r52, double r7) {
        this.center = r12;
        this.padding = r22;
        this.zoom = r32;
        this.bearing = r52;
        this.pitch = r7;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L26:
        return false;
    L8:
        if (CameraState.class != r7.getClass()) goto L26;
        CameraState r72 = (CameraState) r7;
        if (Objects.equals(this.center, r72.center) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.padding, r72.padding) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.zoom, r72.zoom) == true) goto L20;
        return false;
    L20:
        if (PartialEq.compare(this.bearing, r72.bearing) == true) goto L23;
        return false;
    L23:
        if (PartialEq.compare(this.pitch, r72.pitch) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public double getBearing() {
        return this.bearing;
    }

    public Point getCenter() {
        return this.center;
    }

    public EdgeInsets getPadding() {
        return this.padding;
    }

    public double getPitch() {
        return this.pitch;
    }

    public double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.center, this.padding, Double.valueOf(this.zoom), Double.valueOf(this.bearing), Double.valueOf(this.pitch)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[center: ");
        r02.append(RecordUtils.fieldToString(this.center));
        r02.append(", padding: ");
        r02.append(RecordUtils.fieldToString(this.padding));
        r02.append(", zoom: ");
        r.x(this.zoom, r02, ", bearing: ");
        r.x(this.bearing, r02, ", pitch: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.pitch)));
        r02.append("]");
        return r02.toString();
    }
}
