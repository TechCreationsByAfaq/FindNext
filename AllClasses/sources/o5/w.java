package O5;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class w extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f4755a;

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        w r02 = new w(2, r42);
        r02.f4755a = ((Number) r32).intValue();
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        Integer r13 = Integer.valueOf(((Number) r12).intValue());
        return ((w) create(r13, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r22);
        if (this.f4755a <= 0) goto L5;
        boolean r23 = true;
    L7:
        return Boolean.valueOf(r23);
    L5:
        r23 = false;
        goto L7
    }
}
