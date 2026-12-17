package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class p0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public S.X f2568a;

    /* renamed from: b, reason: collision with root package name */
    public int f2569b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f2570c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z.j f2572e;

    public p0(S.X r12, boolean r22, z.j r32, InterfaceC1690d r42) {
        this.f2570c = r12;
        this.f2571d = r22;
        this.f2572e = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        boolean r02 = this.f2571d;
        z.j r12 = this.f2572e;
        return new p0(this.f2570c, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((p0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2569b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        S.X r03 = this.f2568a;
        K2.h.R(r52);
    L20:
        S.X r53 = r03;
    L21:
        r53.setValue(null);
    L23:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        r53 = this.f2570c;
        z.l r13 = (z.l) r53.getValue();
        if (r13 == null) goto L23;
        if (this.f2571d == false) goto L13;
        z.i r32 = new z.m(r13);
    L14:
        z.j r14 = this.f2572e;
        if (r14 == null) goto L21;
        this.f2568a = r53;
        this.f2569b = 1;
        if (r14.a(r32, this) != r02) goto L19;
        return r02;
    L19:
        r03 = r53;
        goto L20
    L13:
        r32 = new z.k(r13);
        goto L14
    }
}
