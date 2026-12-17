package S;

import D0.C0139v;
import java.util.ArrayList;
import java.util.HashMap;
import p5.AbstractC1544j;
import p5.AbstractC1545k;
import r.C1609r;

/* loaded from: classes.dex */
public final class A0 {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f6294a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f6295b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f6296c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f6297d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f6298e;

    /* renamed from: f, reason: collision with root package name */
    public C1609r f6299f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f6300h;

    /* renamed from: i, reason: collision with root package name */
    public int f6301i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f6302k;

    /* renamed from: l, reason: collision with root package name */
    public int f6303l;

    /* renamed from: m, reason: collision with root package name */
    public int f6304m;

    /* renamed from: n, reason: collision with root package name */
    public int f6305n;

    /* renamed from: o, reason: collision with root package name */
    public int f6306o;

    /* renamed from: p, reason: collision with root package name */
    public final C0139v f6307p;

    /* renamed from: q, reason: collision with root package name */
    public final C0139v f6308q;

    /* renamed from: r, reason: collision with root package name */
    public final C0139v f6309r;

    /* renamed from: s, reason: collision with root package name */
    public C1609r f6310s;

    /* renamed from: t, reason: collision with root package name */
    public int f6311t;

    /* renamed from: u, reason: collision with root package name */
    public int f6312u;

    /* renamed from: v, reason: collision with root package name */
    public int f6313v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6314w;

    /* renamed from: x, reason: collision with root package name */
    public x2.i f6315x;

    public A0(y0 r42) {
        this.f6294a = r42;
        int[] r02 = r42.f6610a;
        this.f6295b = r02;
        Object[] r12 = r42.f6612c;
        this.f6296c = r12;
        this.f6297d = r42.f6617m;
        this.f6298e = r42.f6618n;
        this.f6299f = r42.f6619o;
        int r22 = r42.f6611b;
        this.g = r22;
        this.f6300h = (r02.length / 5) - r22;
        int r43 = r42.f6613d;
        this.f6302k = r43;
        this.f6303l = r12.length - r43;
        this.f6304m = r22;
        this.f6307p = new C0139v(1, false);
        this.f6308q = new C0139v(1, false);
        this.f6309r = new C0139v(1, false);
        this.f6312u = r22;
        this.f6313v = -1;
    }

    public static int h(int r02, int r12, int r22, int r32) {
        if (r02 > r12) goto L4;
        return r02;
    L4:
        return -(((r32 - r22) - r02) + 1);
    }

    public final boolean A() {
        if (this.f6305n != 0) goto L17;
        int r02 = this.f6311t;
        int r12 = this.f6301i;
        int r22 = f(this.f6295b, p(r02));
        int r32 = p(this.f6311t);
        int r52 = C0464d.l(this.f6295b, r32) + this.f6311t;
        this.f6311t = r52;
        this.f6301i = f(this.f6295b, p(r52));
        if (C0464d.o(this.f6295b, r32) == false) goto L7;
        int r33 = 1;
    L8:
        G(this.f6313v);
        x2.i r42 = this.f6315x;
        if (r42 == null) goto L15;
    L10:
        ArrayList r53 = (ArrayList) r42.f16851b;
        if (r53.isEmpty() == true) goto L15;
        if (((Number) AbstractC1545k.u0(r53)).intValue() < r02) goto L15;
        r42.H();
    L15:
        boolean r43 = B(r02, this.f6311t - r02);
        C(r22, this.f6301i - r22, r02 - 1);
        this.f6311t = r02;
        this.f6301i = r12;
        this.f6306o -= r33;
        return r43;
    L7:
        r33 = C0464d.q(this.f6295b, r32);
        goto L8
    L17:
        C0464d.x("Cannot remove group while inserting");
        throw null;
    }

    public final boolean B(int r9, int r10) {
        boolean r02 = false;
        if (r10 <= 0) goto L36;
        ArrayList r12 = this.f6297d;
        u(r9);
        if (r12.isEmpty() == true) goto L25;
        HashMap r13 = this.f6298e;
        int r32 = r9 + r10;
        int r22 = C0464d.p(r32, m() - this.f6300h, this.f6297d);
        if (r22 < this.f6297d.size()) goto L9;
        r22 = r22 - 1;
    L9:
        int r42 = r22 + 1;
        int r52 = 0;
    L10:
        if (r22 < 0) goto L21;
        C0462c r6 = (C0462c) this.f6297d.get(r22);
        int r7 = c(r6);
        if (r7 < r9) goto L21;
        if (r7 >= r32) goto L20;
        r6.f6411a = Integer.MIN_VALUE;
        if (r13 == null) goto L17;
        J r43 = (J) r13.remove(r6);
    L17:
        if (r52 != 0) goto L19;
        r52 = r22 + 1;
    L19:
        r42 = r22;
    L20:
        r22 = r22 - 1;
    L21:
        if (r42 >= r52) goto L23;
        r02 = true;
    L23:
        if (r02 == false) goto L25;
        this.f6297d.subList(r42, r52).clear();
    L25:
        this.g = r9;
        this.f6300h += r10;
        int r14 = this.f6304m;
        if (r14 <= r9) goto L28;
        this.f6304m = Math.max(r9, r14 - r10);
    L28:
        int r92 = this.f6312u;
        if (r92 < this.g) goto L31;
        this.f6312u = r92 - r10;
    L31:
        int r93 = this.f6313v;
        if (r93 < 0) goto L36;
        if (C0464d.j(this.f6295b, p(r93)) == false) goto L36;
        L(r93);
    L36:
        return r02;
    }

    public final void C(int r32, int r42, int r52) {
        if (r42 <= 0) goto L7;
        int r02 = this.f6303l;
        int r12 = r32 + r42;
        v(r12, r52);
        this.f6302k = r32;
        this.f6303l = r02 + r42;
        AbstractC1544j.c0(this.f6296c, r32, r12);
        int r53 = this.j;
        if (r53 < r32) goto L8;
        this.j = r53 - r42;
        return;
    L8:
        return;
    }

    public final void D() {
        int r02 = this.f6312u;
        this.f6311t = r02;
        this.f6301i = f(this.f6295b, p(r02));
    }

    public final int E(int[] r22, int r32) {
        if (r32 >= m()) goto L9;
        int r23 = C0464d.t(r22, r32);
        int r33 = this.f6303l;
        int r02 = this.f6296c.length;
        if (r23 < 0) goto L8;
        return r23;
    L8:
        return ((r02 - r33) + r23) + 1;
    L9:
        return this.f6296c.length - this.f6303l;
    }

    public final int F(int r42, int r52) {
        int r02 = E(this.f6295b, p(r42));
        int r12 = f(this.f6295b, p(r42 + 1));
        int r22 = r02 + r52;
        if (r22 < r02) goto L6;
        if (r22 >= r12) goto L6;
        boolean r03 = true;
    L7:
        if (r03 == false) goto L9;
        return r22;
    L9:
        C0464d.x("Write to an invalid slot index " + r52 + " for group " + r42);
        throw null;
    L6:
        r03 = false;
        goto L7
    }

    public final J G(int r32) {
        HashMap r02 = this.f6298e;
        if (r02 == null) goto L8;
        C0462c r33 = J(r32);
        if (r33 != null) goto L7;
        return null;
    L7:
        return (J) r02.get(r33);
    L8:
        return null;
    }

    public final void H() {
        if (this.f6305n != 0) goto L6;
        Q r02 = C0480l.f6456a;
        I(0, r02, r02, false);
        return;
    L6:
        C0464d.x("Key must be supplied when inserting");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(int r17, Object r18, Object r19, boolean r20) {
        int r32 = this.f6313v;
        if (this.f6305n <= 0) goto L5;
        Object[] r42 = true;
    L6:
        this.f6309r.c(this.f6306o);
        Q r7 = C0480l.f6456a;
        if (r42 == false) goto L44;
        int r43 = this.f6311t;
        int r8 = f(this.f6295b, p(r43));
        r(1);
        this.f6301i = r8;
        this.j = r8;
        int r9 = p(r43);
        if (r18 == r7) goto L11;
        int r10 = 1;
    L12:
        if (r20 == true) goto L15;
        if (r19 == r7) goto L15;
        int r72 = 1;
    L16:
        int r82 = h(r8, this.f6302k, this.f6303l, this.f6296c.length);
        if (r82 >= 0) goto L19;
    L21:
        int[] r6 = this.f6295b;
        int r11 = this.f6313v;
        if (r20 == false) goto L24;
        int r12 = 1073741824;
    L25:
        if (r10 == 0) goto L27;
        int r13 = 536870912;
    L28:
        if (r72 == 0) goto L30;
        int r14 = 268435456;
    L31:
        int r92 = r9 * 5;
        r6[r92] = r17;
        r6[r92 + 1] = (r12 | r13) | r14;
        r6[r92 + 2] = r11;
        r6[r92 + 3] = 0;
        r6[r92 + 4] = r82;
        int r62 = ((r20 ? 1 : 0) + r10) + r72;
        if (r62 <= 0) goto L41;
        s(r62, r43);
        Object[] r63 = this.f6296c;
        int r83 = this.f6301i;
        if (r20 == false) goto L36;
        r63[r83] = r19;
        r83 = r83 + 1;
    L36:
        if (r10 == 0) goto L38;
        r63[r83] = r18;
        r83 = r83 + 1;
    L38:
        if (r72 == 0) goto L40;
        r63[r83] = r19;
        r83 = r83 + 1;
    L40:
        this.f6301i = r83;
    L41:
        this.f6306o = 0;
        int r15 = r43 + 1;
        this.f6313v = r43;
        this.f6311t = r15;
        if (r32 < 0) goto L50;
        G(r32);
    L50:
        this.f6312u = r15;
        return;
    L30:
        r14 = 0;
        goto L31
    L27:
        r13 = 0;
        goto L28
    L24:
        r12 = 0;
        goto L25
    L19:
        if (this.f6304m >= r43) goto L21;
        r82 = -(((this.f6296c.length - this.f6303l) - r82) + 1);
    L15:
        r72 = 0;
        goto L16
    L11:
        r10 = 0;
        goto L12
    L44:
        this.f6307p.c(r32);
        this.f6308q.c((m() - this.f6300h) - this.f6312u);
        int r16 = this.f6311t;
        int r33 = p(r16);
        if (kotlin.jvm.internal.l.c(r19, r7) == true) goto L49;
        if (r20 == false) goto L48;
        M(this.f6311t, r19);
        goto L49
    L48:
        K(r19);
    L49:
        this.f6301i = E(this.f6295b, r33);
        this.j = f(this.f6295b, p(this.f6311t + 1));
        this.f6306o = C0464d.q(this.f6295b, r33);
        this.f6313v = r16;
        this.f6311t = r16 + 1;
        r15 = r16 + this.f6295b[(r33 * 5) + 3];
        goto L50
    L5:
        r42 = false;
        goto L6
    }

    public final C0462c J(int r42) {
        if (r42 >= 0) goto L5;
        return null;
    L5:
        if (r42 >= n()) goto L11;
        ArrayList r12 = this.f6297d;
        int r43 = C0464d.S(r42, n(), r12);
        if (r43 >= 0) goto L9;
        return null;
    L9:
        return (C0462c) r12.get(r43);
    L11:
        return null;
    }

    public final void K(Object r52) {
        int r02 = p(this.f6311t);
        if (C0464d.m(this.f6295b, r02) == false) goto L6;
        Object[] r12 = this.f6296c;
        int[] r22 = this.f6295b;
        int r32 = f(r22, r02);
        r12[g(C0464d.z(r22[(r02 * 5) + 1] >> 29) + r32)] = r52;
        return;
    L6:
        C0464d.x("Updating the data of a group that was not created with a data slot");
        throw null;
    }

    public final void L(int r32) {
        if (r32 < 0) goto L8;
        x2.i r02 = this.f6315x;
        if (r02 != null) goto L6;
        r02 = new x2.i(8);
        this.f6315x = r02;
    L6:
        r02.v(r32);
        return;
    }

    public final void M(int r42, Object r52) {
        int r02 = p(r42);
        int[] r12 = this.f6295b;
        if (r02 < r12.length) goto L5;
    L7:
        boolean r13 = false;
    L8:
        if (r13 == false) goto L11;
        this.f6296c[g(f(this.f6295b, r02))] = r52;
        return;
    L11:
        C0464d.x("Updating the node of a group at " + r42 + " that was not created with as a node group");
        throw null;
    L5:
        if (C0464d.o(r12, r02) == false) goto L7;
        r13 = true;
        goto L8
    }

    public final void a(int r52) {
        boolean r02 = false;
        if (r52 < 0) goto L5;
        boolean r22 = true;
    L7:
        if (r22 == true) goto L9;
        C0464d.x("Cannot seek backwards");
        throw null;
    L9:
        if (this.f6305n > 0) goto L11;
        boolean r23 = true;
    L12:
        if (r23 == false) goto L25;
        if (r52 != 0) goto L15;
        return;
    L15:
        int r24 = this.f6311t + r52;
        if (r24 >= this.f6313v) goto L18;
    L20:
        if (r02 == false) goto L23;
        this.f6311t = r24;
        int r53 = f(this.f6295b, p(r24));
        this.f6301i = r53;
        this.j = r53;
        return;
    L23:
        C0464d.x("Cannot seek outside the current group (" + this.f6313v + '-' + this.f6312u + ')');
        throw null;
    L18:
        if (r24 > this.f6312u) goto L20;
        r02 = true;
        goto L20
    L25:
        C0464d.V("Cannot call seek() while inserting");
        throw null;
    L11:
        r23 = false;
        goto L12
    L5:
        r22 = false;
        goto L7
    }

    public final C0462c b(int r52) {
        ArrayList r02 = this.f6297d;
        int r12 = C0464d.S(r52, n(), r02);
        if (r12 >= 0) goto L10;
        if (r52 <= this.g) goto L8;
        r52 = -(n() - r52);
    L8:
        C0462c r22 = new C0462c(r52);
        r02.add(-(r12 + 1), r22);
        return r22;
    L10:
        return (C0462c) r02.get(r12);
    }

    public final int c(C0462c r22) {
        int r23 = r22.f6411a;
        if (r23 < 0) goto L5;
        return r23;
    L5:
        return r23 + n();
    }

    public final void d() {
        int r02 = this.f6305n;
        this.f6305n = r02 + 1;
        if (r02 != 0) goto L6;
        int r03 = (m() - this.f6300h) - this.f6312u;
        this.f6308q.c(r03);
        return;
    }

    public final void e(boolean r9) {
        this.f6314w = true;
        if (r9 == true) goto L5;
    L7:
        int[] r92 = this.f6295b;
        int r02 = this.g;
        Object[] r12 = this.f6296c;
        int r22 = this.f6302k;
        ArrayList r32 = this.f6297d;
        HashMap r42 = this.f6298e;
        C1609r r52 = this.f6299f;
        y0 r6 = this.f6294a;
        r6.getClass();
        if (r6.f6615f == false) goto L11;
        r6.f6615f = false;
        r6.f6610a = r92;
        r6.f6611b = r02;
        r6.f6612c = r12;
        r6.f6613d = r22;
        r6.f6617m = r32;
        r6.f6618n = r42;
        r6.f6619o = r52;
        return;
    L11:
        C0464d.U("Unexpected writer close()");
        throw null;
    L5:
        if (this.f6307p.f1321b != 0) goto L7;
        u(n());
        v(this.f6296c.length - this.f6303l, this.g);
        int r93 = this.f6302k;
        int r03 = this.f6303l + r93;
        AbstractC1544j.c0(this.f6296c, r93, r03);
        z();
        goto L7
    }

    public final int f(int[] r22, int r32) {
        if (r32 >= m()) goto L9;
        int r23 = C0464d.k(r22, r32);
        int r33 = this.f6303l;
        int r02 = this.f6296c.length;
        if (r23 < 0) goto L8;
        return r23;
    L8:
        return ((r02 - r33) + r23) + 1;
    L9:
        return this.f6296c.length - this.f6303l;
    }

    public final int g(int r22) {
        if (r22 >= this.f6302k) goto L6;
        return r22;
    L6:
        return r22 + this.f6303l;
    }

    public final void i() {
        int r22 = 0;
        if (this.f6305n <= 0) goto L5;
        boolean r02 = true;
    L6:
        int r32 = this.f6311t;
        int r42 = this.f6312u;
        int r52 = this.f6313v;
        int r6 = p(r52);
        int r7 = this.f6306o;
        int r8 = r32 - r52;
        boolean r9 = C0464d.o(this.f6295b, r6);
        C0139v r10 = this.f6309r;
        if (r02 == false) goto L27;
        C1609r r03 = this.f6310s;
        if (r03 == null) goto L16;
        r.x r33 = (r.x) r03.f(r52);
        if (r33 == null) goto L16;
        Object[] r43 = r33.f15083a;
        int r34 = r33.f15084b;
        int r11 = 0;
    L13:
        if (r11 >= r34) goto L15;
        y(r43[r11]);
        r11 = r11 + 1;
        goto L13
    L15:
        r.x r04 = (r.x) r03.h(r52);
    L16:
        C0464d.u(r6, r8, this.f6295b);
        C0464d.v(r6, r7, this.f6295b);
        int r05 = r10.b();
        if (r9 == false) goto L19;
        r7 = 1;
    L19:
        this.f6306o = r05 + r7;
        int r06 = x(this.f6295b, r52);
        this.f6313v = r06;
        if (r06 >= 0) goto L22;
        int r07 = n();
    L23:
        if (r07 < 0) goto L26;
        r22 = f(this.f6295b, r07);
    L26:
        this.f6301i = r22;
        this.j = r22;
        return;
    L22:
        r07 = p(r06 + 1);
        goto L23
    L27:
        if (r32 != r42) goto L55;
        int[] r08 = this.f6295b;
        int r12 = r08[(r6 * 5) + 3];
        int r09 = C0464d.q(r08, r6);
        C0464d.u(r6, r8, this.f6295b);
        C0464d.v(r6, r7, this.f6295b);
        int r35 = this.f6307p.b();
        this.f6312u = (m() - this.f6300h) - this.f6308q.b();
        this.f6313v = r35;
        int r44 = x(this.f6295b, r52);
        int r53 = r10.b();
        this.f6306o = r53;
        if (r44 != r35) goto L34;
        if (r9 == true) goto L33;
        r22 = r7 - r09;
    L33:
        this.f6306o = r53 + r22;
        return;
    L34:
        int r82 = r8 - r12;
        if (r9 == false) goto L37;
        int r72 = 0;
    L38:
        if (r82 != 0) goto L40;
        if (r72 != 0) goto L40;
    L53:
        this.f6306o += r72;
        return;
    L40:
        if (r44 == 0) goto L53;
        if (r44 == r35) goto L53;
        if (r72 != 0) goto L44;
        if (r82 == 0) goto L53;
    L44:
        int r010 = p(r44);
        if (r82 == 0) goto L47;
        int[] r13 = this.f6295b;
        C0464d.u(r010, r13[(r010 * 5) + 3] + r82, r13);
    L47:
        if (r72 == 0) goto L50;
        int[] r14 = this.f6295b;
        C0464d.v(r010, C0464d.q(r14, r010) + r72, r14);
    L50:
        if (C0464d.o(this.f6295b, r010) == false) goto L52;
        r72 = 0;
    L52:
        r44 = x(this.f6295b, r44);
        goto L40
    L37:
        r72 = r7 - r09;
        goto L38
    L55:
        C0464d.x("Expected to be at the end of a group");
        throw null;
    L5:
        r02 = false;
        goto L6
    }

    public final void j() {
        int r02 = this.f6305n;
        if (r02 <= 0) goto L5;
        boolean r12 = true;
    L7:
        if (r12 == false) goto L16;
        int r03 = r02 - 1;
        this.f6305n = r03;
        if (r03 == 0) goto L11;
        return;
    L11:
        if (this.f6309r.f1321b != this.f6307p.f1321b) goto L13;
        this.f6312u = (m() - this.f6300h) - this.f6308q.b();
        return;
    L13:
        C0464d.x("startGroup/endGroup mismatch while inserting");
        throw null;
    L16:
        C0464d.V("Unbalanced begin/end insert");
        throw null;
    L5:
        r12 = false;
        goto L7
    }

    public final void k(int r6) {
        boolean r12 = false;
        if (this.f6305n > 0) goto L5;
        boolean r02 = true;
    L7:
        if (r02 == false) goto L19;
        int r03 = this.f6313v;
        if (r03 == r6) goto L18;
        if (r6 >= r03) goto L12;
    L14:
        if (r12 == false) goto L16;
        int r04 = this.f6311t;
        int r13 = this.f6301i;
        int r22 = this.j;
        this.f6311t = r6;
        H();
        this.f6311t = r04;
        this.f6301i = r13;
        this.j = r22;
        return;
    L16:
        C0464d.x("Started group at " + r6 + " must be a subgroup of the group at " + r03);
        throw null;
    L12:
        if (r6 >= this.f6312u) goto L14;
        r12 = true;
        goto L14
    L18:
        return;
    L19:
        C0464d.x("Cannot call ensureStarted() while inserting");
        throw null;
    L5:
        r02 = false;
        goto L7
    }

    public final void l(int r32, int r42, int r52) {
        if (r32 < this.g) goto L6;
        r32 = -((n() - r32) + 2);
    L6:
        if (r52 >= r42) goto L8;
        this.f6295b[(p(r52) * 5) + 2] = r32;
        int r02 = this.f6295b[(p(r52) * 5) + 3] + r52;
        l(r52, r02, r52 + 1);
        r52 = r02;
        goto L6
    }

    public final int m() {
        return this.f6295b.length / 5;
    }

    public final int n() {
        return m() - this.f6300h;
    }

    public final int o() {
        return this.f6296c.length - this.f6303l;
    }

    public final int p(int r22) {
        if (r22 >= this.g) goto L6;
        return r22;
    L6:
        return r22 + this.f6300h;
    }

    public final int q(int r22) {
        return C0464d.l(this.f6295b, p(r22));
    }

    public final void r(int r12) {
        if (r12 <= 0) goto L25;
        int r02 = this.f6311t;
        u(r02);
        int r13 = this.g;
        int r22 = this.f6300h;
        int[] r32 = this.f6295b;
        int r42 = r32.length / 5;
        int r52 = r42 - r22;
        int r6 = 0;
        if (r22 >= r12) goto L6;
        int r7 = Math.max(Math.max(r42 * 2, r52 + r12), 32);
        int[] r8 = new int[r7 * 5];
        int r72 = r7 - r52;
        AbstractC1544j.V(0, 0, r13 * 5, r32, r8);
        AbstractC1544j.V((r13 + r72) * 5, (r22 + r13) * 5, r42 * 5, r32, r8);
        this.f6295b = r8;
        r22 = r72;
    L6:
        int r33 = this.f6312u;
        if (r33 < r13) goto L9;
        this.f6312u = r33 + r12;
    L9:
        int r34 = r13 + r12;
        this.g = r34;
        this.f6300h = r22 - r12;
        if (r52 <= 0) goto L12;
        int r03 = f(this.f6295b, p(r02 + r12));
    L14:
        if (this.f6304m < r13) goto L17;
        r6 = this.f6302k;
    L17:
        int r04 = h(r03, r6, this.f6303l, this.f6296c.length);
        int r23 = r13;
    L18:
        if (r23 >= r34) goto L20;
        this.f6295b[(r23 * 5) + 4] = r04;
        r23 = r23 + 1;
        goto L18
    L20:
        int r05 = this.f6304m;
        if (r05 < r13) goto L26;
        this.f6304m = r05 + r12;
        return;
    L26:
        return;
    L12:
        r03 = 0;
        goto L14
    }

    public final void s(int r10, int r11) {
        if (r10 <= 0) goto L15;
        v(this.f6301i, r11);
        int r112 = this.f6302k;
        int r02 = this.f6303l;
        if (r02 >= r10) goto L9;
        Object[] r12 = this.f6296c;
        int r22 = r12.length;
        int r32 = r22 - r02;
        int r42 = Math.max(Math.max(r22 * 2, r32 + r10), 32);
        Object[] r52 = new Object[r42];
        int r7 = 0;
    L6:
        if (r7 >= r42) goto L8;
        r52[r7] = null;
        r7 = r7 + 1;
        goto L6
    L8:
        int r43 = r42 - r32;
        AbstractC1544j.Y(r12, 0, r52, 0, r112);
        AbstractC1544j.Y(r12, r112 + r43, r52, r02 + r112, r22);
        this.f6296c = r52;
        r02 = r43;
    L9:
        int r13 = this.j;
        if (r13 < r112) goto L12;
        this.j = r13 + r10;
    L12:
        this.f6302k = r112 + r10;
        this.f6303l = r02 - r10;
        return;
    }

    public final void t(y0 r16, int r17) {
        if (this.f6305n <= 0) goto L5;
        boolean r12 = true;
    L6:
        C0464d.R(r12);
        if (r17 == 0) goto L9;
    L16:
        A0 r10 = r16.l();
        C0464d.J(r10, r17, this, true, true, false);     // Catch: Throwable -> L20
        r10.e(true);
        return;
    L20:
        th = move-exception;
        r10.e(false);
        throw th;
    L9:
        if (this.f6311t != 0) goto L16;
        if (this.f6294a.f6611b != 0) goto L16;
        int[] r13 = r16.f6610a;
        int r22 = r13[(r17 * 5) + 3];
        int r32 = r16.f6611b;
        if (r22 != r32) goto L16;
        int[] r23 = this.f6295b;
        Object[] r42 = this.f6296c;
        ArrayList r52 = this.f6297d;
        HashMap r6 = this.f6298e;
        C1609r r9 = this.f6299f;
        Object[] r102 = r16.f6612c;
        int r11 = r16.f6613d;
        HashMap r122 = r16.f6618n;
        C1609r r132 = r16.f6619o;
        this.f6295b = r13;
        this.f6296c = r102;
        this.f6297d = r16.f6617m;
        this.g = r32;
        this.f6300h = (r13.length / 5) - r32;
        this.f6302k = r11;
        this.f6303l = r102.length - r11;
        this.f6304m = r32;
        this.f6298e = r122;
        this.f6299f = r132;
        r16.f6610a = r23;
        r16.f6611b = 0;
        r16.f6612c = r42;
        r16.f6613d = 0;
        r16.f6617m = r52;
        r16.f6618n = r6;
        r16.f6619o = r9;
        return;
    L5:
        r12 = false;
        goto L6
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f6311t + " end=" + this.f6312u + " size = " + n() + " gap=" + this.g + '-' + (this.g + this.f6300h) + ')';
    }

    public final void u(int r9) {
        int r02 = this.f6300h;
        int r12 = this.g;
        if (r12 != r9) goto L5;
    L47:
        this.g = r9;
        return;
    L5:
        if (this.f6297d.isEmpty() == true) goto L22;
        int r22 = this.f6300h;
        int r32 = m() - r22;
        if (r12 >= r9) goto L16;
        int r23 = C0464d.p(r12, r32, this.f6297d);
    L10:
        if (r23 >= this.f6297d.size()) goto L22;
        C0462c r42 = (C0462c) this.f6297d.get(r23);
        int r52 = r42.f6411a;
        if (r52 >= 0) goto L22;
        int r53 = r52 + r32;
        if (r53 >= r9) goto L22;
        r42.f6411a = r53;
        r23 = r23 + 1;
        goto L10
    L16:
        int r24 = C0464d.p(r9, r32, this.f6297d);
    L18:
        if (r24 >= this.f6297d.size()) goto L22;
        C0462c r43 = (C0462c) this.f6297d.get(r24);
        int r54 = r43.f6411a;
        if (r54 < 0) goto L22;
        r43.f6411a = -(r32 - r54);
        r24 = r24 + 1;
    L22:
        if (r02 <= 0) goto L27;
        int[] r25 = this.f6295b;
        int r33 = r9 * 5;
        int r44 = r02 * 5;
        int r55 = r12 * 5;
        if (r9 >= r12) goto L26;
        AbstractC1544j.V(r44 + r33, r33, r55, r25, r25);
        goto L27
    L26:
        AbstractC1544j.V(r55, r55 + r44, r33 + r44, r25, r25);
    L27:
        if (r9 >= r12) goto L29;
        r12 = r9 + r02;
    L29:
        int r26 = m();
        if (r12 >= r26) goto L32;
        boolean r34 = true;
    L33:
        C0464d.R(r34);
    L34:
        if (r12 >= r26) goto L47;
        int r45 = (r12 * 5) + 2;
        int r35 = this.f6295b[r45];
        if (r35 <= (-2)) goto L38;
        int r6 = r35;
    L39:
        if (r6 < r9) goto L42;
        r6 = -((n() - r6) - (-2));
    L42:
        if (r6 == r35) goto L44;
        this.f6295b[r45] = r6;
    L44:
        r12 = r12 + 1;
        if (r12 != r9) goto L34;
        r12 = r12 + r02;
        goto L34
    L38:
        r6 = (n() + r35) - (-2);
        goto L39
    L32:
        r34 = false;
        goto L33
    }

    public final void v(int r9, int r10) {
        int r02 = this.f6303l;
        int r12 = this.f6302k;
        int r22 = this.f6304m;
        if (r12 == r9) goto L8;
        Object[] r32 = this.f6296c;
        if (r9 >= r12) goto L7;
        AbstractC1544j.Y(r32, r9 + r02, r32, r9, r12);
        goto L8
    L7:
        AbstractC1544j.Y(r32, r12, r32, r12 + r02, r9 + r02);
    L8:
        int r102 = Math.min(r10 + 1, n());
        if (r22 == r102) goto L31;
        int r13 = this.f6296c.length - r02;
        if (r102 >= r22) goto L21;
        int r33 = p(r102);
        int r23 = p(r22);
        int r42 = this.g;
    L13:
        if (r33 >= r23) goto L30;
        int[] r52 = this.f6295b;
        int r6 = (r33 * 5) + 4;
        int r7 = r52[r6];
        if (r7 < 0) goto L19;
        r52[r6] = -((r13 - r7) + 1);
        r33 = r33 + 1;
        if (r33 != r42) goto L13;
        r33 = r33 + this.f6300h;
        goto L13
    L19:
        C0464d.x("Unexpected anchor value, expected a positive anchor");
        throw null;
    L30:
        this.f6304m = r102;
        goto L31
    L21:
        int r24 = p(r22);
        int r34 = p(r102);
    L22:
        if (r24 >= r34) goto L30;
        int[] r43 = this.f6295b;
        int r53 = (r24 * 5) + 4;
        int r62 = r43[r53];
        if (r62 >= 0) goto L28;
        r43[r53] = (r62 + r13) + 1;
        r24 = r24 + 1;
        if (r24 != this.g) goto L22;
        r24 = r24 + this.f6300h;
        goto L22
    L28:
        C0464d.x("Unexpected anchor value, expected a negative anchor");
        throw null;
    L31:
        this.f6302k = r9;
    }

    public final Object w(int r32) {
        int r33 = p(r32);
        if (C0464d.o(this.f6295b, r33) == true) goto L7;
        return null;
    L7:
        return this.f6296c[g(f(this.f6295b, r33))];
    }

    public final int x(int[] r22, int r32) {
        int r23 = C0464d.r(r22, p(r32));
        if (r23 <= (-2)) goto L6;
        return r23;
    L6:
        return (n() + r23) + 2;
    }

    public final Object y(Object r52) {
        if (this.f6305n <= 0) goto L5;
        s(1, this.f6313v);
    L5:
        Object[] r02 = this.f6296c;
        int r22 = this.f6301i;
        this.f6301i = r22 + 1;
        Object r03 = r02[g(r22)];
        int r23 = this.f6301i;
        if (r23 > this.j) goto L9;
        this.f6296c[g(r23 - 1)] = r52;
        return r03;
    L9:
        C0464d.x("Writing to an invalid slot");
        throw null;
    }

    public final void z() {
        x2.i r02 = this.f6315x;
        if (r02 != null) goto L5;
        return;
    L5:
        if (((ArrayList) r02.f16851b).isEmpty() == true) goto L33;
        int r12 = r02.H();
        int r22 = p(r12);
        int r32 = r12 + 1;
        int r42 = q(r12) + r12;
    L8:
        if (r32 >= r42) goto L13;
        if ((this.f6295b[(p(r32) * 5) + 1] & 201326592) != 0) goto L11;
        r32 = r32 + q(r32);
        goto L8
    L11:
        boolean r33 = true;
    L15:
        if (C0464d.j(this.f6295b, r22) == r33) goto L5;
        int[] r43 = this.f6295b;
        int r23 = (r22 * 5) + 1;
        if (r33 == false) goto L19;
        r43[r23] = r43[r23] | 67108864;
    L20:
        int r13 = x(r43, r12);
        if (r13 < 0) goto L5;
        r02.v(r13);
        goto L5
    L19:
        r43[r23] = r43[r23] & (-67108865);
        goto L20
    L13:
        r33 = false;
        goto L15
    }
}
