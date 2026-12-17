package v;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: v.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1801g extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1790A f16003a;

    public C1801g(C1790A r12, InterfaceC1690d r22) {
        this.f16003a = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new C1801g(this.f16003a, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C1801g r13 = (C1801g) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r6);
        C1790A r62 = this.f16003a;
        if (r62.f15888F != null) goto L9;
        z.g r03 = new z.g();
        z.j r12 = r62.f15894u;
        if (r12 == null) goto L7;
        L5.F.x(r62.i0(), null, new C1795a(r12, r03, null), 3);
    L7:
        r62.f15888F = r03;
    L9:
        return C1514n.f14137a;
    }
}
