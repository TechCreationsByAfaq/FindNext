package O;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class m extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4410a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f4411b;

    public m(p r12, InterfaceC1690d r22) {
        this.f4411b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        m r02 = new m(this.f4411b, r42);
        r02.f4410a = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((m) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r52);
        L5.D r53 = (L5.D) this.f4410a;
        p r12 = this.f4411b;
        L5.F.x(r53, null, new j(r12, null), 3);
        L5.F.x(r53, null, new k(r12, null), 3);
        return L5.F.x(r53, null, new l(r12, null), 3);
    }
}
