package Z;

import S0.r;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f7595a;

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof a) == true) goto L9;
        return false;
    L9:
        if (this.f7595a == ((a) r42).f7595a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f7595a;
    }

    public final String toString() {
        return r.t(new StringBuilder("DeltaCounter(count="), this.f7595a, ')');
    }
}
