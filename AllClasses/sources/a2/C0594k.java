package a2;

import A.AbstractC0028w;
import com.mapbox.geojson.Point;

/* renamed from: a2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0594k {

    /* renamed from: a, reason: collision with root package name */
    public final String f8376a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8377b;

    /* renamed from: c, reason: collision with root package name */
    public final Point f8378c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8379d;

    public C0594k(String r22, String r32, Point r42, int r52) {
        kotlin.jvm.internal.l.g(r32, "name");
        this.f8376a = r22;
        this.f8377b = r32;
        this.f8378c = r42;
        this.f8379d = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0594k) == true) goto L8;
        return false;
    L8:
        C0594k r53 = (C0594k) r52;
        String r12 = r53.f8376a;
        if (kotlin.jvm.internal.l.c(this.f8376a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f8377b, r53.f8377b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f8378c, r53.f8378c) == true) goto L18;
        return false;
    L18:
        if (this.f8379d == r53.f8379d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(this.f8376a.hashCode() * 31, 31, this.f8377b);
        return ((this.f8378c.hashCode() + r02) * 31) + this.f8379d;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("AlertPlace(id=");
        r02.append(this.f8376a);
        r02.append(", name=");
        r02.append(this.f8377b);
        r02.append(", point=");
        r02.append(this.f8378c);
        r02.append(", radius=");
        return AbstractC0028w.p(r02, this.f8379d, ")");
    }
}
