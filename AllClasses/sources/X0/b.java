package X0;

import S0.r;
import l0.AbstractC1288p;
import l0.C1292u;
import l0.P;

/* loaded from: classes.dex */
public final class b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final P f7257a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7258b;

    public b(P r12, float r22) {
        this.f7257a = r12;
        this.f7258b = r22;
    }

    @Override // X0.n
    public final float a() {
        return this.f7258b;
    }

    @Override // X0.n
    public final long b() {
        int r02 = C1292u.f13071h;
        return C1292u.g;
    }

    @Override // X0.n
    public final /* synthetic */ n c(n r12) {
        return r.b(this, r12);
    }

    @Override // X0.n
    public final AbstractC1288p d() {
        return this.f7257a;
    }

    @Override // X0.n
    public final n e(B5.a r22) {
        if (equals(l.f7278a) == true) goto L6;
        return this;
    L6:
        return (n) r22.invoke();
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof b) == true) goto L8;
        return false;
    L8:
        b r53 = (b) r52;
        P r12 = r53.f7257a;
        if (kotlin.jvm.internal.l.c(this.f7257a, r12) == true) goto L12;
        return false;
    L12:
        if (Float.compare(this.f7258b, r53.f7258b) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f7257a.hashCode() * 31;
        return Float.floatToIntBits(this.f7258b) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BrushStyle(value=");
        r02.append(this.f7257a);
        r02.append(", alpha=");
        return f5.f.t(r02, this.f7258b, ')');
    }
}
