package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1876e0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16535a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f16536b;

    public C1876e0(long r12, InterfaceC1690d r32) {
        this.f16536b = r12;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C1876e0 r02 = new C1876e0(this.f16536b, r52);
        r02.f16535a = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C1876e0 r13 = (C1876e0) create((C1898p0) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r52);
        C1903s0 r53 = ((C1898p0) this.f16535a).f16630a;
        C1903s0.a(r53, r53.f16648h, this.f16536b, 1);
        return C1514n.f14137a;
    }
}
