package O;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class o extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f4415b;

    public o(p r12, InterfaceC1690d r22) {
        this.f4415b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        o r02 = new o(this.f4415b, r42);
        r02.f4414a = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((o) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r42);
        return L5.F.x((L5.D) this.f4414a, null, new n(this.f4415b, null), 3);
    }
}
