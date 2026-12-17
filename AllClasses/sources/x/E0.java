package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x0.EnumC1919h;

/* loaded from: classes.dex */
public final class E0 extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int f16403b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16404c;

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        E0 r02 = new E0(r32);
        r02.f16404c = r22;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((E0) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16403b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L11:
        return r42;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        x0.y r43 = (x0.y) this.f16404c;
        this.f16403b = 1;
        r42 = Q0.d(r43, EnumC1919h.f16739b, this);
        if (r42 != r02) goto L11;
        return r02;
    }
}
