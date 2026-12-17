package K;

import B0.InterfaceC0066p;
import G.y0;
import M0.C0327f;
import S0.C0504a;
import S0.InterfaceC0512i;
import a.AbstractC0552a;
import java.util.List;
import k0.C1244d;
import k0.C1246f;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final C0327f f3189a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3190b;

    /* renamed from: c, reason: collision with root package name */
    public final M0.G f3191c;

    /* renamed from: d, reason: collision with root package name */
    public final S0.v f3192d;

    /* renamed from: e, reason: collision with root package name */
    public final V f3193e;

    /* renamed from: f, reason: collision with root package name */
    public long f3194f;
    public final C0327f g;

    /* renamed from: h, reason: collision with root package name */
    public final S0.B f3195h;

    /* renamed from: i, reason: collision with root package name */
    public final y0 f3196i;

    public L(S0.B r52, S0.v r6, y0 r7, V r8) {
        C0327f r02 = r52.f6625a;
        if (r7 == null) goto L5;
        M0.G r12 = r7.f2685a;
    L6:
        long r22 = r52.f6626b;
        this.f3189a = r02;
        this.f3190b = r22;
        this.f3191c = r12;
        this.f3192d = r6;
        this.f3193e = r8;
        this.f3194f = r22;
        this.g = r02;
        this.f3195h = r52;
        this.f3196i = r7;
        return;
    L5:
        r12 = null;
        goto L6
    }

    public final List a(B5.c r6) {
        if (M0.I.b(this.f3194f) == false) goto L9;
        InterfaceC0512i r62 = (InterfaceC0512i) r6.invoke(this);
        if (r62 != null) goto L10;
        return null;
    L10:
        return v0.c.W(r62);
    L9:
        return AbstractC1546l.e0(new InterfaceC0512i[]{new C0504a("", 0), new S0.A(M0.I.e(this.f3194f), M0.I.e(this.f3194f))});
    }

    public final Integer b() {
        M0.G r02 = this.f3191c;
        if (r02 == null) goto L5;
        int r12 = M0.I.d(this.f3194f);
        S0.v r22 = this.f3192d;
        return Integer.valueOf(r22.a(r02.d(r02.e(r22.b(r12)), true)));
    L5:
        return null;
    }

    public final Integer c() {
        M0.G r02 = this.f3191c;
        if (r02 == null) goto L5;
        int r12 = M0.I.e(this.f3194f);
        S0.v r22 = this.f3192d;
        return Integer.valueOf(r22.a(r02.h(r02.e(r22.b(r12)))));
    L5:
        return null;
    }

    public final Integer d() {
        M0.G r02 = this.f3191c;
        if (r02 == null) goto L17;
        int r12 = q();
    L5:
        C0327f r22 = this.f3189a;
        if (r12 >= r22.f3739a.length()) goto L7;
        int r23 = this.g.f3739a.length() - 1;
        if (r12 > r23) goto L12;
        r23 = r12;
    L12:
        long r24 = r02.k(r23);
        int r42 = M0.I.f3713c;
        int r25 = (int) (r24 & 4294967295L);
        if (r25 > r12) goto L15;
        r12 = r12 + 1;
        goto L5
    L15:
        int r03 = this.f3192d.a(r25);
    L21:
        return Integer.valueOf(r03);
    L7:
        r03 = r22.f3739a.length();
        goto L21
    L17:
        return null;
    }

    public final Integer e() {
        M0.G r02 = this.f3191c;
        if (r02 == null) goto L16;
        int r12 = q();
    L5:
        if (r12 <= 0) goto L6;
        int r22 = this.g.f3739a.length() - 1;
        if (r12 > r22) goto L11;
        r22 = r12;
    L11:
        long r23 = r02.k(r22);
        int r42 = M0.I.f3713c;
        int r24 = (int) (r23 >> 32);
        if (r24 < r12) goto L14;
        r12 = r12 - 1;
        goto L5
    L14:
        int r03 = this.f3192d.a(r24);
    L20:
        return Integer.valueOf(r03);
    L6:
        r03 = 0;
        goto L20
    L16:
        return null;
    }

    public final boolean f() {
        M0.G r02 = this.f3191c;
        if (r02 == null) goto L5;
        X0.h r03 = r02.i(q());
    L7:
        if (r03 == X0.h.f7270b) goto L9;
        return true;
    L9:
        return false;
    L5:
        r03 = null;
        goto L7
    }

    public final int g(M0.G r7, int r8) {
        int r02 = q();
        V r12 = this.f3193e;
        if (r12.f3232a != null) goto L5;
        r12.f3232a = Float.valueOf(r7.c(r02).f12875a);
    L5:
        int r03 = r7.e(r02) + r8;
        if (r03 >= 0) goto L9;
        return 0;
    L9:
        M0.n r82 = r7.f3703b;
        if (r03 >= r82.f3766f) goto L12;
        float r22 = r82.b(r03) - 1;
        Float r13 = r12.f3232a;
        kotlin.jvm.internal.l.d(r13);
        float r42 = r13.floatValue();
        if (f() == false) goto L18;
        if (r42 < r7.g(r03)) goto L18;
    L22:
        return r7.d(r03, true);
    L18:
        if (f() == true) goto L24;
        if (r42 <= r7.f(r03)) goto L22;
    L24:
        return this.f3192d.a(r82.e(I2.b.j(r13.floatValue(), r22)));
    L12:
        return this.g.f3739a.length();
    }

    public final int h(y0 r6, int r7) {
        InterfaceC0066p r02 = r6.f2686b;
        if (r02 == null) goto L9;
        InterfaceC0066p r12 = r6.f2687c;
        if (r12 == null) goto L7;
        C1244d r03 = r12.m(r02, true);
    L8:
        if (r03 == null) goto L9;
    L10:
        long r13 = this.f3195h.f6626b;
        int r32 = M0.I.f3713c;
        S0.v r22 = this.f3192d;
        int r14 = r22.b((int) (r13 & 4294967295L));
        M0.G r62 = r6.f2685a;
        C1244d r15 = r62.c(r14);
        return r22.a(r62.f3703b.e(I2.b.j(r15.f12875a, (C1246f.b(AbstractC0552a.r(r03.c(), r03.b())) * r7) + r15.f12876b)));
    L7:
        r03 = null;
    L9:
        r03 = C1244d.f12874e;
        goto L10
    }

    public final void i() {
        C0327f r02 = this.g;
        V r12 = this.f3193e;
        r12.f3232a = null;
        if (r02.f3739a.length() > 0) goto L5;
        return;
    L5:
        if (f() == false) goto L11;
        r12.f3232a = null;
        if (r02.f3739a.length() <= 0) goto L18;
        String r03 = r02.f3739a;
        long r13 = this.f3194f;
        int r32 = M0.I.f3713c;
        int r04 = G.T.p((int) (r13 & 4294967295L), r03);
        if (r04 == (-1)) goto L19;
        p(r04, r04);
        return;
    L19:
        return;
    L18:
        return;
    L11:
        r12.f3232a = null;
        if (r02.f3739a.length() <= 0) goto L21;
        String r05 = r02.f3739a;
        long r14 = this.f3194f;
        int r33 = M0.I.f3713c;
        int r06 = G.T.m((int) (r14 & 4294967295L), r05);
        if (r06 == (-1)) goto L22;
        p(r06, r06);
        return;
    L22:
        return;
    }

    public final void j() {
        this.f3193e.f3232a = null;
        C0327f r02 = this.g;
        if (r02.f3739a.length() <= 0) goto L11;
        int r12 = M0.I.d(this.f3194f);
        String r03 = r02.f3739a;
        int r13 = G.T.n(r03, r12);
        if (r13 == M0.I.d(this.f3194f)) goto L7;
    L9:
        p(r13, r13);
        return;
    L7:
        if (r13 == r03.length()) goto L9;
        r13 = G.T.n(r03, r13 + 1);
        goto L9
    }

    public final void k() {
        this.f3193e.f3232a = null;
        C0327f r02 = this.g;
        if (r02.f3739a.length() <= 0) goto L10;
        int r12 = M0.I.e(this.f3194f);
        String r03 = r02.f3739a;
        int r13 = G.T.o(r03, r12);
        if (r13 != M0.I.e(this.f3194f)) goto L8;
        if (r13 == 0) goto L8;
        r13 = G.T.o(r03, r13 - 1);
    L8:
        p(r13, r13);
        return;
    }

    public final void l() {
        C0327f r02 = this.g;
        V r12 = this.f3193e;
        r12.f3232a = null;
        if (r02.f3739a.length() > 0) goto L5;
        return;
    L5:
        if (f() == false) goto L11;
        r12.f3232a = null;
        if (r02.f3739a.length() <= 0) goto L18;
        String r03 = r02.f3739a;
        long r13 = this.f3194f;
        int r32 = M0.I.f3713c;
        int r04 = G.T.m((int) (r13 & 4294967295L), r03);
        if (r04 == (-1)) goto L19;
        p(r04, r04);
        return;
    L19:
        return;
    L18:
        return;
    L11:
        r12.f3232a = null;
        if (r02.f3739a.length() <= 0) goto L21;
        String r05 = r02.f3739a;
        long r14 = this.f3194f;
        int r33 = M0.I.f3713c;
        int r06 = G.T.p((int) (r14 & 4294967295L), r05);
        if (r06 == (-1)) goto L22;
        p(r06, r06);
        return;
    L22:
        return;
    }

    public final void m() {
        this.f3193e.f3232a = null;
        if (this.g.f3739a.length() <= 0) goto L8;
        Integer r02 = b();
        if (r02 == null) goto L9;
        int r03 = r02.intValue();
        p(r03, r03);
        return;
    L9:
        return;
    }

    public final void n() {
        this.f3193e.f3232a = null;
        if (this.g.f3739a.length() <= 0) goto L8;
        Integer r02 = c();
        if (r02 == null) goto L9;
        int r03 = r02.intValue();
        p(r03, r03);
        return;
    L9:
        return;
    }

    public final void o() {
        if (this.g.f3739a.length() <= 0) goto L6;
        int r02 = M0.I.f3713c;
        this.f3194f = I2.b.p((int) (this.f3190b >> 32), (int) (this.f3194f & 4294967295L));
        return;
    }

    public final void p(int r12, int r22) {
        this.f3194f = I2.b.p(r12, r22);
    }

    public final int q() {
        long r02 = this.f3194f;
        int r22 = M0.I.f3713c;
        S0.v r12 = this.f3192d;
        return r12.b((int) (r02 & 4294967295L));
    }
}
