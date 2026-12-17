package D0;

import A.AbstractC0028w;
import C.C0110l;
import E0.i1;
import S.C0467e0;
import S.C0497u;
import S.InterfaceC0476j;
import S.InterfaceC0499v;
import e0.AbstractC0990a;
import e0.AbstractC1005p;
import e0.C1000k;
import e0.C1003n;
import e0.InterfaceC1004o;
import e0.InterfaceC1006q;
import i0.C1179b;
import java.util.List;
import o0.C1485b;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class F implements InterfaceC0476j, k0, InterfaceC0129k {

    /* renamed from: O, reason: collision with root package name */
    public static final C f1048O = null;

    /* renamed from: P, reason: collision with root package name */
    public static final B f1049P = null;

    /* renamed from: Q, reason: collision with root package name */
    public static final C3.t f1050Q = null;

    /* renamed from: A, reason: collision with root package name */
    public boolean f1051A;

    /* renamed from: B, reason: collision with root package name */
    public final Y f1052B;

    /* renamed from: C, reason: collision with root package name */
    public final N f1053C;

    /* renamed from: D, reason: collision with root package name */
    public B0.B f1054D;

    /* renamed from: E, reason: collision with root package name */
    public d0 f1055E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f1056F;

    /* renamed from: G, reason: collision with root package name */
    public InterfaceC1006q f1057G;

    /* renamed from: H, reason: collision with root package name */
    public InterfaceC1006q f1058H;

    /* renamed from: I, reason: collision with root package name */
    public b1.b f1059I;

    /* renamed from: J, reason: collision with root package name */
    public b1.c f1060J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f1061K;
    public boolean L;
    public int M;
    public int N;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1062a;

    /* renamed from: b, reason: collision with root package name */
    public int f1063b;

    /* renamed from: c, reason: collision with root package name */
    public F f1064c;

    /* renamed from: d, reason: collision with root package name */
    public int f1065d;

    /* renamed from: e, reason: collision with root package name */
    public final I.v f1066e;

    /* renamed from: f, reason: collision with root package name */
    public U.d f1067f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1068l;

    /* renamed from: m, reason: collision with root package name */
    public F f1069m;

    /* renamed from: n, reason: collision with root package name */
    public E0.B f1070n;

    /* renamed from: o, reason: collision with root package name */
    public b1.o f1071o;

    /* renamed from: p, reason: collision with root package name */
    public int f1072p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1073q;

    /* renamed from: r, reason: collision with root package name */
    public K0.j f1074r;

    /* renamed from: s, reason: collision with root package name */
    public final U.d f1075s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1076t;

    /* renamed from: u, reason: collision with root package name */
    public B0.F f1077u;

    /* renamed from: v, reason: collision with root package name */
    public I.v f1078v;

    /* renamed from: w, reason: collision with root package name */
    public Y0.b f1079w;

    /* renamed from: x, reason: collision with root package name */
    public Y0.k f1080x;

    /* renamed from: y, reason: collision with root package name */
    public i1 f1081y;

    /* renamed from: z, reason: collision with root package name */
    public InterfaceC0499v f1082z;

    static {
        f1048O = new C("Undefined intrinsics block and it is required");
        f1049P = new B();
        f1050Q = new C3.t(1);
    }

    public F(int r32) {
        if ((r32 & 1) == 0) goto L5;
        boolean r33 = false;
    L6:
        this(K0.k.f3369a.addAndGet(1), r33);
        return;
    L5:
        r33 = true;
        goto L6
    }

    public static boolean M(F r32) {
        L r02 = r32.f1053C.f1161r;
        if (r02.f1130n == false) goto L5;
        Y0.a r22 = new Y0.a(r02.f426d);
    L7:
        return r32.L(r22);
    L5:
        r22 = null;
        goto L7
    }

    public static void R(F r42, boolean r52, int r6) {
        boolean r12 = false;
        if ((r6 & 1) == 0) goto L6;
        r52 = false;
    L6:
        if ((r6 & 2) == 0) goto L8;
        boolean r02 = true;
    L10:
        if ((r6 & 4) == 0) goto L13;
        r12 = true;
    L13:
        if (r42.f1064c == null) goto L47;
        E0.B r62 = r42.f1070n;
        if (r62 != null) goto L18;
        return;
    L18:
        if (r42.f1073q == false) goto L20;
        return;
    L20:
        if (r42.f1062a == true) goto L52;
        r62.C(r42, true, r52, r02);
        if (r12 == false) goto L53;
        K r43 = r42.f1053C.f1162s;
        kotlin.jvm.internal.l.d(r43);
        N r44 = r43.f1099C;
        F r63 = r44.f1146a.s();
        int r45 = r44.f1146a.M;
        if (r63 != null) goto L26;
        return;
    L26:
        if (r45 != 3) goto L28;
        return;
    L28:
        if (r63.M != r45) goto L33;
        F r03 = r63.s();
        if (r03 == null) goto L33;
        r63 = r03;
    L33:
        int r46 = AbstractC1756i.e(r45);
        if (r46 == 0) goto L43;
        if (r46 != 1) goto L41;
        if (r63.f1064c == null) goto L39;
        r63.Q(r52);
        return;
    L39:
        r63.S(r52);
        return;
    L41:
        throw new IllegalStateException("Intrinsics isn't used by the parent");
    L43:
        if (r63.f1064c == null) goto L45;
        R(r63, r52, 6);
        return;
    L45:
        T(r63, r52, 6);
        return;
    L53:
        return;
    L52:
        return;
    L47:
        D5.b.P("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        throw null;
    L8:
        r02 = false;
        goto L10
    }

    public static void T(F r42, boolean r52, int r6) {
        if ((r6 & 1) == 0) goto L6;
        r52 = false;
    L6:
        if ((r6 & 2) == 0) goto L8;
        boolean r02 = true;
    L10:
        if ((r6 & 4) == 0) goto L12;
        boolean r62 = true;
    L14:
        if (r42.f1073q == false) goto L16;
        return;
    L16:
        if (r42.f1062a == true) goto L43;
        E0.B r32 = r42.f1070n;
        if (r32 == null) goto L48;
        r32.C(r42, false, r52, r02);
        if (r62 == false) goto L44;
        N r43 = r42.f1053C.f1161r.f1126K;
        F r63 = r43.f1146a.s();
        int r44 = r43.f1146a.M;
        if (r63 != null) goto L25;
        return;
    L25:
        if (r44 != 3) goto L27;
        return;
    L27:
        if (r63.M != r44) goto L32;
        F r03 = r63.s();
        if (r03 == null) goto L32;
        r63 = r03;
    L32:
        int r45 = AbstractC1756i.e(r44);
        if (r45 == 0) goto L38;
        if (r45 != 1) goto L37;
        r63.S(r52);
        return;
    L37:
        throw new IllegalStateException("Intrinsics isn't used by the parent");
    L38:
        T(r63, r52, 6);
        return;
    L44:
        return;
    L48:
        return;
    L43:
        return;
    L12:
        r62 = false;
        goto L14
    L8:
        r02 = false;
        goto L10
    }

    public static void U(F r42) {
        int r02 = r42.f1053C.f1148c;
        int r03 = E.f1047a[AbstractC1756i.e(r02)];
        N r22 = r42.f1053C;
        if (r03 != 1) goto L18;
        if (r22.g == false) goto L8;
        R(r42, true, 6);
        return;
    L8:
        if (r22.f1152h == false) goto L11;
        r42.Q(true);
    L11:
        if (r22.f1149d == false) goto L14;
        T(r42, true, 6);
        return;
    L14:
        if (r22.f1150e == false) goto L21;
        r42.S(true);
        return;
    L21:
        return;
    L18:
        throw new IllegalStateException("Unexpected state ".concat(AbstractC0028w.w(r22.f1148c)));
    }

    public final void A() {
        Y r02 = this.f1052B;
        d0 r12 = (d0) r02.f1203d;
        C0138u r22 = (C0138u) r02.f1202c;
    L3:
        if (r12 == r22) goto L8;
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
        A r13 = (A) r12;
        i0 r32 = r13.f1241I;
        if (r32 == null) goto L7;
        r32.invalidate();
    L7:
        r12 = r13.f1243r;
        goto L3
    L8:
        i0 r03 = ((C0138u) r02.f1202c).f1241I;
        if (r03 == null) goto L15;
        r03.invalidate();
        return;
    }

    public final void B() {
        if (this.f1064c == null) goto L5;
        R(this, false, 7);
        return;
    L5:
        T(this, false, 7);
    }

    public final void C() {
        this.f1074r = null;
        ((E0.B) I.a(this)).E();
    }

    public final void D() {
        if (this.f1065d <= 0) goto L6;
        this.f1068l = true;
    L6:
        if (this.f1062a == false) goto L11;
        F r02 = this.f1069m;
        if (r02 == null) goto L12;
        r02.D();
        return;
    L12:
        return;
    }

    public final boolean E() {
        if (this.f1070n == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean F() {
        return this.f1053C.f1161r.f1139w;
    }

    public final Boolean G() {
        K r02 = this.f1053C.f1162s;
        if (r02 != null) goto L7;
        return null;
    L7:
        return Boolean.valueOf(r02.f1110u);
    }

    public final void H() {
        if (this.M != 3) goto L5;
        d();
    L5:
        K r02 = this.f1053C.f1162s;
        kotlin.jvm.internal.l.d(r02);
        r02.f1100f = true;     // Catch: Throwable -> L16
        if (r02.f1105p == false) goto L20;
        r02.f1098B = false;     // Catch: Throwable -> L16
        boolean r12 = r02.f1110u;     // Catch: Throwable -> L16
        r02.l0(r02.f1108s, r02.f1109t);     // Catch: Throwable -> L16
        if (r12 == true) goto L11;
    L18:
        r02.f1100f = false;
        return;
    L11:
        if (r02.f1098B == true) goto L18;
        F r13 = r02.f1099C.f1146a.s();     // Catch: Throwable -> L16
        if (r13 == null) goto L18;
        r13.Q(false);     // Catch: Throwable -> L16
        goto L18
    L20:
        D5.b.P("replace() called on item that was not placed");     // Catch: Throwable -> L16
        throw null;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        r02.f1100f = false;
        throw th;
    }

    public final void I(int r6, int r7, int r8) {
        if (r6 != r7) goto L4;
        return;
    L4:
        int r02 = 0;
    L5:
        if (r02 >= r8) goto L13;
        if (r6 <= r7) goto L8;
        int r12 = r6 + r02;
    L9:
        if (r6 <= r7) goto L11;
        int r22 = r7 + r02;
    L12:
        I.v r32 = this.f1066e;
        Object r13 = ((U.d) r32.f2902b).o(r12);
        B.J r42 = (B.J) r32.f2903c;
        r42.invoke();
        ((U.d) r32.f2902b).a(r22, (F) r13);
        r42.invoke();
        r02 = r02 + 1;
        goto L5
    L11:
        r22 = (r7 + r8) - 2;
        goto L12
    L8:
        r12 = r6;
        goto L9
    L13:
        K();
        D();
        B();
    }

    public final void J(F r52) {
        if (r52.f1053C.f1157n <= 0) goto L6;
        this.f1053C.b(r0.f1157n - 1);
    L6:
        if (this.f1070n == null) goto L8;
        r52.i();
    L8:
        r52.f1069m = null;
        ((d0) r52.f1052B.f1203d).f1244s = null;
        if (r52.f1062a == false) goto L15;
        this.f1065d--;
        U.d r53 = (U.d) r52.f1066e.f2902b;
        int r12 = r53.f6956c;
        if (r12 <= 0) goto L15;
        Object[] r54 = r53.f6954a;
        int r22 = 0;
    L13:
        ((d0) ((F) r54[r22]).f1052B.f1203d).f1244s = null;
        r22 = r22 + 1;
        if (r22 < r12) goto L13;
    L15:
        D();
        K();
    }

    public final void K() {
        if (this.f1062a == false) goto L7;
        F r02 = s();
        if (r02 == null) goto L9;
        r02.K();
        return;
    L9:
        return;
    L7:
        this.f1076t = true;
    }

    public final boolean L(Y0.a r42) {
        if (r42 != null) goto L4;
        return false;
    L4:
        if (this.M != 3) goto L9;
        c();
    L9:
        return this.f1053C.f1161r.n0(r42.f7344a);
    }

    public final void N() {
        I.v r02 = this.f1066e;
        int r12 = ((U.d) r02.f2902b).f6956c;
    L3:
        r12 = r12 - 1;
        U.d r32 = (U.d) r02.f2902b;
        if ((-1) >= r12) goto L6;
        J((F) r32.f6954a[r12]);
        goto L3
    L6:
        r32.h();
        ((B.J) r02.f2903c).invoke();
    }

    public final void O(int r32, int r42) {
        if (r42 < 0) goto L9;
        int r43 = (r42 + r32) - 1;
        if (r32 > r43) goto L8;
    L5:
        I.v r02 = this.f1066e;
        J((F) ((U.d) r02.f2902b).f6954a[r43]);
        Object r12 = ((U.d) r02.f2902b).o(r43);
        ((B.J) r02.f2903c).invoke();
        F r13 = (F) r12;
        if (r43 == r32) goto L12;
        r43 = r43 - 1;
        goto L5
    L12:
        return;
    L8:
        return;
    L9:
        D5.b.O("count (" + r42 + ") must be greater than 0");
        throw null;
    }

    public final void P() {
        if (this.M != 3) goto L5;
        d();
    L5:
        L r02 = this.f1053C.f1161r;
        r02.getClass();
        r02.f1127f = true;     // Catch: Throwable -> L16
        if (r02.f1131o == false) goto L20;
        boolean r12 = r02.f1139w;     // Catch: Throwable -> L16
        r02.m0(r02.f1134r, r02.f1136t, r02.f1135s);     // Catch: Throwable -> L16
        if (r12 == true) goto L11;
    L18:
        r02.f1127f = false;
        return;
    L11:
        if (r02.f1120E == true) goto L18;
        F r13 = r02.f1126K.f1146a.s();     // Catch: Throwable -> L16
        if (r13 == null) goto L18;
        r13.S(false);     // Catch: Throwable -> L16
        goto L18
    L20:
        D5.b.P("replace called on unplaced item");     // Catch: Throwable -> L16
        throw null;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        r02.f1127f = false;
        throw th;
    }

    public final void Q(boolean r32) {
        if (this.f1062a == true) goto L8;
        E0.B r02 = this.f1070n;
        if (r02 == null) goto L9;
        r02.D(this, true, r32);
        return;
    L9:
        return;
    }

    public final void S(boolean r32) {
        if (this.f1062a == true) goto L8;
        E0.B r02 = this.f1070n;
        if (r02 == null) goto L9;
        r02.D(this, false, r32);
        return;
    L9:
        return;
    }

    public final void V() {
        U.d r02 = w();
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L10;
        Object[] r03 = r02.f6954a;
        int r22 = 0;
    L5:
        F r32 = (F) r03[r22];
        int r42 = r32.N;
        r32.M = r42;
        if (r42 == 3) goto L8;
        r32.V();
    L8:
        r22 = r22 + 1;
        if (r22 < r12) goto L5;
        return;
    }

    public final void W(Y0.b r22) {
        if (kotlin.jvm.internal.l.c(this.f1079w, r22) == true) goto L16;
        this.f1079w = r22;
        B();
        F r23 = s();
        if (r23 == null) goto L7;
        r23.z();
    L7:
        A();
        AbstractC1005p r24 = (AbstractC1005p) this.f1052B.f1205f;
    L8:
        if (r24 == null) goto L21;
        if ((r24.f11170c & 16) == 0) goto L13;
        ((o0) r24).k();
    L15:
        r24 = r24.f11173f;
        goto L8
    L13:
        if ((r24 instanceof C1179b) == false) goto L15;
        ((C1179b) r24).u0();
        goto L15
    L21:
        return;
    }

    public final void X(F r32) {
        if (kotlin.jvm.internal.l.c(r32, this.f1064c) == true) goto L18;
        this.f1064c = r32;
        if (r32 == null) goto L14;
        N r33 = this.f1053C;
        if (r33.f1162s != null) goto L9;
        r33.f1162s = new K(r33);
    L9:
        Y r34 = this.f1052B;
        d0 r02 = (d0) r34.f1203d;
        d0 r35 = ((C0138u) r34.f1202c).f1243r;
    L11:
        if (kotlin.jvm.internal.l.c(r02, r35) == true) goto L14;
        if (r02 == null) goto L14;
        r02.y0();
        r02 = r02.f1243r;
    L14:
        B();
        return;
    }

    public final void Y(B0.F r22) {
        if (kotlin.jvm.internal.l.c(this.f1077u, r22) == true) goto L9;
        this.f1077u = r22;
        I.v r02 = this.f1078v;
        if (r02 == null) goto L7;
        ((C0467e0) r02.f2903c).setValue(r22);
    L7:
        B();
        return;
    }

    public final void Z(InterfaceC1006q r32) {
        if (this.f1062a == true) goto L5;
    L8:
        boolean r02 = true;
    L10:
        if (r02 == true) goto L12;
        D5.b.O("Modifiers are not supported on virtual LayoutNodes");
        throw null;
    L12:
        if (this.L == false) goto L14;
        D5.b.O("modifier is updated when deactivated");
        throw null;
    L14:
        if (E() == false) goto L16;
        a(r32);
        return;
    L16:
        this.f1058H = r32;
        return;
    L5:
        if (this.f1057G == C1003n.f11167a) goto L8;
        r02 = false;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v0, types: [D0.Y] */
    public final void a(InterfaceC1006q r15) {
        this.f1057G = r15;
        ?? r6 = this.f1052B;
        AbstractC1005p r02 = (AbstractC1005p) r6.f1205f;
        AbstractC1005p r42 = a0.f1208a;
        if (r02 == r42) goto L112;
        r02.f11172e = r42;
        r42.f11173f = r02;
        U.d r8 = (U.d) r6.g;
        int r03 = 0;
        if (r8 == null) goto L7;
        int r12 = r8.f6956c;
    L8:
        U.d r22 = (U.d) r6.f1206h;
        if (r22 != null) goto L11;
        r22 = new U.d(new InterfaceC1004o[16]);
    L11:
        U.d r9 = r22;
        int r23 = r9.f6956c;
        if (r23 >= 16) goto L14;
        r23 = 16;
    L14:
        U.d r52 = new U.d(new InterfaceC1006q[r23]);
        r52.b(r15);
        A.L r152 = null;
    L16:
        if (r52.m() == false) goto L26;
        InterfaceC1006q r24 = (InterfaceC1006q) r52.o(r52.f6956c - 1);
        if ((r24 instanceof C1000k) == true) goto L19;
        if ((r24 instanceof InterfaceC1004o) == true) goto L22;
        if (r152 != null) goto L25;
        r152 = new A.L(1, r9);
    L25:
        r24.b(r152);
        r152 = r152;
        goto L16
    L22:
        r9.b(r24);
        goto L16
    L19:
        C1000k r25 = (C1000k) r24;
        r52.b(r25.f11164b);
        r52.b(r25.f11163a);
        goto L16
    L26:
        int r153 = r9.f6956c;
        r0 r11 = (r0) r6.f1204e;
        F r53 = (F) r6.f1201b;
        if (r153 != r12) goto L60;
        AbstractC1005p r154 = r42.f11173f;
        int r32 = 0;
    L29:
        if (r154 == null) goto L45;
        if (r32 >= r12) goto L45;
        if (r8 == null) goto L46;
        InterfaceC1004o r43 = (InterfaceC1004o) r8.f6954a[r32];
        InterfaceC1004o r122 = (InterfaceC1004o) r9.f6954a[r32];
        if (kotlin.jvm.internal.l.c(r43, r122) == false) goto L36;
        char r13 = 2;
    L39:
        if (r13 == 0) goto L44;
        if (r13 != 1) goto L43;
        Y.l(r43, r122, r154);
    L43:
        r154 = r154.f11173f;
        r32 = r32 + 1;
        goto L29
    L44:
        r154 = r154.f11172e;
        goto L45
    L36:
        if (AbstractC0990a.a(r43, r122) == false) goto L38;
        r13 = 1;
        goto L39
    L38:
        r13 = 0;
        goto L39
    L46:
        D5.b.Q("expected prior modifier list to be non-empty");
        throw null;
    L45:
        AbstractC1005p r44 = r154;
        if (r32 >= r12) goto L91;
        if (r8 == null) goto L58;
        if (r44 != null) goto L52;
        D5.b.Q("structuralUpdate requires a non-null tail");
        throw null;
    L52:
        if (r53.f1058H == null) goto L54;
        r03 = 1;
    L54:
        r6.j(r32, r8, r9, r44, r03 ^ 1);
    L55:
        r03 = 1;
        goto L91
    L58:
        D5.b.Q("expected prior modifier list to be non-empty");
        throw null;
    L91:
        r6.g = r9;
        if (r8 == null) goto L94;
        r8.h();
    L95:
        r6.f1206h = r8;
        Z r155 = a0.f1208a;
        ?? r14 = r155.f11173f;
        if (r14 == 0) goto L99;
        r11 = r14;
    L99:
        r11.f11172e = null;
        r155.f11173f = null;
        r155.f11171d = -1;
        r155.f11175m = null;
        if (r11 == r155) goto L110;
        r6.f1205f = r11;
        if (r03 == 0) goto L104;
        r6.k();
    L104:
        this.f1053C.h();
        if (this.f1064c == null) goto L107;
        return;
    L107:
        if (r6.f(512) == false) goto L135;
        X(this);
        return;
    L135:
        return;
    L110:
        D5.b.P("trimChain did not update the head");
        throw null;
    L94:
        r8 = null;
        goto L95
    L60:
        InterfaceC1006q r123 = r53.f1058H;
        if (r123 == null) goto L72;
        if (r12 != 0) goto L72;
        int r156 = 0;
    L65:
        if (r156 >= r9.f6956c) goto L67;
        r42 = Y.b((InterfaceC1004o) r9.f6954a[r156], r42);
        r156 = r156 + 1;
        goto L65
    L67:
        AbstractC1005p r157 = r11.f11172e;
    L68:
        if (r157 == null) goto L55;
        if (r157 == a0.f1208a) goto L55;
        r03 = r03 | r157.f11170c;
        r157.f11171d = r03;
        r157 = r157.f11172e;
    L72:
        if (r153 != 0) goto L86;
        if (r8 == null) goto L84;
        AbstractC1005p r158 = r42.f11173f;
        int r16 = 0;
    L75:
        if (r158 == null) goto L79;
        if (r16 >= r8.f6956c) goto L79;
        r158 = Y.c(r158).f11173f;
        r16 = r16 + 1;
    L79:
        F r159 = r53.s();
        if (r159 == null) goto L82;
        C0138u r1510 = (C0138u) r159.f1052B.f1202c;
    L83:
        C0138u r17 = (C0138u) r6.f1202c;
        r17.f1244s = r1510;
        r6.f1203d = r17;
        goto L91
    L82:
        r1510 = null;
        goto L83
    L84:
        D5.b.Q("expected prior modifier list to be non-empty");
        throw null;
    L86:
        if (r8 != null) goto L88;
        r8 = new U.d(new InterfaceC1004o[16]);
    L88:
        if (r123 == null) goto L90;
        r03 = 1;
    L90:
        r6.j(0, r8, r9, r42, r03 ^ 1);
        goto L55
    L7:
        r12 = 0;
        goto L8
    L112:
        D5.b.P("padChain called on already padded chain");
        throw null;
    }

    public final void a0() {
        if (this.f1065d > 0) goto L5;
        return;
    L5:
        if (this.f1068l == false) goto L25;
        int r02 = 0;
        this.f1068l = false;
        U.d r12 = this.f1067f;
        if (r12 != null) goto L9;
        r12 = new U.d(new F[16]);
        this.f1067f = r12;
    L9:
        r12.h();
        U.d r22 = (U.d) this.f1066e.f2902b;
        int r32 = r22.f6956c;
        if (r32 <= 0) goto L18;
        Object[] r23 = r22.f6954a;
    L12:
        F r42 = (F) r23[r02];
        if (r42.f1062a == false) goto L15;
        U.d r43 = r42.w();
        r12.c(r12.f6956c, r43);
    L16:
        r02 = r02 + 1;
        if (r02 < r32) goto L12;
    L15:
        r12.b(r42);
    L18:
        N r03 = this.f1053C;
        r03.f1161r.f1116A = true;
        K r04 = r03.f1162s;
        if (r04 == null) goto L26;
        r04.f1113x = true;
        return;
    L26:
        return;
    }

    public final void b(E0.B r10) {
        if (this.f1070n != null) goto L5;
        boolean r02 = true;
    L7:
        if (r02 == false) goto L101;
        F r03 = this.f1069m;
        if (r03 != null) goto L11;
    L23:
        F r04 = s();
        N r42 = this.f1053C;
        if (r04 != null) goto L28;
        r42.f1161r.f1139w = true;
        K r52 = r42.f1162s;
        if (r52 == null) goto L28;
        r52.f1110u = true;
    L28:
        Y r53 = this.f1052B;
        d0 r6 = (d0) r53.f1203d;
        if (r04 == null) goto L31;
        C0138u r7 = (C0138u) r04.f1052B.f1202c;
    L32:
        r6.f1244s = r7;
        this.f1070n = r10;
        if (r04 == null) goto L35;
        int r62 = r04.f1072p;
    L36:
        this.f1072p = r62 + 1;
        InterfaceC1006q r63 = this.f1058H;
        if (r63 == null) goto L39;
        a(r63);
    L39:
        this.f1058H = null;
        if (r53.f(8) == false) goto L42;
        C();
    L42:
        r10.getClass();
        F r32 = this.f1069m;
        if (r32 == null) goto L46;
        F r33 = r32.f1064c;
        if (r33 == null) goto L46;
    L47:
        X(r33);
        if (this.f1064c != null) goto L53;
        if (r53.f(512) == false) goto L53;
        X(this);
    L53:
        if (this.L == true) goto L57;
        AbstractC1005p r34 = (AbstractC1005p) r53.f1205f;
    L55:
        if (r34 == null) goto L57;
        r34.k0();
        r34 = r34.f11173f;
    L57:
        U.d r35 = (U.d) this.f1066e.f2902b;
        int r64 = r35.f6956c;
        if (r64 <= 0) goto L63;
        Object[] r36 = r35.f6954a;
        int r72 = 0;
    L60:
        ((F) r36[r72]).b(r10);
        r72 = r72 + 1;
        if (r72 < r64) goto L60;
    L63:
        if (this.L == true) goto L65;
        r53.i();
    L65:
        B();
        if (r04 == null) goto L68;
        r04.B();
    L68:
        d0 r05 = (d0) r53.f1203d;
        d0 r37 = ((C0138u) r53.f1202c).f1243r;
    L70:
        if (kotlin.jvm.internal.l.c(r05, r37) == true) goto L76;
        if (r05 == null) goto L76;
        r05.Y0(r05.f1247v, true);
        i0 r65 = r05.f1241I;
        if (r65 == null) goto L75;
        r65.invalidate();
    L75:
        r05 = r05.f1243r;
    L76:
        b1.b r06 = this.f1059I;
        if (r06 == null) goto L79;
        r06.invoke(r10);
    L79:
        r42.h();
        if (this.L == true) goto L100;
        AbstractC1005p r102 = (AbstractC1005p) r53.f1205f;
        if ((r102.f11171d & 7168) == 0) goto L113;
    L83:
        if (r102 == null) goto L114;
        int r07 = r102.f11170c;
        if ((r07 & 1024) == 0) goto L87;
        boolean r38 = true;
    L89:
        if ((r07 & 2048) == 0) goto L91;
        boolean r43 = true;
    L92:
        boolean r39 = r38 | r43;
        if ((r07 & 4096) == 0) goto L95;
        boolean r08 = true;
    L97:
        if ((r08 | r39) == false) goto L99;
        e0.a(r102);
    L99:
        r102 = r102.f11173f;
        goto L83
    L95:
        r08 = false;
        goto L97
    L91:
        r43 = false;
        goto L92
    L87:
        r38 = false;
        goto L89
    L114:
        return;
    L113:
        return;
    L100:
        return;
    L46:
        r33 = this.f1064c;
        goto L47
    L35:
        r62 = -1;
        goto L36
    L31:
        r7 = null;
        goto L32
    L11:
        if (kotlin.jvm.internal.l.c(r03.f1070n, r10) == true) goto L23;
        StringBuilder r09 = new StringBuilder("Attaching to a different owner(");
        r09.append(r10);
        r09.append(") than the parent's owner(");
        F r103 = s();
        if (r103 == null) goto L16;
        E0.B r104 = r103.f1070n;
    L17:
        r09.append(r104);
        r09.append("). This tree: ");
        r09.append(f(0));
        r09.append(" Parent tree: ");
        F r105 = this.f1069m;
        if (r105 == null) goto L20;
        String r106 = r105.f(0);
    L21:
        r09.append(r106);
        D5.b.P(r09.toString());
        throw null;
    L20:
        r106 = null;
        goto L21
    L16:
        r104 = null;
        goto L17
    L101:
        D5.b.P("Cannot attach " + this + " as it already is attached.  Tree: " + f(0));
        throw null;
    L5:
        r02 = false;
        goto L7
    }

    public final void c() {
        this.N = this.M;
        this.M = 3;
        U.d r12 = w();
        int r22 = r12.f6956c;
        if (r22 <= 0) goto L10;
        Object[] r13 = r12.f6954a;
        int r32 = 0;
    L5:
        F r42 = (F) r13[r32];
        if (r42.M == 3) goto L8;
        r42.c();
    L8:
        r32 = r32 + 1;
        if (r32 < r22) goto L5;
        return;
    }

    public final void d() {
        this.N = this.M;
        this.M = 3;
        U.d r02 = w();
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L10;
        Object[] r03 = r02.f6954a;
        int r22 = 0;
    L5:
        F r32 = (F) r03[r22];
        if (r32.M != 2) goto L8;
        r32.d();
    L8:
        r22 = r22 + 1;
        if (r22 < r12) goto L5;
        return;
    }

    @Override // S.InterfaceC0476j
    public final void e() {
        if (E() == false) goto L35;
        b1.o r02 = this.f1071o;
        if (r02 == null) goto L7;
        r02.e();
    L7:
        B0.B r03 = this.f1054D;
        if (r03 == null) goto L10;
        r03.c(false);
    L10:
        boolean r04 = this.L;
        Y r22 = this.f1052B;
        if (r04 == false) goto L13;
        this.L = false;
        C();
    L30:
        this.f1063b = K0.k.f3369a.addAndGet(1);
        AbstractC1005p r05 = (AbstractC1005p) r22.f1205f;
    L31:
        if (r05 == null) goto L33;
        r05.k0();
        r05 = r05.f11173f;
        goto L31
    L33:
        r22.i();
        U(this);
        return;
    L13:
        AbstractC1005p r06 = (r0) r22.f1204e;
    L14:
        if (r06 == null) goto L19;
        if (r06.f11180r == false) goto L18;
        r06.p0();
    L18:
        r06 = r06.f11172e;
        goto L14
    L19:
        AbstractC1005p r07 = (r0) r22.f1204e;
        AbstractC1005p r12 = r07;
    L20:
        if (r12 == null) goto L25;
        if (r12.f11180r == false) goto L24;
        r12.r0();
    L24:
        r12 = r12.f11172e;
    L25:
        if (r07 == null) goto L30;
        if (r07.f11180r == false) goto L29;
        r07.l0();
    L29:
        r07 = r07.f11172e;
        goto L25
    L35:
        D5.b.O("onReuse is only expected on attached node");
        throw null;
    }

    public final String f(int r8) {
        StringBuilder r02 = new StringBuilder();
        int r22 = 0;
    L3:
        if (r22 >= r8) goto L5;
        r02.append("  ");
        r22 = r22 + 1;
        goto L3
    L5:
        r02.append("|-");
        r02.append(toString());
        r02.append('\n');
        U.d r23 = w();
        int r32 = r23.f6956c;
        if (r32 <= 0) goto L10;
        Object[] r24 = r23.f6954a;
        int r42 = 0;
    L8:
        r02.append(((F) r24[r42]).f(r8 + 1));
        r42 = r42 + 1;
        if (r42 < r32) goto L8;
    L10:
        String r03 = r02.toString();
        if (r8 != 0) goto L17;
        String r04 = r03.substring(0, r03.length() - 1);
        kotlin.jvm.internal.l.f(r04, "this as java.lang.String…ing(startIndex, endIndex)");
        return r04;
    L17:
        return r03;
    }

    @Override // S.InterfaceC0476j
    public final void g() {
        b1.o r02 = this.f1071o;
        if (r02 == null) goto L5;
        r02.g();
    L5:
        B0.B r03 = this.f1054D;
        if (r03 == null) goto L8;
        r03.g();
    L8:
        Y r04 = this.f1052B;
        d0 r12 = (d0) r04.f1203d;
        d0 r05 = ((C0138u) r04.f1202c).f1243r;
    L10:
        if (kotlin.jvm.internal.l.c(r12, r05) == true) goto L16;
        if (r12 == null) goto L21;
        r12.f1245t = true;
        r12.f1239G.invoke();
        if (r12.f1241I == null) goto L15;
        r12.Y0(null, false);
        r12.f1242q.S(false);
    L15:
        r12 = r12.f1243r;
        goto L10
    L21:
        return;
    }

    @Override // S.InterfaceC0476j
    public final void h() {
        b1.o r02 = this.f1071o;
        if (r02 == null) goto L5;
        r02.h();
    L5:
        B0.B r03 = this.f1054D;
        if (r03 == null) goto L8;
        r03.c(true);
    L8:
        this.L = true;
        Y r04 = this.f1052B;
        AbstractC1005p r12 = (r0) r04.f1204e;
    L9:
        if (r12 == null) goto L14;
        if (r12.f11180r == false) goto L13;
        r12.p0();
    L13:
        r12 = r12.f11172e;
        goto L9
    L14:
        AbstractC1005p r05 = (r0) r04.f1204e;
        AbstractC1005p r13 = r05;
    L15:
        if (r13 == null) goto L20;
        if (r13.f11180r == false) goto L19;
        r13.r0();
    L19:
        r13 = r13.f11172e;
    L20:
        if (r05 == null) goto L26;
        if (r05.f11180r == false) goto L24;
        r05.l0();
    L24:
        r05 = r05.f11172e;
        goto L20
    L26:
        if (E() == false) goto L38;
        C();
        return;
    }

    public final void i() {
        E0.B r02 = this.f1070n;
        if (r02 != null) goto L10;
        StringBuilder r03 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
        F r32 = s();
        if (r32 == null) goto L7;
        String r22 = r32.f(0);
    L8:
        r03.append(r22);
        D5.b.Q(r03.toString());
        throw null;
    L7:
        r22 = null;
        goto L8
    L10:
        F r33 = s();
        N r42 = this.f1053C;
        if (r33 == null) goto L15;
        r33.z();
        r33.B();
        r42.f1161r.f1132p = 3;
        K r34 = r42.f1162s;
        if (r34 == null) goto L15;
        r34.f1103n = 3;
    L15:
        G r35 = r42.f1161r.f1141y;
        r35.f1084b = true;
        r35.f1085c = false;
        r35.f1087e = false;
        r35.f1086d = false;
        r35.f1088f = false;
        r35.g = false;
        r35.f1089h = null;
        K r36 = r42.f1162s;
        if (r36 == null) goto L20;
        G r37 = r36.f1111v;
        if (r37 == null) goto L20;
        r37.f1084b = true;
        r37.f1085c = false;
        r37.f1087e = false;
        r37.f1086d = false;
        r37.f1088f = false;
        r37.g = false;
        r37.f1089h = null;
    L20:
        b1.c r38 = this.f1060J;
        if (r38 == null) goto L23;
        r38.invoke(r02);
    L23:
        Y r6 = this.f1052B;
        if (r6.f(8) == false) goto L26;
        C();
    L26:
        AbstractC1005p r39 = (r0) r6.f1204e;
        AbstractC1005p r62 = r39;
    L27:
        if (r62 == null) goto L32;
        if (r62.f11180r == false) goto L31;
        r62.r0();
    L31:
        r62 = r62.f11172e;
        goto L27
    L32:
        this.f1073q = true;
        U.d r63 = (U.d) this.f1066e.f2902b;
        int r7 = r63.f6956c;
        if (r7 <= 0) goto L37;
        Object[] r64 = r63.f6954a;
        int r8 = 0;
    L35:
        ((F) r64[r8]).i();
        r8 = r8 + 1;
        if (r8 < r7) goto L35;
    L37:
        this.f1073q = false;
    L38:
        if (r39 == null) goto L43;
        if (r39.f11180r == false) goto L42;
        r39.l0();
    L42:
        r39 = r39.f11172e;
        goto L38
    L43:
        U r310 = r02.M;
        I.v r65 = r310.f1187b;
        ((I.v) r65.f2902b).T(this);
        ((I.v) r65.f2903c).T(this);
        ((U.d) r310.f1190e.f2902b).n(this);
        r02.f1728E = true;
        this.f1070n = null;
        X(null);
        this.f1072p = 0;
        L r04 = r42.f1161r;
        r04.f1129m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        r04.f1128l = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        r04.f1139w = false;
        K r05 = r42.f1162s;
        if (r05 == null) goto L55;
        r05.f1102m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        r05.f1101l = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        r05.f1110u = false;
        return;
    }

    public final void j(l0.r r22, C1485b r32) {
        ((d0) this.f1052B.f1203d).v0(r22, r32);
    }

    public final void k() {
        if (this.f1064c == null) goto L5;
        R(this, false, 5);
    L6:
        L r02 = this.f1053C.f1161r;
        if (r02.f1130n == false) goto L9;
        Y0.a r22 = new Y0.a(r02.f426d);
    L10:
        if (r22 == null) goto L14;
        E0.B r03 = this.f1070n;
        if (r03 == null) goto L18;
        r03.x(this, r22.f7344a);
        return;
    L18:
        return;
    L14:
        E0.B r04 = this.f1070n;
        if (r04 == null) goto L20;
        r04.w(true);
        return;
    L20:
        return;
    L9:
        r22 = null;
        goto L10
    L5:
        T(this, false, 5);
        goto L6
    }

    public final List l() {
        K r02 = this.f1053C.f1162s;
        kotlin.jvm.internal.l.d(r02);
        N r12 = r02.f1099C;
        r12.f1146a.n();
        boolean r22 = r02.f1113x;
        U.d r32 = r02.f1112w;
        if (r22 == false) goto L18;
        F r13 = r12.f1146a;
        U.d r23 = r13.w();
        int r42 = r23.f6956c;
        if (r42 <= 0) goto L14;
        Object[] r24 = r23.f6954a;
        int r6 = 0;
    L8:
        F r7 = (F) r24[r6];
        if (r32.f6956c > r6) goto L11;
        K r72 = r7.f1053C.f1162s;
        kotlin.jvm.internal.l.d(r72);
        r32.b(r72);
    L12:
        r6 = r6 + 1;
        if (r6 < r42) goto L8;
    L11:
        K r73 = r7.f1053C.f1162s;
        kotlin.jvm.internal.l.d(r73);
        Object[] r8 = r32.f6954a;
        Object r9 = r8[r6];
        r8[r6] = r73;
    L14:
        r32.p(((U.a) r13.n()).f6948a.f6956c, r32.f6956c);
        r02.f1113x = false;
        return r32.g();
    L18:
        return r32.g();
    }

    public final List m() {
        return this.f1053C.f1161r.e0();
    }

    public final List n() {
        return w().g();
    }

    public final K0.j o() {
        if (E() == true) goto L5;
        return null;
    L5:
        if (this.L == false) goto L8;
        return null;
    L8:
        if (this.f1052B.f(8) == false) goto L15;
        if (this.f1074r != null) goto L15;
        kotlin.jvm.internal.x r02 = new kotlin.jvm.internal.x();
        r02.f12981a = new K0.j();
        l0 r12 = ((E0.B) I.a(this)).getSnapshotObserver();
        C0110l r22 = new C0110l(2, this, r02);
        r12.a(this, r12.f1291d, r22);
        K0.j r03 = (K0.j) r02.f12981a;
        this.f1074r = r03;
        return r03;
    L15:
        return this.f1074r;
    }

    public final List p() {
        return ((U.d) this.f1066e.f2902b).g();
    }

    public final int q() {
        K r02 = this.f1053C.f1162s;
        if (r02 == null) goto L6;
        int r03 = r02.f1103n;
        if (r03 == 0) goto L6;
        return r03;
    L6:
        return 3;
    }

    public final I.v r() {
        I.v r02 = this.f1078v;
        if (r02 != null) goto L6;
        I.v r03 = new I.v(this, this.f1077u);
        this.f1078v = r03;
        return r03;
    L6:
        return r02;
    }

    public final F s() {
        F r02 = this.f1069m;
    L3:
        if (r02 == null) goto L7;
        if (r02.f1062a != true) goto L7;
        r02 = r02.f1069m;
    L7:
        return r02;
    }

    public final int t() {
        return this.f1053C.f1161r.f1129m;
    }

    public final String toString() {
        return E0.Y.z(this) + " children: " + ((U.a) n()).f6948a.f6956c + " measurePolicy: " + this.f1077u;
    }

    @Override // D0.k0
    public final boolean u() {
        return E();
    }

    public final U.d v() {
        boolean r02 = this.f1076t;
        U.d r12 = this.f1075s;
        if (r02 == false) goto L5;
        r12.h();
        U.d r03 = w();
        r12.c(r12.f6956c, r03);
        r12.q(f1050Q);
        this.f1076t = false;
    L5:
        return r12;
    }

    public final U.d w() {
        a0();
        if (this.f1065d == 0) goto L7;
        U.d r02 = this.f1067f;
        kotlin.jvm.internal.l.d(r02);
        return r02;
    L7:
        return (U.d) this.f1066e.f2902b;
    }

    public final void x(long r11, C0136s r13, boolean r14, boolean r15) {
        Y r02 = this.f1052B;
        d0 r12 = (d0) r02.f1203d;
        l0.O r22 = d0.f1231J;
        long r52 = r12.A0(r11);
        ((d0) r02.f1203d).H0(d0.M, r52, r13, r14, r15);
    }

    public final void y(int r7, F r8) {
        if (r8.f1069m != null) goto L5;
        boolean r02 = true;
    L7:
        if (r02 == true) goto L15;
        StringBuilder r72 = new StringBuilder("Cannot insert ");
        r72.append(r8);
        r72.append(" because it already has a parent. This tree: ");
        r72.append(f(0));
        r72.append(" Other tree: ");
        F r82 = r8.f1069m;
        if (r82 == null) goto L11;
        String r83 = r82.f(0);
    L12:
        r72.append(r83);
        D5.b.P(r72.toString());
        throw null;
    L11:
        r83 = null;
        goto L12
    L15:
        if (r8.f1070n != null) goto L26;
        r8.f1069m = this;
        I.v r03 = this.f1066e;
        ((U.d) r03.f2902b).a(r7, r8);
        ((B.J) r03.f2903c).invoke();
        K();
        if (r8.f1062a == false) goto L19;
        this.f1065d++;
    L19:
        D();
        E0.B r73 = this.f1070n;
        if (r73 == null) goto L23;
        r8.b(r73);
    L23:
        if (r8.f1053C.f1157n <= 0) goto L28;
        N r74 = this.f1053C;
        r74.b(r74.f1157n + 1);
        return;
    L28:
        return;
    L26:
        D5.b.P("Cannot insert " + r8 + " because it already has an owner. This tree: " + f(0) + " Other tree: " + r8.f(0));
        throw null;
    L5:
        r02 = false;
        goto L7
    }

    public final void z() {
        if (this.f1056F == false) goto L15;
        Y r02 = this.f1052B;
        d0 r22 = (C0138u) r02.f1202c;
        d0 r03 = ((d0) r02.f1203d).f1244s;
        this.f1055E = null;
    L6:
        if (kotlin.jvm.internal.l.c(r22, r03) == true) goto L15;
        if (r22 == null) goto L9;
        i0 r32 = r22.f1241I;
    L10:
        if (r32 != null) goto L11;
        if (r22 != null) goto L13;
        r22 = null;
        goto L6
    L13:
        r22 = r22.f1244s;
        goto L6
    L11:
        this.f1055E = r22;
        goto L15
    L9:
        r32 = null;
    L15:
        d0 r04 = this.f1055E;
        if (r04 != null) goto L18;
    L22:
        if (r04 == null) goto L24;
        r04.J0();
        return;
    L24:
        F r05 = s();
        if (r05 == null) goto L36;
        r05.z();
        return;
    L36:
        return;
    L18:
        if (r04.f1241I != null) goto L22;
        D5.b.Q("layer was not set");
        throw null;
    }

    public F(int r42, boolean r52) {
        this.f1062a = r52;
        this.f1063b = r42;
        U.d r53 = new U.d(new F[16]);
        B.J r12 = new B.J(this, 5);
        this.f1066e = new I.v(7, r53, r12);
        this.f1075s = new U.d(new F[16]);
        this.f1076t = true;
        this.f1077u = f1048O;
        this.f1079w = I.f1093a;
        this.f1080x = Y0.k.f7360a;
        this.f1081y = f1049P;
        InterfaceC0499v.f6591i.getClass();
        this.f1082z = C0497u.f6588b;
        this.M = 3;
        this.N = 3;
        this.f1052B = new Y(this);
        this.f1053C = new N(this);
        this.f1056F = true;
        this.f1057G = C1003n.f11167a;
    }
}
