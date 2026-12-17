package h5;

import S0.r;

/* renamed from: h5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1145b {

    /* renamed from: d, reason: collision with root package name */
    public static final Y5.j f12255d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Y5.j f12256e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Y5.j f12257f = null;
    public static final Y5.j g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final Y5.j f12258h = null;

    /* renamed from: a, reason: collision with root package name */
    public final Y5.j f12259a;

    /* renamed from: b, reason: collision with root package name */
    public final Y5.j f12260b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12261c;

    static {
        Y5.j r02 = Y5.j.f7556d;
        f12255d = W3.a.g(":status");
        f12256e = W3.a.g(":method");
        f12257f = W3.a.g(":path");
        g = W3.a.g(":scheme");
        f12258h = W3.a.g(":authority");
        W3.a.g(":host");
        W3.a.g(":version");
    }

    public C1145b(Y5.j r22, String r32) {
        Y5.j r02 = Y5.j.f7556d;
        this(r22, W3.a.g(r32));
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C1145b) == false) goto L10;
        C1145b r43 = (C1145b) r42;
        Y5.j r02 = r43.f12259a;
        if (this.f12259a.equals(r02) == true) goto L7;
        return false;
    L7:
        if (this.f12260b.equals(r43.f12260b) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f12259a.hashCode() + 527) * 31;
        return this.f12260b.hashCode() + r02;
    }

    public final String toString() {
        return r.r(this.f12259a.l(), ": ", this.f12260b.l());
    }

    public C1145b(String r22, String r32) {
        Y5.j r02 = Y5.j.f7556d;
        this(W3.a.g(r22), W3.a.g(r32));
    }

    public C1145b(Y5.j r12, Y5.j r22) {
        this.f12259a = r12;
        this.f12260b = r22;
        int r13 = r12.c() + 32;
        this.f12261c = r22.c() + r13;
    }
}
