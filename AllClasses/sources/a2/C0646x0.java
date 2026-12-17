package a2;

import A.AbstractC0028w;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;

/* renamed from: a2.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0646x0 {

    /* renamed from: a, reason: collision with root package name */
    public final Point f8661a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0554a f8662b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8663c;

    public C0646x0(Point r22, EnumC0554a r32, int r42) {
        kotlin.jvm.internal.l.g(r32, "accuracy");
        this.f8661a = r22;
        this.f8662b = r32;
        this.f8663c = r42;
    }

    public final CameraOptions a() {
        CameraOptions.Builder r02 = new CameraOptions.Builder().center(this.f8661a);
        EnumC0554a r12 = EnumC0554a.f8163c;
        if (this.f8662b != r12) goto L5;
        double r13 = 15.0d;
    L7:
        return r02.zoom(Double.valueOf(r13)).build();
    L5:
        r13 = 12.0d;
        goto L7
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0646x0) == true) goto L8;
        return false;
    L8:
        C0646x0 r53 = (C0646x0) r52;
        Point r12 = r53.f8661a;
        if (kotlin.jvm.internal.l.c(this.f8661a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f8662b == r53.f8662b) goto L15;
        return false;
    L15:
        if (this.f8663c == r53.f8663c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f8661a.hashCode() * 31;
        return ((this.f8662b.hashCode() + r02) * 31) + this.f8663c;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("LocationFix(point=");
        r02.append(this.f8661a);
        r02.append(", accuracy=");
        r02.append(this.f8662b);
        r02.append(", requestId=");
        return AbstractC0028w.p(r02, this.f8663c, ")");
    }
}
