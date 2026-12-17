package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1911A;

/* loaded from: classes.dex */
public final class I extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2350a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2351b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f2352c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K.O f2353d;

    public I(f0 r12, K.O r22, InterfaceC1690d r32) {
        this.f2352c = r12;
        this.f2353d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        I r02 = new I(this.f2352c, this.f2353d, r52);
        r02.f2351b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((I) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2350a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        C1911A r72 = (C1911A) this.f2351b;
        K.O r32 = this.f2353d;
        H r13 = new H(r72, this.f2352c, r32, null);
        this.f2350a = 1;
        if (L5.F.h(r13, this) != r02) goto L12;
        return r02;
    }
}
