package S;

import A.AbstractC0028w;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final String f6402a;

    public Y(String r12) {
        this.f6402a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof Y) == true) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(this.f6402a, ((Y) r42).f6402a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f6402a.hashCode();
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("OpaqueKey(key="), this.f6402a, ')');
    }
}
