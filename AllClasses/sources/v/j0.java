package v;

import e0.C1003n;
import e0.InterfaceC1006q;
import i0.C1180c;
import k0.C1243c;
import k0.C1244d;
import k0.C1246f;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import x.C1900q0;
import x.C1903s0;

/* loaded from: classes.dex */
public final class j0 implements W, m0, l0.S {

    /* renamed from: b, reason: collision with root package name */
    public static final j0 f16027b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final j0 f16028c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16029a;

    static {
        f16027b = new j0(0);
        f16028c = new j0(1);
    }

    public /* synthetic */ j0(int r12) {
        this.f16029a = r12;
    }

    @Override // v.m0
    public long a(long r22, int r42, C1180c r52) {
        r52.getClass();
        C1903s0 r43 = (C1903s0) r52.f12478b;
        return new C1243c(C1903s0.a(r43, r43.f16648h, r22, r43.g)).f12873a;
    }

    @Override // v.m0
    public boolean b() {
        return false;
    }

    @Override // v.m0
    public Object c(long r22, C1900q0 r42, InterfaceC1690d r52) {
        C1900q0 r02 = new C1900q0(r42.f16635d, r52);
        r02.f16634c = r22;
        C1514n r23 = C1514n.f14137a;
        Object r32 = r02.invokeSuspend(r23);
        if (r32 != EnumC1740a.f15587a) goto L5;
        return r32;
    L5:
        return r23;
    }

    @Override // v.W
    public void d(D0.H r12) {
        r12.a();
    }

    @Override // l0.S
    public l0.K e(long r42, Y0.k r6, Y0.b r7) {
        switch(this.f16029a) {
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        float r62 = r7.G(AbstractC1792C.f15902a);
        return new l0.I(new C1244d(-r62, 0.0f, C1246f.d(r42) + r62, C1246f.b(r42)));
    L6:
        float r63 = r7.G(AbstractC1792C.f15902a);
        return new l0.I(new C1244d(0.0f, -r63, C1246f.d(r42), C1246f.b(r42) + r63));
    }

    @Override // v.m0
    public InterfaceC1006q f() {
        return C1003n.f11167a;
    }
}
