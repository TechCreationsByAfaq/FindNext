package O;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.AbstractC1742A;
import u.AbstractC1751d;
import u.C1750c;
import u.l0;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class l extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4408a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f4409b;

    public l(p r12, InterfaceC1690d r22) {
        this.f4409b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new l(this.f4409b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((l) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4408a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        C1750c r72 = this.f4409b.f4422h;
        Float r13 = new Float(1.0f);
        l0 r32 = AbstractC1751d.o(225, 2, AbstractC1742A.f15599c);
        this.f4408a = 1;
        if (C1750c.b(r72, r13, r32, this) != r02) goto L12;
        return r02;
    }
}
