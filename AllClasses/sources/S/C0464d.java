package S;

import A.AbstractC0028w;
import B3.C0093s;
import D0.C0139v;
import L5.C0306l0;
import L5.InterfaceC0302j0;
import T.C0515a;
import a.AbstractC0552a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p5.AbstractC1544j;
import p5.C1553s;
import r.AbstractC1589G;
import r.C1585C;
import s5.C1697k;
import s5.InterfaceC1696j;

/* renamed from: S.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0464d {

    /* renamed from: a, reason: collision with root package name */
    public static final Y f6413a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Y f6414b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Y f6415c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Y f6416d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Y f6417e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C3.t f6418f = null;
    public static final Object g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final F f6419h = null;

    static {
        f6413a = new Y("provider");
        f6414b = new Y("provider");
        f6415c = new Y("compositionLocalMap");
        f6416d = new Y("providers");
        f6417e = new Y("reference");
        f6418f = new C3.t(4);
        g = new Object();
        f6419h = new F();
    }

    public static final Q5.c A(C0488p r32) {
        C1697k r02 = C1697k.f15469a;
        L5.A r12 = L5.A.f3530b;
        InterfaceC1696j r33 = r32.f6498b.h();
        return L5.F.b(r33.plus(new C0306l0((InterfaceC0302j0) r33.get(r12))).plus(r02));
    }

    public static final long B() {
        return Thread.currentThread().getId();
    }

    public static final void C(A0 r17, D0.Y r18) {
        int r22 = r17.f6311t;
        int r32 = r17.f6312u;
    L3:
        if (r22 >= r32) goto L34;
        Object r42 = r17.w(r22);
        if ((r42 instanceof InterfaceC0476j) == false) goto L7;
        InterfaceC0476j r43 = (InterfaceC0476j) r42;
        r18.h(r43, r17.o() - r17.E(r17.f6295b, r17.p(r22)), -1, -1);
    L7:
        int r44 = r17.p(r22);
        int r45 = r17.E(r17.f6295b, r44);
        int r7 = r22 + 1;
        int r52 = r17.f(r17.f6295b, r17.p(r7));
        int r8 = r45;
    L8:
        if (r8 >= r52) goto L33;
        int r9 = r8 - r45;
        Object r10 = r17.f6296c[r17.g(r8)];
        boolean r11 = r10 instanceof C0498u0;
        Q r14 = C0480l.f6456a;
        if (r11 == false) goto L25;
        C0498u0 r112 = (C0498u0) r10;
        InterfaceC0496t0 r15 = r112.f6589a;
        if ((r15 instanceof C0482m) == true) goto L24;
        int r6 = r17.g(r17.F(r22, r9));
        Object[] r12 = r17.f6296c;
        int r16 = r32;
        Object r33 = r12[r6];
        r12[r6] = r14;
        if (r10 != r33) goto L22;
        int r34 = r17.o() - r9;
        C0462c r62 = r112.f6590b;
        if (r62 != null) goto L18;
    L20:
        int r63 = -1;
        int r92 = -1;
    L21:
        r18.h(r15, r34, r63, r92);
    L32:
        r8 = r8 + 1;
        r32 = r16;
        goto L8
    L18:
        if (r62.a() == false) goto L20;
        r63 = r17.c(r62);
        r92 = r17.o() - r17.f(r17.f6295b, r17.p(r17.q(r63) + r63));
        goto L21
    L22:
        x("Slot table is out of sync");
        throw null;
    L24:
        r16 = r32;
        goto L32
    L25:
        r16 = r32;
        if ((r10 instanceof C0481l0) == false) goto L32;
        int r35 = r17.g(r17.F(r22, r9));
        Object[] r64 = r17.f6296c;
        Object r93 = r64[r35];
        r64[r35] = r14;
        if (r10 != r93) goto L30;
        ((C0481l0) r10).d();
        goto L32
    L30:
        x("Slot table is out of sync");
        throw null;
    L33:
        r22 = r7;
        goto L3
    }

    public static final U.d D() {
        B.O r02 = G0.f6332b;
        U.d r12 = (U.d) r02.get();
        if (r12 != null) goto L6;
        U.d r13 = new U.d(new C0486o[0]);
        r02.J(r13);
        return r13;
    L6:
        return r12;
    }

    public static final C E(B5.a r22) {
        B.O r02 = G0.f6331a;
        return new C(r22, null);
    }

    public static final C F(B5.a r12, F0 r22) {
        B.O r02 = G0.f6331a;
        return new C(r12, r22);
    }

    public static final int G(int r42, ArrayList r52) {
        int r02 = r52.size() - 1;
        int r12 = 0;
    L3:
        if (r12 > r02) goto L11;
        int r22 = (r12 + r02) >>> 1;
        int r32 = kotlin.jvm.internal.l.h(((K) r52.get(r22)).f6353b, r42);
        if (r32 < 0) goto L6;
        if (r32 <= 0) goto L9;
        r02 = r22 - 1;
        goto L3
    L9:
        return r22;
    L6:
        r12 = r22 + 1;
        goto L3
    L11:
        return -(r12 + 1);
    }

    public static final S H(InterfaceC1696j r12) {
        S r13 = (S) r12.get(Q.f6392b);
        if (r13 == null) goto L6;
        return r13;
    L6:
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final void I(C0488p r12, B5.e r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        kotlin.jvm.internal.A.d(2, r22);
        r22.invoke(r12, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List J(A0 r21, int r22, A0 r23, boolean r24, boolean r25, boolean r26) {
        int r32 = r21.q(r22);
        int r42 = r22 + r32;
        int r52 = r21.f(r21.f6295b, r21.p(r22));
        int r6 = r21.f(r21.f6295b, r21.p(r42));
        int r7 = r6 - r52;
        if (r22 >= 0) goto L5;
    L7:
        boolean r10 = false;
    L8:
        r23.r(r32);
        r23.s(r7, r23.f6311t);
        if (r21.g >= r42) goto L12;
        r21.u(r42);
    L12:
        if (r21.f6302k >= r6) goto L14;
        r21.v(r6, r42);
    L14:
        int[] r11 = r23.f6295b;
        int r12 = r23.f6311t;
        int r14 = r12 * 5;
        AbstractC1544j.V(r14, r22 * 5, r42 * 5, r21.f6295b, r11);
        Object[] r9 = r23.f6296c;
        int r13 = r23.f6301i;
        AbstractC1544j.Y(r21.f6296c, r13, r9, r52, r6);
        int r62 = r23.f6313v;
        r11[r14 + 2] = r62;
        int r142 = r12 - r22;
        int r15 = r12 + r32;
        int r16 = r13 - r23.f(r11, r12);
        int r8 = r23.f6304m;
        int r82 = r23.f6303l;
        int r92 = r9.length;
        boolean r18 = r10;
        int r102 = r8;
        int r132 = r12;
    L15:
        if (r132 >= r15) goto L26;
        if (r132 == r12) goto L18;
        int r19 = (r132 * 5) + 2;
        r11[r19] = r11[r19] + r142;
    L18:
        int r20 = r15;
        int r152 = r23.f(r11, r132) + r16;
        if (r102 >= r132) goto L21;
        int r192 = r12;
        int r122 = 0;
    L22:
        r11[(r132 * 5) + 4] = A0.h(r152, r122, r82, r92);
        if (r132 != r102) goto L25;
        r102 = r102 + 1;
    L25:
        r132 = r132 + 1;
        r12 = r192;
        r15 = r20;
        goto L15
    L21:
        r192 = r12;
        r122 = r23.f6302k;
        goto L22
    L26:
        int r193 = r12;
        int r202 = r15;
        r23.f6304m = r102;
        int r83 = p(r22, r21.n(), r21.f6297d);
        int r43 = p(r42, r21.n(), r21.f6297d);
        if (r83 >= r43) goto L32;
        ArrayList r93 = r21.f6297d;
        ArrayList r103 = new ArrayList(r43 - r83);
        int r123 = r83;
    L29:
        if (r123 >= r43) goto L31;
        C0462c r133 = (C0462c) r93.get(r123);
        r133.f6411a += r142;
        r103.add(r133);
        r123 = r123 + 1;
        goto L29
    L31:
        r23.f6297d.addAll(p(r23.f6311t, r23.n(), r23.f6297d), r103);
        r93.subList(r83, r43).clear();
        C1553s r104 = r103;
    L34:
        if (r104.isEmpty() == true) goto L41;
        HashMap r44 = r21.f6298e;
        HashMap r84 = r23.f6298e;
        if (r44 == null) goto L41;
        if (r84 == null) goto L41;
        int r85 = r104.size();
        int r94 = 0;
    L39:
        if (r94 >= r85) goto L41;
        J r124 = (J) r44.get((C0462c) r104.get(r94));
        r94 = r94 + 1;
    L41:
        int r45 = r23.f6313v;
        r23.G(r62);
        int r46 = r21.x(r21.f6295b, r22);
        if (r26 == true) goto L44;
        int r33 = 1;
        boolean r95 = false;
    L55:
        if (r95 == true) goto L66;
        int r02 = r23.f6306o;
        if (o(r11, r193) == false) goto L59;
        int r86 = r33;
    L60:
        r23.f6306o = r02 + r86;
        if (r25 == false) goto L63;
        r23.f6311t = r202;
        r23.f6301i = r13 + r7;
    L63:
        if (r18 == false) goto L65;
        r23.L(r62);
    L65:
        return r104;
    L59:
        r86 = q(r11, r193);
        goto L60
    L66:
        x("Unexpectedly removed anchors");
        throw null;
    L44:
        if (r24 == false) goto L54;
        if (r46 < 0) goto L47;
        boolean r96 = true;
    L48:
        if (r96 == false) goto L50;
        r21.H();
        r21.a(r46 - r21.f6311t);
        r21.H();
    L50:
        r21.a(r22 - r21.f6311t);
        boolean r17 = r21.A();
        if (r96 == false) goto L53;
        r21.D();
        r21.i();
        r21.D();
        r21.i();
    L53:
        r95 = r17;
        r33 = 1;
        goto L55
    L47:
        r96 = false;
        goto L48
    L54:
        r95 = r21.B(r22, r32);
        r33 = 1;
        r21.C(r52, r7, r22 - 1);
        goto L55
    L32:
        r104 = C1553s.f14914a;
        goto L34
    L5:
        if ((r21.f6295b[(r21.p(r22) * 5) + 1] & 201326592) == 0) goto L7;
        r10 = true;
        goto L8
    }

    public static final C0459a0 K(float r12) {
        int r02 = AbstractC0460b.f6409b;
        return new C0459a0(r12);
    }

    public static final C0461b0 L(int r12) {
        int r02 = AbstractC0460b.f6409b;
        return new C0461b0(r12);
    }

    public static final C0467e0 M(Object r12, F0 r22) {
        int r02 = AbstractC0460b.f6409b;
        return new C0467e0(r12, r22);
    }

    public static final Object N(InterfaceC0473h0 r12, AbstractC0477j0 r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object r02 = r12.get(r22);
        if (r02 != null) goto L6;
        r02 = r22.b();
    L6:
        return ((T0) r02).a(r12);
    }

    public static final C0484n O(C0488p r8) {
        r8.Q(206, f6417e);
        if (r8.f6495O == false) goto L10;
        A0 r02 = r8.f6491H;
        int r12 = r02.f6313v;
        int r22 = r02.p(r12);
        int[] r32 = r02.f6295b;
        int r42 = (r22 * 5) + 1;
        int r52 = r32[r42];
        if ((r52 & 134217728) != 0) goto L10;
        r32[r42] = r52 | 134217728;
        if (j(r32, r22) == true) goto L10;
        r02.L(r02.x(r02.f6295b, r12));
    L10:
        Object r03 = r8.B();
        if ((r03 instanceof C0482m) == false) goto L13;
        C0482m r04 = (C0482m) r03;
    L14:
        if (r04 != null) goto L16;
        r04 = new C0482m(new C0484n(r8, r8.f6496P, r8.f6510p, r8.f6485B, r8.g.f6584u));
        r8.d0(r04);
    L16:
        InterfaceC0473h0 r13 = r8.m();
        C0484n r05 = r04.f6463a;
        r05.f6476f.setValue(r13);
        r8.p(false);
        return r05;
    L13:
        r04 = null;
        goto L14
    }

    public static final X P(Object r22, C0488p r32) {
        Object r02 = r32.I();
        if (r02 != C0480l.f6456a) goto L5;
        r02 = M(r22, Q.f6396f);
        r32.c0(r02);
    L5:
        X r03 = (X) r02;
        r03.setValue(r22);
        return r03;
    }

    public static final void Q(A0 r9, D0.Y r10) {
        int r02 = r9.f(r9.f6295b, r9.p(r9.f6311t));
        int[] r12 = r9.f6295b;
        int r22 = r9.f6311t;
        int r13 = r9.f(r12, r9.p(r9.q(r22) + r22));
    L3:
        if (r02 >= r13) goto L23;
        Object r23 = r9.f6296c[r9.g(r02)];
        int r42 = -1;
        if ((r23 instanceof InterfaceC0476j) == false) goto L11;
        int r32 = r9.o() - r02;
        InterfaceC0476j r52 = (InterfaceC0476j) r23;
        C1585C r6 = (C1585C) r10.f1205f;
        if (r6 != null) goto L9;
        int r62 = AbstractC1589G.f15004a;
        r6 = new C1585C();
        r10.f1205f = r6;
    L9:
        r6.f14997b[r6.d(r52)] = r52;
        r10.h(r52, r32, -1, -1);
    L11:
        if ((r23 instanceof C0498u0) == false) goto L20;
        int r33 = r9.o() - r02;
        C0498u0 r53 = (C0498u0) r23;
        C0462c r63 = r53.f6590b;
        if (r63 != null) goto L15;
    L17:
        int r64 = -1;
    L18:
        r10.h(r53.f6589a, r33, r42, r64);
        goto L20
    L15:
        if (r63.a() == false) goto L17;
        r42 = r9.c(r63);
        r64 = r9.o() - r9.f(r9.f6295b, r9.p(r9.q(r42) + r42));
    L20:
        if ((r23 instanceof C0481l0) == false) goto L22;
        ((C0481l0) r23).d();
    L22:
        r02 = r02 + 1;
        goto L3
    L23:
        r9.A();
    }

    public static final void R(boolean r02) {
        if (r02 == false) goto L4;
        return;
    L4:
        x("Check failed");
        throw null;
    }

    public static final int S(int r42, int r52, ArrayList r6) {
        int r02 = r6.size() - 1;
        int r12 = 0;
    L3:
        if (r12 > r02) goto L14;
        int r22 = (r12 + r02) >>> 1;
        int r32 = ((C0462c) r6.get(r22)).f6411a;
        if (r32 >= 0) goto L7;
        r32 = r32 + r52;
    L7:
        int r33 = kotlin.jvm.internal.l.h(r32, r42);
        if (r33 < 0) goto L9;
        if (r33 <= 0) goto L12;
        r02 = r22 - 1;
        goto L3
    L12:
        return r22;
    L9:
        r12 = r22 + 1;
        goto L3
    L14:
        return -(r12 + 1);
    }

    public static final void T(B5.e r12, C0488p r22, Object r32) {
        if (r22.f6495O == false) goto L5;
    L6:
        r22.c0(r32);
        r22.b(r32, r12);
        return;
    L5:
        if (kotlin.jvm.internal.l.c(r22.I(), r32) == false) goto L6;
    }

    public static final void U(String r12) {
        throw new IllegalArgumentException(r12);
    }

    public static final void V(String r12) {
        throw new IllegalStateException(r12);
    }

    public static final int W(int r32) {
        int r02 = 306783378 & r32;
        int r12 = 613566756 & r32;
        return ((r32 & (-920350135)) | ((r12 >> 1) | r02)) | ((r02 << 1) & r12);
    }

    public static final a0.d X(C0479k0[] r6, InterfaceC0473h0 r7, InterfaceC0473h0 r8) {
        a0.d r02 = a0.d.f7650d;
        a0.c r12 = new a0.c(r02);
        r12.f7649l = r02;
        int r03 = r6.length;
        int r22 = 0;
    L3:
        if (r22 >= r03) goto L11;
        C0479k0 r32 = r6[r22];
        AbstractC0477j0 r42 = r32.f6450a;
        if (r32.f6455f == false) goto L7;
    L8:
        r12.put(r42, r42.c(r32, (T0) r8.get(r42)));
    L9:
        r22 = r22 + 1;
        goto L3
    L7:
        if (r7.containsKey(r42) == true) goto L9;
    L11:
        return r12.e();
    }

    public static final void a(C0479k0 r10, B5.e r11, C0488p r12, int r13) {
        r12.U(-1350970552);
        InterfaceC0473h0 r02 = r12.m();
        r12.Q(201, f6414b);
        Object r14 = r12.I();
        if (kotlin.jvm.internal.l.c(r14, C0480l.f6456a) == false) goto L5;
        T0 r15 = null;
    L6:
        AbstractC0477j0 r22 = r10.f6450a;
        Object r42 = r22.c(r10, r15);
        boolean r16 = r42.equals(r15);
        if (r16 == true) goto L9;
        r12.c0(r42);
    L9:
        boolean r6 = true;
        if (r12.f6495O == true) goto L12;
        x0 r52 = r12.f6489F;
        Object r53 = r52.b(r52.f6599b, r52.g);
        kotlin.jvm.internal.l.e(r53, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
        InterfaceC0473h0 r54 = (InterfaceC0473h0) r53;
        if (r12.z() == false) goto L25;
        if (r16 == false) goto L25;
    L29:
        InterfaceC0473h0 r03 = r54;
    L34:
        InterfaceC0473h0 r04 = r03;
        if (r12.f6518x == true) goto L37;
        if (r54 != r03) goto L37;
    L20:
        boolean r17 = false;
        InterfaceC0473h0 r05 = r04;
    L38:
        if (r17 == true) goto L40;
    L42:
        boolean r23 = r12.f6516v;
        C0139v r43 = r12.f6517w;
        r43.c(r23 ? 1 : 0);
        r12.f6516v = r17;
        r12.f6493J = r05;
        r12.O(f6415c, 202, 0, r05);
        r11.invoke(r12, Integer.valueOf((r13 >> 3) & 14));
        r12.p(false);
        r12.p(false);
        if (r43.b() != 0) goto L46;
        r6 = false;
    L46:
        r12.f6516v = r6;
        r12.f6493J = null;
        C0481l0 r122 = r12.s();
        if (r122 == null) goto L50;
        r122.f6460d = new B0.V(r10, r13, 5, r11);
        return;
    L50:
        return;
    L40:
        if (r12.f6495O == true) goto L42;
        r12.G(r05);
    L37:
        r17 = true;
        r05 = r03;
    L25:
        if (r10.f6455f == false) goto L27;
    L30:
        a0.d r06 = (a0.d) r02;
        r06.getClass();
        C0093s r18 = r06.f7223a.u(r22, r22.hashCode(), 0, r42);
        r03 = r06;
        if (r18 == null) goto L34;
        r03 = new a0.d((X.n) r18.f658c, r06.f7224b + r18.f657b);
        goto L34
    L27:
        if (r02.containsKey(r22) == true) goto L29;
    L12:
        if (r10.f6455f == true) goto L15;
        boolean r19 = r02.containsKey(r22);
        InterfaceC0473h0 r07 = r02;
        if (r19 == false) goto L15;
    L19:
        r12.f6492I = true;
        r04 = r07;
    L15:
        a0.d r08 = (a0.d) r02;
        r08.getClass();
        C0093s r110 = r08.f7223a.u(r22, r22.hashCode(), 0, r42);
        r07 = r08;
        if (r110 == null) goto L19;
        r07 = new a0.d((X.n) r110.f658c, r08.f7224b + r110.f657b);
        goto L19
    L5:
        kotlin.jvm.internal.l.e(r14, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
        r15 = (T0) r14;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [S.h0, java.lang.Object] */
    public static final void b(C0479k0[] r7, B5.e r8, C0488p r9, int r10) {
        r9.U(-1390796515);
        InterfaceC0473h0 r02 = r9.m();
        r9.Q(201, f6414b);
        boolean r22 = true;
        if (r9.f6495O == false) goto L6;
        a0.d r03 = r9.b0(r02, X(r7, r02, a0.d.f7650d));
        r9.f6492I = true;
    L5:
        boolean r12 = false;
    L19:
        if (r12 == true) goto L21;
    L23:
        boolean r42 = r9.f6516v;
        C0139v r52 = r9.f6517w;
        r52.c(r42 ? 1 : 0);
        r9.f6516v = r12;
        r9.f6493J = r03;
        r9.O(f6415c, 202, 0, r03);
        r8.invoke(r9, Integer.valueOf((r10 >> 3) & 14));
        r9.p(false);
        r9.p(false);
        if (r52.b() != 0) goto L27;
        r22 = false;
    L27:
        r9.f6516v = r22;
        r9.f6493J = null;
        C0481l0 r92 = r9.s();
        if (r92 == null) goto L31;
        r92.f6460d = new B0.V(r7, r10, 4, r8);
        return;
    L31:
        return;
    L21:
        if (r9.f6495O == true) goto L23;
        r9.G(r03);
        goto L23
    L6:
        x0 r13 = r9.f6489F;
        Object r14 = r13.g(r13.g, 0);
        kotlin.jvm.internal.l.e(r14, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
        ?? r15 = (InterfaceC0473h0) r14;
        x0 r53 = r9.f6489F;
        Object r54 = r53.g(r53.g, 1);
        kotlin.jvm.internal.l.e(r54, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
        InterfaceC0473h0 r55 = (InterfaceC0473h0) r54;
        a0.d r43 = X(r7, r02, r55);
        if (r9.z() == true) goto L9;
    L14:
        r03 = r9.b0(r02, r43);
        if (r9.f6518x == false) goto L17;
    L18:
        r12 = true;
        goto L19
    L17:
        if (kotlin.jvm.internal.l.c(r03, r15) == true) goto L5;
    L9:
        if (r9.f6518x == true) goto L14;
        if (r55.equals(r43) == false) goto L14;
        r9.f6505k = r9.f6489F.l() + r9.f6505k;
        r03 = r15;
        goto L5
    }

    public static final void c(Object r12, B5.c r22, C0488p r32) {
        boolean r13 = r32.f(r12);
        Object r02 = r32.I();
        if (r13 == false) goto L5;
    L6:
        r02 = new D(r22);
        r32.c0(r02);
    L7:
        D r03 = (D) r02;
        return;
    L5:
        if (r02 != C0480l.f6456a) goto L7;
        goto L6
    }

    public static final void d(Object r02, Object r12, B5.c r22, C0488p r32) {
        boolean r03 = r32.f(r02) | r32.f(r12);
        Object r13 = r32.I();
        if (r03 == false) goto L5;
    L6:
        r13 = new D(r22);
        r32.c0(r13);
    L7:
        D r14 = (D) r13;
        return;
    L5:
        if (r13 != C0480l.f6456a) goto L7;
        goto L6
    }

    public static final void e(Object r02, String r12, Object r22, B5.c r32, C0488p r42) {
        boolean r03 = (r42.f(r02) | r42.f(r12)) | r42.f(r22);
        Object r13 = r42.I();
        if (r03 == false) goto L5;
    L6:
        r13 = new D(r32);
        r42.c0(r13);
    L7:
        D r14 = (D) r13;
        return;
    L5:
        if (r13 != C0480l.f6456a) goto L7;
        goto L6
    }

    public static final void f(B5.e r22, C0488p r32, Object r42) {
        InterfaceC1696j r02 = r32.f6498b.h();
        boolean r43 = r32.f(r42);
        Object r12 = r32.I();
        if (r43 == false) goto L5;
    L6:
        r12 = new O(r02, r22);
        r32.c0(r12);
    L7:
        O r13 = (O) r12;
        return;
    L5:
        if (r12 != C0480l.f6456a) goto L7;
        goto L6
    }

    public static final void g(Object r12, Object r22, B5.e r32, C0488p r42) {
        InterfaceC1696j r02 = r42.f6498b.h();
        boolean r13 = r42.f(r12) | r42.f(r22);
        Object r23 = r42.I();
        if (r13 == false) goto L5;
    L6:
        r23 = new O(r02, r32);
        r42.c0(r23);
    L7:
        O r24 = (O) r23;
        return;
    L5:
        if (r23 != C0480l.f6456a) goto L7;
        goto L6
    }

    public static final void h(Object r12, Object r22, Object r32, B5.e r42, C0488p r52) {
        InterfaceC1696j r02 = r52.f6498b.h();
        boolean r13 = (r52.f(r12) | r52.f(r22)) | r52.f(r32);
        Object r23 = r52.I();
        if (r13 == false) goto L5;
    L6:
        r23 = new O(r02, r42);
        r52.c0(r23);
    L7:
        O r24 = (O) r23;
        return;
    L5:
        if (r23 != C0480l.f6456a) goto L7;
        goto L6
    }

    public static final void i(B5.a r11, C0488p r12) {
        C0515a r122 = r12.L.f6824b;
        r122.getClass();
        T.v r02 = T.v.f6855c;
        T.D r123 = r122.j;
        r123.h0(r02);
        int r13 = 0;
        AbstractC0552a.W(r123, 0, r11);
        int r112 = r123.f6821p;
        int r22 = r02.f6814a;
        int r32 = T.D.a0(r123, r22);
        int r42 = r02.f6815b;
        if (r112 == r32) goto L5;
    L7:
        StringBuilder r113 = new StringBuilder();
        int r33 = 0;
        int r52 = 0;
    L9:
        if (r33 >= r22) goto L16;
        if (((1 << r33) & r123.f6821p) == 0) goto L15;
        if (r52 <= 0) goto L14;
        r113.append(", ");
    L14:
        r113.append(r02.b(r33));
        r52 = r52 + 1;
    L15:
        r33 = r33 + 1;
        goto L9
    L16:
        String r114 = r113.toString();
        StringBuilder r34 = AbstractC0028w.r(r114, "StringBuilder().apply(builderAction).toString()");
        int r8 = 0;
    L17:
        if (r13 >= r42) goto L24;
        if (((1 << r13) & r123.f6822q) == 0) goto L23;
        if (r52 <= 0) goto L22;
        r34.append(", ");
    L22:
        r34.append(r02.c(r13));
        r8 = r8 + 1;
    L23:
        r13 = r13 + 1;
        goto L17
    L24:
        String r124 = r34.toString();
        kotlin.jvm.internal.l.f(r124, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r14 = new StringBuilder("Error while pushing ");
        r14.append(r02);
        r14.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r14, r52, " int arguments (", r114, ") and ");
        AbstractC0028w.v(r14, r8, " object arguments (", r124, ").");
        throw null;
    L5:
        if (r123.f6822q != T.D.a0(r123, r42)) goto L7;
    }

    public static final boolean j(int[] r12, int r22) {
        if ((r12[(r22 * 5) + 1] & 67108864) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public static final int k(int[] r02, int r12) {
        return r02[(r12 * 5) + 4];
    }

    public static final int l(int[] r02, int r12) {
        return r02[(r12 * 5) + 3];
    }

    public static final boolean m(int[] r12, int r22) {
        if ((r12[(r22 * 5) + 1] & 268435456) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public static final boolean n(int[] r12, int r22) {
        if ((r12[(r22 * 5) + 1] & 536870912) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public static final boolean o(int[] r12, int r22) {
        if ((r12[(r22 * 5) + 1] & 1073741824) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public static final int p(int r02, int r12, ArrayList r22) {
        int r03 = S(r02, r12, r22);
        if (r03 < 0) goto L6;
        return r03;
    L6:
        return -(r03 + 1);
    }

    public static final int q(int[] r02, int r12) {
        return r02[(r12 * 5) + 1] & 67108863;
    }

    public static final int r(int[] r02, int r12) {
        return r02[(r12 * 5) + 2];
    }

    public static final void s(int r12, int r22, ArrayList r32) {
        int r13 = G(r12, r32);
        if (r13 >= 0) goto L6;
        r13 = -(r13 + 1);
    L6:
        if (r13 >= r32.size()) goto L10;
        if (((K) r32.get(r13)).f6353b >= r22) goto L14;
        r32.remove(r13);
        goto L6
    L14:
        return;
    }

    public static final int t(int[] r12, int r22) {
        int r23 = r22 * 5;
        int r02 = r12[r23 + 4];
        return z(r12[r23 + 1] >> 28) + r02;
    }

    public static final void u(int r12, int r22, int[] r32) {
        if (r22 < 0) goto L4;
        boolean r02 = true;
    L5:
        R(r02);
        r32[(r12 * 5) + 3] = r22;
        return;
    L4:
        r02 = false;
        goto L5
    }

    public static final void v(int r22, int r32, int[] r42) {
        if (r32 >= 0) goto L5;
    L7:
        boolean r12 = false;
    L8:
        R(r12);
        int r23 = (r22 * 5) + 1;
        r42[r23] = r32 | (r42[r23] & (-67108864));
        return;
    L5:
        if (r32 >= 67108863) goto L7;
        r12 = true;
        goto L8
    }

    public static final X w(O5.A r7, C0488p r8) {
        C1697k r02 = C1697k.f15469a;
        O5.S r72 = (O5.S) r7;
        Object r12 = r72.getValue();
        boolean r22 = r8.h(r02) | r8.h(r72);
        Object r32 = r8.I();
        Object r42 = C0480l.f6456a;
        if (r22 == true) goto L5;
        if (r32 == r42) goto L5;
    L6:
        B5.e r33 = (B5.e) r32;
        Object r23 = r8.I();
        if (r23 != r42) goto L9;
        r23 = M(r12, Q.f6396f);
        r8.c0(r23);
    L9:
        X r24 = (X) r23;
        boolean r13 = r8.h(r33);
        Object r6 = r8.I();
        if (r13 == true) goto L12;
        if (r6 == r42) goto L12;
    L13:
        g(r72, r02, (B5.e) r6, r8);
        return r24;
    L12:
        r6 = new I0(r33, r24, null);
        r8.c0(r6);
    L5:
        r32 = new L0(r02, r72, null);
        r8.c0(r32);
        goto L6
    }

    public static final void x(String r32) {
        throw new C0478k(f5.f.s("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", r32, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void y(String r32) {
        throw new C0478k(f5.f.s("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", r32, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final int z(int r22) {
        switch(r22) {
            case 0: goto L6;
            case 1: goto L8;
            case 2: goto L8;
            case 3: goto L10;
            case 4: goto L8;
            case 5: goto L10;
            case 6: goto L10;
            default: goto L4;
        };
    L4:
        return 3;
    L6:
        return 0;
    L8:
        return 1;
    L10:
        return 2;
    }
}
