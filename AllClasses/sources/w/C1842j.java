package w;

import k0.C1243c;

/* renamed from: w.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1842j extends k {

    /* renamed from: a, reason: collision with root package name */
    public final long f16306a;

    public C1842j(long r12) {
        this.f16306a = r12;
        if (I2.b.I(r12) == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.");
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1842j) == true) goto L9;
        return false;
    L9:
        long r02 = ((C1842j) r52).f16306a;
        return C1243c.b(this.f16306a, r02);
    }

    public final int hashCode() {
        return C1243c.f(this.f16306a);
    }

    public final String toString() {
        return "Open(offset=" + C1243c.k(this.f16306a) + ')';
    }
}
