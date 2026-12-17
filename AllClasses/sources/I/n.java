package I;

import L5.D0;
import L5.InterfaceC0302j0;
import java.util.concurrent.atomic.AtomicReference;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class n extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2892a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f2893b;

    public n(o r12, InterfaceC1690d r22) {
        this.f2893b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        n r02 = new n(this.f2893b, r42);
        r02.f2892a = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((n) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r6);
        L5.D r62 = (L5.D) this.f2892a;
        o r03 = this.f2893b;
        InterfaceC0302j0 r12 = (InterfaceC0302j0) r03.f2894a.getAndSet(null);
        AtomicReference r32 = r03.f2894a;
        D0 r63 = L5.F.x(r62, null, new m(r12, r03, null), 3);
    L4:
        if (r32.compareAndSet(null, r63) == true) goto L5;
        if (r32.get() == null) goto L4;
        boolean r64 = false;
    L10:
        return Boolean.valueOf(r64);
    L5:
        r64 = true;
        goto L10
    }
}
