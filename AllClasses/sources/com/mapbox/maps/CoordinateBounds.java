package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class CoordinateBounds implements Serializable {
    private final boolean infiniteBounds;
    private final Point northeast;
    private final Point southwest;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CoordinateBounds(Point r12, Point r22, boolean r32) {
        this.southwest = r12;
        this.northeast = r22;
        this.infiniteBounds = r32;
    }

    public static native CoordinateBounds hull(Point r02, Point r12);

    public static native CoordinateBounds singleton(Point r02);

    public static native CoordinateBounds world();

    public native Point center();

    public native Point constrain(Point r12);

    public native boolean contains(Point r12, boolean r22);

    public native boolean contains(CoordinateBounds r12, boolean r22);

    public native boolean containsLatitude(double r12);

    public native boolean containsLongitude(double r12);

    public native boolean crossesAntimeridian();

    public native double east();

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L20;
        CoordinateBounds r53 = (CoordinateBounds) r52;
        if (Objects.equals(this.southwest, r53.southwest) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.northeast, r53.northeast) == true) goto L17;
        return false;
    L17:
        if (this.infiniteBounds == r53.infiniteBounds) goto L19;
        return false;
    L19:
        return true;
    }

    public native CoordinateBounds extend(Point r12);

    public native CoordinateBounds extend(CoordinateBounds r12);

    public boolean getInfiniteBounds() {
        return this.infiniteBounds;
    }

    public Point getNortheast() {
        return this.northeast;
    }

    public Point getSouthwest() {
        return this.southwest;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.southwest, this.northeast, Boolean.valueOf(this.infiniteBounds)});
    }

    public native boolean intersects(CoordinateBounds r12, boolean r22);

    public native boolean isBounded();

    public native boolean isEmpty();

    public native boolean isValid();

    public native double latitudeSpan();

    public native double longitudeSpan();

    public native double north();

    public native Point northwest();

    public native double south();

    public native Point southeast();

    public String toString() {
        return "[southwest: " + RecordUtils.fieldToString(this.southwest) + ", northeast: " + RecordUtils.fieldToString(this.northeast) + ", infiniteBounds: " + RecordUtils.fieldToString(Boolean.valueOf(this.infiniteBounds)) + "]";
    }

    public native double west();

    public CoordinateBounds(Point r12, Point r22) {
        this.southwest = r12;
        this.northeast = r22;
        this.infiniteBounds = false;
    }
}
