package K;

import G.f0;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x0.C1918g;
import x0.C1927p;

/* renamed from: K.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0279u extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int f3306b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3307c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ L3.c f3308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B.K f3309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f3310f;

    public C0279u(L3.c r12, B.K r22, f0 r32, InterfaceC1690d r42) {
        this.f3308d = r12;
        this.f3309e = r22;
        this.f3310f = r32;
        super(r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        B.K r12 = this.f3309e;
        f0 r22 = this.f3310f;
        C0279u r02 = new C0279u(this.f3308d, r12, r22, r6);
        r02.f3307c = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0279u) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.List] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3306b;
        if (r12 == 0) goto L12;
        if (r12 == 1) goto L11;
        if (r12 == 2) goto L10;
        if (r12 == 3) goto L10;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        K2.h.R(r10);
    L34:
        return C1514n.f14137a;
    L11:
        x0.y r13 = (x0.y) this.f3307c;
        K2.h.R(r10);
    L15:
        C1918g r102 = (C1918g) r10;
        if (AbstractC1693g.I(r102) == false) goto L29;
        if ((r102.f16736c & 33) == 0) goto L29;
        ?? r22 = r102.f16734a;
        int r6 = r22.size();
        int r7 = 0;
    L20:
        if (r7 >= r6) goto L25;
        if (((C1927p) r22.get(r7)).b() == true) goto L29;
        r7 = r7 + 1;
        goto L20
    L25:
        this.f3307c = null;
        this.f3306b = 2;
        B.K r23 = this.f3309e;
        if (AbstractC1693g.k(r13, this.f3308d, r23, r102, this) != r02) goto L34;
        return r02;
    L29:
        if (AbstractC1693g.I(r102) == true) goto L34;
        this.f3307c = null;
        this.f3306b = 3;
        if (AbstractC1693g.l(r13, this.f3310f, r102, this) != r02) goto L34;
        return r02;
    L12:
        K2.h.R(r10);
        r13 = (x0.y) this.f3307c;
        this.f3307c = r13;
        this.f3306b = 1;
        r10 = AbstractC1693g.h(r13, this);
        if (r10 != r02) goto L15;
        return r02;
    }
}
