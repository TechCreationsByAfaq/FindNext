package e5;

import c5.AbstractC0817e;
import c5.C0815c;
import c5.EnumC0823k;
import d4.AbstractC0984a;

/* loaded from: classes.dex */
public abstract class Z extends c5.P {

    /* renamed from: d, reason: collision with root package name */
    public final R0 f11561d;

    public Z(R0 r12) {
        this.f11561d = r12;
    }

    @Override // c5.AbstractC0816d
    public final AbstractC0817e o(C.G r22, C0815c r32) {
        return this.f11561d.f11452w.o(r22, r32);
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11561d, "delegate");
        return r02.toString();
    }

    @Override // c5.P
    public final void u() {
        this.f11561d.u();
    }

    @Override // c5.P
    public final EnumC0823k v() {
        return this.f11561d.v();
    }

    @Override // c5.P
    public final void w(EnumC0823k r22, B3.C r32) {
        this.f11561d.w(r22, r32);
    }
}
