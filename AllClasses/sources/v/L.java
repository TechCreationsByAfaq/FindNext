package v;

import a.AbstractC0552a;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class L extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f15931a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M f15932b;

    public L(M r12, InterfaceC1690d r22) {
        this.f15932b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new L(this.f15932b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((L) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15931a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f15931a = 1;
        if (AbstractC0552a.U(this.f15932b, null, this) != r02) goto L12;
        return r02;
    }
}
