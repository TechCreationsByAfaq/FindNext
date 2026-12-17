package G;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class q0 extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public int f2579a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ x.T f2580b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f2581c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q5.c f2582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f2583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z.j f2584f;

    public q0(Q5.c r12, S.X r22, z.j r32, InterfaceC1690d r42) {
        this.f2582d = r12;
        this.f2583e = r22;
        this.f2584f = r32;
        super(3, r42);
    }

    @Override // B5.f
    public final Object invoke(Object r6, Object r7, Object r8) {
        long r02 = ((C1243c) r7).f12873a;
        Q5.c r22 = this.f2582d;
        S.X r32 = this.f2583e;
        z.j r42 = this.f2584f;
        q0 r72 = new q0(r22, r32, r42, (InterfaceC1690d) r8);
        r72.f2580b = (x.T) r6;
        r72.f2581c = r02;
        return r72.invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r13) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2579a;
        Q5.c r22 = this.f2582d;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r13);
    L11:
        boolean r132 = ((Boolean) r13).booleanValue();
        z.j r14 = this.f2584f;
        L5.F.x(r22, null, new p0(this.f2583e, r132, r14, null), 3);
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r13);
        x.T r133 = this.f2580b;
        long r8 = this.f2581c;
        L5.F.x(r22, null, new o0(this.f2583e, r8, this.f2584f, null), 3);
        this.f2579a = 1;
        r13 = r133.c(this);
        if (r13 != r02) goto L11;
        return r02;
    }
}
