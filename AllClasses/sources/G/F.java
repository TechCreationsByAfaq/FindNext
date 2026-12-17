package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1911A;

/* loaded from: classes.dex */
public final class F extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2340a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f2341b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f2342c;

    public F(C1911A r12, f0 r22, InterfaceC1690d r32) {
        this.f2341b = r12;
        this.f2342c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new F(this.f2341b, this.f2342c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((F) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2340a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L14:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        this.f2340a = 1;
        Object r62 = L5.F.h(new Z(this.f2341b, this.f2342c, null), this);
        if (r62 == r02) goto L12;
        r62 = r22;
    L12:
        if (r62 != r02) goto L14;
        return r02;
    }
}
