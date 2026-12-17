package G;

import k0.C1244d;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: G.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0249v extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2645a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D.c f2646b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S0.B f2647c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W f2648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f2649e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S0.v f2650f;

    public C0249v(D.c r12, S0.B r22, W r32, y0 r42, S0.v r52, InterfaceC1690d r6) {
        this.f2646b = r12;
        this.f2647c = r22;
        this.f2648d = r32;
        this.f2649e = r42;
        this.f2650f = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        y0 r42 = this.f2649e;
        S0.v r52 = this.f2650f;
        return new C0249v(this.f2646b, this.f2647c, this.f2648d, r42, r52, r9);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0249v) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2645a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r8);
    L20:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        e0 r82 = this.f2648d.f2381a;
        M0.G r13 = this.f2649e.f2685a;
        this.f2645a = 1;
        int r42 = this.f2650f.b(M0.I.d(this.f2647c.f6626b));
        if (r42 >= r13.f3702a.f3694a.f3739a.length()) goto L11;
        C1244d r83 = r13.b(r42);
    L14:
        Object r84 = this.f2646b.a(r83, this);
        if (r84 == r02) goto L18;
        r84 = r22;
    L18:
        if (r84 != r02) goto L20;
        return r02;
    L11:
        if (r42 == 0) goto L13;
        r83 = r13.b(r42 - 1);
        goto L14
    L13:
        Y0.b r14 = r82.g;
        R0.d r32 = r82.f2465h;
        r83 = new C1244d(0.0f, 0.0f, 1.0f, (int) (k0.b(r82.f2460b, r14, r32) & 4294967295L));
        goto L14
    }
}
