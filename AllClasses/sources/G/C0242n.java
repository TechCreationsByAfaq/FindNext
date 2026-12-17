package G;

import B.C0049s;
import S.N0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: G.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0242n extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2546a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f2547b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f2548c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S0.C f2549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K.O f2550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S0.m f2551f;

    public C0242n(W r12, S.X r22, S0.C r32, K.O r42, S0.m r52, InterfaceC1690d r6) {
        this.f2547b = r12;
        this.f2548c = r22;
        this.f2549d = r32;
        this.f2550e = r42;
        this.f2551f = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        K.O r42 = this.f2550e;
        return new C0242n(this.f2547b, this.f2548c, this.f2549d, r42, this.f2551f, r9);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0242n) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2546a;
        W r8 = this.f2547b;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L10;
        K2.h.R(r11);     // Catch: Throwable -> L7
    L15:
        T.g(r8);
        return C1514n.f14137a;
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r11);
        x2.i r112 = new x2.i(new N0(new C0049s(this.f2548c, 1), null));     // Catch: Throwable -> L7
        C0241m r13 = new C0241m(r8, this.f2549d, this.f2550e, this.f2551f, 0);     // Catch: Throwable -> L7
        this.f2546a = 1;     // Catch: Throwable -> L7
        if (r112.k(r13, this) != r02) goto L15;
        return r02;
    L7:
        th = move-exception;
        T.g(r8);
        throw th;
    }
}
