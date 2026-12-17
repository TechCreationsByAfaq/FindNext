package D0;

import A.AbstractC0028w;
import B.C0045n;
import B0.C0062l;
import C.C0109k;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class K extends B0.O implements B0.E, InterfaceC0119a, W {

    /* renamed from: A, reason: collision with root package name */
    public Object f1097A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f1098B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ N f1099C;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1100f;

    /* renamed from: l, reason: collision with root package name */
    public int f1101l;

    /* renamed from: m, reason: collision with root package name */
    public int f1102m;

    /* renamed from: n, reason: collision with root package name */
    public int f1103n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1104o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1105p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1106q;

    /* renamed from: r, reason: collision with root package name */
    public Y0.a f1107r;

    /* renamed from: s, reason: collision with root package name */
    public long f1108s;

    /* renamed from: t, reason: collision with root package name */
    public B5.c f1109t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1110u;

    /* renamed from: v, reason: collision with root package name */
    public final G f1111v;

    /* renamed from: w, reason: collision with root package name */
    public final U.d f1112w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f1113x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f1114y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f1115z;

    public K(N r32) {
        this.f1099C = r32;
        this.f1101l = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f1102m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f1103n = 3;
        this.f1108s = 0;
        this.f1111v = new G(this, 1);
        this.f1112w = new U.d(new K[16]);
        this.f1113x = true;
        this.f1115z = true;
        this.f1097A = r32.f1161r.f1138v;
    }

    @Override // D0.InterfaceC0119a
    public final void C(C0045n r52) {
        U.d r02 = this.f1099C.f1146a.w();
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L7;
        Object[] r03 = r02.f6954a;
        int r22 = 0;
    L5:
        K r32 = ((F) r03[r22]).f1053C.f1162s;
        kotlin.jvm.internal.l.d(r32);
        r52.invoke(r32);
        r22 = r22 + 1;
        if (r22 < r12) goto L5;
        return;
    }

    @Override // D0.W
    public final void J(boolean r42) {
        N r02 = this.f1099C;
        S r12 = r02.a().B0();
        if (r12 == null) goto L5;
        Boolean r13 = Boolean.valueOf(r12.f1171f);
    L7:
        if (Boolean.valueOf(r42).equals(r13) == true) goto L13;
        S r03 = r02.a().B0();
        if (r03 == null) goto L14;
        r03.f1171f = r42;
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r13 = null;
        goto L7
    }

    @Override // B0.E
    public final int R(int r22) {
        j0();
        S r02 = this.f1099C.a().B0();
        kotlin.jvm.internal.l.d(r02);
        return r02.R(r22);
    }

    @Override // D0.InterfaceC0119a
    public final void S() {
        F.R(this.f1099C.f1146a, false, 7);
    }

    @Override // B0.E
    public final int T(int r22) {
        j0();
        S r02 = this.f1099C.a().B0();
        kotlin.jvm.internal.l.d(r02);
        return r02.T(r22);
    }

    @Override // B0.E
    public final int U(int r22) {
        j0();
        S r02 = this.f1099C.a().B0();
        kotlin.jvm.internal.l.d(r02);
        return r02.U(r22);
    }

    @Override // B0.O
    public final int V(C0062l r7) {
        N r02 = this.f1099C;
        F r12 = r02.f1146a.s();
        if (r12 == null) goto L5;
        int r13 = r12.f1053C.f1148c;
    L6:
        G r42 = this.f1111v;
        if (r13 != 2) goto L9;
        r42.f1085c = true;
    L16:
        this.f1104o = true;
        S r03 = r02.a().B0();
        kotlin.jvm.internal.l.d(r03);
        int r72 = r03.V(r7);
        this.f1104o = false;
        return r72;
    L9:
        F r14 = r02.f1146a.s();
        if (r14 == null) goto L12;
        int r15 = r14.f1053C.f1148c;
    L14:
        if (r15 != 4) goto L16;
        r42.f1086d = true;
        goto L16
    L12:
        r15 = 0;
        goto L14
    L5:
        r13 = 0;
        goto L6
    }

    @Override // B0.O
    public final int X() {
        S r02 = this.f1099C.a().B0();
        kotlin.jvm.internal.l.d(r02);
        return r02.X();
    }

    @Override // B0.O
    public final int Y() {
        S r02 = this.f1099C.a().B0();
        kotlin.jvm.internal.l.d(r02);
        return r02.Y();
    }

    @Override // B0.E
    public final B0.O a(long r7) {
        N r02 = this.f1099C;
        F r12 = r02.f1146a.s();
        if (r12 == null) goto L5;
        int r13 = r12.f1053C.f1148c;
    L6:
        int r32 = 2;
        F r42 = r02.f1146a;
        if (r13 == 2) goto L14;
        F r14 = r42.s();
        if (r14 == null) goto L11;
        int r15 = r14.f1053C.f1148c;
    L13:
        if (r15 == 4) goto L14;
    L15:
        F r03 = r42.s();
        if (r03 != null) goto L18;
        this.f1103n = 3;
    L36:
        if (r42.M != 3) goto L38;
        r42.c();
    L38:
        m0(r7);
        return this;
    L18:
        if (this.f1103n != 3) goto L20;
    L24:
        N r04 = r03.f1053C;
        int r22 = AbstractC1756i.e(r04.f1148c);
        if (r22 == 0) goto L32;
        if (r22 == 1) goto L32;
        if (r22 == 2) goto L33;
        if (r22 == 3) goto L33;
        throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0028w.w(r04.f1148c)));
    L33:
        this.f1103n = r32;
    L32:
        r32 = 1;
        goto L33
    L20:
        if (r42.f1051A == true) goto L24;
        D5.b.P("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        throw null;
    L11:
        r15 = 0;
    L14:
        r02.f1147b = false;
        goto L15
    L5:
        r13 = 0;
        goto L6
    }

    @Override // B0.O
    public final void a0(long r12, float r32, B5.c r42) {
        l0(r12, r42);
    }

    @Override // B0.E
    public final int c(int r22) {
        j0();
        S r02 = this.f1099C.a().B0();
        kotlin.jvm.internal.l.d(r02);
        return r02.c(r22);
    }

    public final void e0() {
        boolean r02 = this.f1110u;
        this.f1110u = true;
        N r22 = this.f1099C;
        if (r02 == false) goto L5;
    L7:
        U.d r03 = r22.f1146a.w();
        int r12 = r03.f6956c;
        if (r12 <= 0) goto L20;
        Object[] r04 = r03.f6954a;
        int r23 = 0;
    L10:
        F r32 = (F) r04[r23];
        K r42 = r32.f1053C.f1162s;
        if (r42 == null) goto L19;
        if (r42.f1102m == Integer.MAX_VALUE) goto L15;
        r42.e0();
        F.U(r32);
    L15:
        r23 = r23 + 1;
        if (r23 < r12) goto L10;
        return;
    L19:
        throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
    L20:
        return;
    L5:
        if (r22.g == false) goto L7;
        F.R(r22.f1146a, true, 6);
        goto L7
    }

    public final void g0() {
        if (this.f1110u == false) goto L9;
        int r02 = 0;
        this.f1110u = false;
        U.d r12 = this.f1099C.f1146a.w();
        int r22 = r12.f6956c;
        if (r22 <= 0) goto L12;
        Object[] r13 = r12.f6954a;
    L7:
        K r32 = ((F) r13[r02]).f1053C.f1162s;
        kotlin.jvm.internal.l.d(r32);
        r32.g0();
        r02 = r02 + 1;
        if (r02 < r22) goto L7;
        return;
    L12:
        return;
    }

    public final void i0() {
        N r02 = this.f1099C;
        if (r02.f1160q <= 0) goto L19;
        U.d r03 = r02.f1146a.w();
        int r12 = r03.f6956c;
        if (r12 <= 0) goto L22;
        Object[] r04 = r03.f6954a;
        int r32 = 0;
    L7:
        F r42 = (F) r04[r32];
        N r52 = r42.f1053C;
        if (r52.f1158o == true) goto L12;
        if (r52.f1159p == true) goto L12;
    L14:
        K r43 = r52.f1162s;
        if (r43 == null) goto L17;
        r43.i0();
    L17:
        r32 = r32 + 1;
        if (r32 < r12) goto L7;
        return;
    L12:
        if (r52.f1152h == true) goto L14;
        r42.Q(false);
        goto L14
    L22:
        return;
    }

    @Override // B0.O, B0.E
    public final Object j() {
        return this.f1097A;
    }

    public final void j0() {
        N r02 = this.f1099C;
        F.R(r02.f1146a, false, 7);
        F r03 = r02.f1146a;
        F r12 = r03.s();
        if (r12 != null) goto L5;
        return;
    L5:
        if (r03.M != 3) goto L15;
        int r22 = AbstractC1756i.e(r12.f1053C.f1148c);
        if (r22 == 0) goto L11;
        int r32 = 2;
        if (r22 == 2) goto L12;
        r32 = r12.M;
    L12:
        r03.M = r32;
        return;
    L11:
        r32 = 1;
        goto L12
    }

    public final void k0() {
        this.f1098B = true;
        F r12 = this.f1099C.f1146a.s();
        if (this.f1110u == true) goto L8;
        e0();
        if (this.f1100f == false) goto L8;
        if (r12 == null) goto L8;
        r12.Q(false);
    L8:
        if (r12 != null) goto L10;
        this.f1102m = 0;
    L21:
        v();
        return;
    L10:
        if (this.f1100f == true) goto L21;
        N r13 = r12.f1053C;
        int r22 = r13.f1148c;
        if (r22 == 3) goto L16;
        if (r22 != 4) goto L21;
    L16:
        if (this.f1102m != Integer.MAX_VALUE) goto L18;
        int r23 = r13.j;
        this.f1102m = r23;
        r13.j = r23 + 1;
        goto L21
    L18:
        D5.b.P("Place was called on a node which was placed already");
        throw null;
    }

    @Override // D0.InterfaceC0119a
    public final C0138u l() {
        return (C0138u) this.f1099C.f1146a.f1052B.f1202c;
    }

    public final void l0(long r6, B5.c r8) {
        N r02 = this.f1099C;
        if (r02.f1146a.L == true) goto L23;
        r02.f1148c = 4;
        this.f1105p = true;
        this.f1098B = false;
        if (Y0.h.a(r6, this.f1108s) == false) goto L7;
    L12:
        F r12 = r02.f1146a;
        j0 r32 = I.a(r12);
        if (r02.f1152h == false) goto L15;
    L17:
        r02.f(false);
        this.f1111v.g = false;
        l0 r22 = ((E0.B) r32).getSnapshotObserver();
        J r42 = new J(r02, r32, r6);
        r22.getClass();
        if (r12.f1064c == null) goto L20;
        r22.a(r12, r22.g, r42);
    L21:
        this.f1108s = r6;
        this.f1109t = r8;
        r02.f1148c = 5;
        return;
    L20:
        r22.a(r12, r22.f1293f, r42);
        goto L21
    L15:
        if (this.f1110u == false) goto L17;
        S r13 = r02.a().B0();
        kotlin.jvm.internal.l.d(r13);
        r13.t0(Y0.h.c(r6, r13.f427e));
        k0();
        goto L21
    L7:
        if (r02.f1159p == false) goto L9;
    L10:
        r02.f1152h = true;
    L11:
        i0();
        goto L12
    L9:
        if (r02.f1158o == false) goto L11;
    L23:
        D5.b.O("place is called on a deactivated node");
        throw null;
    }

    public final boolean m0(long r11) {
        N r02 = this.f1099C;
        F r12 = r02.f1146a;
        if (r12.L == true) goto L56;
        F r13 = r12.s();
        F r22 = r02.f1146a;
        if (r22.f1051A == true) goto L11;
        if (r13 != null) goto L8;
    L10:
        boolean r14 = false;
    L12:
        r22.f1051A = r14;
        if (r22.f1053C.g == true) goto L25;
        Y0.a r15 = this.f1107r;
        if (r15 != null) goto L17;
        boolean r16 = false;
    L18:
        if (r16 == false) goto L25;
        E0.B r112 = r22.f1070n;
        if (r112 == null) goto L23;
        r112.M.f(r22, true);
    L23:
        r22.V();
        return false;
    L17:
        r16 = Y0.a.b(r15.f7344a, r11);
    L25:
        this.f1107r = new Y0.a(r11);
        d0(r11);
        this.f1111v.f1088f = false;
        U.d r17 = r22.w();
        int r42 = r17.f6956c;
        if (r42 <= 0) goto L31;
        Object[] r18 = r17.f6954a;
        int r7 = 0;
    L28:
        K r8 = ((F) r18[r7]).f1053C.f1162s;
        kotlin.jvm.internal.l.d(r8);
        r8.f1111v.f1085c = false;
        r7 = r7 + 1;
        if (r7 < r42) goto L28;
    L31:
        if (this.f1106q == false) goto L33;
        long r72 = this.f425c;
    L34:
        this.f1106q = true;
        S r19 = r02.a().B0();
        if (r19 == null) goto L37;
        boolean r43 = true;
    L38:
        if (r43 == false) goto L54;
        r02.f1148c = 2;
        r02.g = false;
        l0 r32 = ((E0.B) I.a(r22)).getSnapshotObserver();
        M r44 = new M(r02, 0, r11);
        r32.getClass();
        if (r22.f1064c == null) goto L42;
        r32.a(r22, r32.f1289b, r44);
    L43:
        r02.f1152h = true;
        r02.f1153i = true;
        if (AbstractC0124f.r(r22) == false) goto L46;
        r02.f1150e = true;
        r02.f1151f = true;
    L47:
        r02.f1148c = 5;
        b0(I2.b.g(r19.f423a, r19.f424b));
        if (((int) (r72 >> 32)) == r19.f423a) goto L50;
        return true;
    L50:
        if (((int) (4294967295L & r72)) == r19.f424b) goto L53;
        return true;
    L53:
        return false;
    L46:
        r02.f1149d = true;
        goto L47
    L42:
        r32.a(r22, r32.f1290c, r44);
        goto L43
    L54:
        D5.b.P("Lookahead result from lookaheadRemeasure cannot be null");
        throw null;
    L37:
        r43 = false;
        goto L38
    L33:
        r72 = I2.b.g(Integer.MIN_VALUE, Integer.MIN_VALUE);
        goto L34
    L8:
        if (r13.f1051A == false) goto L10;
    L11:
        r14 = true;
        goto L12
    L56:
        D5.b.O("measure is called on a deactivated node");
        throw null;
    }

    @Override // D0.InterfaceC0119a
    public final InterfaceC0119a o() {
        F r02 = this.f1099C.f1146a.s();
        if (r02 == null) goto L7;
        N r03 = r02.f1053C;
        if (r03 == null) goto L7;
        return r03.f1162s;
    L7:
        return null;
    }

    @Override // D0.InterfaceC0119a
    public final G p() {
        return this.f1111v;
    }

    @Override // D0.InterfaceC0119a
    public final void requestLayout() {
        this.f1099C.f1146a.Q(false);
    }

    @Override // D0.InterfaceC0119a
    public final void v() {
        this.f1114y = true;
        G r12 = this.f1111v;
        r12.h();
        N r22 = this.f1099C;
        boolean r32 = r22.f1152h;
        F r52 = r22.f1146a;
        if (r32 == false) goto L20;
        U.d r33 = r52.w();
        int r6 = r33.f6956c;
        if (r6 <= 0) goto L20;
        Object[] r34 = r33.f6954a;
        int r7 = 0;
    L7:
        F r8 = (F) r34[r7];
        if (r8.f1053C.g == true) goto L10;
    L18:
        r7 = r7 + 1;
        if (r7 < r6) goto L7;
    L10:
        if (r8.q() != 1) goto L18;
        N r82 = r8.f1053C;
        K r9 = r82.f1162s;
        kotlin.jvm.internal.l.d(r9);
        K r83 = r82.f1162s;
        if (r83 == null) goto L14;
        Y0.a r84 = r83.f1107r;
    L15:
        kotlin.jvm.internal.l.d(r84);
        if (r9.m0(r84.f7344a) == false) goto L18;
        F.R(r52, false, 7);
        goto L18
    L14:
        r84 = null;
    L20:
        C0137t r35 = l().f1319P;
        kotlin.jvm.internal.l.d(r35);
        if (r22.f1153i == false) goto L23;
    L28:
        r22.f1152h = false;
        int r62 = r22.f1148c;
        r22.f1148c = 4;
        j0 r72 = I.a(r52);
        r22.g(false);
        l0 r73 = ((E0.B) r72).getSnapshotObserver();
        C0109k r85 = new C0109k(this, r35, r22, 3);
        r73.getClass();
        if (r52.f1064c == null) goto L31;
        r73.a(r52, r73.f1294h, r85);
    L32:
        r22.f1148c = r62;
        if (r22.f1158o == true) goto L35;
    L37:
        r22.f1153i = false;
    L39:
        if (r12.f1086d == false) goto L42;
        r12.f1087e = true;
    L42:
        if (r12.f1084b == true) goto L44;
    L46:
        this.f1114y = false;
        return;
    L44:
        if (r12.e() == false) goto L46;
        r12.g();
        goto L46
    L35:
        if (r35.f1173m == false) goto L37;
        requestLayout();
        goto L37
    L31:
        r73.a(r52, r73.f1292e, r85);
        goto L32
    L23:
        if (this.f1104o == true) goto L39;
        if (r35.f1173m == true) goto L39;
        if (r22.f1152h == false) goto L39;
        goto L28
    }

    @Override // D0.InterfaceC0119a
    public final boolean y() {
        return this.f1110u;
    }
}
