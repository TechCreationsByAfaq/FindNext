package G;

import E0.C0170a0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x.C1860K;
import x.Q0;
import x0.C1911A;

/* loaded from: classes.dex */
public final class r0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2593a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2594b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q5.c f2595c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f2596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z.j f2597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f2598f;

    public r0(Q5.c r12, S.X r22, z.j r32, S.X r42, InterfaceC1690d r52) {
        this.f2595c = r12;
        this.f2596d = r22;
        this.f2597e = r32;
        this.f2598f = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        S.X r42 = this.f2598f;
        r0 r6 = new r0(this.f2595c, this.f2596d, this.f2597e, r42, r9);
        r6.f2594b = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((r0) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f2593a;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L8;
        if (r22 != 1) goto L7;
        K2.h.R(r11);
    L14:
        return r32;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r11);
        C1911A r52 = (C1911A) this.f2594b;
        q0 r6 = new q0(this.f2595c, this.f2596d, this.f2597e, null);
        C0170a0 r7 = new C0170a0(this.f2598f, 1);
        this.f2593a = 1;
        C1860K r112 = Q0.f16482a;
        Object r113 = L5.F.h(new x.A0(r52, r6, r7, new x.T(r52), null), this);
        if (r113 == r12) goto L12;
        r113 = r32;
    L12:
        if (r113 != r12) goto L14;
        return r12;
    }
}
