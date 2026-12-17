package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class x0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T f16679a;

    public x0(T r12, InterfaceC1690d r22) {
        this.f16679a = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new x0(this.f16679a, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        x0 r13 = (x0) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r22);
        T r23 = this.f16679a;
        r23.f16502c = true;
        r23.f16503d.e(null);
        return C1514n.f14137a;
    }
}
