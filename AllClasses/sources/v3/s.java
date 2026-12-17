package v3;

import y3.C1969h;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final r f16235a;

    /* renamed from: b, reason: collision with root package name */
    public final C1969h f16236b;

    public s(r r12, C1969h r22) {
        this.f16235a = r12;
        this.f16236b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof s) == true) goto L5;
        return false;
    L5:
        s r43 = (s) r42;
        r r02 = r43.f16235a;
        if (this.f16235a.equals(r02) == true) goto L8;
        return false;
    L8:
        if (this.f16236b.equals(r43.f16236b) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f16235a.hashCode() + 2077) * 31;
        return this.f16236b.f17072a.hashCode() + r02;
    }
}
