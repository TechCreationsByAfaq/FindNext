package v;

import l0.C1292u;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f16033a;

    /* renamed from: b, reason: collision with root package name */
    public final A.h0 f16034b;

    public k0() {
        long r02 = l0.M.d(4284900966L);
        A.h0 r22 = androidx.compose.foundation.layout.b.a(3, 0.0f);
        this.f16033a = r02;
        this.f16034b = r22;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L5;
        return true;
    L5:
        if (r8 == null) goto L7;
        Class<?> r12 = r8.getClass();
    L9:
        if (k0.class.equals(r12) == true) goto L11;
        return false;
    L11:
        kotlin.jvm.internal.l.e(r8, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        k0 r82 = (k0) r8;
        if (C1292u.c(this.f16033a, r82.f16033a) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f16034b, r82.f16034b) == true) goto L17;
        return false;
    L17:
        return true;
    L7:
        r12 = null;
        goto L9
    }

    public final int hashCode() {
        int r02 = C1292u.i(this.f16033a) * 31;
        return this.f16034b.hashCode() + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("OverscrollConfiguration(glowColor=");
        f5.f.y(this.f16033a, r02, ", drawPadding=");
        r02.append(this.f16034b);
        r02.append(')');
        return r02.toString();
    }
}
