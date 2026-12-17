package P;

import l0.C1292u;

/* loaded from: classes.dex */
public final class A0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f4769a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4770b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4771c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4772d;

    public A0(long r12, long r32, long r52, long r7) {
        this.f4769a = r12;
        this.f4770b = r32;
        this.f4771c = r52;
        this.f4772d = r7;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if ((r7 instanceof A0) == false) goto L23;
        A0 r72 = (A0) r7;
        long r22 = r72.f4769a;
        if (C1292u.c(this.f4769a, r22) == true) goto L14;
        return false;
    L14:
        if (C1292u.c(this.f4770b, r72.f4770b) == true) goto L17;
        return false;
    L17:
        if (C1292u.c(this.f4771c, r72.f4771c) == true) goto L20;
        return false;
    L20:
        if (C1292u.c(this.f4772d, r72.f4772d) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.p(f5.f.p(C1292u.i(this.f4769a) * 31, this.f4770b, 31), this.f4771c, 31);
        return C1292u.i(this.f4772d) + r02;
    }
}
