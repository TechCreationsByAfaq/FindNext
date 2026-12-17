package w;

import S.C0464d;
import S.C0467e0;
import S.Q;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final C0467e0 f16307a;

    public l() {
        this.f16307a = C0464d.M(C1841i.f16305a, Q.f6396f);
    }

    public final boolean equals(Object r22) {
        if (r22 != this) goto L6;
        return true;
    L6:
        if ((r22 instanceof l) == true) goto L10;
        return false;
    L10:
        return kotlin.jvm.internal.l.c((k) ((l) r22).f16307a.getValue(), (k) this.f16307a.getValue());
    }

    public final int hashCode() {
        return ((k) this.f16307a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((k) this.f16307a.getValue()) + ')';
    }
}
