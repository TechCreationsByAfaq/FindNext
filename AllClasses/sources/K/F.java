package K;

import S.N0;
import S.Q0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1750c;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class F extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f3172a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3173b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q0 f3174c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1750c f3175d;

    public F(Q0 r12, C1750c r22, InterfaceC1690d r32) {
        this.f3174c = r12;
        this.f3175d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        F r02 = new F(this.f3174c, this.f3175d, r52);
        r02.f3173b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((F) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3172a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        L5.D r72 = (L5.D) this.f3173b;
        x2.i r13 = new x2.i(new N0(new B.J(this.f3174c, 23), null));
        E r32 = new E(0, this.f3175d, r72);
        this.f3172a = 1;
        if (r13.k(r32, this) != r02) goto L12;
        return r02;
    }
}
