package S;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: S.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0485n0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6477a;

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0485n0 r02 = new C0485n0(2, r42);
        r02.f6477a = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0485n0) create((EnumC0483m0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r22);
        if (((EnumC0483m0) this.f6477a) != EnumC0483m0.f6464a) goto L5;
        boolean r23 = true;
    L7:
        return Boolean.valueOf(r23);
    L5:
        r23 = false;
        goto L7
    }
}
