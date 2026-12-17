package P;

import D0.InterfaceC0131m;
import S.C0488p;
import l0.C1292u;

/* loaded from: classes.dex */
public final class G0 implements v.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4868a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4869b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4870c;

    public G0(boolean r12, float r22, long r32) {
        this.f4868a = r12;
        this.f4869b = r22;
        this.f4870c = r32;
    }

    @Override // v.a0
    public final InterfaceC0131m a(z.j r52) {
        N r02 = new N(this);
        float r22 = this.f4869b;
        return new P(r52, this.f4868a, r22, r02);
    }

    @Override // v.V
    public final v.W b(z.j r12, C0488p r22) {
        r22.T(1257603829);
        r22.p(false);
        return v.j0.f16027b;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof G0) == true) goto L8;
        return false;
    L8:
        G0 r53 = (G0) r52;
        boolean r02 = r53.f4868a;
        if (this.f4868a == r02) goto L12;
        return false;
    L12:
        if (Y0.e.a(this.f4869b, r53.f4869b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L18;
        return false;
    L18:
        return C1292u.c(this.f4870c, r53.f4870c);
    }

    public final int hashCode() {
        if (this.f4868a == false) goto L5;
        int r02 = 1231;
    L6:
        float r12 = this.f4869b;
        int r03 = f5.f.o(r12, r02 * 31, 961);
        return C1292u.i(this.f4870c) + r03;
    L5:
        r02 = 1237;
        goto L6
    }
}
