package P;

import l0.C1292u;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final long f4961a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4962b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4963c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4964d;

    public U(long r12, long r32, long r52, long r7) {
        this.f4961a = r12;
        this.f4962b = r32;
        this.f4963c = r52;
        this.f4964d = r7;
    }

    public final U a(long r15, long r17, long r19, long r21) {
        if (r15 == 16) goto L5;
        long r6 = r15;
    L7:
        if (r17 == 16) goto L9;
        long r8 = r17;
    L11:
        if (r19 == 16) goto L13;
        long r10 = r19;
    L15:
        if (r21 == 16) goto L17;
        long r12 = r21;
    L19:
        return new U(r6, r8, r10, r12);
    L17:
        r12 = this.f4964d;
        goto L19
    L13:
        r10 = this.f4963c;
        goto L15
    L9:
        r8 = this.f4962b;
        goto L11
    L5:
        r6 = this.f4961a;
        goto L7
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if ((r7 instanceof U) == false) goto L23;
        U r72 = (U) r7;
        long r22 = r72.f4961a;
        if (C1292u.c(this.f4961a, r22) == true) goto L14;
        return false;
    L14:
        if (C1292u.c(this.f4962b, r72.f4962b) == true) goto L17;
        return false;
    L17:
        if (C1292u.c(this.f4963c, r72.f4963c) == true) goto L20;
        return false;
    L20:
        if (C1292u.c(this.f4964d, r72.f4964d) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.p(f5.f.p(C1292u.i(this.f4961a) * 31, this.f4962b, 31), this.f4963c, 31);
        return C1292u.i(this.f4964d) + r02;
    }
}
