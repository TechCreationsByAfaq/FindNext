package v3;

import u.AbstractC1756i;
import y3.C1971j;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f16237a;

    /* renamed from: b, reason: collision with root package name */
    public final C1971j f16238b;

    public t(int r12, C1971j r22) {
        this.f16237a = r12;
        this.f16238b = r22;
    }

    public final boolean equals(Object r42) {
        if (r42 != null) goto L5;
        return false;
    L5:
        if ((r42 instanceof t) == false) goto L16;
        t r43 = (t) r42;
        if (this.f16237a == r43.f16237a) goto L10;
        return false;
    L10:
        if (this.f16238b.equals(r43.f16238b) == false) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        int r02 = (AbstractC1756i.e(this.f16237a) + 899) * 31;
        return this.f16238b.hashCode() + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        if (this.f16237a != 1) goto L5;
        String r12 = "";
    L6:
        r02.append(r12);
        r02.append(this.f16238b.c());
        return r02.toString();
    L5:
        r12 = "-";
        goto L6
    }
}
