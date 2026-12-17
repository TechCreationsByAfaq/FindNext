package a2;

import A.AbstractC0028w;
import com.mapbox.geojson.Point;

/* renamed from: a2.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0571e0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f8250a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8251b;

    /* renamed from: c, reason: collision with root package name */
    public final Point f8252c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8253d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8254e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8255f;

    public C0571e0(String r22, String r32, Point r42, long r52, String r7, long r8) {
        kotlin.jvm.internal.l.g(r22, "uid");
        this.f8250a = r22;
        this.f8251b = r32;
        this.f8252c = r42;
        this.f8253d = r52;
        this.f8254e = r7;
        this.f8255f = r8;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0571e0) == true) goto L8;
        return false;
    L8:
        C0571e0 r82 = (C0571e0) r8;
        String r12 = r82.f8250a;
        if (kotlin.jvm.internal.l.c(this.f8250a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f8251b, r82.f8251b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f8252c, r82.f8252c) == true) goto L18;
        return false;
    L18:
        if (this.f8253d == r82.f8253d) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f8254e, r82.f8254e) == true) goto L24;
        return false;
    L24:
        if (this.f8255f == r82.f8255f) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(this.f8250a.hashCode() * 31, 31, this.f8251b);
        int r22 = (this.f8252c.hashCode() + r02) * 31;
        long r32 = this.f8253d;
        int r23 = (r22 + ((int) (r32 ^ (r32 >>> 32)))) * 31;
        String r33 = this.f8254e;
        if (r33 != null) goto L5;
        int r34 = 0;
    L6:
        int r24 = (r23 + r34) * 31;
        long r35 = this.f8255f;
        return r24 + ((int) ((r35 >>> 32) ^ r35));
    L5:
        r34 = r33.hashCode();
        goto L6
    }

    public final String toString() {
        return "FamilyLocation(uid=" + this.f8250a + ", device=" + this.f8251b + ", point=" + this.f8252c + ", updatedAt=" + this.f8253d + ", number=" + this.f8254e + ", expiresAt=" + this.f8255f + ")";
    }
}
