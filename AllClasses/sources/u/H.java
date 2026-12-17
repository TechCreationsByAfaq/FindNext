package u;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class H extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ float f15618a;

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        H r02 = new H(2, r42);
        r02.f15618a = ((Number) r32).floatValue();
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        Float r13 = Float.valueOf(((Number) r12).floatValue());
        return ((H) create(r13, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r22);
        if (this.f15618a <= 0.0f) goto L5;
        boolean r23 = true;
    L7:
        return Boolean.valueOf(r23);
    L5:
        r23 = false;
        goto L7
    }
}
