package K;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1911A;

/* loaded from: classes.dex */
public final class y extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f3323a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3324b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.c f3325c;

    public y(B5.c r12, InterfaceC1690d r22) {
        this.f3325c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        y r02 = new y(this.f3325c, r42);
        r02.f3324b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((y) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3323a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C1911A r62 = (C1911A) this.f3324b;
        C0282x r13 = new C0282x(this.f3325c, null);
        this.f3323a = 1;
        if (r62.u0(r13, this) != r02) goto L12;
        return r02;
    }
}
