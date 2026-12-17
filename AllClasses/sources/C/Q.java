package C;

import A.C0016j;
import A.C0023q;
import S.C0459a0;
import S.C0461b0;
import d4.AbstractC0984a;
import o5.C1514n;
import p5.AbstractC1545k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.InterfaceC1759l;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class Q extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f776a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f777b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0016j f778c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f780e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f781f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1759l f782l;

    public Q(C0016j r12, int r22, y r32, float r42, InterfaceC1759l r52, InterfaceC1690d r6) {
        this.f778c = r12;
        this.f779d = r22;
        this.f780e = r32;
        this.f781f = r42;
        this.f782l = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r9, InterfaceC1690d r10) {
        Q r7 = new Q(this.f778c, this.f779d, this.f780e, this.f781f, this.f782l, r10);
        r7.f777b = r9;
        return r7;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((Q) create((x.U) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r13 = this.f776a;
        if (r13 == 0) goto L8;
        if (r13 != 1) goto L7;
        K2.h.R(r12);
    L48:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r12);
        x.U r122 = (x.U) this.f777b;
        int r32 = this.f779d;
        this.f778c.invoke(r122, new Integer(r32));
        y r14 = this.f780e;
        N r42 = (N) r14.f877b;
        int r6 = 0;
        if (r32 <= r42.f755d) goto L11;
        boolean r52 = true;
    L12:
        int r43 = ((C0112n) AbstractC1545k.A0(r42.k().f705a)).f834a;
        N r15 = (N) r14.f877b;
        int r44 = (r43 - r15.f755d) + 1;
        Object r7 = null;
        if (r52 == true) goto L15;
    L16:
        if (r52 == false) goto L18;
    L34:
        ?? r45 = r15.k().f705a;
        int r53 = r45.size();
    L35:
        if (r6 >= r53) goto L40;
        Object r8 = r45.get(r6);
        if (((C0112n) r8).f834a == r32) goto L38;
        r6 = r6 + 1;
        goto L35
    L38:
        r7 = r8;
    L40:
        C0112n r72 = (C0112n) r7;
        if (r72 != null) goto L43;
        float r33 = r32 - r15.j();
        int r46 = r15.m();
        float r34 = (r33 * (((E) r15.f764o.getValue()).f707c + r46)) - (((C0459a0) r15.f754c.f725e).f() * r15.n());
    L44:
        float r35 = r34 + this.f781f;
        C0023q r47 = new C0023q(6, new kotlin.jvm.internal.u(), r122);
        this.f776a = 1;
        if (AbstractC1751d.d(r35, this.f782l, r47, this, 4) != r02) goto L48;
        return r02;
    L43:
        r34 = r72.f843l;
        goto L44
    L18:
        if (r32 >= r15.f755d) goto L34;
    L20:
        if (Math.abs(r32 - r15.f755d) < 3) goto L34;
        if (r52 == false) goto L25;
        int r48 = r32 - r44;
        int r54 = r15.f755d;
        if (r48 >= r54) goto L28;
    L24:
        r48 = r54;
    L28:
        float r55 = 0 / r15.n();
        G r82 = r15.f754c;
        ((C0461b0) r82.f724d).g(r48);
        B.v r9 = (B.v) r82.g;
        if (r48 == r9.f384b) goto L31;
        r9.f384b = r48;
        int r49 = (r48 / 30) * 30;
        r9.f383a.setValue(AbstractC0984a.X(Math.max(r49 - 100, 0), r49 + 130));
    L31:
        ((C0459a0) r82.f725e).g(r55);
        r82.f726f = null;
        D0.F r410 = (D0.F) r15.f773x.getValue();
        if (r410 == null) goto L34;
        r410.k();
        goto L34
    L25:
        r48 = r44 + r32;
        r54 = r15.f755d;
        if (r48 <= r54) goto L28;
    L15:
        if (r32 > ((C0112n) AbstractC1545k.A0(r15.k().f705a)).f834a) goto L20;
    L11:
        r52 = false;
        goto L12
    }
}
