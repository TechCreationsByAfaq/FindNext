package z3;

import y3.C1971j;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final C1971j f17141a;

    /* renamed from: b, reason: collision with root package name */
    public final p f17142b;

    public g(C1971j r12, p r22) {
        this.f17141a = r12;
        this.f17142b = r22;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L8;
    L15:
        return false;
    L8:
        if (g.class != r42.getClass()) goto L15;
        g r43 = (g) r42;
        if (this.f17141a.equals(r43.f17141a) == true) goto L14;
        return false;
    L14:
        return this.f17142b.equals(r43.f17142b);
    }

    public final int hashCode() {
        int r02 = this.f17141a.hashCode() * 31;
        return this.f17142b.hashCode() + r02;
    }
}
