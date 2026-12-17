package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class o0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public Object f2563a;

    /* renamed from: b, reason: collision with root package name */
    public int f2564b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f2565c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f2566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z.j f2567e;

    public o0(S.X r12, long r22, z.j r42, InterfaceC1690d r52) {
        this.f2565c = r12;
        this.f2566d = r22;
        this.f2567e = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        long r22 = this.f2566d;
        z.j r42 = this.f2567e;
        return new o0(this.f2565c, r22, r42, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((o0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2564b;
        z.j r22 = this.f2567e;
        S.X r52 = this.f2565c;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        z.l r03 = (z.l) this.f2563a;
        K2.h.R(r9);
    L25:
        z.l r92 = r03;
    L26:
        r52.setValue(r92);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        S.X r13 = (S.X) this.f2563a;
        K2.h.R(r9);
    L18:
        r13.setValue(null);
    L19:
        r92 = new z.l(this.f2566d);
        if (r22 == null) goto L26;
        this.f2563a = r92;
        this.f2564b = 2;
        if (r22.a(r92, this) != r02) goto L24;
        return r02;
    L24:
        r03 = r92;
        goto L25
    L10:
        K2.h.R(r9);
        z.l r93 = (z.l) r52.getValue();
        if (r93 == null) goto L19;
        z.k r14 = new z.k(r93);
        if (r22 == null) goto L17;
        this.f2563a = r52;
        this.f2564b = 1;
        if (r22.a(r14, this) != r02) goto L17;
        return r02;
    L17:
        r13 = r52;
        goto L18
    }
}
