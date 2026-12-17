package P;

import l0.C1292u;

/* loaded from: classes.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f5217a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5218b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5219c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5220d;

    /* renamed from: e, reason: collision with root package name */
    public final long f5221e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5222f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final long f5223h;

    /* renamed from: i, reason: collision with root package name */
    public final long f5224i;
    public final long j;

    /* renamed from: k, reason: collision with root package name */
    public final long f5225k;

    /* renamed from: l, reason: collision with root package name */
    public final long f5226l;

    /* renamed from: m, reason: collision with root package name */
    public final long f5227m;

    /* renamed from: n, reason: collision with root package name */
    public final long f5228n;

    /* renamed from: o, reason: collision with root package name */
    public final long f5229o;

    /* renamed from: p, reason: collision with root package name */
    public final long f5230p;

    public k1(long r42, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26, long r28, long r30, long r32, long r34) {
        this.f5217a = r42;
        this.f5218b = r6;
        this.f5219c = r8;
        this.f5220d = r10;
        this.f5221e = r12;
        this.f5222f = r14;
        this.g = r16;
        this.f5223h = r18;
        this.f5224i = r20;
        this.j = r22;
        this.f5225k = r24;
        this.f5226l = r26;
        this.f5227m = r28;
        this.f5228n = r30;
        this.f5229o = r32;
        this.f5230p = r34;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L59:
        return false;
    L8:
        if ((r7 instanceof k1) == false) goto L59;
        k1 r72 = (k1) r7;
        long r22 = r72.f5217a;
        if (C1292u.c(this.f5217a, r22) == true) goto L14;
        return false;
    L14:
        if (C1292u.c(this.f5218b, r72.f5218b) == true) goto L17;
        return false;
    L17:
        if (C1292u.c(this.f5219c, r72.f5219c) == true) goto L20;
        return false;
    L20:
        if (C1292u.c(this.f5220d, r72.f5220d) == true) goto L23;
        return false;
    L23:
        if (C1292u.c(this.f5221e, r72.f5221e) == true) goto L26;
        return false;
    L26:
        if (C1292u.c(this.f5222f, r72.f5222f) == true) goto L29;
        return false;
    L29:
        if (C1292u.c(this.g, r72.g) == true) goto L32;
        return false;
    L32:
        if (C1292u.c(this.f5223h, r72.f5223h) == true) goto L35;
        return false;
    L35:
        if (C1292u.c(this.f5224i, r72.f5224i) == true) goto L38;
        return false;
    L38:
        if (C1292u.c(this.j, r72.j) == true) goto L41;
        return false;
    L41:
        if (C1292u.c(this.f5225k, r72.f5225k) == true) goto L44;
        return false;
    L44:
        if (C1292u.c(this.f5226l, r72.f5226l) == true) goto L47;
        return false;
    L47:
        if (C1292u.c(this.f5227m, r72.f5227m) == true) goto L50;
        return false;
    L50:
        if (C1292u.c(this.f5228n, r72.f5228n) == true) goto L53;
        return false;
    L53:
        if (C1292u.c(this.f5229o, r72.f5229o) == true) goto L56;
        return false;
    L56:
        if (C1292u.c(this.f5230p, r72.f5230p) == true) goto L58;
        return false;
    L58:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(C1292u.i(this.f5217a) * 31, this.f5218b, 31), this.f5219c, 31), this.f5220d, 31), this.f5221e, 31), this.f5222f, 31), this.g, 31), this.f5223h, 31), this.f5224i, 31), this.j, 31), this.f5225k, 31), this.f5226l, 31), this.f5227m, 31), this.f5228n, 31), this.f5229o, 31);
        return C1292u.i(this.f5230p) + r02;
    }
}
