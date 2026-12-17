package P;

import l0.C1292u;

/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f4884a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4885b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4886c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4887d;

    /* renamed from: e, reason: collision with root package name */
    public final long f4888e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4889f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final long f4890h;

    /* renamed from: i, reason: collision with root package name */
    public final long f4891i;
    public final long j;

    /* renamed from: k, reason: collision with root package name */
    public final long f4892k;

    /* renamed from: l, reason: collision with root package name */
    public final long f4893l;

    /* renamed from: m, reason: collision with root package name */
    public final long f4894m;

    public H0(long r42, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26, long r28) {
        this.f4884a = r42;
        this.f4885b = r6;
        this.f4886c = r8;
        this.f4887d = r10;
        this.f4888e = r12;
        this.f4889f = r14;
        this.g = r16;
        this.f4890h = r18;
        this.f4891i = r20;
        this.j = r22;
        this.f4892k = r24;
        this.f4893l = r26;
        this.f4894m = r28;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L50:
        return false;
    L8:
        if ((r7 instanceof H0) == false) goto L50;
        H0 r72 = (H0) r7;
        long r22 = r72.f4884a;
        if (C1292u.c(this.f4884a, r22) == true) goto L14;
        return false;
    L14:
        if (C1292u.c(this.f4885b, r72.f4885b) == true) goto L17;
        return false;
    L17:
        if (C1292u.c(this.f4886c, r72.f4886c) == true) goto L20;
        return false;
    L20:
        if (C1292u.c(this.f4887d, r72.f4887d) == true) goto L23;
        return false;
    L23:
        if (C1292u.c(this.f4888e, r72.f4888e) == true) goto L26;
        return false;
    L26:
        if (C1292u.c(this.f4889f, r72.f4889f) == true) goto L29;
        return false;
    L29:
        if (C1292u.c(this.g, r72.g) == true) goto L32;
        return false;
    L32:
        if (C1292u.c(this.f4890h, r72.f4890h) == true) goto L35;
        return false;
    L35:
        if (C1292u.c(this.f4891i, r72.f4891i) == true) goto L38;
        return false;
    L38:
        if (C1292u.c(this.j, r72.j) == true) goto L41;
        return false;
    L41:
        if (C1292u.c(this.f4892k, r72.f4892k) == true) goto L44;
        return false;
    L44:
        if (C1292u.c(this.f4893l, r72.f4893l) == true) goto L47;
        return false;
    L47:
        if (C1292u.c(this.f4894m, r72.f4894m) == true) goto L49;
        return false;
    L49:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(f5.f.p(C1292u.i(this.f4884a) * 31, this.f4885b, 31), this.f4886c, 31), this.f4887d, 31), this.f4888e, 31), this.f4889f, 31), this.g, 31), this.f4890h, 31), this.f4891i, 31), this.j, 31), this.f4892k, 31), this.f4893l, 31);
        return C1292u.i(this.f4894m) + r02;
    }
}
