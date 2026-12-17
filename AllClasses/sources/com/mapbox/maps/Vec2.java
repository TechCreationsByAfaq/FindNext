package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Vec2 implements Serializable {

    /* renamed from: x, reason: collision with root package name */
    private final double f10950x;

    /* renamed from: y, reason: collision with root package name */
    private final double f10951y;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Vec2(double r12, double r32) {
        this.f10950x = r12;
        this.f10951y = r32;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (Vec2.class != r7.getClass()) goto L17;
        Vec2 r72 = (Vec2) r7;
        if (PartialEq.compare(this.f10950x, r72.f10950x) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.f10951y, r72.f10951y) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public double getX() {
        return this.f10950x;
    }

    public double getY() {
        return this.f10951y;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.f10950x), Double.valueOf(this.f10951y)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[x: ");
        r.x(this.f10950x, r02, ", y: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.f10951y)));
        r02.append("]");
        return r02.toString();
    }
}
