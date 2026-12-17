package P;

import l0.C1292u;

/* renamed from: P.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0402d0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f5070a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5071b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5072c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5073d;

    /* renamed from: e, reason: collision with root package name */
    public final long f5074e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5075f;

    public C0402d0(long r12, long r32, long r52, long r7, long r9, long r11) {
        this.f5070a = r12;
        this.f5071b = r32;
        this.f5072c = r52;
        this.f5073d = r7;
        this.f5074e = r9;
        this.f5075f = r11;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L29:
        return false;
    L8:
        if ((r7 instanceof C0402d0) == false) goto L29;
        C0402d0 r72 = (C0402d0) r7;
        long r22 = r72.f5070a;
        if (C1292u.c(this.f5070a, r22) == true) goto L14;
        return false;
    L14:
        if (C1292u.c(this.f5071b, r72.f5071b) == true) goto L17;
        return false;
    L17:
        if (C1292u.c(this.f5072c, r72.f5072c) == true) goto L20;
        return false;
    L20:
        if (C1292u.c(this.f5073d, r72.f5073d) == true) goto L23;
        return false;
    L23:
        if (C1292u.c(this.f5074e, r72.f5074e) == true) goto L26;
        return false;
    L26:
        if (C1292u.c(this.f5075f, r72.f5075f) == true) goto L28;
        return false;
    L28:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.p(f5.f.p(f5.f.p(f5.f.p(C1292u.i(this.f5070a) * 31, this.f5071b, 31), this.f5072c, 31), this.f5073d, 31), this.f5074e, 31);
        return C1292u.i(this.f5075f) + r02;
    }
}
