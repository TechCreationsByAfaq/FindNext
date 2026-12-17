package P;

import l0.C1292u;

/* renamed from: P.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0421n {

    /* renamed from: a, reason: collision with root package name */
    public final long f5280a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5281b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5282c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5283d;

    public C0421n(long r12, long r32, long r52, long r7) {
        this.f5280a = r12;
        this.f5281b = r32;
        this.f5282c = r52;
        this.f5283d = r7;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if ((r7 instanceof C0421n) == false) goto L23;
        C0421n r72 = (C0421n) r7;
        long r22 = r72.f5280a;
        if (C1292u.c(this.f5280a, r22) == true) goto L14;
        return false;
    L14:
        if (C1292u.c(this.f5281b, r72.f5281b) == true) goto L17;
        return false;
    L17:
        if (C1292u.c(this.f5282c, r72.f5282c) == true) goto L20;
        return false;
    L20:
        if (C1292u.c(this.f5283d, r72.f5283d) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.p(f5.f.p(C1292u.i(this.f5280a) * 31, this.f5281b, 31), this.f5282c, 31);
        return C1292u.i(this.f5283d) + r02;
    }
}
