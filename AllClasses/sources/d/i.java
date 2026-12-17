package D;

import B0.InterfaceC0066p;
import C.C0109k;
import D0.AbstractC0124f;
import D0.InterfaceC0141x;
import D0.d0;
import D0.t0;
import L5.F;
import e0.AbstractC1005p;
import k0.C1244d;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import x.C1887k;

/* loaded from: classes.dex */
public final class i extends AbstractC1005p implements a, InterfaceC0141x, t0 {

    /* renamed from: u, reason: collision with root package name */
    public static final D3.f f1039u = null;

    /* renamed from: s, reason: collision with root package name */
    public C1887k f1040s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1041t;

    static {
        f1039u = new D3.f(1);
    }

    public static final C1244d u0(i r22, d0 r32, B5.a r42) {
        if (r22.f11180r == true) goto L6;
        return null;
    L6:
        if (r22.f1041t == false) goto L20;
        d0 r23 = AbstractC0124f.u(r22);
        if (r32.D0().f11180r == true) goto L12;
        r32 = null;
    L12:
        if (r32 == null) goto L21;
        C1244d r43 = (C1244d) r42.invoke();
        if (r43 == null) goto L22;
        C1244d r24 = r23.m(r32, false);
        return r43.h(I2.b.j(r24.f12875a, r24.f12876b));
    L22:
        return null;
    L21:
        return null;
    L20:
        return null;
    }

    @Override // D0.InterfaceC0141x
    public final void d0(InterfaceC0066p r12) {
        this.f1041t = true;
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // D0.t0
    public final Object o() {
        return f1039u;
    }

    @Override // D0.InterfaceC0141x
    public final /* synthetic */ void p(long r12) {
    }

    @Override // D.a
    public final Object y(d0 r8, B5.a r9, AbstractC1783c r10) {
        Object r82 = F.h(new h(this, r8, r9, new C0109k(this, r8, r9), null), r10);
        if (r82 != EnumC1740a.f15587a) goto L6;
        return r82;
    L6:
        return C1514n.f14137a;
    }
}
