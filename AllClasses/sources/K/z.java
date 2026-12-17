package K;

import k0.C1243c;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final G.L f3326a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3327b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3328c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3329d;

    public z(G.L r12, long r22, int r42, boolean r52) {
        this.f3326a = r12;
        this.f3327b = r22;
        this.f3328c = r42;
        this.f3329d = r52;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof z) == true) goto L8;
        return false;
    L8:
        z r82 = (z) r8;
        G.L r12 = r82.f3326a;
        if (this.f3326a == r12) goto L12;
        return false;
    L12:
        if (C1243c.b(this.f3327b, r82.f3327b) == true) goto L15;
        return false;
    L15:
        if (this.f3328c == r82.f3328c) goto L18;
        return false;
    L18:
        if (this.f3329d == r82.f3329d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f3326a.hashCode() * 31;
        int r12 = (C1243c.f(this.f3327b) + r02) * 31;
        int r03 = (AbstractC1756i.e(this.f3328c) + r12) * 31;
        if (this.f3329d == false) goto L5;
        int r13 = 1231;
    L7:
        return r03 + r13;
    L5:
        r13 = 1237;
        goto L7
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SelectionHandleInfo(handle=");
        r02.append(this.f3326a);
        r02.append(", position=");
        r02.append(C1243c.k(this.f3327b));
        r02.append(", anchor=");
        int r12 = this.f3328c;
        if (r12 != 1) goto L5;
        String r13 = "Left";
    L12:
        r02.append(r13);
        r02.append(", visible=");
        r02.append(this.f3329d);
        r02.append(')');
        return r02.toString();
    L5:
        if (r12 != 2) goto L7;
        r13 = "Middle";
        goto L12
    L7:
        if (r12 == 3) goto L9;
        r13 = "null";
        goto L12
    L9:
        r13 = "Right";
        goto L12
    }
}
