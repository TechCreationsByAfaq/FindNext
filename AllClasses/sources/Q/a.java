package Q;

import e0.C0996g;

/* loaded from: classes.dex */
public final class a implements g {

    /* renamed from: a, reason: collision with root package name */
    public final C0996g f5655a;

    /* renamed from: b, reason: collision with root package name */
    public final C0996g f5656b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5657c;

    public a(C0996g r12, C0996g r22, int r32) {
        this.f5655a = r12;
        this.f5656b = r22;
        this.f5657c = r32;
    }

    @Override // Q.g
    public final int a(Y0.i r22, long r32, int r52, Y0.k r6) {
        int r33 = r22.f7357c;
        int r23 = r22.f7355a;
        C0996g r42 = this.f5656b;
        int r34 = r42.a(0, r33 - r23, r6);
        int r43 = -this.f5655a.a(0, r52, r6);
        Y0.k r53 = Y0.k.f7360a;
        int r02 = this.f5657c;
        if (r6 == r53) goto L7;
        r02 = -r02;
    L7:
        return ((r23 + r34) + r43) + r02;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof a) == true) goto L8;
        return false;
    L8:
        a r53 = (a) r52;
        C0996g r12 = r53.f5655a;
        if (this.f5655a.equals(r12) == true) goto L12;
        return false;
    L12:
        if (this.f5656b.equals(r53.f5656b) == true) goto L15;
        return false;
    L15:
        if (this.f5657c == r53.f5657c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f5655a.f11158a) * 31;
        return f5.f.o(this.f5656b.f11158a, r02, 31) + this.f5657c;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Horizontal(menuAlignment=");
        r02.append(this.f5655a);
        r02.append(", anchorAlignment=");
        r02.append(this.f5656b);
        r02.append(", offset=");
        return S0.r.t(r02, this.f5657c, ')');
    }
}
