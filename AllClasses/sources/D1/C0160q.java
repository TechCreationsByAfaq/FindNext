package D1;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: D1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0160q extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1523a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f1524b;

    public C0160q(k0 r12, InterfaceC1690d r22) {
        this.f1524b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0160q r02 = new C0160q(this.f1524b, r42);
        r02.f1523a = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0160q) create((k0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r22);
        k0 r23 = (k0) this.f1523a;
        if ((r23 instanceof C0147d) == true) goto L5;
    L7:
        boolean r24 = false;
    L9:
        return Boolean.valueOf(r24);
    L5:
        if (r23.f1498a > this.f1524b.f1498a) goto L7;
        r24 = true;
        goto L9
    }
}
