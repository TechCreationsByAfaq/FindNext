package a2;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class P extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f7933a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P.W0 f7934b;

    public P(P.W0 r12, InterfaceC1690d r22) {
        this.f7934b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new P(this.f7934b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((P) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f7933a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f7933a = 1;
        P.W0 r43 = this.f7934b;
        r43.getClass();
        if (r43.a(new P.U0(), this) != r02) goto L12;
        return r02;
    }
}
