package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Vec4 implements Serializable {

    /* renamed from: w, reason: collision with root package name */
    private final double f10955w;

    /* renamed from: x, reason: collision with root package name */
    private final double f10956x;

    /* renamed from: y, reason: collision with root package name */
    private final double f10957y;

    /* renamed from: z, reason: collision with root package name */
    private final double f10958z;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Vec4(double r12, double r32, double r52, double r7) {
        this.f10956x = r12;
        this.f10957y = r32;
        this.f10958z = r52;
        this.f10955w = r7;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if (Vec4.class != r7.getClass()) goto L23;
        Vec4 r72 = (Vec4) r7;
        if (PartialEq.compare(this.f10956x, r72.f10956x) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.f10957y, r72.f10957y) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.f10958z, r72.f10958z) == true) goto L20;
        return false;
    L20:
        if (PartialEq.compare(this.f10955w, r72.f10955w) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public double getW() {
        return this.f10955w;
    }

    public double getX() {
        return this.f10956x;
    }

    public double getY() {
        return this.f10957y;
    }

    public double getZ() {
        return this.f10958z;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.f10956x), Double.valueOf(this.f10957y), Double.valueOf(this.f10958z), Double.valueOf(this.f10955w)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[x: ");
        r.x(this.f10956x, r02, ", y: ");
        r.x(this.f10957y, r02, ", z: ");
        r.x(this.f10958z, r02, ", w: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.f10955w)));
        r02.append("]");
        return r02.toString();
    }
}
