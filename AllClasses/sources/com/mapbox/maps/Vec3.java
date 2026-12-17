package com.mapbox.maps;

import S0.r;
import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Vec3 implements Serializable {

    /* renamed from: x, reason: collision with root package name */
    private final double f10952x;

    /* renamed from: y, reason: collision with root package name */
    private final double f10953y;

    /* renamed from: z, reason: collision with root package name */
    private final double f10954z;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Vec3(double r12, double r32, double r52) {
        this.f10952x = r12;
        this.f10953y = r32;
        this.f10954z = r52;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L20:
        return false;
    L8:
        if (Vec3.class != r7.getClass()) goto L20;
        Vec3 r72 = (Vec3) r7;
        if (PartialEq.compare(this.f10952x, r72.f10952x) == true) goto L14;
        return false;
    L14:
        if (PartialEq.compare(this.f10953y, r72.f10953y) == true) goto L17;
        return false;
    L17:
        if (PartialEq.compare(this.f10954z, r72.f10954z) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public double getX() {
        return this.f10952x;
    }

    public double getY() {
        return this.f10953y;
    }

    public double getZ() {
        return this.f10954z;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Double.valueOf(this.f10952x), Double.valueOf(this.f10953y), Double.valueOf(this.f10954z)});
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("[x: ");
        r.x(this.f10952x, r02, ", y: ");
        r.x(this.f10953y, r02, ", z: ");
        r02.append(RecordUtils.fieldToString(Double.valueOf(this.f10954z)));
        r02.append("]");
        return r02.toString();
    }
}
