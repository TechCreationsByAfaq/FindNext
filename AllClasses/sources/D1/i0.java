package D1;

import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class i0 extends AbstractC1789i implements B5.e {
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new i0(2, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        i0 r13 = (i0) create((InterfaceC0383i) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r22);
        return C1514n.f14137a;
    }
}
