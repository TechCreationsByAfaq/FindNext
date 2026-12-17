package androidx.lifecycle;

import a2.C0596k1;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class K extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f9347a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9348b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0705v f9349c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0596k1 f9350d;

    public K(C0705v r12, C0596k1 r22, InterfaceC1690d r32) {
        this.f9349c = r12;
        this.f9350d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C0596k1 r12 = this.f9350d;
        K r02 = new K(this.f9349c, r12, r52);
        r02.f9348b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((K) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f9347a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r8);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        L5.D r82 = (L5.D) this.f9348b;
        S5.e r13 = L5.P.f3565a;
        M5.d r14 = Q5.m.f5990a.f4068d;
        C0596k1 r42 = this.f9350d;
        J r32 = new J(this.f9349c, r82, r42, null);
        this.f9347a = 1;
        if (L5.F.G(r14, r32, this) != r02) goto L12;
        return r02;
    }
}
