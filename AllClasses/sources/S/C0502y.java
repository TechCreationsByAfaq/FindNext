package S;

import x.C1875e;

/* renamed from: S.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0502y implements T0 {
    @Override // S.T0
    public final Object a(InterfaceC0473h0 r22) {
        return C1875e.f16531b.invoke(r22);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0502y) == true) goto L8;
        return false;
    L8:
        Object r12 = C1875e.f16531b;
        ((C0502y) r42).getClass();
        if (r12.equals(r12) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return C1875e.f16531b.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + C1875e.f16531b + ')';
    }
}
