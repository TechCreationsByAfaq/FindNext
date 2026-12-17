package Q;

import d4.AbstractC0984a;
import e0.C0997h;

/* loaded from: classes.dex */
public final class w implements h {

    /* renamed from: a, reason: collision with root package name */
    public final C0997h f5738a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5739b;

    public w(C0997h r12, int r22) {
        this.f5738a = r12;
        this.f5739b = r22;
    }

    @Override // Q.h
    public final int a(Y0.i r32, long r42, int r6) {
        int r33 = (int) (r42 & 4294967295L);
        int r43 = this.f5739b;
        if (r6 < (r33 - (r43 * 2))) goto L7;
        return Math.round((1 + 0.0f) * ((r33 - r6) / 2.0f));
    L7:
        return AbstractC0984a.w(this.f5738a.a(r6, r33), r43, (r33 - r43) - r6);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof w) == true) goto L8;
        return false;
    L8:
        w r53 = (w) r52;
        C0997h r12 = r53.f5738a;
        if (this.f5738a.equals(r12) == true) goto L12;
        return false;
    L12:
        if (this.f5739b == r53.f5739b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f5738a.f11159a) * 31) + this.f5739b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Vertical(alignment=");
        r02.append(this.f5738a);
        r02.append(", margin=");
        return S0.r.t(r02, this.f5739b, ')');
    }
}
