package x0;

import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class z extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f16792b;

    public z(C1911A r12, InterfaceC1690d r22) {
        this.f16792b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new z(this.f16792b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((z) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16791a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        C1911A r43 = this.f16792b;
        B5.e r13 = r43.f16708u;
        this.f16791a = 1;
        if (r13.invoke(r43, this) != r02) goto L12;
        return r02;
    }
}
