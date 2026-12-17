package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1911A;

/* loaded from: classes.dex */
public final class Z extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2410a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f2411b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f2412c;

    public Z(C1911A r12, f0 r22, InterfaceC1690d r32) {
        this.f2411b = r12;
        this.f2412c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        Z r02 = new Z(this.f2411b, this.f2412c, r52);
        r02.f2410a = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((Z) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r6);
        L5.D r62 = (L5.D) this.f2410a;
        L5.E r03 = L5.E.f3536a;
        C1911A r12 = this.f2411b;
        f0 r22 = this.f2412c;
        L5.F.x(r62, null, new X(r12, r22, null), 1);
        return L5.F.x(r62, null, new Y(r12, r22, null), 1);
    }
}
