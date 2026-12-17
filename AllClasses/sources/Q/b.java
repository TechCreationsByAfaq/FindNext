package Q;

import e0.C0997h;

/* loaded from: classes.dex */
public final class b implements h {

    /* renamed from: a, reason: collision with root package name */
    public final C0997h f5658a;

    /* renamed from: b, reason: collision with root package name */
    public final C0997h f5659b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5660c;

    public b(C0997h r12, C0997h r22, int r32) {
        this.f5658a = r12;
        this.f5659b = r22;
        this.f5660c = r32;
    }

    @Override // Q.h
    public final int a(Y0.i r22, long r32, int r52) {
        int r33 = r22.a();
        int r34 = this.f5659b.a(0, r33);
        int r42 = -this.f5658a.a(0, r52);
        return ((r22.f7356b + r34) + r42) + this.f5660c;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof b) == true) goto L8;
        return false;
    L8:
        b r53 = (b) r52;
        C0997h r12 = r53.f5658a;
        if (this.f5658a.equals(r12) == true) goto L12;
        return false;
    L12:
        if (this.f5659b.equals(r53.f5659b) == true) goto L15;
        return false;
    L15:
        if (this.f5660c == r53.f5660c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f5658a.f11159a) * 31;
        return f5.f.o(this.f5659b.f11159a, r02, 31) + this.f5660c;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Vertical(menuAlignment=");
        r02.append(this.f5658a);
        r02.append(", anchorAlignment=");
        r02.append(this.f5659b);
        r02.append(", offset=");
        return S0.r.t(r02, this.f5660c, ')');
    }
}
