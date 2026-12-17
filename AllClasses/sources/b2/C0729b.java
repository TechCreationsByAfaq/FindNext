package b2;

import S0.r;

/* renamed from: b2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0729b {

    /* renamed from: a, reason: collision with root package name */
    public final String f9534a;

    public C0729b(String r22) {
        if (r22 == null) goto L7;
        this.f9534a = r22;
        return;
    L7:
        throw new NullPointerException("name is null");
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof C0729b) == true) goto L9;
        return false;
    L9:
        String r23 = ((C0729b) r22).f9534a;
        return this.f9534a.equals(r23);
    }

    public final int hashCode() {
        return this.f9534a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return r.u(new StringBuilder("Encoding{name=\""), this.f9534a, "\"}");
    }
}
