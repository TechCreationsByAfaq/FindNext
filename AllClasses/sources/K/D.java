package K;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1750c;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class D extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f3166a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1750c f3167b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3168c;

    public D(C1750c r12, long r22, InterfaceC1690d r42) {
        this.f3167b = r12;
        this.f3168c = r22;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new D(this.f3167b, this.f3168c, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((D) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3166a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C1243c r62 = new C1243c(this.f3168c);
        u.U r13 = G.f3179d;
        this.f3166a = 1;
        if (C1750c.b(this.f3167b, r62, r13, this) != r02) goto L12;
        return r02;
    }
}
