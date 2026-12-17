package O;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1750c;
import u.l0;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class C extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4355a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f4356b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f4357c;

    public C(D r12, l0 r22, InterfaceC1690d r32) {
        this.f4356b = r12;
        this.f4357c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C(this.f4356b, this.f4357c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4355a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        C1750c r53 = (C1750c) this.f4356b.f4360c;
        Float r13 = new Float(0.0f);
        this.f4355a = 1;
        if (C1750c.b(r53, r13, this.f4357c, this) != r02) goto L12;
        return r02;
    }
}
