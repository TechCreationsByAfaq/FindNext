package D0;

import A.AbstractC0028w;
import B.C0045n;
import B0.C0062l;
import C.C0110l;
import java.util.List;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class L extends B0.O implements B0.E, InterfaceC0119a, W {

    /* renamed from: A, reason: collision with root package name */
    public boolean f1116A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f1117B;

    /* renamed from: C, reason: collision with root package name */
    public final B.J f1118C;

    /* renamed from: D, reason: collision with root package name */
    public float f1119D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f1120E;

    /* renamed from: F, reason: collision with root package name */
    public B5.c f1121F;

    /* renamed from: G, reason: collision with root package name */
    public long f1122G;

    /* renamed from: H, reason: collision with root package name */
    public float f1123H;

    /* renamed from: I, reason: collision with root package name */
    public final C0110l f1124I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f1125J;

    /* renamed from: K, reason: collision with root package name */
    public final /* synthetic */ N f1126K;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1127f;

    /* renamed from: l, reason: collision with root package name */
    public int f1128l;

    /* renamed from: m, reason: collision with root package name */
    public int f1129m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f1130n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1131o;

    /* renamed from: p, reason: collision with root package name */
    public int f1132p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1133q;

    /* renamed from: r, reason: collision with root package name */
    public long f1134r;

    /* renamed from: s, reason: collision with root package name */
    public B5.c f1135s;

    /* renamed from: t, reason: collision with root package name */
    public float f1136t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1137u;

    /* renamed from: v, reason: collision with root package name */
    public Object f1138v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f1139w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f1140x;

    /* renamed from: y, reason: collision with root package name */
    public final G f1141y;

    /* renamed from: z, reason: collision with root package name */
    public final U.d f1142z;

    public L(N r6) {
        this.f1126K = r6;
        this.f1128l = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f1129m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f1132p = 3;
        this.f1134r = 0;
        this.f1137u = true;
        this.f1141y = new G(this, 0);
        this.f1142z = new U.d(new L[16]);
        this.f1116A = true;
        this.f1118C = new B.J(this, 6);
        this.f1122G = 0;
        this.f1124I = new C0110l(3, r6, this);
    }

    @Override // D0.InterfaceC0119a
    public final void C(C0045n r52) {
        U.d r02 = this.f1126K.f1146a.w();
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L7;
        Object[] r03 = r02.f6954a;
        int r22 = 0;
    L5:
        r52.invoke(((F) r03[r22]).f1053C.f1161r);
        r22 = r22 + 1;
        if (r22 < r12) goto L5;
        return;
    }

    @Override // D0.W
    public final void J(boolean r32) {
        N r02 = this.f1126K;
        boolean r12 = r02.a().f1171f;
        if (r32 == r12) goto L6;
        r02.a().f1171f = r12;
        this.f1125J = true;
        return;
    }

    @Override // B0.E
    public final int R(int r22) {
        k0();
        return this.f1126K.a().R(r22);
    }

    @Override // D0.InterfaceC0119a
    public final void S() {
        F.T(this.f1126K.f1146a, false, 7);
    }

    @Override // B0.E
    public final int T(int r22) {
        k0();
        return this.f1126K.a().T(r22);
    }

    @Override // B0.E
    public final int U(int r22) {
        k0();
        return this.f1126K.a().U(r22);
    }

    @Override // B0.O
    public final int V(C0062l r7) {
        N r02 = this.f1126K;
        F r12 = r02.f1146a.s();
        if (r12 == null) goto L5;
        int r13 = r12.f1053C.f1148c;
    L6:
        G r42 = this.f1141y;
        if (r13 != 1) goto L9;
        r42.f1085c = true;
    L16:
        this.f1133q = true;
        int r72 = r02.a().V(r7);
        this.f1133q = false;
        return r72;
    L9:
        F r14 = r02.f1146a.s();
        if (r14 == null) goto L12;
        int r15 = r14.f1053C.f1148c;
    L14:
        if (r15 != 3) goto L16;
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
        return this.f1126K.a().X();
    }

    @Override // B0.O
    public final int Y() {
        return this.f1126K.a().Y();
    }

    @Override // B0.E
    public final B0.O a(long r52) {
        N r02 = this.f1126K;
        F r12 = r02.f1146a;
        if (r12.M != 3) goto L5;
        r12.c();
    L5:
        F r13 = r02.f1146a;
        if (AbstractC0124f.r(r13) == false) goto L8;
        K r03 = r02.f1162s;
        kotlin.jvm.internal.l.d(r03);
        r03.f1103n = 3;
        r03.a(r52);
    L8:
        F r04 = r13.s();
        if (r04 != null) goto L11;
        this.f1132p = 3;
    L27:
        n0(r52);
        return this;
    L11:
        if (this.f1132p != 3) goto L13;
    L17:
        N r05 = r04.f1053C;
        int r14 = AbstractC1756i.e(r05.f1148c);
        if (r14 == 0) goto L24;
        int r22 = 2;
        if (r14 != 2) goto L23;
    L25:
        this.f1132p = r22;
        goto L27
    L23:
        throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0028w.w(r05.f1148c)));
    L24:
        r22 = 1;
        goto L25
    L13:
        if (r13.f1051A == true) goto L17;
        D5.b.P("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        throw null;
    }

    @Override // B0.O
    public final void a0(long r8, float r10, B5.c r11) {
        this.f1140x = true;
        boolean r12 = Y0.h.a(r8, this.f1134r);
        N r32 = this.f1126K;
        if (r12 == false) goto L7;
        if (this.f1125J == true) goto L7;
    L15:
        if (AbstractC0124f.r(r32.f1146a) == false) goto L25;
        d0 r02 = r32.a().f1244s;
        F r13 = r32.f1146a;
        if (r02 == null) goto L20;
        B0.N r03 = r02.f1174n;
        if (r03 == null) goto L20;
    L21:
        K r42 = r32.f1162s;
        kotlin.jvm.internal.l.d(r42);
        F r14 = r13.s();
        if (r14 == null) goto L24;
        r14.f1053C.j = 0;
    L24:
        r42.f1102m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        B0.N.d(r03, r42, (int) (r8 >> 32), (int) (4294967295L & r8));
    L20:
        r03 = ((E0.B) I.a(r13)).getPlacementScope();
    L25:
        K r04 = r32.f1162s;
        if (r04 != null) goto L28;
    L32:
        m0(r8, r10, r11);
        return;
    L28:
        if (r04.f1105p == true) goto L32;
        D5.b.P("Error: Placement happened before lookahead.");
        throw null;
    L7:
        if (r32.f1156m == false) goto L9;
    L12:
        r32.f1150e = true;
        this.f1125J = false;
    L13:
        j0();
        goto L15
    L9:
        if (r32.f1155l == true) goto L12;
        if (this.f1125J == false) goto L13;
        goto L12
    }

    @Override // B0.E
    public final int c(int r22) {
        k0();
        return this.f1126K.a().c(r22);
    }

    public final List e0() {
        N r02 = this.f1126K;
        r02.f1146a.a0();
        boolean r12 = this.f1116A;
        U.d r22 = this.f1142z;
        if (r12 == false) goto L5;
        F r03 = r02.f1146a;
        U.d r13 = r03.w();
        int r32 = r13.f6956c;
        if (r32 <= 0) goto L15;
        Object[] r14 = r13.f6954a;
        int r52 = 0;
    L9:
        F r6 = (F) r14[r52];
        if (r22.f6956c > r52) goto L12;
        r22.b(r6.f1053C.f1161r);
    L13:
        r52 = r52 + 1;
        if (r52 < r32) goto L9;
    L12:
        L r62 = r6.f1053C.f1161r;
        Object[] r7 = r22.f6954a;
        Object r8 = r7[r52];
        r7[r52] = r62;
    L15:
        r22.p(((U.a) r03.n()).f6948a.f6956c, r22.f6956c);
        this.f1116A = false;
        return r22.g();
    L5:
        return r22.g();
    }

    public final void g0() {
        boolean r02 = this.f1139w;
        this.f1139w = true;
        F r22 = this.f1126K.f1146a;
        if (r02 == true) goto L10;
        N r03 = r22.f1053C;
        if (r03.f1149d == false) goto L8;
        F.T(r22, true, 6);
        goto L10
    L8:
        if (r03.g == false) goto L10;
        F.R(r22, true, 6);
    L10:
        Y r04 = r22.f1052B;
        d0 r12 = (d0) r04.f1203d;
        d0 r05 = ((C0138u) r04.f1202c).f1243r;
    L12:
        if (kotlin.jvm.internal.l.c(r12, r05) == true) goto L18;
        if (r12 == null) goto L18;
        if (r12.f1240H == false) goto L17;
        r12.J0();
    L17:
        r12 = r12.f1243r;
    L18:
        U.d r06 = r22.w();
        int r13 = r06.f6956c;
        if (r13 <= 0) goto L26;
        Object[] r07 = r06.f6954a;
        int r23 = 0;
    L21:
        F r32 = (F) r07[r23];
        if (r32.t() == Integer.MAX_VALUE) goto L24;
        r32.f1053C.f1161r.g0();
        F.U(r32);
    L24:
        r23 = r23 + 1;
        if (r23 < r13) goto L21;
        return;
    }

    public final void i0() {
        if (this.f1139w == false) goto L17;
        int r02 = 0;
        this.f1139w = false;
        N r12 = this.f1126K;
        Y r22 = r12.f1146a.f1052B;
        d0 r32 = (d0) r22.f1203d;
        d0 r23 = ((C0138u) r22.f1202c).f1243r;
    L6:
        if (kotlin.jvm.internal.l.c(r32, r23) == true) goto L12;
        if (r32 == null) goto L12;
        if (r32.f1241I == null) goto L11;
        r32.Y0(null, false);
        r32.f1242q.S(false);
    L11:
        r32 = r32.f1243r;
    L12:
        U.d r13 = r12.f1146a.w();
        int r24 = r13.f6956c;
        if (r24 <= 0) goto L24;
        Object[] r14 = r13.f6954a;
    L15:
        ((F) r14[r02]).f1053C.f1161r.i0();
        r02 = r02 + 1;
        if (r02 < r24) goto L15;
        return;
    L24:
        return;
    }

    @Override // B0.O, B0.E
    public final Object j() {
        return this.f1138v;
    }

    public final void j0() {
        N r02 = this.f1126K;
        if (r02.f1157n <= 0) goto L16;
        U.d r03 = r02.f1146a.w();
        int r12 = r03.f6956c;
        if (r12 <= 0) goto L19;
        Object[] r04 = r03.f6954a;
        int r32 = 0;
    L7:
        F r42 = (F) r04[r32];
        N r52 = r42.f1053C;
        if (r52.f1155l == true) goto L12;
        if (r52.f1156m == true) goto L12;
    L14:
        r52.f1161r.j0();
        r32 = r32 + 1;
        if (r32 < r12) goto L7;
        return;
    L12:
        if (r52.f1150e == true) goto L14;
        r42.S(false);
        goto L14
    L19:
        return;
    }

    public final void k0() {
        N r02 = this.f1126K;
        F.T(r02.f1146a, false, 7);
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

    @Override // D0.InterfaceC0119a
    public final C0138u l() {
        return (C0138u) this.f1126K.f1146a.f1052B.f1202c;
    }

    public final void l0() {
        this.f1120E = true;
        N r12 = this.f1126K;
        F r22 = r12.f1146a.s();
        float r32 = l().f1235C;
        Y r13 = r12.f1146a.f1052B;
        d0 r42 = (d0) r13.f1203d;
    L4:
        if (r42 == ((C0138u) r13.f1202c)) goto L7;
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
        A r43 = (A) r42;
        r32 = r32 + r43.f1235C;
        r42 = r43.f1243r;
        goto L4
    L7:
        if (r32 == this.f1119D) goto L15;
        this.f1119D = r32;
        if (r22 == null) goto L12;
        r22.K();
    L12:
        if (r22 == null) goto L15;
        r22.z();
    L15:
        if (this.f1139w == true) goto L22;
        if (r22 == null) goto L18;
        r22.z();
    L18:
        g0();
        if (this.f1127f == false) goto L22;
        if (r22 == null) goto L22;
        r22.S(false);
    L22:
        if (r22 != null) goto L24;
        this.f1129m = 0;
    L33:
        v();
        return;
    L24:
        if (this.f1127f == true) goto L33;
        N r14 = r22.f1053C;
        if (r14.f1148c != 3) goto L33;
        if (this.f1129m != Integer.MAX_VALUE) goto L30;
        int r23 = r14.f1154k;
        this.f1129m = r23;
        r14.f1154k = r23 + 1;
        goto L33
    L30:
        D5.b.P("Place was called on a node which was placed already");
        throw null;
    }

    public final void m0(long r52, float r7, B5.c r8) {
        N r02 = this.f1126K;
        F r12 = r02.f1146a;
        if (r12.L == true) goto L12;
        r02.f1148c = 3;
        this.f1134r = r52;
        this.f1136t = r7;
        this.f1135s = r8;
        this.f1131o = true;
        this.f1120E = false;
        j0 r13 = I.a(r12);
        if (r02.f1150e == false) goto L7;
    L9:
        this.f1141y.g = false;
        r02.d(false);
        this.f1121F = r8;
        this.f1122G = r52;
        this.f1123H = r7;
        l0 r53 = ((E0.B) r13).getSnapshotObserver();
        C0123e r6 = r53.f1293f;
        r53.a(r02.f1146a, r6, this.f1124I);
    L10:
        r02.f1148c = 5;
        return;
    L7:
        if (this.f1139w == false) goto L9;
        d0 r14 = r02.a();
        r14.Q0(Y0.h.c(r52, r14.f427e), r7, r8);
        l0();
        goto L10
    L12:
        D5.b.O("place is called on a deactivated node");
        throw null;
    }

    public final boolean n0(long r10) {
        N r02 = this.f1126K;
        F r12 = r02.f1146a;
        if (r12.L == true) goto L41;
        j0 r13 = I.a(r12);
        F r22 = r02.f1146a;
        F r42 = r22.s();
        boolean r6 = true;
        if (r22.f1051A == true) goto L11;
        if (r42 != null) goto L8;
    L10:
        boolean r43 = false;
    L12:
        r22.f1051A = r43;
        if (r22.f1053C.f1149d == false) goto L15;
    L19:
        this.f1141y.f1088f = false;
        U.d r14 = r22.w();
        int r44 = r14.f6956c;
        if (r44 <= 0) goto L24;
        Object[] r15 = r14.f6954a;
        int r52 = 0;
    L22:
        ((F) r15[r52]).f1053C.f1161r.f1141y.f1085c = false;
        r52 = r52 + 1;
        if (r52 < r44) goto L22;
    L24:
        this.f1130n = true;
        long r45 = r02.a().f425c;
        d0(r10);
        if (r02.f1148c != 5) goto L39;
        r02.f1148c = 1;
        r02.f1149d = false;
        r02.f1163t = r10;
        l0 r102 = ((E0.B) I.a(r22)).getSnapshotObserver();
        r102.a(r22, r102.f1290c, r02.f1164u);
        if (r02.f1148c != 1) goto L30;
        r02.f1150e = true;
        r02.f1151f = true;
        r02.f1148c = 5;
    L30:
        if (Y0.j.a(r02.a().f425c, r45) == true) goto L32;
    L37:
        b0(I2.b.g(r02.a().f423a, r02.a().f424b));
        return r6;
    L32:
        if (r02.a().f423a != this.f423a) goto L37;
        if (r02.a().f424b != this.f424b) goto L37;
        r6 = false;
        goto L37
    L39:
        D5.b.P("layout state is not idle before measure starts");
        throw null;
    L15:
        if (Y0.a.b(this.f426d, r10) == false) goto L19;
        ((E0.B) r13).M.f(r22, false);
        r22.V();
        return false;
    L8:
        if (r42.f1051A == false) goto L10;
    L11:
        r43 = true;
        goto L12
    L41:
        D5.b.O("measure is called on a deactivated node");
        throw null;
    }

    @Override // D0.InterfaceC0119a
    public final InterfaceC0119a o() {
        F r02 = this.f1126K.f1146a.s();
        if (r02 == null) goto L7;
        N r03 = r02.f1053C;
        if (r03 == null) goto L7;
        return r03.f1161r;
    L7:
        return null;
    }

    @Override // D0.InterfaceC0119a
    public final G p() {
        return this.f1141y;
    }

    @Override // D0.InterfaceC0119a
    public final void requestLayout() {
        this.f1126K.f1146a.S(false);
    }

    @Override // D0.InterfaceC0119a
    public final void v() {
        this.f1117B = true;
        G r12 = this.f1141y;
        r12.h();
        N r22 = this.f1126K;
        boolean r32 = r22.f1150e;
        F r52 = r22.f1146a;
        if (r32 == false) goto L17;
        U.d r33 = r52.w();
        int r6 = r33.f6956c;
        if (r6 <= 0) goto L17;
        Object[] r34 = r33.f6954a;
        int r7 = 0;
    L7:
        F r8 = (F) r34[r7];
        N r9 = r8.f1053C;
        if (r9.f1149d == true) goto L10;
    L14:
        r7 = r7 + 1;
        if (r7 < r6) goto L7;
    L10:
        if (r9.f1161r.f1132p != 1) goto L14;
        if (F.M(r8) == false) goto L14;
        F.T(r52, false, 7);
    L17:
        if (r22.f1151f == false) goto L19;
    L24:
        r22.f1150e = false;
        int r35 = r22.f1148c;
        r22.f1148c = 3;
        r22.e(false);
        l0 r62 = ((E0.B) I.a(r52)).getSnapshotObserver();
        r62.a(r52, r62.f1292e, this.f1118C);
        r22.f1148c = r35;
        if (l().f1173m == true) goto L27;
    L29:
        r22.f1151f = false;
    L31:
        if (r12.f1086d == false) goto L34;
        r12.f1087e = true;
    L34:
        if (r12.f1084b == true) goto L36;
    L38:
        this.f1117B = false;
        return;
    L36:
        if (r12.e() == false) goto L38;
        r12.g();
        goto L38
    L27:
        if (r22.f1155l == false) goto L29;
        requestLayout();
        goto L29
    L19:
        if (this.f1133q == true) goto L31;
        if (l().f1173m == true) goto L31;
        if (r22.f1150e == false) goto L31;
        goto L24
    }

    @Override // D0.InterfaceC0119a
    public final boolean y() {
        return this.f1139w;
    }
}
