package G;

import B.C0044m;
import B3.C0091p;
import D0.AbstractC0124f;
import E0.i1;
import I.C0259f;
import android.graphics.Paint;
import c.C0755k;
import d.C0959a;
import d4.AbstractC0984a;
import k0.C1244d;
import k0.C1246f;
import l0.C1284l;
import n0.C1387b;
import o5.C1514n;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2486a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2487b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2488c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2490e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2491f;

    public h0(S0.B r22, C0259f r32, S0.m r42, A.e0 r52, C0248u r6) {
        this.f2486a = 1;
        this.f2487b = r22;
        this.f2488c = r32;
        this.f2489d = r42;
        this.f2490e = r52;
        this.f2491f = r6;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r17) {
        C1514n r12 = C1514n.f14137a;
        i1 r22 = null;
        Object r32 = this.f2488c;
        Object r42 = this.f2487b;
        Object r52 = this.f2489d;
        Object r6 = this.f2490e;
        Object r7 = this.f2491f;
        switch(this.f2486a) {
            case 0: goto L21;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        S.F r13 = (S.F) r17;
        C0755k r53 = (C0755k) r52;
        String r43 = (String) r42;
        C0959a r33 = (C0959a) r32;
        r33.f11011a = r53.c(r43, (AbstractC1693g) r6, new C0091p((S.X) r7, 18));
        return new C0044m(r33, 8);
    L6:
        S.F r14 = (S.F) r17;
        c1.s r34 = (c1.s) r32;
        r34.f9802s.addView(r34, r34.f9803t);
        r34.i((B5.a) r52, (c1.w) r42, (String) r6, (Y0.k) r7);
        return new C0044m(r34, 7);
    L8:
        I.B r8 = (I.B) r17;
        I.x r35 = ((C0259f) r32).f2880a;
        r8.f2846h = (S0.B) r42;
        r8.f2847i = (S0.m) r52;
        r8.f2842c = (A.e0) r6;
        r8.f2843d = (C0248u) r7;
        if (r35 == null) goto L11;
        W r44 = r35.f2908t;
    L12:
        r8.f2844e = r44;
        if (r35 == null) goto L15;
        K.O r45 = r35.f2909u;
    L16:
        r8.f2845f = r45;
        if (r35 == null) goto L19;
        r22 = (i1) AbstractC0124f.i(r35, E0.A0.f1715q);
    L19:
        r8.g = r22;
        return r12;
    L15:
        r45 = null;
        goto L16
    L11:
        r44 = null;
        goto L12
    L21:
        D0.H r82 = (D0.H) r17;
        r82.a();
        float r36 = ((I.o) r32).f2895b.f();
        if (r36 == 0.0f) goto L62;
        int r10 = M0.I.f3713c;
        int r46 = ((S0.v) r52).b((int) (((S0.B) r42).f6626b >> 32));
        y0 r54 = ((W) r6).d();
        if (r54 == null) goto L27;
        C1244d r47 = r54.f2685a.c(r46);
    L28:
        float r55 = r82.t(j0.f2515a);
        float r62 = r55 / 2;
        float r9 = r47.f12875a + r62;
        C1387b r83 = r82.f1091a;
        float r63 = AbstractC0984a.p(AbstractC0984a.s(r9, C1246f.d(r83.f13598b.z()) - r62), r62);
        long r11 = I2.b.j(r63, r47.f12876b);
        long r132 = I2.b.j(r63, r47.f12878d);
        l0.r r102 = r83.f13597a.f13595c;
        O5.K r15 = r83.f();
        l0.U r72 = (l0.U) r7;
        if (r72 == null) goto L32;
        r72.a(r36, r83.f13598b.z(), r15);
    L36:
        if (kotlin.jvm.internal.l.c((C1284l) r15.f4660d, null) == true) goto L39;
        r15.i(null);
    L39:
        if (l0.M.p(r15.f4657a, 3) == true) goto L41;
        r15.g(3);
    L41:
        Paint r37 = (Paint) r15.f4658b;
        if (r37.getStrokeWidth() == r55) goto L46;
        r15.n(r55);
    L46:
        if (r37.getStrokeMiter() == 4.0f) goto L50;
        ((Paint) r15.f4658b).setStrokeMiter(4.0f);
    L50:
        if (l0.M.r(r15.b(), 0) == true) goto L53;
        r15.l(0);
    L53:
        if (l0.M.s(r15.c(), 0) == true) goto L56;
        r15.m(0);
    L56:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L59;
        ((Paint) r15.f4658b).setPathEffect(null);
    L59:
        if (l0.M.q(r37.isFilterBitmap() ? 1 : 0, 1) == true) goto L61;
        r15.j(1);
    L61:
        r102.g(r11, r132, r15);
        goto L62
    L32:
        if ((((Paint) r15.f4658b).getAlpha() / 255.0f) == r36) goto L36;
        r15.f(r36);
        goto L36
    L27:
        r47 = new C1244d(0.0f, 0.0f, 0.0f, 0.0f);
    L62:
        return r12;
    }

    public /* synthetic */ h0(Object r12, Object r22, Object r32, Object r42, Object r52, int r6) {
        this.f2486a = r6;
        this.f2488c = r12;
        this.f2489d = r22;
        this.f2487b = r32;
        this.f2490e = r42;
        this.f2491f = r52;
        super(1);
    }
}
