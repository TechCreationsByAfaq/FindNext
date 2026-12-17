package v;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1911A;

/* renamed from: v.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1806l extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16035a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16036b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1807m f16037c;

    public C1806l(C1807m r12, InterfaceC1690d r22) {
        this.f16037c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1806l r02 = new C1806l(this.f16037c, r42);
        r02.f16036b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1806l) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16035a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C1911A r62 = (C1911A) this.f16036b;
        C1805k r13 = new C1805k(this.f16037c, null);
        this.f16035a = 1;
        if (AbstractC1816w.c(r62, r13, this) != r02) goto L12;
        return r02;
    }
}
