package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class EdgeInsets implements Serializable {
    private final double bottom;
    private final double left;
    private final double right;
    private final double top;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public EdgeInsets(double r12, double r32, double r52, double r7) {
        this.top = r12;
        this.left = r32;
        this.bottom = r52;
        this.right = r7;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if (EdgeInsets.class != r7.getClass()) goto L23;
        EdgeInsets r72 = (EdgeInsets) r7;
        if (PartialEq.compare(this.top, r72.top) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.left, r72.left) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.bottom, r72.bottom) == true) goto L20;
        return false;
    L20:
        if (PartialEq.compare(this.right, r72.right) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public double getBottom() {
        return this.bottom;
    }

    public double getLeft() {
        return this.left;
    }

    public double getRight() {
        return this.right;
    }

    public double getTop() {
        return this.top;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.top), Double.valueOf(this.left), Double.valueOf(this.bottom), Double.valueOf(this.right)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[top: ");
        r.x(this.top, r02, ", left: ");
        r.x(this.left, r02, ", bottom: ");
        r.x(this.bottom, r02, ", right: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.right)));
        r02.append("]");
        return r02.toString();
    }
}
