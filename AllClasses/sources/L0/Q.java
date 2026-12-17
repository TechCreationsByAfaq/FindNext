package l0;

import k0.C1243c;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: d, reason: collision with root package name */
    public static final Q f13018d = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f13019a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13020b;

    /* renamed from: c, reason: collision with root package name */
    public final float f13021c;

    static {
        f13018d = new Q();
    }

    public Q(long r12, long r32, float r52) {
        this.f13019a = r12;
        this.f13020b = r32;
        this.f13021c = r52;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Q) == true) goto L8;
        return false;
    L8:
        Q r82 = (Q) r8;
        long r32 = r82.f13019a;
        if (C1292u.c(this.f13019a, r32) == true) goto L12;
        return false;
    L12:
        if (C1243c.b(this.f13020b, r82.f13020b) == true) goto L15;
        return false;
    L15:
        if (this.f13021c != r82.f13021c) goto L17;
        return true;
    L17:
        return false;
    }

    public final int hashCode() {
        int r02 = C1292u.i(this.f13019a) * 31;
        int r12 = (C1243c.f(this.f13020b) + r02) * 31;
        return Float.floatToIntBits(this.f13021c) + r12;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Shadow(color=");
        f5.f.y(this.f13019a, r02, ", offset=");
        r02.append(C1243c.k(this.f13020b));
        r02.append(", blurRadius=");
        return f5.f.t(r02, this.f13021c, ')');
    }

    public /* synthetic */ Q() {
        this(M.d(4278190080L), 0, 0.0f);
    }
}
