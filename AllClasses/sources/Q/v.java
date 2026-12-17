package Q;

import d4.AbstractC0984a;
import e0.C0994e;

/* loaded from: classes.dex */
public final class v implements g {

    /* renamed from: a, reason: collision with root package name */
    public final C0994e f5737a;

    public v(C0994e r12) {
        this.f5737a = r12;
    }

    @Override // Q.g
    public final int a(Y0.i r12, long r22, int r42, Y0.k r52) {
        int r13 = (int) (r22 >> 32);
        if (r42 < r13) goto L11;
        float r14 = (r13 - r42) / 2.0f;
        float r32 = 0.0f;
        if (r52 == Y0.k.f7360a) goto L9;
        r32 = 0.0f * (-1);
    L9:
        return Math.round((1 + r32) * r14);
    L11:
        return AbstractC0984a.w(this.f5737a.a(r42, r13, r52), 0, r13 - r42);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof v) == true) goto L8;
        return false;
    L8:
        C0994e r43 = ((v) r42).f5737a;
        if (this.f5737a.equals(r43) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f5737a.f11156a) * 31;
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f5737a + ", margin=0)";
    }
}
