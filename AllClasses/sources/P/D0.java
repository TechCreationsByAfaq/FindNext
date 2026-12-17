package P;

import l0.C1292u;

/* loaded from: classes.dex */
public final class D0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f4804a;

    public D0() {
        this.f4804a = C1292u.g;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof D0) == true) goto L8;
        return false;
    L8:
        long r32 = ((D0) r8).f4804a;
        if (C1292u.c(this.f4804a, r32) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return C1292u.i(this.f4804a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + C1292u.j(this.f4804a) + ", rippleAlpha=null)";
    }
}
