package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CameraOptions implements Serializable {
    private final ScreenCoordinate anchor;
    private final Double bearing;
    private final Point center;
    private final EdgeInsets padding;
    private final Double pitch;
    private final Double zoom;

    /* renamed from: com.mapbox.maps.CameraOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private ScreenCoordinate anchor;
        private Double bearing;
        private Point center;
        private EdgeInsets padding;
        private Double pitch;
        private Double zoom;

        public Builder() {
        }

        public Builder anchor(ScreenCoordinate r12) {
            this.anchor = r12;
            return this;
        }

        public Builder bearing(Double r12) {
            this.bearing = r12;
            return this;
        }

        public CameraOptions build() {
            return new CameraOptions(this.center, this.padding, this.anchor, this.zoom, this.bearing, this.pitch, null);
        }

        public Builder center(Point r12) {
            this.center = r12;
            return this;
        }

        public Builder padding(EdgeInsets r12) {
            this.padding = r12;
            return this;
        }

        public Builder pitch(Double r12) {
            this.pitch = r12;
            return this;
        }

        public Builder zoom(Double r12) {
            this.zoom = r12;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public /* synthetic */ CameraOptions(Point r12, EdgeInsets r22, ScreenCoordinate r32, Double r42, Double r52, Double r6, AnonymousClass1 r7) {
        this(r12, r22, r32, r42, r52, r6);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L29:
        return false;
    L8:
        if (CameraOptions.class != r52.getClass()) goto L29;
        CameraOptions r53 = (CameraOptions) r52;
        if (Objects.equals(this.center, r53.center) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.padding, r53.padding) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.anchor, r53.anchor) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.zoom, r53.zoom) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.bearing, r53.bearing) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.pitch, r53.pitch) == true) goto L28;
        return false;
    L28:
        return true;
    }

    public ScreenCoordinate getAnchor() {
        return this.anchor;
    }

    public Double getBearing() {
        return this.bearing;
    }

    public Point getCenter() {
        return this.center;
    }

    public EdgeInsets getPadding() {
        return this.padding;
    }

    public Double getPitch() {
        return this.pitch;
    }

    public Double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.center, this.padding, this.anchor, this.zoom, this.bearing, this.pitch});
    }

    public Builder toBuilder() {
        return new Builder().center(this.center).padding(this.padding).anchor(this.anchor).zoom(this.zoom).bearing(this.bearing).pitch(this.pitch);
    }

    public String toString() {
        return "[center: " + RecordUtils.fieldToString(this.center) + ", padding: " + RecordUtils.fieldToString(this.padding) + ", anchor: " + RecordUtils.fieldToString(this.anchor) + ", zoom: " + RecordUtils.fieldToString(this.zoom) + ", bearing: " + RecordUtils.fieldToString(this.bearing) + ", pitch: " + RecordUtils.fieldToString(this.pitch) + "]";
    }

    private CameraOptions(Point r12, EdgeInsets r22, ScreenCoordinate r32, Double r42, Double r52, Double r6) {
        this.center = r12;
        this.padding = r22;
        this.anchor = r32;
        this.zoom = r42;
        this.bearing = r52;
        this.pitch = r6;
    }
}
