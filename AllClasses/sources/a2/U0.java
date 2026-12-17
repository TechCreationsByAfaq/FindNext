package a2;

import C.C0102d;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class U0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8065a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0102d f8066b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8067c;

    public U0(C0102d r12, int r22, InterfaceC1690d r32) {
        this.f8066b = r12;
        this.f8067c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new U0(this.f8066b, this.f8067c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((U0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8065a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        u.l0 r53 = W2.f8097b;
        this.f8065a = 1;
        int r13 = this.f8067c;
        if (C.N.g(this.f8066b, r13, r53, this, 2) != r02) goto L12;
        return r02;
    }
}
