package D0;

import E0.C0223y;
import e0.AbstractC1005p;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final F f1186a;

    /* renamed from: b, reason: collision with root package name */
    public final I.v f1187b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1188c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1189d;

    /* renamed from: e, reason: collision with root package name */
    public final I.v f1190e;

    /* renamed from: f, reason: collision with root package name */
    public final U.d f1191f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final U.d f1192h;

    /* renamed from: i, reason: collision with root package name */
    public Y0.a f1193i;

    public U(F r42) {
        this.f1186a = r42;
        this.f1187b = new I.v(5);
        this.f1190e = new I.v(8);
        this.f1191f = new U.d(new F[16]);
        this.g = 1;
        this.f1192h = new U.d(new T[16]);
    }

    public static boolean b(F r52, Y0.a r6) {
        F r02 = r52.f1064c;
        if (r02 != null) goto L5;
        return false;
    L5:
        N r22 = r52.f1053C;
        if (r6 == null) goto L10;
        if (r02 == null) goto L9;
        K r03 = r22.f1162s;
        kotlin.jvm.internal.l.d(r03);
        boolean r62 = r03.m0(r6.f7344a);
    L17:
        F r04 = r52.s();
        if (r62 == false) goto L29;
        if (r04 == null) goto L29;
        if (r04.f1064c != null) goto L24;
        F.T(r04, false, 3);
        goto L29
    L24:
        if (r52.q() != 1) goto L27;
        F.R(r04, false, 3);
        goto L29
    L27:
        if (r52.q() != 2) goto L29;
        r04.Q(false);
    L29:
        return r62;
    L9:
        r62 = false;
        goto L17
    L10:
        K r63 = r22.f1162s;
        if (r63 == null) goto L13;
        Y0.a r23 = r63.f1107r;
    L14:
        if (r23 == null) goto L9;
        if (r02 == null) goto L9;
        kotlin.jvm.internal.l.d(r63);
        r62 = r63.m0(r23.f7344a);
        goto L17
    L13:
        r23 = null;
        goto L14
    }

    public static boolean c(F r32, Y0.a r42) {
        if (r42 == null) goto L4;
        boolean r43 = r32.L(r42);
    L5:
        F r02 = r32.s();
        if (r43 == false) goto L14;
        if (r02 == null) goto L14;
        int r33 = r32.f1053C.f1161r.f1132p;
        if (r33 != 1) goto L12;
        F.T(r02, false, 3);
        goto L14
    L12:
        if (r33 != 2) goto L14;
        r02.S(false);
    L14:
        return r43;
    L4:
        r43 = F.M(r32);
        goto L5
    }

    public static boolean h(F r12) {
        if (r12.f1053C.f1149d == true) goto L5;
    L7:
        return false;
    L5:
        if (i(r12) == false) goto L7;
        return true;
    }

    public static boolean i(F r22) {
        L r23 = r22.f1053C.f1161r;
        if (r23.f1132p != 1) goto L5;
        return true;
    L5:
        if (r23.f1141y.e() == true) goto L10;
        return false;
    L10:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean r7) {
        I.v r02 = this.f1190e;
        if (r7 == false) goto L5;
        U.d r72 = (U.d) r02.f2902b;
        r72.h();
        F r22 = this.f1186a;
        r72.b(r22);
        r22.f1061K = true;
    L5:
        h0 r73 = h0.f1276b;
        U.d r23 = (U.d) r02.f2902b;
        r23.q(r73);
        int r74 = r23.f6956c;
        F[] r32 = (F[]) r02.f2903c;
        if (r32 == null) goto L9;
        int r42 = r32.length;
        Object[] r33 = r32;
        if (r42 < r74) goto L9;
    L10:
        r02.f2903c = null;
        int r43 = 0;
    L11:
        if (r43 >= r74) goto L13;
        r33[r43] = r23.f6954a[r43];
        r43 = r43 + 1;
        goto L11
    L13:
        r23.h();
        int r75 = r74 - 1;
    L15:
        if ((-1) >= r75) goto L20;
        F r12 = r33[r75];
        kotlin.jvm.internal.l.d(r12);
        if (r12.f1061K == false) goto L19;
        I.v.t(r12);
    L19:
        r75 = r75 - 1;
        goto L15
    L20:
        r02.f2903c = r33;
        return;
    L9:
        r33 = new F[Math.max(16, r74)];
        goto L10
    }

    public final void d() {
        U.d r02 = this.f1192h;
        if (r02.m() == false) goto L19;
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L15;
        Object[] r22 = r02.f6954a;
        int r32 = 0;
    L7:
        T r42 = (T) r22[r32];
        if (r42.f1183a.E() == false) goto L13;
        boolean r52 = r42.f1184b;
        boolean r7 = r42.f1185c;
        F r43 = r42.f1183a;
        if (r52 == true) goto L12;
        F.T(r43, r7, 2);
        goto L13
    L12:
        F.R(r43, r7, 2);
    L13:
        r32 = r32 + 1;
        if (r32 < r12) goto L7;
    L15:
        r02.h();
        return;
    }

    public final void e(F r6) {
        U.d r62 = r6.w();
        int r02 = r62.f6956c;
        if (r02 <= 0) goto L15;
        Object[] r63 = r62.f6954a;
        int r12 = 0;
    L5:
        F r22 = (F) r63[r12];
        if (kotlin.jvm.internal.l.c(r22.G(), Boolean.TRUE) == true) goto L8;
    L13:
        r12 = r12 + 1;
        if (r12 < r02) goto L5;
        return;
    L8:
        if (r22.L == true) goto L13;
        if (this.f1187b.s(r22, true) == false) goto L12;
        r22.H();
    L12:
        e(r22);
        goto L13
    }

    public final void f(F r32, boolean r42) {
        I.v r02 = this.f1187b;
        if (r42 == false) goto L6;
        Object r03 = r02.f2902b;
    L7:
        if (((u0) ((I.v) r03).f2902b).isEmpty() == false) goto L10;
        return;
    L10:
        if (this.f1188c == false) goto L19;
        if (r42 == false) goto L13;
        boolean r04 = r32.f1053C.g;
    L14:
        if (r04 == true) goto L17;
        g(r32, r42);
        return;
    L17:
        D5.b.O("node not yet measured");
        throw null;
    L13:
        r04 = r32.f1053C.f1149d;
        goto L14
    L19:
        D5.b.P("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        throw null;
    L6:
        r03 = r02.f2903c;
        goto L7
    }

    public final void g(F r10, boolean r11) {
        U.d r02 = r10.w();
        int r12 = r02.f6956c;
        I.v r22 = this.f1187b;
        if (r12 <= 0) goto L41;
        Object[] r03 = r02.f6954a;
        int r42 = 0;
    L5:
        F r52 = (F) r03[r42];
        if (r11 == false) goto L8;
    L9:
        if (r11 == true) goto L11;
    L39:
        r42 = r42 + 1;
        if (r42 < r12) goto L5;
    L11:
        if (r52.q() == 1) goto L18;
        K r7 = r52.f1053C.f1162s;
        if (r7 == null) goto L39;
        G r72 = r7.f1111v;
        if (r72 == null) goto L39;
        if (r72.e() != true) goto L39;
    L18:
        boolean r73 = AbstractC0124f.r(r52);
        N r8 = r52.f1053C;
        if (r73 == false) goto L27;
        if (r11 == true) goto L27;
        if (r8.g == true) goto L24;
    L26:
        f(r52, true);
        goto L27
    L24:
        if (r22.s(r52, true) == false) goto L26;
        m(r52, true, false);
    L27:
        if (r11 == false) goto L29;
        boolean r6 = r8.g;
    L30:
        if (r6 == true) goto L32;
    L34:
        if (r11 == false) goto L36;
        boolean r62 = r8.g;
    L37:
        if (r62 == true) goto L39;
        g(r52, r11);
        goto L39
    L36:
        r62 = r8.f1149d;
        goto L37
    L32:
        if (r22.s(r52, r11) == false) goto L34;
        m(r52, r11, false);
        goto L34
    L29:
        r6 = r8.f1149d;
        goto L30
    L8:
        if (i(r52) == true) goto L18;
    L41:
        N r04 = r10.f1053C;
        if (r11 == false) goto L44;
        boolean r05 = r04.g;
    L45:
        if (r05 == true) goto L47;
        return;
    L47:
        if (r22.s(r10, r11) == false) goto L53;
        m(r10, r11, false);
        return;
    L53:
        return;
    L44:
        r05 = r04.f1149d;
        goto L45
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [e0.p] */
    public final boolean j(C0223y r17) {
        I.v r22 = this.f1187b;
        F r32 = this.f1186a;
        if (r32.E() == true) goto L5;
        D5.b.O("performMeasureAndLayout called with unattached root");
        throw null;
    L5:
        if (r32.F() == true) goto L7;
        D5.b.O("performMeasureAndLayout called with unplaced root");
        throw null;
    L7:
        if (this.f1188c == true) goto L83;
        int r6 = 0;
        if (this.f1193i == null) goto L34;
        this.f1188c = true;
        this.f1189d = true;
    L28:
        th = move-exception;
        this.f1188c = false;
        this.f1189d = false;
        throw th;
    L12:
        if (r22.O() == false) goto L30;
        boolean r42 = false;
    L14:
        boolean r7 = r22.O();     // Catch: Throwable -> L28
        I.v r8 = (I.v) r22.f2902b;
        if (r7 == false) goto L25;
        boolean r72 = ((u0) r8.f2902b).isEmpty();     // Catch: Throwable -> L28
        boolean r9 = !r72;
        if (r72 == true) goto L20;
        F r73 = (F) ((u0) r8.f2902b).first();     // Catch: Throwable -> L28
        r8.T(r73);     // Catch: Throwable -> L28
    L21:
        boolean r82 = m(r73, r9, true);     // Catch: Throwable -> L28
        if (r73 != r32) goto L14;
        if (r82 == false) goto L14;
        r42 = true;
        goto L14
    L20:
        I.v r74 = (I.v) r22.f2903c;     // Catch: Throwable -> L28
        F r83 = (F) ((u0) r74.f2902b).first();     // Catch: Throwable -> L28
        r74.T(r83);     // Catch: Throwable -> L28
        r73 = r83;
        goto L21
    L25:
        if (r17 == null) goto L31;
        r17.invoke();     // Catch: Throwable -> L28
    L31:
        this.f1188c = false;
        this.f1189d = false;
    L35:
        U.d r23 = this.f1191f;
        int r33 = r23.f6956c;
        if (r33 <= 0) goto L81;
        Object[] r75 = r23.f6954a;
        int r84 = 0;
    L38:
        Y r92 = ((F) r75[r84]).f1052B;
        C0138u r10 = (C0138u) r92.f1202c;
        boolean r12 = e0.h(128);
        if (r12 == false) goto L41;
        AbstractC1005p r13 = r10.f1318O;
    L44:
        l0.O r14 = d0.f1231J;
        AbstractC1005p r102 = r10.F0(r12);
    L45:
        if (r102 == null) goto L77;
        if ((r102.f11171d & 128) == 0) goto L77;
        if ((r102.f11170c & 128) == 0) goto L75;
        AbstractC0132n r122 = r102;
        U.d r142 = null;
    L51:
        if (r122 == 0) goto L75;
        if ((r122 instanceof InterfaceC0141x) == false) goto L56;
        ((InterfaceC0141x) r122).d0((C0138u) r92.f1202c);
    L74:
        AbstractC1005p r123 = AbstractC0124f.f(r142);
    L73:
        r6 = 0;
        r122 = r123;
        r142 = r142;
        goto L51
    L56:
        if ((r122.f11170c & 128) == 0) goto L74;
        if ((r122 instanceof AbstractC0132n) == false) goto L74;
        AbstractC1005p r15 = r122.f1296t;
        r123 = r122;
        r142 = r142;
    L60:
        if (r15 == null) goto L72;
        if ((r15.f11170c & 128) == 0) goto L71;
        r6 = r6 + 1;
        r142 = r142;
        if (r6 != 1) goto L66;
        r123 = r15;
        goto L71
    L66:
        if (r142 != null) goto L68;
        r142 = new U.d(new AbstractC1005p[16]);
    L68:
        if (r123 == null) goto L70;
        r142.b(r123);
        r123 = null;
    L70:
        r142.b(r15);
    L71:
        r15 = r15.f11173f;
        r123 = r123;
        r142 = r142;
        goto L60
    L72:
        if (r6 != 1) goto L74;
    L75:
        if (r102 == r13) goto L77;
        r102 = r102.f11173f;
        r6 = 0;
    L77:
        r84 = r84 + 1;
        if (r84 >= r33) goto L81;
        r6 = 0;
        goto L38
    L41:
        r13 = r10.f1318O.f11172e;
        if (r13 != null) goto L44;
    L81:
        r23.h();
        return r42;
    L30:
        r42 = false;
        goto L31
    L34:
        r42 = false;
        goto L35
    L83:
        D5.b.O("performMeasureAndLayout called during measure layout");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r17v0, types: [D0.F, java.lang.Object] */
    public final void k(F r17, long r18) {
        if (r17.L == false) goto L5;
        return;
    L5:
        F r52 = this.f1186a;
        if (r17.equals(r52) == false) goto L8;
        D5.b.O("measureAndLayout called on root");
        throw null;
    L8:
        if (r52.E() == true) goto L10;
        D5.b.O("performMeasureAndLayout called with unattached root");
        throw null;
    L10:
        if (r52.F() == true) goto L12;
        D5.b.O("performMeasureAndLayout called with unplaced root");
        throw null;
    L12:
        if (this.f1188c == true) goto L83;
        int r6 = 0;
        if (this.f1193i == null) goto L35;
        this.f1188c = true;
        this.f1189d = false;
        I.v r53 = this.f1187b;     // Catch: Throwable -> L24
        ((I.v) r53.f2902b).T(r17);     // Catch: Throwable -> L24
        ((I.v) r53.f2903c).T(r17);     // Catch: Throwable -> L24
        boolean r54 = b(r17, new Y0.a(r18));     // Catch: Throwable -> L24
        N r8 = r17.f1053C;
        if (r54 == true) goto L22;
        if (r8.f1152h == true) goto L22;
    L26:
        e(r17);     // Catch: Throwable -> L24
        c(r17, new Y0.a(r18));     // Catch: Throwable -> L24
        if (r8.f1150e == true) goto L29;
    L31:
        d();     // Catch: Throwable -> L24
        this.f1188c = false;
        this.f1189d = false;
        goto L35
    L29:
        if (r17.F() == false) goto L31;
        r17.P();     // Catch: Throwable -> L24
        ((U.d) this.f1190e.f2902b).b(r17);     // Catch: Throwable -> L24
        r17.f1061K = true;     // Catch: Throwable -> L24
    L22:
        if (kotlin.jvm.internal.l.c(r17.G(), Boolean.TRUE) == false) goto L26;
        r17.H();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        this.f1188c = false;
        this.f1189d = false;
        throw th;
    L35:
        U.d r02 = this.f1191f;
        int r22 = r02.f6956c;
        if (r22 <= 0) goto L81;
        Object[] r32 = r02.f6954a;
        int r55 = 0;
    L38:
        Y r82 = ((F) r32[r55]).f1052B;
        C0138u r9 = (C0138u) r82.f1202c;
        boolean r11 = e0.h(128);
        if (r11 == false) goto L41;
        AbstractC1005p r12 = r9.f1318O;
    L44:
        l0.O r13 = d0.f1231J;
        AbstractC1005p r92 = r9.F0(r11);
    L45:
        if (r92 == null) goto L77;
        if ((r92.f11171d & 128) == 0) goto L77;
        if ((r92.f11170c & 128) == 0) goto L75;
        U.d r132 = null;
        AbstractC0132n r112 = r92;
    L51:
        if (r112 == 0) goto L75;
        if ((r112 instanceof InterfaceC0141x) == false) goto L56;
        ((InterfaceC0141x) r112).d0((C0138u) r82.f1202c);
    L74:
        AbstractC1005p r113 = AbstractC0124f.f(r132);
    L73:
        r6 = 0;
        r112 = r113;
        r132 = r132;
        goto L51
    L56:
        if ((r112.f11170c & 128) == 0) goto L74;
        if ((r112 instanceof AbstractC0132n) == false) goto L74;
        AbstractC1005p r14 = r112.f1296t;
        int r15 = r6;
        r113 = r112;
        r132 = r132;
    L60:
        if (r14 == null) goto L72;
        if ((r14.f11170c & 128) == 0) goto L71;
        r15 = r15 + 1;
        r132 = r132;
        if (r15 != 1) goto L66;
        r113 = r14;
        goto L71
    L66:
        if (r132 != null) goto L68;
        r132 = new U.d(new AbstractC1005p[16]);
    L68:
        if (r113 == null) goto L70;
        r132.b(r113);
        r113 = null;
    L70:
        r132.b(r14);
    L71:
        r14 = r14.f11173f;
        r113 = r113;
        r132 = r132;
        goto L60
    L72:
        if (r15 != 1) goto L74;
    L75:
        if (r92 == r12) goto L77;
        r92 = r92.f11173f;
        r6 = 0;
    L77:
        r55 = r55 + 1;
        if (r55 >= r22) goto L81;
        r6 = 0;
        goto L38
    L41:
        r12 = r9.f1318O.f11172e;
        if (r12 != null) goto L44;
    L81:
        r02.h();
        return;
    L83:
        D5.b.O("performMeasureAndLayout called during measure layout");
        throw null;
    }

    public final void l() {
        I.v r02 = this.f1187b;
        if (r02.O() == false) goto L31;
        F r12 = this.f1186a;
        if (r12.E() == true) goto L7;
        D5.b.O("performMeasureAndLayout called with unattached root");
        throw null;
    L7:
        if (r12.F() == true) goto L9;
        D5.b.O("performMeasureAndLayout called with unplaced root");
        throw null;
    L9:
        if (this.f1188c == false) goto L11;
        D5.b.O("performMeasureAndLayout called during measure layout");
        throw null;
    L11:
        if (this.f1193i == null) goto L34;
        this.f1188c = true;
        this.f1189d = false;
    L18:
        th = move-exception;
        this.f1188c = false;
        this.f1189d = false;
        throw th;
    L14:
        if (((u0) ((I.v) r02.f2902b).f2902b).isEmpty() == false) goto L16;
    L21:
        o(r12, false);     // Catch: Throwable -> L18
        this.f1188c = false;
        this.f1189d = false;
        return;
    L16:
        if (r12.f1064c == null) goto L20;
        o(r12, true);     // Catch: Throwable -> L18
        goto L21
    L20:
        n(r12);     // Catch: Throwable -> L18
        goto L21
    L34:
        return;
    }

    public final boolean m(F r6, boolean r7, boolean r8) {
        boolean r12 = false;
        if (r6.L == false) goto L5;
        return false;
    L5:
        boolean r02 = r6.F();
        N r32 = r6.f1053C;
        if (r02 == false) goto L8;
    L32:
        F r03 = this.f1186a;
        if (r6 != r03) goto L35;
        Y0.a r42 = this.f1193i;
        kotlin.jvm.internal.l.d(r42);
    L36:
        if (r7 == false) goto L48;
        if (r32.g == false) goto L40;
        r12 = b(r6, r42);
    L40:
        if (r8 == false) goto L76;
        if (r12 == true) goto L45;
        if (r32.f1152h == false) goto L76;
    L45:
        if (kotlin.jvm.internal.l.c(r6.G(), Boolean.TRUE) == false) goto L76;
        r6.H();
    L76:
        d();
    L77:
        return r12;
    L48:
        if (r32.f1149d == false) goto L50;
        boolean r72 = c(r6, r42);
    L51:
        if (r8 == true) goto L53;
    L75:
        r12 = r72;
        goto L76
    L53:
        if (r32.f1150e == false) goto L75;
        if (r6 == r03) goto L61;
        F r82 = r6.s();
        if (r82 == null) goto L75;
        if (r82.F() != true) goto L75;
        if (r32.f1161r.f1140x == false) goto L75;
    L61:
        if (r6 == r03) goto L63;
        r6.P();
    L74:
        ((U.d) this.f1190e.f2902b).b(r6);
        r6.f1061K = true;
        goto L75
    L63:
        if (r6.M != 3) goto L65;
        r6.d();
    L65:
        F r83 = r6.s();
        if (r83 == null) goto L71;
        C0138u r84 = (C0138u) r83.f1052B.f1202c;
        if (r84 == null) goto L71;
        B0.N r85 = r84.f1174n;
        if (r85 == null) goto L71;
    L72:
        B0.N.f(r85, r32.f1161r, 0, 0);
    L71:
        r85 = ((E0.B) I.a(r6)).getPlacementScope();
        goto L72
    L50:
        r72 = false;
        goto L51
    L35:
        r42 = null;
        goto L36
    L8:
        if (r32.f1161r.f1140x == true) goto L32;
        if (h(r6) == true) goto L32;
        if (kotlin.jvm.internal.l.c(r6.G(), Boolean.TRUE) == true) goto L32;
        if (r32.g == false) goto L25;
        if (r6.q() == 1) goto L32;
        K r04 = r32.f1162s;
        if (r04 == null) goto L25;
        G r05 = r04.f1111v;
        if (r05 == null) goto L25;
        if (r05.e() == true) goto L32;
    L25:
        if (r32.f1161r.f1141y.e() == true) goto L32;
        K r06 = r32.f1162s;
        if (r06 == null) goto L77;
        G r07 = r06.f1111v;
        if (r07 == null) goto L77;
        if (r07.e() != true) goto L77;
        goto L32
    }

    public final void n(F r52) {
        U.d r53 = r52.w();
        int r02 = r53.f6956c;
        if (r02 <= 0) goto L13;
        Object[] r54 = r53.f6954a;
        int r12 = 0;
    L5:
        F r22 = (F) r54[r12];
        if (i(r22) == true) goto L8;
    L11:
        r12 = r12 + 1;
        if (r12 < r02) goto L5;
        return;
    L8:
        if (AbstractC0124f.r(r22) == false) goto L10;
        o(r22, true);
        goto L11
    L10:
        n(r22);
        goto L11
    }

    public final void o(F r22, boolean r32) {
        if (r22.L == false) goto L6;
        return;
    L6:
        if (r22 != this.f1186a) goto L8;
        Y0.a r02 = this.f1193i;
        kotlin.jvm.internal.l.d(r02);
    L9:
        if (r32 == false) goto L11;
        b(r22, r02);
        return;
    L11:
        c(r22, r02);
        return;
    L8:
        r02 = null;
        goto L9
    }

    public final boolean p(F r52, boolean r6) {
        int r02 = AbstractC1756i.e(r52.f1053C.f1148c);
        if (r02 != 0) goto L5;
        return false;
    L5:
        if (r02 != 1) goto L7;
        return false;
    L7:
        if (r02 != 2) goto L9;
    L34:
        T r03 = new T(r52, false, r6);
        this.f1192h.b(r03);
        return false;
    L9:
        if (r02 == 3) goto L34;
        if (r02 != 4) goto L33;
        N r04 = r52.f1053C;
        if (r04.f1149d == false) goto L16;
        if (r6 == true) goto L16;
        return false;
    L16:
        r04.f1149d = true;
        if (r52.L == false) goto L20;
        return false;
    L20:
        if (r52.F() == false) goto L22;
    L23:
        F r62 = r52.s();
        if (r62 != null) goto L26;
    L28:
        this.f1187b.p(r52, false);
    L30:
        if (this.f1189d == false) goto L40;
        return false;
    L40:
        return true;
    L26:
        if (r62.f1053C.f1149d != true) goto L28;
    L22:
        if (h(r52) == true) goto L23;
        return false;
    L33:
        throw new I0.f();
    }

    public final void q(long r52) {
        Y0.a r02 = this.f1193i;
        boolean r12 = false;
        if (r02 != null) goto L5;
        boolean r03 = false;
    L6:
        if (r03 == false) goto L8;
        return;
    L8:
        if (this.f1188c == true) goto L16;
        this.f1193i = new Y0.a(r52);
        F r53 = this.f1186a;
        F r6 = r53.f1064c;
        N r22 = r53.f1053C;
        if (r6 == null) goto L12;
        r22.g = true;
    L12:
        r22.f1149d = true;
        if (r6 == null) goto L15;
        r12 = true;
    L15:
        this.f1187b.p(r53, r12);
        return;
    L16:
        D5.b.O("updateRootConstraints called while measuring");
        throw null;
    L5:
        r03 = Y0.a.b(r02.f7344a, r52);
        goto L6
    }
}
