package S;

import A.AbstractC0028w;
import D0.C0139v;
import T.C0515a;
import T.C0516b;
import T.C0517c;
import a.AbstractC0552a;
import android.os.Trace;
import android.util.SparseArray;
import d0.AbstractC0968b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import o5.C1507g;
import o5.C1514n;
import p5.AbstractC1550p;
import r.AbstractC1589G;
import r.C1584B;
import r.C1585C;
import r.C1607p;
import r.C1609r;

/* renamed from: S.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0488p {

    /* renamed from: A, reason: collision with root package name */
    public int f6484A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f6485B;

    /* renamed from: C, reason: collision with root package name */
    public final C0486o f6486C;

    /* renamed from: D, reason: collision with root package name */
    public final P0 f6487D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f6488E;

    /* renamed from: F, reason: collision with root package name */
    public x0 f6489F;

    /* renamed from: G, reason: collision with root package name */
    public y0 f6490G;

    /* renamed from: H, reason: collision with root package name */
    public A0 f6491H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f6492I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC0473h0 f6493J;

    /* renamed from: K, reason: collision with root package name */
    public C0515a f6494K;
    public final C0516b L;
    public C0462c M;
    public C0517c N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6495O;

    /* renamed from: P, reason: collision with root package name */
    public int f6496P;

    /* renamed from: a, reason: collision with root package name */
    public final B.O f6497a;

    /* renamed from: b, reason: collision with root package name */
    public final r f6498b;

    /* renamed from: c, reason: collision with root package name */
    public final y0 f6499c;

    /* renamed from: d, reason: collision with root package name */
    public final C1584B f6500d;

    /* renamed from: e, reason: collision with root package name */
    public final C0515a f6501e;

    /* renamed from: f, reason: collision with root package name */
    public final C0515a f6502f;
    public final C0495t g;

    /* renamed from: h, reason: collision with root package name */
    public final P0 f6503h;

    /* renamed from: i, reason: collision with root package name */
    public C0471g0 f6504i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f6505k;

    /* renamed from: l, reason: collision with root package name */
    public int f6506l;

    /* renamed from: m, reason: collision with root package name */
    public final C0139v f6507m;

    /* renamed from: n, reason: collision with root package name */
    public int[] f6508n;

    /* renamed from: o, reason: collision with root package name */
    public C1607p f6509o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f6510p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6511q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f6512r;

    /* renamed from: s, reason: collision with root package name */
    public final C0139v f6513s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC0473h0 f6514t;

    /* renamed from: u, reason: collision with root package name */
    public L3.c f6515u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6516v;

    /* renamed from: w, reason: collision with root package name */
    public final C0139v f6517w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f6518x;

    /* renamed from: y, reason: collision with root package name */
    public int f6519y;

    /* renamed from: z, reason: collision with root package name */
    public int f6520z;

    public C0488p(B.O r12, r r22, y0 r32, C1584B r42, C0515a r52, C0515a r6, C0495t r7) {
        this.f6497a = r12;
        this.f6498b = r22;
        this.f6499c = r32;
        this.f6500d = r42;
        this.f6501e = r52;
        this.f6502f = r6;
        this.g = r7;
        this.f6503h = new P0(0);
        this.f6507m = new C0139v(1, false);
        this.f6512r = new ArrayList();
        this.f6513s = new C0139v(1, false);
        this.f6514t = a0.d.f7650d;
        this.f6517w = new C0139v(1, false);
        this.f6519y = -1;
        if (r22.e() == false) goto L5;
    L8:
        boolean r13 = true;
    L9:
        this.f6485B = r13;
        this.f6486C = new C0486o(this, 0);
        this.f6487D = new P0(0);
        x0 r14 = r32.k();
        r14.c();
        this.f6489F = r14;
        y0 r15 = new y0();
        if (r22.e() == false) goto L13;
        r15.e();
    L13:
        if (r22.c() == false) goto L15;
        r15.f6619o = new C1609r();
    L15:
        this.f6490G = r15;
        A0 r16 = r15.l();
        r16.e(true);
        this.f6491H = r16;
        this.L = new C0516b(this, r52);
        x0 r17 = this.f6490G.k();
        C0462c r23 = r17.a(0);     // Catch: Throwable -> L19
        r17.c();
        this.M = r23;
        this.N = new C0517c();
        return;
    L19:
        th = move-exception;
        r17.c();
        throw th;
    L5:
        if (r22.c() == true) goto L8;
        r13 = false;
        goto L9
    }

    public static final int K(C0488p r11, int r12, boolean r13, int r14) {
        x0 r02 = r11.f6489F;
        int[] r15 = r02.f6599b;
        int r22 = r12 * 5;
        if ((r15[r22 + 1] & 134217728) == 0) goto L5;
        boolean r32 = true;
    L6:
        if (r32 == false) goto L45;
        int r132 = r15[r22];
        Object r142 = r02.j(r15, r12);
        if (r132 != 206) goto L41;
        if (kotlin.jvm.internal.l.c(r142, C0464d.f6417e) == false) goto L41;
        Object r133 = r02.g(r12, 0);
        if ((r133 instanceof C0482m) == false) goto L14;
        C0482m r134 = (C0482m) r133;
    L15:
        if (r134 == null) goto L83;
        Iterator r135 = r134.f6463a.f6475e.iterator();
    L18:
        if (r135.hasNext() == false) goto L83;
        C0488p r143 = (C0488p) r135.next();
        C0516b r03 = r143.L;
        y0 r23 = r143.f6499c;
        if (r23.f6611b <= 0) goto L38;
        if (C0464d.j(r23.f6610a, 0) == false) goto L38;
        C0515a r33 = new C0515a();
        r143.f6494K = r33;
        x0 r24 = r23.k();
        r143.f6489F = r24;     // Catch: Throwable -> L35
        C0515a r52 = r03.f6824b;     // Catch: Throwable -> L35
        r03.f6824b = r33;     // Catch: Throwable -> L32
        r143.J(0);     // Catch: Throwable -> L32
        r03.b();     // Catch: Throwable -> L32
        if (r03.f6825c == false) goto L30;
        C0515a r34 = r03.f6824b;     // Catch: Throwable -> L32
        r34.getClass();     // Catch: Throwable -> L32
        r34.j.g0(T.w.f6856c);     // Catch: Throwable -> L32
        if (r03.f6825c == false) goto L30;
        r03.d(false);     // Catch: Throwable -> L32
        r03.d(false);     // Catch: Throwable -> L32
        C0515a r35 = r03.f6824b;     // Catch: Throwable -> L32
        r35.getClass();     // Catch: Throwable -> L32
        r35.j.g0(T.i.f6839c);     // Catch: Throwable -> L32
        r03.f6825c = false;     // Catch: Throwable -> L32
    L30:
        r03.f6824b = r52;     // Catch: Throwable -> L35
        r24.c();
        goto L38
    L32:
        th = move-exception;
        r03.f6824b = r52;     // Catch: Throwable -> L35
        throw th;     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        r24.c();
        throw th;
    L38:
        r11.f6498b.l(r143.g);
    L83:
        return C0464d.q(r15, r12);
    L14:
        r134 = null;
    L41:
        if (C0464d.o(r15, r12) == false) goto L84;
        return 1;
    L84:
        return C0464d.q(r15, r12);
    L45:
        if (C0464d.j(r15, r12) == false) goto L68;
        int r25 = r15[r22 + 3] + r12;
        int r36 = r12 + 1;
        int r6 = 0;
    L47:
        if (r36 >= r25) goto L64;
        boolean r7 = C0464d.o(r15, r36);
        C0516b r8 = r11.L;
        if (r7 == false) goto L51;
        r8.c();
        Object r9 = r02.i(r36);
        r8.c();
        r8.f6829h.f6391b.add(r9);
    L51:
        if (r7 == true) goto L55;
        if (r13 == true) goto L55;
        boolean r92 = false;
    L56:
        if (r7 == false) goto L58;
        int r10 = 0;
    L59:
        r6 = r6 + K(r11, r36, r92, r10);
        if (r7 == false) goto L62;
        r8.c();
        r8.a();
    L62:
        r36 = r36 + r15[(r36 * 5) + 3];
        goto L47
    L58:
        r10 = r14 + r6;
    L55:
        r92 = true;
        goto L56
    L64:
        if (C0464d.o(r15, r12) == false) goto L85;
        return 1;
    L85:
        return r6;
    L68:
        if (C0464d.o(r15, r12) == false) goto L71;
        return 1;
    L71:
        return C0464d.q(r15, r12);
    L5:
        r32 = false;
        goto L6
    }

    public final void A(ArrayList r52) {
        C0515a r02 = this.f6502f;
        C0516b r12 = this.L;
        C0515a r22 = r12.f6824b;
        r12.f6824b = r02;     // Catch: Throwable -> L10
        T.u r32 = T.u.f6854c;     // Catch: Throwable -> L10
        r02.j.g0(r32);     // Catch: Throwable -> L10
        if (r52.size() > 0) goto L8;
        C0515a r53 = r12.f6824b;     // Catch: Throwable -> L10
        r53.getClass();     // Catch: Throwable -> L10
        T.j r03 = T.j.f6840c;     // Catch: Throwable -> L10
        r53.j.g0(r03);     // Catch: Throwable -> L10
        r12.f6828f = 0;     // Catch: Throwable -> L10
        r12.f6824b = r22;
        return;
    L8:
        C1507g r54 = (C1507g) r52.get(0);     // Catch: Throwable -> L10
        V r04 = (V) r54.f14126a;     // Catch: Throwable -> L10
        V r55 = (V) r54.f14127b;     // Catch: Throwable -> L10
        r04.getClass();     // Catch: Throwable -> L10
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r12.f6824b = r22;
        throw th;
    }

    public final Object B() {
        boolean r02 = this.f6495O;
        Q r12 = C0480l.f6456a;
        if (r02 == true) goto L5;
        Object r03 = this.f6489F.h();
        if (this.f6518x == false) goto L15;
        if ((r03 instanceof C0482m) == true) goto L15;
        return r12;
    L15:
        return r03;
    L5:
        if (this.f6511q == false) goto L16;
        C0464d.x("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    L16:
        return r12;
    }

    public final int C(int r42) {
        int r02 = C0464d.r(this.f6489F.f6599b, r42) + 1;
        int r12 = 0;
    L3:
        if (r02 >= r42) goto L8;
        if (C0464d.n(this.f6489F.f6599b, r02) == true) goto L7;
        r12 = r12 + 1;
    L7:
        r02 = r02 + C0464d.l(this.f6489F.f6599b, r02);
        goto L3
    L8:
        return r12;
    }

    public final boolean D(C.y r42) {
        T.D r02 = this.f6501e.j;
        if (r02.d0() == true) goto L5;
        C0464d.x("Expected applyChanges() to have been called");
        throw null;
    L5:
        if (((r.z) r42.f877b).f15093e <= 0) goto L7;
    L10:
        n(r42, null);
        return r02.e0();
    L7:
        if (this.f6512r.isEmpty() == false) goto L10;
        return false;
    }

    public final void E() {
        C0488p r12 = this;
        boolean r02 = r12.f6488E;
        r12.f6488E = true;
        x0 r32 = r12.f6489F;
        int r42 = r32.f6605i;
        int r6 = (r42 * 5) + 3;
        int r52 = r32.f6599b[r6] + r42;
        int r7 = r12.j;
        int r8 = r12.f6496P;
        int r9 = r12.f6505k;
        int r10 = r12.f6506l;
        ArrayList r11 = r12.f6512r;
        int r33 = C0464d.G(r32.g, r11);
        if (r33 >= 0) goto L6;
        r33 = -(r33 + 1);
    L6:
        if (r33 >= r11.size()) goto L10;
        K r34 = (K) r11.get(r33);
        if (r34.f6353b >= r52) goto L10;
    L11:
        int r15 = r42;
        boolean r14 = false;
    L12:
        if (r34 == null) goto L142;
        int r122 = r34.f6353b;
        int r22 = C0464d.G(r122, r11);
        if (r22 < 0) goto L16;
        K r23 = (K) r11.remove(r22);
    L16:
        Object r24 = r34.f6354c;
        C0481l0 r35 = r34.f6352a;
        if (r24 != null) goto L22;
        r35.getClass();
    L19:
        boolean r242 = r02;
    L20:
        C0481l0 r29 = r35;
        int r28 = r52;
        int r27 = r6;
        int r322 = r7;
        int r26 = r9;
        int r25 = r10;
    L21:
        boolean r03 = true;
    L58:
        if (r03 == false) goto L98;
        r12.f6489F.k(r122);
        int r04 = r12.f6489F.g;
        r12.H(r15, r04, r42);
        int r36 = (r04 * 5) + 2;
        int r210 = r12.f6489F.f6599b[r36];
    L60:
        if (r210 == r42) goto L65;
        if (C0464d.o(r12.f6489F.f6599b, r210) == true) goto L65;
        r210 = r12.f6489F.f6599b[(r210 * 5) + 2];
    L65:
        if (C0464d.o(r12.f6489F.f6599b, r210) == false) goto L67;
        int r53 = 0;
    L68:
        if (r210 == r04) goto L82;
        int r62 = (r12.e0(r210) - C0464d.q(r12.f6489F.f6599b, r04)) + r53;
    L71:
        if (r53 >= r62) goto L82;
        if (r210 == r122) goto L82;
        r210 = r210 + 1;
    L74:
        if (r210 >= r122) goto L82;
        int[] r72 = r12.f6489F.f6599b;
        int r92 = r72[(r210 * 5) + 3] + r210;
        if (r122 < r92) goto L71;
        if (C0464d.o(r72, r210) == false) goto L80;
        int r211 = 1;
    L81:
        r53 = r53 + r211;
        r210 = r92;
        goto L74
    L80:
        r211 = r12.e0(r210);
    L82:
        r12.j = r53;
        r12.f6506l = r12.C(r04);
        int r212 = r12.f6489F.f6599b[r36];
        r12.f6496P = r12.j(r212, r12.C(r212), r42, r8);
        r12.f6493J = null;
        B5.e r37 = r29.f6460d;
        if (r37 == null) goto L85;
        r37.invoke(r12, 1);
        C1514n r20 = C1514n.f14137a;
    L86:
        if (r20 == null) goto L97;
        r12.f6493J = null;
        x0 r213 = r12.f6489F;
        int r38 = r213.f6599b[r27] + r42;
        int r54 = r213.g;
        if (r54 < r42) goto L91;
        if (r54 > r38) goto L91;
        boolean r63 = true;
    L92:
        if (r63 == false) goto L94;
        r213.f6605i = r42;
        r213.f6604h = r38;
        r213.f6607l = 0;
        r213.f6608m = 0;
        r15 = r04;
        C0488p r214 = r12;
        boolean r39 = true;
        r14 = true;
    L131:
        int r05 = C0464d.G(r214.f6489F.g, r11);
        if (r05 >= 0) goto L135;
        r05 = -(r05 + 1);
    L135:
        if (r05 >= r11.size()) goto L139;
        K r06 = (K) r11.get(r05);
        int r64 = r28;
        if (r06.f6353b < r64) goto L141;
    L140:
        r06 = null;
    L141:
        r12 = r214;
        r52 = r64;
        r10 = r25;
        r9 = r26;
        r6 = r27;
        r7 = r322;
        r34 = r06;
        r02 = r242;
        goto L12
    L139:
        r64 = r28;
        goto L140
    L94:
        C0464d.x("Index " + r42 + " is not a parent of " + r54);
        throw null;
    L91:
        r63 = false;
        goto L92
    L97:
        throw new IllegalStateException("Invalid restart scope");
    L85:
        r20 = null;
        goto L86
    L67:
        r53 = r322;
        goto L68
    L98:
        C0481l0 r310 = r29;
        P0 r215 = r12.f6487D;
        r215.f6391b.add(r310);
        C0495t r55 = r310.f6458b;
        if (r55 == null) goto L129;
        r.w r65 = r310.f6462f;
        if (r65 == null) goto L129;
        r310.e(true);
        Object[] r73 = r65.f15078b;     // Catch: Throwable -> L114
        int[] r93 = r65.f15079c;     // Catch: Throwable -> L114
        long[] r66 = r65.f15077a;     // Catch: Throwable -> L114
        int r102 = r66.length - 2;
        if (r102 < 0) goto L125;
        int r123 = 0;
    L106:
        long r07 = r66[r123];     // Catch: Throwable -> L114
        boolean r292 = r14;
        if (((((~r07) << 7) & r07) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L122;
        int r13 = 8 - ((~(r123 - r102)) >>> 31);     // Catch: Throwable -> L114
        int r142 = 0;
    L109:
        if (r142 >= r13) goto L118;
        if ((r07 & 255) >= 128) goto L116;
        int r30 = (r123 << 3) + r142;     // Catch: Throwable -> L114
        long[] r31 = r66;
        Object r67 = r73[r30];     // Catch: Throwable -> L114
        int r302 = r93[r30];     // Catch: Throwable -> L114
        r55.x(r67);     // Catch: Throwable -> L114
    L117:
        r07 = r07 >> 8;
        r142 = r142 + 1;
        r66 = r31;
        goto L109
    L116:
        r31 = r66;
        goto L117
    L118:
        long[] r312 = r66;
        if (r13 != 8) goto L126;
    L123:
        if (r123 == r102) goto L126;
        r123 = r123 + 1;
        r14 = r292;
        r66 = r312;
    L126:
        r310.e(false);
    L130:
        ArrayList r08 = r215.f6391b;
        r39 = true;
        r08.remove(r08.size() - 1);
        r214 = this;
        r14 = r292;
        goto L131
    L122:
        r312 = r66;
        goto L123
    L125:
        r292 = r14;
    L114:
        th = move-exception;
        r310.e(false);
        throw th;
    L129:
        r292 = r14;
        goto L130
    L22:
        r.z r132 = r35.g;
        if (r132 == null) goto L19;
        r242 = r02;
        if ((r24 instanceof C) == false) goto L29;
        r03 = C0481l0.a((C) r24, r132);
        r29 = r35;
        r28 = r52;
        r27 = r6;
        r322 = r7;
        r26 = r9;
        r25 = r10;
        goto L58
    L29:
        if ((r24 instanceof C1585C) == false) goto L20;
        C1585C r216 = (C1585C) r24;
        if (r216.h() == false) goto L56;
        Object[] r09 = r216.f14997b;
        long[] r217 = r216.f14996a;
        r25 = r10;
        int r103 = r217.length - 2;
        if (r103 < 0) goto L55;
        r28 = r52;
        r27 = r6;
        r26 = r9;
        int r94 = 0;
    L35:
        long r56 = r217[r94];
        long[] r303 = r217;
        r29 = r35;
        if (((((~r56) << 7) & r56) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L52;
        int r218 = 8 - ((~(r94 - r103)) >>> 31);
        int r311 = 0;
    L38:
        if (r311 >= r218) goto L49;
        if ((r56 & 255) >= 128) goto L47;
        r322 = r7;
        Object r74 = r09[(r94 << 3) + r311];
        Object[] r313 = r09;
        if ((r74 instanceof C) == false) goto L21;
        if (C0481l0.a((C) r74, r132) == true) goto L21;
    L48:
        r56 = r56 >> 8;
        r311 = r311 + 1;
        r09 = r313;
        r7 = r322;
        goto L38
    L47:
        r313 = r09;
        r322 = r7;
        goto L48
    L49:
        Object[] r314 = r09;
        r322 = r7;
        if (r218 != 8) goto L57;
    L53:
        if (r94 == r103) goto L57;
        r94 = r94 + 1;
        r35 = r29;
        r217 = r303;
        r09 = r314;
        r7 = r322;
    L57:
        r03 = false;
        goto L58
    L52:
        r314 = r09;
        r322 = r7;
        goto L53
    L55:
        r29 = r35;
        r28 = r52;
        r27 = r6;
        r322 = r7;
        r26 = r9;
        goto L57
    L56:
        r29 = r35;
        r28 = r52;
        r27 = r6;
        r322 = r7;
        r26 = r9;
        r25 = r10;
        goto L57
    L142:
        boolean r243 = r02;
        C0488p r219 = r12;
        int r323 = r7;
        int r262 = r9;
        int r252 = r10;
        if (r14 == false) goto L145;
        r219.H(r15, r42, r42);
        r219.f6489F.m();
        int r010 = r219.e0(r42);
        r219.j = r323 + r010;
        r219.f6505k = r262 + r010;
        r219.f6506l = r252;
    L146:
        r219.f6496P = r8;
        r219.f6488E = r243;
        return;
    L145:
        M();
    L10:
        r34 = null;
        goto L11
    }

    public final void F() {
        J(this.f6489F.g);
        C0516b r02 = this.L;
        int r12 = 0;
        r02.d(false);
        C0488p r22 = r02.f6823a;
        x0 r32 = r22.f6489F;
        if (r32.f6600c <= 0) goto L39;
        int r42 = r32.f6605i;
        C0139v r52 = r02.f6826d;
        int r6 = r52.f1321b;
        if (r6 <= 0) goto L7;
        int r62 = r52.f1320a[r6 - 1];
    L8:
        if (r62 == r42) goto L39;
        if (r02.f6825c == false) goto L12;
    L14:
        if (r42 <= 0) goto L39;
        C0462c r33 = r32.a(r42);
        r52.c(r42);
        r02.d(false);
        C0515a r43 = r02.f6824b;
        r43.getClass();
        T.k r53 = T.k.f6841c;
        T.D r44 = r43.j;
        r44.h0(r53);
        AbstractC0552a.W(r44, 0, r33);
        int r34 = r44.f6821p;
        int r63 = r53.f6814a;
        int r8 = T.D.a0(r44, r63);
        int r9 = r53.f6815b;
        if (r34 == r8) goto L18;
    L20:
        StringBuilder r03 = new StringBuilder();
        int r23 = 0;
        int r35 = 0;
    L22:
        if (r23 >= r63) goto L29;
        if (((1 << r23) & r44.f6821p) == 0) goto L28;
        if (r35 <= 0) goto L27;
        r03.append(", ");
    L27:
        r03.append(r53.b(r23));
        r35 = r35 + 1;
    L28:
        r23 = r23 + 1;
        goto L22
    L29:
        String r04 = r03.toString();
        StringBuilder r64 = AbstractC0028w.r(r04, "StringBuilder().apply(builderAction).toString()");
        int r10 = 0;
    L30:
        if (r12 >= r9) goto L37;
        if (((1 << r12) & r44.f6822q) == 0) goto L36;
        if (r35 <= 0) goto L35;
        r64.append(", ");
    L35:
        r64.append(r53.c(r12));
        r10 = r10 + 1;
    L36:
        r12 = r12 + 1;
        goto L30
    L37:
        String r13 = r64.toString();
        kotlin.jvm.internal.l.f(r13, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r24 = new StringBuilder("Error while pushing ");
        r24.append(r53);
        r24.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r24, r35, " int arguments (", r04, ") and ");
        AbstractC0028w.v(r24, r10, " object arguments (", r13, ").");
        throw null;
    L18:
        if (r44.f6822q != T.D.a0(r44, r9)) goto L20;
        r02.f6825c = true;
        goto L39
    L12:
        if (r02.f6827e == false) goto L14;
        r02.d(false);
        C0515a r65 = r02.f6824b;
        r65.getClass();
        r65.j.g0(T.l.f6842c);
        r02.f6825c = true;
        goto L14
    L7:
        r62 = -2;
    L39:
        C0515a r14 = r02.f6824b;
        r14.getClass();
        r14.j.g0(T.s.f6852c);
        int r15 = r02.f6828f;
        x0 r25 = r22.f6489F;
        r02.f6828f = r25.f6599b[(r25.g * 5) + 3] + r15;
    }

    public final void G(InterfaceC0473h0 r32) {
        L3.c r02 = this.f6515u;
        if (r02 != null) goto L5;
        r02 = new L3.c(10);
        this.f6515u = r02;
    L5:
        int r12 = this.f6489F.g;
        ((SparseArray) r02.f3528b).put(r12, r32);
    }

    public final void H(int r8, int r9, int r10) {
        x0 r02 = this.f6489F;
        if (r8 != r9) goto L5;
    L4:
        r10 = r8;
    L34:
        if (r8 <= 0) goto L40;
        if (r8 == r10) goto L40;
        if (C0464d.o(r02.f6599b, r8) == false) goto L39;
        this.L.a();
    L39:
        r8 = r02.f6599b[(r8 * 5) + 2];
    L40:
        o(r9, r10);
        return;
    L5:
        if (r8 == r10) goto L34;
        if (r9 == r10) goto L34;
        int[] r12 = r02.f6599b;
        int r22 = r12[(r8 * 5) + 2];
        if (r22 != r9) goto L11;
        r10 = r9;
        goto L34
    L11:
        int r32 = r12[(r9 * 5) + 2];
        if (r32 == r8) goto L4;
        if (r22 != r32) goto L16;
        r10 = r22;
        goto L34
    L16:
        int r23 = 0;
        int r33 = r8;
        int r42 = 0;
    L17:
        int[] r52 = r02.f6599b;
        if (r33 <= 0) goto L21;
        if (r33 == r10) goto L21;
        r33 = C0464d.r(r52, r33);
        r42 = r42 + 1;
    L21:
        int r34 = r9;
        int r6 = 0;
    L22:
        if (r34 <= 0) goto L25;
        if (r34 == r10) goto L25;
        r34 = C0464d.r(r52, r34);
        r6 = r6 + 1;
    L25:
        int r102 = r42 - r6;
        int r53 = r8;
        int r35 = 0;
    L26:
        if (r35 >= r102) goto L28;
        r53 = r12[(r53 * 5) + 2];
        r35 = r35 + 1;
        goto L26
    L28:
        int r62 = r6 - r42;
        int r103 = r9;
    L29:
        if (r23 >= r62) goto L31;
        r103 = r12[(r103 * 5) + 2];
        r23 = r23 + 1;
        goto L29
    L31:
        int r24 = r103;
        r10 = r53;
    L32:
        if (r10 == r24) goto L34;
        r10 = r12[(r10 * 5) + 2];
        r24 = r12[(r24 * 5) + 2];
        goto L32
    }

    public final Object I() {
        boolean r02 = this.f6495O;
        Q r12 = C0480l.f6456a;
        if (r02 == true) goto L5;
        Object r03 = this.f6489F.h();
        if (this.f6518x == false) goto L15;
        if ((r03 instanceof C0482m) == true) goto L15;
        return r12;
    L15:
        if ((r03 instanceof C0498u0) == false) goto L18;
        return ((C0498u0) r03).f6589a;
    L18:
        return r03;
    L5:
        if (this.f6511q == false) goto L20;
        C0464d.x("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    L20:
        return r12;
    }

    public final void J(int r22) {
        K(this, r22, false, 0);
        this.L.c();
    }

    public final void L() {
        if (this.f6512r.isEmpty() == false) goto L5;
        this.f6505k = this.f6489F.l() + this.f6505k;
        return;
    L5:
        x0 r02 = this.f6489F;
        int r12 = r02.f();
        int r22 = r02.g;
        int r32 = r02.f6604h;
        int[] r52 = r02.f6599b;
        if (r22 >= r32) goto L8;
        Object r23 = r02.j(r52, r22);
    L9:
        Object r33 = r02.e();
        int r6 = this.f6506l;
        Q r7 = C0480l.f6456a;
        if (r23 != null) goto L19;
        if (r33 == null) goto L16;
        if (r12 != 207) goto L16;
        if (r33.equals(r7) == true) goto L16;
        this.f6496P = Integer.rotateLeft(r33.hashCode() ^ Integer.rotateLeft(this.f6496P, 3), 3) ^ r6;
    L23:
        S(null, C0464d.o(r52, r02.g));
        E();
        r02.d();
        if (r23 != null) goto L33;
        if (r33 == null) goto L30;
        if (r12 != 207) goto L30;
        if (r33.equals(r7) == true) goto L30;
        this.f6496P = Integer.rotateRight(r33.hashCode() ^ Integer.rotateRight(this.f6496P ^ r6, 3), 3);
        return;
    L30:
        int r03 = Integer.rotateRight(this.f6496P ^ r6, 3) ^ r12;
    L31:
        this.f6496P = Integer.rotateRight(r03, 3);
        return;
    L33:
        if ((r23 instanceof Enum) == false) goto L36;
        int r04 = ((Enum) r23).ordinal();
    L35:
        r03 = r04 ^ Integer.rotateRight(this.f6496P, 3);
        goto L31
    L36:
        r04 = r23.hashCode();
    L16:
        int r10 = Integer.rotateLeft(Integer.rotateLeft(this.f6496P, 3) ^ r12, 3) ^ r6;
    L17:
        this.f6496P = r10;
        goto L23
    L19:
        if ((r23 instanceof Enum) == false) goto L22;
        int r102 = ((Enum) r23).ordinal();
    L21:
        r10 = Integer.rotateLeft(r102 ^ Integer.rotateLeft(this.f6496P, 3), 3);
        goto L17
    L22:
        r102 = r23.hashCode();
        goto L21
    L8:
        r23 = null;
        goto L9
    }

    public final void M() {
        x0 r02 = this.f6489F;
        int r12 = r02.f6605i;
        if (r12 < 0) goto L5;
        int r03 = C0464d.q(r02.f6599b, r12);
    L6:
        this.f6505k = r03;
        this.f6489F.m();
        return;
    L5:
        r03 = 0;
        goto L6
    }

    public final void N() {
        if (this.f6505k != 0) goto L12;
        C0481l0 r02 = w();
        if (r02 == null) goto L8;
        r02.f6457a |= 16;
    L8:
        if (this.f6512r.isEmpty() == false) goto L10;
        M();
        return;
    L10:
        E();
        return;
    L12:
        C0464d.x("No nodes can be emitted before calling skipAndEndGroup");
        throw null;
    }

    public final void O(Object r27, int r28, int r29, Object r30) {
        C0488p r02 = this;
        Object r12 = r27;
        if (r02.f6511q == true) goto L236;
        int r52 = r02.f6506l;
        Q r7 = C0480l.f6456a;
        if (r12 != null) goto L15;
        if (r30 != null) goto L8;
    L12:
        int r53 = r52 ^ Integer.rotateLeft(Integer.rotateLeft(r02.f6496P, 3) ^ r28, 3);
    L13:
        r02.f6496P = r53;
    L20:
        if (r12 != null) goto L23;
        r02.f6506l++;
    L23:
        if (r29 == 0) goto L25;
        boolean r9 = true;
    L27:
        if (r02.f6495O == false) goto L43;
        r02.f6489F.f6606k++;
        A0 r32 = r02.f6491H;
        int r10 = r32.f6311t;
        if (r9 == false) goto L31;
        r32.I(r28, r7, r7, true);
    L38:
        C0471g0 r13 = r02.f6504i;
        if (r13 == null) goto L41;
        int r11 = (-2) - r10;
        M r33 = new M(-1, r28, r11, -1);
        r13.f6439e.i(r11, new H(-1, r02.j - r13.f6436b, 0));
        r13.f6438d.add(r33);
    L41:
        r02.u(r9, null);
        return;
    L31:
        if (r30 == null) goto L35;
        if (r12 != null) goto L34;
        r12 = r7;
    L34:
        r32.I(r28, r12, r30, false);
        goto L38
    L35:
        if (r12 != null) goto L37;
        r12 = r7;
    L37:
        r32.I(r28, r12, r7, false);
        goto L38
    L43:
        if (r29 == 1) goto L46;
    L48:
        boolean r34 = false;
    L50:
        if (r02.f6504i != null) goto L73;
        int r102 = r02.f6489F.f();
        if (r34 == true) goto L61;
        if (r102 != r28) goto L61;
        x0 r103 = r02.f6489F;
        int r132 = r103.g;
        if (r132 >= r103.f6604h) goto L57;
        Object r104 = r103.j(r103.f6599b, r132);
    L59:
        if (kotlin.jvm.internal.l.c(r12, r104) == false) goto L61;
        r02.S(r30, r9);
        goto L73
    L57:
        r104 = null;
    L61:
        x0 r133 = r02.f6489F;
        r133.getClass();
        ArrayList r14 = new ArrayList();
        if (r133.f6606k > 0) goto L72;
        int r15 = r133.g;
    L66:
        if (r15 >= r133.f6604h) goto L72;
        int r17 = r15 * 5;
        int[] r122 = r133.f6599b;
        int r6 = r122[r17];
        Object r54 = r133.j(r122, r15);
        if (C0464d.o(r122, r15) == false) goto L70;
        int r8 = 1;
    L71:
        r14.add(new M(r54, r6, r15, r8));
        r15 = r15 + r122[r17 + 3];
        goto L66
    L70:
        r8 = C0464d.q(r122, r15);
    L72:
        r02.f6504i = new C0471g0(r02.j, r14);
    L73:
        C0471g0 r55 = r02.f6504i;
        if (r55 == null) goto L233;
        if (r12 == null) goto L77;
        Object r62 = new L(Integer.valueOf(r28), r12);
    L78:
        r.z r82 = ((W) r55.f6440f.getValue()).f6401a;
        Object r105 = r82.e(r62);
        if (r105 != null) goto L81;
        Object r123 = null;
    L92:
        M r124 = (M) r123;
        ArrayList r63 = r55.f6438d;
        C1609r r83 = r55.f6439e;
        int r106 = r55.f6436b;
        if (r34 == true) goto L214;
        if (r124 == null) goto L214;
        r63.add(r124);
        int r16 = r124.f6366c;
        H r22 = (H) r83.f(r16);
        if (r22 == null) goto L98;
        int r23 = r22.f6334b;
    L99:
        r02.j = r23 + r106;
        H r24 = (H) r83.f(r16);
        if (r24 == null) goto L102;
        int r125 = r24.f6333a;
    L103:
        int r25 = r55.f6437c;
        int r35 = r125 - r25;
        char r72 = 7;
        int r152 = 8;
        if (r125 <= r25) goto L125;
        Object[] r56 = r83.f15051c;
        long[] r64 = r83.f15049a;
        int r84 = r64.length - 2;
        if (r84 < 0) goto L124;
        int r107 = 0;
    L108:
        long r134 = r64[r107];
        int r292 = r35;
        if (((((~r134) << r72) & r134) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L122;
        int r36 = 8 - ((~(r107 - r84)) >>> 31);
        int r42 = 0;
    L111:
        if (r42 >= r36) goto L121;
        if ((r134 & 255) >= 128) goto L120;
        H r112 = (H) r56[(r107 << 3) + r42];
        int r73 = r112.f6333a;
        if (r73 != r125) goto L117;
        r112.f6333a = r25;
        goto L120
    L117:
        if (r25 > r73) goto L120;
        if (r73 >= r125) goto L120;
        r112.f6333a = r73 + 1;
    L120:
        r134 = r134 >> 8;
        r42 = r42 + 1;
        goto L111
    L121:
        if (r36 == 8) goto L122;
    L152:
        C0516b r26 = r02.L;
        int r37 = r26.f6828f;
        C0488p r43 = r26.f6823a;
        r26.f6828f = (r16 - r43.f6489F.g) + r37;
        r02.f6489F.k(r16);
        if (r292 <= 0) goto L194;
        r26.d(false);
        x0 r18 = r43.f6489F;
        if (r18.f6600c <= 0) goto L190;
        int r38 = r18.f6605i;
        C0139v r135 = r26.f6826d;
        int r142 = r135.f1321b;
        if (r142 <= 0) goto L159;
        int r143 = r135.f1320a[r142 - 1];
    L160:
        if (r143 == r38) goto L190;
        if (r26.f6825c == false) goto L164;
    L166:
        if (r38 <= 0) goto L190;
        C0462c r19 = r18.a(r38);
        r135.c(r38);
        r26.d(false);
        C0515a r136 = r26.f6824b;
        r136.getClass();
        T.k r144 = T.k.f6841c;
        T.D r137 = r136.j;
        r137.h0(r144);
        AbstractC0552a.W(r137, 0, r19);
        int r110 = r137.f6821p;
        int r39 = r144.f6814a;
        int r153 = T.D.a0(r137, r39);
        int r03 = r144.f6815b;
        if (r110 == r153) goto L170;
    L172:
        int r111 = 1;
        StringBuilder r210 = new StringBuilder();
        int r92 = 0;
        int r154 = 0;
    L173:
        if (r92 >= r39) goto L180;
        if (((r111 << r92) & r137.f6821p) == 0) goto L179;
        if (r154 <= 0) goto L178;
        r210.append(", ");
    L178:
        r210.append(r144.b(r92));
        r154 = r154 + 1;
    L179:
        r92 = r92 + 1;
        r111 = 1;
        goto L173
    L180:
        String r113 = r210.toString();
        StringBuilder r211 = AbstractC0028w.r(r113, "StringBuilder().apply(builderAction).toString()");
        int r310 = 0;
        int r93 = 0;
    L181:
        if (r310 >= r03) goto L188;
        int r162 = r03;
        if (((1 << r310) & r137.f6822q) == 0) goto L187;
        if (r154 <= 0) goto L186;
        r211.append(", ");
    L186:
        r211.append(r144.c(r310));
        r93 = r93 + 1;
    L187:
        r310 = r310 + 1;
        r03 = r162;
        goto L181
    L188:
        String r04 = r211.toString();
        kotlin.jvm.internal.l.f(r04, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r212 = new StringBuilder("Error while pushing ");
        r212.append(r144);
        r212.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r212, r154, " int arguments (", r113, ") and ");
        AbstractC0028w.v(r212, r93, " object arguments (", r04, ").");
        throw null;
    L170:
        if (r137.f6822q != T.D.a0(r137, r03)) goto L172;
        r26.f6825c = true;
        goto L190
    L164:
        if (r26.f6827e == false) goto L166;
        r26.d(false);
        C0515a r145 = r26.f6824b;
        r145.getClass();
        r145.j.g0(T.l.f6842c);
        r26.f6825c = true;
        goto L166
    L159:
        r143 = -2;
    L190:
        C0515a r05 = r26.f6824b;
        r05.getClass();
        T.p r114 = T.p.f6849c;
        T.D r06 = r05.j;
        r06.h0(r114);
        AbstractC0552a.V(r06, 0, r292);
        int r213 = r06.f6821p;
        int r311 = r114.f6814a;
        int r138 = T.D.a0(r06, r311);
        int r146 = r114.f6815b;
        if (r213 == r138) goto L193;
    L195:
        StringBuilder r214 = new StringBuilder();
        int r94 = 0;
        int r139 = 0;
    L196:
        if (r94 >= r311) goto L203;
        if (((1 << r94) & r06.f6821p) == 0) goto L202;
        if (r139 <= 0) goto L201;
        r214.append(", ");
    L201:
        r214.append(r114.b(r94));
        r139 = r139 + 1;
    L202:
        r94 = r94 + 1;
        goto L196
    L203:
        String r215 = r214.toString();
        StringBuilder r312 = AbstractC0028w.r(r215, "StringBuilder().apply(builderAction).toString()");
        int r95 = 0;
        int r155 = 0;
    L204:
        if (r95 >= r146) goto L211;
        int r163 = r146;
        if (((1 << r95) & r06.f6822q) == 0) goto L210;
        if (r139 <= 0) goto L209;
        r312.append(", ");
    L209:
        r312.append(r114.c(r95));
        r155 = r155 + 1;
    L210:
        r95 = r95 + 1;
        r146 = r163;
        goto L204
    L211:
        String r07 = r312.toString();
        kotlin.jvm.internal.l.f(r07, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r313 = new StringBuilder("Error while pushing ");
        r313.append(r114);
        r313.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r313, r139, " int arguments (", r215, ") and ");
        AbstractC0028w.v(r313, r155, " object arguments (", r07, ").");
        throw null;
    L193:
        if (r06.f6822q != T.D.a0(r06, r146)) goto L195;
    L194:
        r02 = this;
        r02.S(r30, r9);
    L122:
        if (r107 == r84) goto L152;
        r107 = r107 + 1;
        r35 = r292;
        r72 = 7;
        goto L108
    L124:
        r292 = r35;
        goto L152
    L125:
        r292 = r35;
        if (r25 <= r125) goto L152;
        Object[] r314 = r83.f15051c;
        long[] r44 = r83.f15049a;
        int r57 = r44.length - 2;
        if (r57 < 0) goto L152;
        int r65 = 0;
    L130:
        long r74 = r44[r65];
        if (((((~r74) << 7) & r74) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L149;
        int r108 = 8 - ((~(r65 - r57)) >>> 31);
        int r115 = 0;
    L133:
        if (r115 >= r108) goto L146;
        if ((r74 & 255) >= 128) goto L144;
        H r147 = (H) r314[(r65 << 3) + r115];
        int r1310 = r147.f6333a;
        if (r1310 != r125) goto L140;
        r147.f6333a = r25;
    L143:
        int r1311 = 8;
    L145:
        r74 = r74 >> r1311;
        r115 = r115 + 1;
        r152 = r1311;
        goto L133
    L140:
        if ((r125 + 1) > r1310) goto L143;
        if (r1310 >= r25) goto L143;
        r147.f6333a = r1310 - 1;
        goto L143
    L144:
        r1311 = r152;
        goto L145
    L146:
        int r1312 = r152;
        if (r108 != r1312) goto L152;
    L150:
        if (r65 == r57) goto L152;
        r65 = r65 + 1;
        r152 = r1312;
        goto L130
    L149:
        r1312 = r152;
        goto L150
    L102:
        r125 = -1;
        goto L103
    L98:
        r23 = -1;
    L214:
        r02.f6489F.f6606k++;
        r02.f6495O = true;
        r02.f6493J = null;
        if (r02.f6491H.f6314w == false) goto L217;
        A0 r45 = r02.f6490G.l();
        r02.f6491H = r45;
        r45.D();
        r02.f6492I = false;
        r02.f6493J = null;
    L217:
        r02.f6491H.d();
        A0 r46 = r02.f6491H;
        int r58 = r46.f6311t;
        if (r9 == false) goto L220;
        r46.I(r28, r7, r7, true);
    L228:
        r02.M = r02.f6491H.b(r58);
        int r116 = (-2) - r58;
        M r117 = new M(-1, r28, r116, -1);
        r83.i(r116, new H(-1, r02.j - r106, 0));
        r63.add(r117);
        ArrayList r118 = new ArrayList();
        if (r9 == false) goto L231;
        int r85 = 0;
    L232:
        C0471g0 r66 = new C0471g0(r85, r118);
    L234:
        r02.u(r9, r66);
        return;
    L231:
        r85 = r02.j;
        goto L232
    L220:
        if (r30 == null) goto L225;
        if (r12 != null) goto L223;
        r12 = r7;
    L223:
        r46.I(r28, r12, r30, false);
        goto L228
    L225:
        if (r12 != null) goto L227;
        r12 = r7;
    L227:
        r46.I(r28, r12, r7, false);
        goto L228
    L81:
        if ((r105 instanceof List) == true) goto L83;
    L89:
        r82.g(r62);
        r123 = r105;
    L90:
        kotlin.jvm.internal.l.e(r123, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
        goto L92
    L83:
        if ((r105 instanceof C5.a) == true) goto L85;
    L86:
        List r109 = kotlin.jvm.internal.A.b(r105);
        r123 = r109.remove(0);
        if (r109.isEmpty() == false) goto L90;
        r82.g(r62);
        goto L90
    L85:
        if ((r105 instanceof C5.c) == false) goto L89;
    L77:
        r62 = Integer.valueOf(r28);
    L233:
        r66 = null;
        goto L234
    L46:
        if (r02.f6518x == false) goto L48;
        r34 = true;
        goto L50
    L25:
        r9 = false;
        goto L27
    L8:
        if (r28 != 207) goto L12;
        if (r30.equals(r7) == true) goto L12;
        r02.f6496P = r52 ^ Integer.rotateLeft(r30.hashCode() ^ Integer.rotateLeft(r02.f6496P, 3), 3);
        goto L20
    L15:
        if ((r12 instanceof Enum) == false) goto L18;
        int r59 = ((Enum) r12).ordinal();
    L17:
        r53 = Integer.rotateLeft(r59 ^ Integer.rotateLeft(r02.f6496P, 3), 3);
        goto L13
    L18:
        r59 = r27.hashCode();
        goto L17
    L236:
        C0464d.x("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final void P() {
        O(null, -127, 0, null);
    }

    public final void Q(int r32, Y r42) {
        O(r42, r32, 0, null);
    }

    public final void R(int r32, Object r42) {
        O(r42, r32, 0, null);
    }

    public final void S(Object r13, boolean r14) {
        if (r14 == false) goto L11;
        x0 r132 = this.f6489F;
        if (r132.f6606k <= 0) goto L7;
        return;
    L7:
        if (C0464d.o(r132.f6599b, r132.g) == false) goto L9;
        r132.n();
        return;
    L9:
        C0464d.U("Expected a node group");
        throw null;
    L11:
        if (r13 != null) goto L13;
    L38:
        this.f6489F.n();
        return;
    L13:
        if (this.f6489F.e() == r13) goto L38;
        C0516b r142 = this.L;
        r142.getClass();
        int r12 = 0;
        r142.d(false);
        C0515a r143 = r142.f6824b;
        r143.getClass();
        T.y r22 = T.y.f6858c;
        T.D r144 = r143.j;
        r144.h0(r22);
        AbstractC0552a.W(r144, 0, r13);
        int r133 = r144.f6821p;
        int r32 = r22.f6814a;
        int r42 = T.D.a0(r144, r32);
        int r52 = r22.f6815b;
        if (r133 == r42) goto L17;
    L19:
        StringBuilder r134 = new StringBuilder();
        int r43 = 0;
        int r6 = 0;
    L21:
        if (r43 >= r32) goto L28;
        if (((1 << r43) & r144.f6821p) == 0) goto L27;
        if (r6 <= 0) goto L26;
        r134.append(", ");
    L26:
        r134.append(r22.b(r43));
        r6 = r6 + 1;
    L27:
        r43 = r43 + 1;
        goto L21
    L28:
        String r135 = r134.toString();
        StringBuilder r44 = AbstractC0028w.r(r135, "StringBuilder().apply(builderAction).toString()");
        int r9 = 0;
    L29:
        if (r12 >= r52) goto L36;
        if (((1 << r12) & r144.f6822q) == 0) goto L35;
        if (r6 <= 0) goto L34;
        r44.append(", ");
    L34:
        r44.append(r22.c(r12));
        r9 = r9 + 1;
    L35:
        r12 = r12 + 1;
        goto L29
    L36:
        String r145 = r44.toString();
        kotlin.jvm.internal.l.f(r145, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r15 = new StringBuilder("Error while pushing ");
        r15.append(r22);
        r15.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r15, r6, " int arguments (", r135, ") and ");
        AbstractC0028w.v(r15, r9, " object arguments (", r145, ").");
        throw null;
    L17:
        if (r144.f6822q != T.D.a0(r144, r52)) goto L19;
        goto L19
    }

    public final void T(int r10) {
        if (this.f6504i == null) goto L7;
        O(null, r10, 0, null);
        return;
    L7:
        if (this.f6511q == true) goto L33;
        this.f6496P = this.f6506l ^ Integer.rotateLeft(Integer.rotateLeft(this.f6496P, 3) ^ r10, 3);
        this.f6506l++;
        x0 r02 = this.f6489F;
        boolean r42 = this.f6495O;
        Q r52 = C0480l.f6456a;
        if (r42 == false) goto L13;
        r02.f6606k++;
        this.f6491H.I(r10, r52, r52, false);
        u(false, null);
        return;
    L13:
        if (r02.f() != r10) goto L22;
        int r43 = r02.g;
        if (r43 < r02.f6604h) goto L17;
    L19:
        r02.n();
        u(false, null);
        return;
    L17:
        if (C0464d.n(r02.f6599b, r43) == false) goto L19;
    L22:
        if (r02.f6606k > 0) goto L28;
        int r44 = r02.g;
        if (r44 == r02.f6604h) goto L28;
        int r6 = this.j;
        F();
        this.L.e(r6, r02.l());
        C0464d.s(r44, r02.g, this.f6512r);
    L28:
        r02.f6606k++;
        this.f6495O = true;
        this.f6493J = null;
        if (this.f6491H.f6314w == false) goto L31;
        A0 r03 = this.f6490G.l();
        this.f6491H = r03;
        r03.D();
        this.f6492I = false;
        this.f6493J = null;
    L31:
        A0 r04 = this.f6491H;
        r04.d();
        int r32 = r04.f6311t;
        r04.I(r10, r52, r52, false);
        this.M = r04.b(r32);
        u(false, null);
        return;
    L33:
        C0464d.x("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final C0488p U(int r52) {
        T(r52);
        boolean r53 = this.f6495O;
        C0495t r02 = this.g;
        P0 r12 = this.f6487D;
        if (r53 == false) goto L5;
        C0481l0 r54 = new C0481l0(r02);
        r12.f6391b.add(r54);
        d0(r54);
        r54.f6461e = this.f6484A;
        r54.f6457a &= -17;
    L25:
        return this;
    L5:
        ArrayList r55 = this.f6512r;
        int r22 = C0464d.G(this.f6489F.f6605i, r55);
        if (r22 < 0) goto L8;
        K r56 = (K) r55.remove(r22);
    L9:
        Object r23 = this.f6489F.h();
        if (kotlin.jvm.internal.l.c(r23, C0480l.f6456a) == false) goto L12;
        C0481l0 r24 = new C0481l0(r02);
        d0(r24);
    L13:
        if (r56 != null) goto L23;
        int r57 = r24.f6457a;
        if ((r57 & 64) == 0) goto L17;
        boolean r03 = true;
    L18:
        if (r03 == false) goto L20;
        r24.f6457a = r57 & (-65);
    L20:
        if (r03 == true) goto L23;
        r24.f6457a &= -9;
    L24:
        r12.f6391b.add(r24);
        r24.f6461e = this.f6484A;
        r24.f6457a &= -17;
        goto L25
    L17:
        r03 = false;
    L23:
        r24.f6457a |= 8;
        goto L24
    L12:
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
        r24 = (C0481l0) r23;
        goto L13
    L8:
        r56 = null;
        goto L9
    }

    public final void V(Object r42) {
        if (this.f6495O == false) goto L5;
    L11:
        O(null, 207, 0, r42);
        return;
    L5:
        if (this.f6489F.f() != 207) goto L11;
        if (kotlin.jvm.internal.l.c(this.f6489F.e(), r42) == true) goto L11;
        if (this.f6519y >= 0) goto L11;
        this.f6519y = this.f6489F.g;
        this.f6518x = true;
        goto L11
    }

    public final void W() {
        O(null, 125, 2, null);
        this.f6511q = true;
    }

    public final void X() {
        this.f6506l = 0;
        y0 r12 = this.f6499c;
        this.f6489F = r12.k();
        O(null, 100, 0, null);
        r r22 = this.f6498b;
        r22.m();
        this.f6514t = r22.f();
        boolean r42 = this.f6516v;
        this.f6517w.c(r42 ? 1 : 0);
        this.f6516v = f(this.f6514t);
        this.f6493J = null;
        if (this.f6510p == true) goto L6;
        this.f6510p = r22.d();
    L6:
        if (this.f6485B == true) goto L8;
        this.f6485B = r22.e();
    L8:
        Set r43 = (Set) C0464d.N(this.f6514t, AbstractC0968b.f11024a);
        if (r43 == null) goto L11;
        r43.add(r12);
        r22.j(r43);
    L11:
        O(null, r22.g(), 0, null);
    }

    public final boolean Y(C0481l0 r7, Object r8) {
        C0462c r02 = r7.f6459c;
        if (r02 != null) goto L5;
        return false;
    L5:
        int r03 = this.f6489F.f6598a.c(r02);
        if (this.f6488E == true) goto L8;
    L27:
        return false;
    L8:
        if (r03 < this.f6489F.g) goto L27;
        ArrayList r12 = this.f6512r;
        int r22 = C0464d.G(r03, r12);
        if (r22 >= 0) goto L16;
        int r23 = -(r22 + 1);
        if ((r8 instanceof C) == true) goto L15;
        r8 = null;
    L15:
        r12.add(r23, new K(r7, r03, r8));
    L26:
        return true;
    L16:
        K r72 = (K) r12.get(r22);
        if ((r8 instanceof C) == false) goto L25;
        Object r04 = r72.f6354c;
        if (r04 != null) goto L22;
        r72.f6354c = r8;
        goto L26
    L22:
        if ((r04 instanceof C1585C) == false) goto L24;
        ((C1585C) r04).a(r8);
        goto L26
    L24:
        int r13 = AbstractC1589G.f15004a;
        C1585C r14 = new C1585C(2);
        r14.f14997b[r14.d(r04)] = r04;
        r14.f14997b[r14.d(r8)] = r8;
        r72.f6354c = r14;
        goto L26
    L25:
        r72.f6354c = null;
        goto L26
    }

    public final void Z(int r52, int r6) {
        if (e0(r52) == r6) goto L14;
        if (r52 >= 0) goto L9;
        C1607p r02 = this.f6509o;
        if (r02 != null) goto L8;
        r02 = new C1607p();
        this.f6509o = r02;
    L8:
        r02.g(r52, r6);
        return;
    L9:
        int[] r03 = this.f6508n;
        if (r03 != null) goto L12;
        int r04 = this.f6489F.f6600c;
        int[] r12 = new int[r04];
        Arrays.fill(r12, 0, r04, -1);
        this.f6508n = r12;
        r03 = r12;
    L12:
        r03[r52] = r6;
        return;
    }

    public final void a() {
        i();
        this.f6503h.f6391b.clear();
        this.f6507m.f1321b = 0;
        this.f6513s.f1321b = 0;
        this.f6517w.f1321b = 0;
        this.f6515u = null;
        C0517c r02 = this.N;
        r02.f6833k.b0();
        r02.j.b0();
        this.f6496P = 0;
        this.f6520z = 0;
        this.f6511q = false;
        this.f6495O = false;
        this.f6518x = false;
        this.f6488E = false;
        this.f6519y = -1;
        x0 r03 = this.f6489F;
        if (r03.f6603f == true) goto L6;
        r03.c();
    L6:
        if (this.f6491H.f6314w == true) goto L9;
        v();
        return;
    }

    public final void a0(int r7, int r8) {
        int r02 = e0(r7);
        if (r02 == r8) goto L20;
        int r82 = r8 - r02;
        P0 r03 = this.f6503h;
        int r12 = r03.f6391b.size() - 1;
    L6:
        if (r7 == (-1)) goto L32;
        int r32 = e0(r7) + r82;
        Z(r7, r32);
        int r42 = r12;
    L8:
        if ((-1) >= r42) goto L15;
        C0471g0 r52 = (C0471g0) r03.f6391b.get(r42);
        if (r52 == null) goto L14;
        if (r52.a(r7, r32) == false) goto L14;
        r12 = r42 - 1;
    L14:
        r42 = r42 - 1;
    L15:
        if (r7 < 0) goto L16;
        if (C0464d.o(this.f6489F.f6599b, r7) == true) goto L33;
        r7 = C0464d.r(this.f6489F.f6599b, r7);
        goto L6
    L33:
        return;
    L16:
        r7 = this.f6489F.f6605i;
        goto L6
    L32:
        return;
    }

    public final void b(Object r20, B5.e r21) {
        int r42 = 0;
        if (this.f6495O == false) goto L27;
        C0517c r32 = this.N;
        r32.getClass();
        T.z r52 = T.z.f6859c;
        T.D r33 = r32.j;
        r33.h0(r52);
        AbstractC0552a.W(r33, 0, r20);
        kotlin.jvm.internal.l.e(r21, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        kotlin.jvm.internal.A.d(2, r21);
        AbstractC0552a.W(r33, 1, r21);
        int r12 = r33.f6821p;
        int r22 = r52.f6814a;
        int r14 = T.D.a0(r33, r22);
        int r15 = r52.f6815b;
        if (r12 == r14) goto L7;
    L9:
        StringBuilder r13 = new StringBuilder();
        int r142 = 0;
    L10:
        if (r142 >= r22) goto L17;
        int r202 = r22;
        if (((1 << r142) & r33.f6821p) == 0) goto L16;
        if (r42 <= 0) goto L15;
        r13.append(", ");
    L15:
        r13.append(r52.b(r142));
        r42 = r42 + 1;
    L16:
        r142 = r142 + 1;
        r22 = r202;
        goto L10
    L17:
        String r16 = r13.toString();
        StringBuilder r23 = AbstractC0028w.r(r16, "StringBuilder().apply(builderAction).toString()");
        int r02 = 0;
        int r143 = 0;
    L18:
        if (r143 >= r15) goto L25;
        int r18 = r15;
        if (((1 << r143) & r33.f6822q) == 0) goto L24;
        if (r42 <= 0) goto L23;
        r23.append(", ");
    L23:
        r23.append(r52.c(r143));
        r02 = r02 + 1;
    L24:
        r143 = r143 + 1;
        r15 = r18;
        goto L18
    L25:
        String r24 = r23.toString();
        kotlin.jvm.internal.l.f(r24, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r34 = new StringBuilder("Error while pushing ");
        r34.append(r52);
        r34.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r34, r42, " int arguments (", r16, ") and ");
        AbstractC0028w.v(r34, r02, " object arguments (", r24, ").");
        throw null;
    L7:
        if (r33.f6822q != T.D.a0(r33, r15)) goto L9;
        return;
    L27:
        C0516b r35 = this.L;
        r35.b();
        C0515a r36 = r35.f6824b;
        r36.getClass();
        T.z r43 = T.z.f6859c;
        T.D r37 = r36.j;
        r37.h0(r43);
        int r53 = 0;
        AbstractC0552a.W(r37, 0, r20);
        kotlin.jvm.internal.l.e(r21, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        kotlin.jvm.internal.A.d(2, r21);
        AbstractC0552a.W(r37, 1, r21);
        int r17 = r37.f6821p;
        int r25 = r43.f6814a;
        int r144 = T.D.a0(r37, r25);
        int r152 = r43.f6815b;
        if (r17 == r144) goto L30;
    L32:
        StringBuilder r19 = new StringBuilder();
        int r145 = 0;
    L33:
        if (r145 >= r25) goto L40;
        if (((1 << r145) & r37.f6821p) == 0) goto L39;
        if (r53 <= 0) goto L38;
        r19.append(", ");
    L38:
        r19.append(r43.b(r145));
        r53 = r53 + 1;
    L39:
        r145 = r145 + 1;
        goto L33
    L40:
        String r03 = r19.toString();
        StringBuilder r110 = AbstractC0028w.r(r03, "StringBuilder().apply(builderAction).toString()");
        int r26 = 0;
        int r146 = 0;
    L41:
        if (r26 >= r152) goto L48;
        int r182 = r152;
        if (((1 << r26) & r37.f6822q) == 0) goto L47;
        if (r53 <= 0) goto L46;
        r110.append(", ");
    L46:
        r110.append(r43.c(r26));
        r146 = r146 + 1;
    L47:
        r26 = r26 + 1;
        r152 = r182;
        goto L41
    L48:
        String r111 = r110.toString();
        kotlin.jvm.internal.l.f(r111, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r27 = new StringBuilder("Error while pushing ");
        r27.append(r43);
        r27.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r27, r53, " int arguments (", r03, ") and ");
        AbstractC0028w.v(r27, r146, " object arguments (", r111, ").");
        throw null;
    L30:
        if (r37.f6822q != T.D.a0(r37, r152)) goto L32;
    }

    public final a0.d b0(InterfaceC0473h0 r32, a0.d r42) {
        a0.d r33 = (a0.d) r32;
        r33.getClass();
        a0.c r02 = new a0.c(r33);
        r02.f7649l = r33;
        r02.putAll(r42);
        a0.d r34 = r02.e();
        Q(204, C0464d.f6416d);
        B();
        d0(r34);
        B();
        d0(r42);
        p(false);
        return r34;
    }

    public final boolean c(float r32) {
        Object r02 = B();
        if ((r02 instanceof Float) == true) goto L5;
    L8:
        d0(Float.valueOf(r32));
        return true;
    L5:
        if (r32 != ((Number) r02).floatValue()) goto L8;
        return false;
    }

    public final void c0(Object r15) {
        if ((r15 instanceof InterfaceC0496t0) == false) goto L49;
        C0462c r12 = null;
        if (this.f6495O == false) goto L30;
        C0515a r32 = this.L.f6824b;
        r32.getClass();
        T.r r42 = T.r.f6851c;
        T.D r33 = r32.j;
        r33.h0(r42);
        int r52 = 0;
        AbstractC0552a.W(r33, 0, (InterfaceC0496t0) r15);
        int r02 = r33.f6821p;
        int r6 = r42.f6814a;
        int r7 = T.D.a0(r33, r6);
        int r8 = r42.f6815b;
        if (r02 == r7) goto L9;
    L11:
        StringBuilder r152 = new StringBuilder();
        int r03 = 0;
        int r72 = 0;
    L13:
        if (r03 >= r6) goto L20;
        if (((1 << r03) & r33.f6821p) == 0) goto L19;
        if (r72 <= 0) goto L18;
        r152.append(", ");
    L18:
        r152.append(r42.b(r03));
        r72 = r72 + 1;
    L19:
        r03 = r03 + 1;
        goto L13
    L20:
        String r153 = r152.toString();
        StringBuilder r62 = AbstractC0028w.r(r153, "StringBuilder().apply(builderAction).toString()");
        int r10 = 0;
    L21:
        if (r52 >= r8) goto L28;
        if (((1 << r52) & r33.f6822q) == 0) goto L27;
        if (r72 <= 0) goto L26;
        r62.append(", ");
    L26:
        r62.append(r42.c(r52));
        r10 = r10 + 1;
    L27:
        r52 = r52 + 1;
        goto L21
    L28:
        String r22 = r62.toString();
        kotlin.jvm.internal.l.f(r22, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r04 = new StringBuilder("Error while pushing ");
        r04.append(r42);
        r04.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r04, r72, " int arguments (", r153, ") and ");
        AbstractC0028w.v(r04, r10, " object arguments (", r22, ").");
        throw null;
    L9:
        if (r33.f6822q != T.D.a0(r33, r8)) goto L11;
    L30:
        this.f6500d.add(r15);
        InterfaceC0496t0 r154 = (InterfaceC0496t0) r15;
        if (this.f6495O == false) goto L40;
        A0 r34 = this.f6491H;
        int r43 = r34.f6311t;
        if (r43 <= (r34.f6313v + 1)) goto L48;
        int r44 = r43 - 1;
        int r13 = r34.x(r34.f6295b, r44);
    L35:
        int r132 = r44;
        r44 = r13;
        A0 r23 = this.f6491H;
        if (r44 == r23.f6313v) goto L39;
        if (r44 < 0) goto L39;
        r13 = r23.x(r23.f6295b, r44);
    L39:
        r12 = r23.b(r132);
    L48:
        C0498u0 r05 = new C0498u0();
        r05.f6589a = r154;
        r05.f6590b = r12;
        r15 = r05;
        goto L49
    L40:
        x0 r35 = this.f6489F;
        int r45 = r35.g;
        if (r45 <= (r35.f6605i + 1)) goto L48;
        int r46 = r45 - 1;
        int r14 = r35.f6599b[(r46 * 5) + 2];
    L43:
        int r133 = r46;
        r46 = r14;
        x0 r24 = this.f6489F;
        if (r46 == r24.f6605i) goto L47;
        if (r46 < 0) goto L47;
        r14 = r24.f6599b[(r46 * 5) + 2];
    L47:
        r12 = r24.a(r133);
    L49:
        d0(r15);
    }

    public final boolean d(int r32) {
        Object r02 = B();
        if ((r02 instanceof Integer) == true) goto L5;
    L8:
        d0(Integer.valueOf(r32));
        return true;
    L5:
        if (r32 != ((Number) r02).intValue()) goto L8;
        return false;
    }

    public final void d0(Object r20) {
        if (this.f6495O == false) goto L16;
        A0 r22 = this.f6491H;
        if (r22.f6305n > 0) goto L7;
    L15:
        r22.y(r20);
        return;
    L7:
        if (r22.f6301i == r22.f6302k) goto L15;
        C1609r r32 = r22.f6310s;
        if (r32 != null) goto L11;
        r32 = new C1609r();
    L11:
        r22.f6310s = r32;
        int r23 = r22.f6313v;
        Object r42 = r32.f(r23);
        if (r42 != null) goto L14;
        r42 = new r.x();
        r32.i(r23, r42);
    L14:
        ((r.x) r42).a(r20);
        return;
    L16:
        x0 r24 = this.f6489F;
        boolean r33 = r24.f6609n;
        int r52 = 1;
        C0516b r6 = this.L;
        if (r33 == false) goto L56;
        int r34 = (r24.f6607l - C0464d.t(r24.f6599b, r24.f6605i)) - 1;
        if ((r6.f6823a.f6489F.f6605i - r6.f6828f) >= 0) goto L39;
        x0 r25 = this.f6489F;
        C0462c r26 = r25.a(r25.f6605i);
        C0515a r43 = r6.f6824b;
        T.m r62 = T.m.f6845f;
        T.D r44 = r43.j;
        r44.h0(r62);
        AbstractC0552a.W(r44, 0, r20);
        AbstractC0552a.W(r44, 1, r26);
        AbstractC0552a.V(r44, 0, r34);
        int r35 = 2;
        if (r44.f6821p == T.D.a0(r44, 1)) goto L23;
    L25:
        StringBuilder r12 = new StringBuilder();
        if ((r44.f6821p & 1) == 0) goto L28;
        r12.append(r62.b(0));
        int r27 = 1;
    L29:
        String r13 = r12.toString();
        StringBuilder r15 = AbstractC0028w.r(r13, "StringBuilder().apply(builderAction).toString()");
        int r02 = 0;
        int r7 = 0;
    L30:
        if (r02 >= r35) goto L37;
        if (((1 << r02) & r44.f6822q) == 0) goto L36;
        if (r27 <= 0) goto L35;
        r15.append(", ");
    L35:
        r15.append(r62.c(r02));
        r7 = r7 + 1;
    L36:
        r02 = r02 + 1;
        r35 = 2;
        goto L30
    L37:
        String r03 = r15.toString();
        kotlin.jvm.internal.l.f(r03, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r36 = new StringBuilder("Error while pushing ");
        r36.append(r62);
        r36.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r36, r27, " int arguments (", r13, ") and ");
        AbstractC0028w.v(r36, r7, " object arguments (", r03, ").");
        throw null;
    L28:
        r27 = 0;
        goto L29
    L23:
        if (r44.f6822q != T.D.a0(r44, 2)) goto L25;
        return;
    L39:
        r6.d(true);
        C0515a r04 = r6.f6824b;
        T.m r28 = T.m.g;
        T.D r05 = r04.j;
        r05.h0(r28);
        AbstractC0552a.W(r05, 0, r20);
        AbstractC0552a.V(r05, 0, r34);
        if (r05.f6821p == T.D.a0(r05, 1)) goto L42;
    L44:
        StringBuilder r14 = new StringBuilder();
        if ((r05.f6821p & 1) == 0) goto L47;
        r14.append(r28.b(0));
        int r63 = 1;
    L48:
        String r16 = r14.toString();
        StringBuilder r37 = AbstractC0028w.r(r16, "StringBuilder().apply(builderAction).toString()");
        if ((r05.f6822q & 1) == 0) goto L53;
        if (r63 <= 0) goto L52;
        r37.append(", ");
    L52:
        r37.append(r28.c(0));
    L54:
        String r06 = r37.toString();
        kotlin.jvm.internal.l.f(r06, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r38 = new StringBuilder("Error while pushing ");
        r38.append(r28);
        r38.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r38, r63, " int arguments (", r16, ") and ");
        AbstractC0028w.v(r38, r52, " object arguments (", r06, ").");
        throw null;
    L53:
        r52 = 0;
        goto L54
    L47:
        r63 = 0;
        goto L48
    L42:
        if (r05.f6822q != T.D.a0(r05, 1)) goto L44;
        return;
    L56:
        C0462c r07 = r24.a(r24.f6605i);
        C0515a r29 = r6.f6824b;
        r29.getClass();
        T.e r39 = T.e.f6835c;
        T.D r210 = r29.j;
        r210.h0(r39);
        int r64 = 0;
        AbstractC0552a.W(r210, 0, r07);
        AbstractC0552a.W(r210, 1, r20);
        int r08 = r210.f6821p;
        int r17 = r39.f6814a;
        int r72 = T.D.a0(r210, r17);
        int r152 = r39.f6815b;
        if (r08 == r72) goto L59;
    L61:
        StringBuilder r09 = new StringBuilder();
        int r73 = 0;
    L62:
        if (r73 >= r17) goto L69;
        if (((r52 << r73) & r210.f6821p) == 0) goto L68;
        if (r64 <= 0) goto L67;
        r09.append(", ");
    L67:
        r09.append(r39.b(r73));
        r64 = r64 + 1;
    L68:
        r73 = r73 + 1;
        r52 = 1;
        goto L62
    L69:
        String r010 = r09.toString();
        StringBuilder r18 = AbstractC0028w.r(r010, "StringBuilder().apply(builderAction).toString()");
        int r53 = 0;
        int r74 = 0;
    L70:
        if (r53 >= r152) goto L77;
        int r182 = r152;
        if (((1 << r53) & r210.f6822q) == 0) goto L76;
        if (r64 <= 0) goto L75;
        r18.append(", ");
    L75:
        r18.append(r39.c(r53));
        r74 = r74 + 1;
    L76:
        r53 = r53 + 1;
        r152 = r182;
        goto L70
    L77:
        String r19 = r18.toString();
        kotlin.jvm.internal.l.f(r19, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r211 = new StringBuilder("Error while pushing ");
        r211.append(r39);
        r211.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r211, r64, " int arguments (", r010, ") and ");
        AbstractC0028w.v(r211, r74, " object arguments (", r19, ").");
        throw null;
    L59:
        if (r210.f6822q != T.D.a0(r210, r152)) goto L61;
    }

    public final boolean e(long r32) {
        Object r02 = B();
        if ((r02 instanceof Long) == true) goto L5;
    L8:
        d0(Long.valueOf(r32));
        return true;
    L5:
        if (r32 != ((Number) r02).longValue()) goto L8;
        return false;
    }

    public final int e0(int r42) {
        if (r42 >= 0) goto L9;
        C1607p r02 = this.f6509o;
        if (r02 != null) goto L6;
        return 0;
    L6:
        if (r02.c(r42) >= 0) goto L8;
        return 0;
    L8:
        return r02.d(r42);
    L9:
        int[] r03 = this.f6508n;
        if (r03 == null) goto L15;
        int r04 = r03[r42];
        if (r04 < 0) goto L15;
        return r04;
    L15:
        return C0464d.q(this.f6489F.f6599b, r42);
    }

    public final boolean f(Object r22) {
        if (kotlin.jvm.internal.l.c(B(), r22) == true) goto L5;
        d0(r22);
        return true;
    L5:
        return false;
    }

    public final void f0() {
        if (this.f6511q == false) goto L16;
        this.f6511q = false;
        if (this.f6495O == true) goto L14;
        x0 r02 = this.f6489F;
        Object r03 = r02.i(r02.f6605i);
        C0516b r12 = this.L;
        r12.c();
        r12.f6829h.f6391b.add(r03);
        if (this.f6518x == true) goto L9;
        return;
    L9:
        if ((r03 instanceof InterfaceC0476j) == false) goto L19;
        r12.b();
        C0515a r13 = r12.f6824b;
        r13.getClass();
        if ((r03 instanceof InterfaceC0476j) == false) goto L20;
        T.B r04 = T.B.f6813c;
        r13.j.g0(r04);
        return;
    L20:
        return;
    L19:
        return;
    L14:
        C0464d.x("useNode() called while inserting");
        throw null;
    L16:
        C0464d.x("A call to createNode(), emitNode() or useNode() expected was not expected");
        throw null;
    }

    public final boolean g(boolean r32) {
        Object r02 = B();
        if ((r02 instanceof Boolean) == true) goto L5;
    L8:
        d0(Boolean.valueOf(r32));
        return true;
    L5:
        if (r32 != ((Boolean) r02).booleanValue()) goto L8;
        return false;
    }

    public final boolean h(Object r22) {
        if (B() == r22) goto L5;
        d0(r22);
        return true;
    L5:
        return false;
    }

    public final void i() {
        this.f6504i = null;
        this.j = 0;
        this.f6505k = 0;
        this.f6496P = 0;
        this.f6511q = false;
        C0516b r22 = this.L;
        r22.f6825c = false;
        r22.f6826d.f1321b = 0;
        r22.f6828f = 0;
        this.f6487D.f6391b.clear();
        this.f6508n = null;
        this.f6509o = null;
    }

    public final int j(int r6, int r7, int r8, int r9) {
        if (r6 == r8) goto L35;
        x0 r02 = this.f6489F;
        boolean r12 = C0464d.n(r02.f6599b, r6);
        int[] r22 = r02.f6599b;
        if (r12 == false) goto L13;
        Object r03 = r02.j(r22, r6);
        if (r03 != null) goto L9;
        int r04 = 0;
    L23:
        if (r04 == 126665345) goto L34;
        int r13 = this.f6489F.f6599b[(r6 * 5) + 2];
        if (r13 == r8) goto L30;
        r9 = j(r13, C(r13), r8, r9);
    L30:
        if (C0464d.n(this.f6489F.f6599b, r6) == false) goto L33;
        r7 = 0;
    L33:
        return Integer.rotateLeft(Integer.rotateLeft(r9, 3) ^ r04, 3) ^ r7;
    L34:
        return r04;
    L9:
        if ((r03 instanceof Enum) == false) goto L11;
        r04 = ((Enum) r03).ordinal();
        goto L23
    L11:
        r04 = r03.hashCode();
        goto L23
    L13:
        int r14 = r22[r6 * 5];
        if (r14 != 207) goto L21;
        Object r05 = r02.b(r22, r6);
        if (r05 == null) goto L21;
        if (r05.equals(C0480l.f6456a) == true) goto L21;
        r14 = r05.hashCode();
    L21:
        r04 = r14;
        goto L23
    L35:
        return r9;
    }

    public final Object k(AbstractC0477j0 r22) {
        return C0464d.N(m(), r22);
    }

    public final void l(B5.a r18) {
        if (this.f6511q == false) goto L48;
        this.f6511q = false;
        if (this.f6495O == false) goto L46;
        C0139v r32 = this.f6507m;
        int r33 = r32.f1320a[r32.f1321b - 1];
        A0 r42 = this.f6491H;
        C0462c r43 = r42.b(r42.f6313v);
        this.f6505k++;
        C0517c r6 = this.N;
        T.m r7 = T.m.f6843d;
        T.D r8 = r6.j;
        r8.h0(r7);
        AbstractC0552a.W(r8, 0, r18);
        AbstractC0552a.V(r8, 0, r33);
        AbstractC0552a.W(r8, 1, r43);
        if (r8.f6821p == T.D.a0(r8, 1)) goto L9;
    L11:
        boolean r9 = false;
    L13:
        if (r9 == true) goto L29;
        StringBuilder r34 = new StringBuilder();
        if ((r8.f6821p & 1) == 0) goto L17;
        r34.append(r7.b(0));
        int r44 = 1;
    L18:
        String r35 = r34.toString();
        StringBuilder r62 = AbstractC0028w.r(r35, "StringBuilder().apply(builderAction).toString()");
        int r02 = 0;
        int r92 = 0;
    L20:
        if (r92 >= 2) goto L27;
        if (((1 << r92) & r8.f6822q) == 0) goto L26;
        if (r44 <= 0) goto L25;
        r62.append(", ");
    L25:
        r62.append(r7.c(r92));
        r02 = r02 + 1;
    L26:
        r92 = r92 + 1;
        goto L20
    L27:
        String r12 = r62.toString();
        kotlin.jvm.internal.l.f(r12, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r52 = new StringBuilder("Error while pushing ");
        r52.append(r7);
        r52.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r52, r44, " int arguments (", r35, ") and ");
        AbstractC0028w.v(r52, r02, " object arguments (", r12, ").");
        throw null;
    L17:
        r44 = 0;
        goto L18
    L29:
        T.m r03 = T.m.f6844e;
        T.D r63 = r6.f6833k;
        r63.h0(r03);
        AbstractC0552a.V(r63, 0, r33);
        AbstractC0552a.W(r63, 0, r43);
        if (r63.f6821p == T.D.a0(r63, 1)) goto L32;
    L34:
        StringBuilder r36 = new StringBuilder();
        if ((r63.f6821p & 1) == 0) goto L37;
        r36.append(r03.b(0));
        int r45 = 1;
    L38:
        String r37 = r36.toString();
        StringBuilder r82 = AbstractC0028w.r(r37, "StringBuilder().apply(builderAction).toString()");
        if ((r63.f6822q & 1) == 0) goto L43;
        if (r45 <= 0) goto L42;
        r82.append(", ");
    L42:
        r82.append(r03.c(0));
        int r13 = 1;
    L44:
        String r53 = r82.toString();
        kotlin.jvm.internal.l.f(r53, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r64 = new StringBuilder("Error while pushing ");
        r64.append(r03);
        r64.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r64, r45, " int arguments (", r37, ") and ");
        AbstractC0028w.v(r64, r13, " object arguments (", r53, ").");
        throw null;
    L43:
        r13 = 0;
        goto L44
    L37:
        r45 = 0;
        goto L38
    L32:
        if (r63.f6822q != T.D.a0(r63, 1)) goto L34;
        return;
    L9:
        if (r8.f6822q != T.D.a0(r8, 2)) goto L11;
        r9 = true;
        goto L13
    L46:
        C0464d.x("createNode() can only be called when inserting");
        throw null;
    L48:
        C0464d.x("A call to createNode(), emitNode() or useNode() expected was not expected");
        throw null;
    }

    public final InterfaceC0473h0 m() {
        InterfaceC0473h0 r02 = this.f6493J;
        if (r02 == null) goto L5;
        return r02;
    L5:
        int r03 = this.f6489F.f6605i;
        boolean r12 = this.f6495O;
        Y r22 = C0464d.f6415c;
        if (r12 == false) goto L26;
        if (this.f6492I == false) goto L26;
        int r13 = this.f6491H.f6313v;
    L10:
        if (r13 <= 0) goto L26;
        A0 r52 = this.f6491H;
        if (r52.f6295b[r52.p(r13) * 5] != 202) goto L24;
        A0 r53 = this.f6491H;
        int r6 = r53.p(r13);
        if (C0464d.n(r53.f6295b, r6) == false) goto L16;
        Object[] r7 = r53.f6296c;
        int[] r54 = r53.f6295b;
        int r62 = r6 * 5;
        int r8 = r54[r62 + 4];
        Object r55 = r7[C0464d.z(r54[r62 + 1] >> 30) + r8];
    L18:
        if (kotlin.jvm.internal.l.c(r55, r22) == false) goto L24;
        A0 r04 = this.f6491H;
        int r14 = r04.p(r13);
        if (C0464d.m(r04.f6295b, r14) == false) goto L22;
        Object[] r23 = r04.f6296c;
        int[] r42 = r04.f6295b;
        int r05 = r04.f(r42, r14);
        Object r06 = r23[C0464d.z(r42[(r14 * 5) + 1] >> 29) + r05];
    L23:
        kotlin.jvm.internal.l.e(r06, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
        InterfaceC0473h0 r07 = (InterfaceC0473h0) r06;
        this.f6493J = r07;
        return r07;
    L22:
        r06 = C0480l.f6456a;
        goto L23
    L16:
        r55 = null;
    L24:
        A0 r56 = this.f6491H;
        r13 = r56.x(r56.f6295b, r13);
    L26:
        if (this.f6489F.f6600c <= 0) goto L41;
    L27:
        if (r03 <= 0) goto L41;
        x0 r15 = this.f6489F;
        int r57 = r03 * 5;
        int[] r63 = r15.f6599b;
        if (r63[r57] != 202) goto L40;
        if (kotlin.jvm.internal.l.c(r15.j(r63, r03), r22) == false) goto L40;
        L3.c r16 = this.f6515u;
        if (r16 == null) goto L38;
        InterfaceC0473h0 r17 = (InterfaceC0473h0) ((SparseArray) r16.f3528b).get(r03);
        if (r17 == null) goto L38;
        InterfaceC0473h0 r08 = r17;
    L39:
        this.f6493J = r08;
        return r08;
    L38:
        x0 r18 = this.f6489F;
        Object r09 = r18.b(r18.f6599b, r03);
        kotlin.jvm.internal.l.e(r09, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
        r08 = (InterfaceC0473h0) r09;
    L40:
        r03 = this.f6489F.f6599b[r57 + 2];
    L41:
        InterfaceC0473h0 r010 = this.f6514t;
        this.f6493J = r010;
        return r010;
    }

    public final void n(C.y r21, a0.a r22) {
        if (this.f6488E == true) goto L62;
        Trace.beginSection("Compose:recompose");
        this.f6484A = c0.m.k().d();     // Catch: Throwable -> L21
        this.f6515u = null;     // Catch: Throwable -> L21
        r.z r23 = (r.z) r21.f877b;     // Catch: Throwable -> L21
        Object[] r42 = r23.f15090b;     // Catch: Throwable -> L21
        Object[] r52 = r23.f15091c;     // Catch: Throwable -> L21
        long[] r24 = r23.f15089a;     // Catch: Throwable -> L21
        int r6 = r24.length - 2;
        ArrayList r8 = this.f6512r;
        if (r6 < 0) goto L30;
        int r10 = 0;
    L9:
        long r11 = r24[r10];     // Catch: Throwable -> L21
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L28;
        int r14 = 8;
        int r13 = 8 - ((~(r10 - r6)) >>> 31);     // Catch: Throwable -> L21
        int r15 = 0;
    L12:
        if (r15 >= r13) goto L27;
        if ((r11 & 255) >= 128) goto L24;
        int r16 = (r10 << 3) + r15;     // Catch: Throwable -> L21
        Object r32 = r42[r16];     // Catch: Throwable -> L21
        Object r7 = r52[r16];     // Catch: Throwable -> L21
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");     // Catch: Throwable -> L21
        C0481l0 r9 = (C0481l0) r32;     // Catch: Throwable -> L21
        C0462c r92 = ((C0481l0) r32).f6459c;     // Catch: Throwable -> L21
        if (r92 == null) goto L23;
        int r93 = r92.f6411a;     // Catch: Throwable -> L21
        C0481l0 r33 = (C0481l0) r32;     // Catch: Throwable -> L21
        if (r7 != Q.f6395e) goto L20;
        r7 = null;
    L20:
        r8.add(new K(r33, r93, r7));     // Catch: Throwable -> L21
    L23:
        int r34 = 8;
    L25:
        r11 = r11 >> r34;     // Catch: Throwable -> L21
        r15 = r15 + 1;     // Catch: Throwable -> L21
        r14 = r34;
        goto L12
    L24:
        r34 = r14;
        goto L25
    L27:
        if (r13 != r14) goto L30;
    L28:
        if (r10 == r6) goto L30;
        r10 = r10 + 1;     // Catch: Throwable -> L21
    L30:
        AbstractC1550p.j0(r8, C0464d.f6418f);     // Catch: Throwable -> L21
        this.j = 0;     // Catch: Throwable -> L21
        this.f6488E = true;     // Catch: Throwable -> L21
        X();     // Catch: Throwable -> L35
        Object r35 = B();     // Catch: Throwable -> L35
        if (r35 == r22) goto L37;
        if (r22 == null) goto L37;
        d0(r22);     // Catch: Throwable -> L35
    L37:
        C0486o r43 = this.f6486C;     // Catch: Throwable -> L35
        U.d r53 = C0464d.D();     // Catch: Throwable -> L35
        r53.b(r43);     // Catch: Throwable -> L48
        Y r44 = C0464d.f6413a;
        if (r22 == null) goto L43;
        Q(200, r44);     // Catch: Throwable -> L48
        C0464d.I(this, r22);     // Catch: Throwable -> L48
        p(false);     // Catch: Throwable -> L48
    L51:
        r53.o(r53.f6956c - 1);     // Catch: Throwable -> L35
        t();     // Catch: Throwable -> L35
        this.f6488E = false;     // Catch: Throwable -> L21
        r8.clear();     // Catch: Throwable -> L21
        C0464d.R(this.f6491H.f6314w);     // Catch: Throwable -> L21
        v();     // Catch: Throwable -> L21
        Trace.endSection();
        return;
    L43:
        if (this.f6516v == false) goto L50;
        if (r35 == null) goto L50;
        if (r35.equals(C0480l.f6456a) == true) goto L50;
        Q(200, r44);     // Catch: Throwable -> L48
        kotlin.jvm.internal.A.d(2, r35);     // Catch: Throwable -> L48
        C0464d.I(this, (B5.e) r35);     // Catch: Throwable -> L48
        p(false);     // Catch: Throwable -> L48
    L50:
        L();     // Catch: Throwable -> L48
    L48:
        th = move-exception;
        r53.o(r53.f6956c - 1);     // Catch: Throwable -> L35
        throw th;     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        this.f6488E = false;     // Catch: Throwable -> L21
        r8.clear();     // Catch: Throwable -> L21
        a();     // Catch: Throwable -> L21
        C0464d.R(this.f6491H.f6314w);     // Catch: Throwable -> L21
        v();     // Catch: Throwable -> L21
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        Trace.endSection();
        throw th;
    L62:
        C0464d.x("Reentrant composition is not supported");
        throw null;
    }

    public final void o(int r32, int r42) {
        if (r32 <= 0) goto L8;
        if (r32 == r42) goto L9;
        o(this.f6489F.f6599b[(r32 * 5) + 2], r42);
        if (C0464d.o(this.f6489F.f6599b, r32) == false) goto L10;
        Object r33 = this.f6489F.i(r32);
        C0516b r43 = this.L;
        r43.c();
        r43.f6829h.f6391b.add(r33);
        return;
    L10:
        return;
    L9:
        return;
    }

    public final void p(boolean r43) {
        C0488p r02 = this;
        C0139v r12 = r02.f6507m;
        int r22 = r12.f1320a[r12.f1321b - 2] - 1;
        boolean r52 = r02.f6495O;
        Q r6 = C0480l.f6456a;
        if (r52 == false) goto L25;
        A0 r53 = r02.f6491H;
        int r10 = r53.f6313v;
        int r54 = r53.f6295b[r53.p(r10) * 5];
        A0 r11 = r02.f6491H;
        int r122 = r11.p(r10);
        if (C0464d.n(r11.f6295b, r122) == false) goto L7;
        Object[] r13 = r11.f6296c;
        int[] r112 = r11.f6295b;
        int r123 = r122 * 5;
        Object r113 = r13[C0464d.z(r112[r123 + 1] >> 30) + r112[r123 + 4]];
    L8:
        A0 r124 = r02.f6491H;
        int r102 = r124.p(r10);
        if (C0464d.m(r124.f6295b, r102) == false) goto L11;
        Object[] r132 = r124.f6296c;
        int[] r14 = r124.f6295b;
        Object r103 = r132[C0464d.z(r14[(r102 * 5) + 1] >> 29) + r124.f(r14, r102)];
    L12:
        if (r113 != null) goto L21;
        if (r103 == null) goto L18;
        if (r54 != 207) goto L18;
        if (r103.equals(r6) == true) goto L18;
        r02.f6496P = Integer.rotateRight(Integer.rotateRight(r22 ^ r02.f6496P, 3) ^ r103.hashCode(), 3);
    L39:
        int r23 = r02.f6505k;
        C0471g0 r55 = r02.f6504i;
        ArrayList r62 = r02.f6512r;
        C0516b r114 = r02.L;
        if (r55 == null) goto L159;
        ArrayList r125 = r55.f6435a;
        if (r125.size() <= 0) goto L159;
        ArrayList r133 = r55.f6438d;
        HashSet r142 = new HashSet(r133.size());
        int r15 = r133.size();
        int r32 = 0;
    L44:
        if (r32 >= r15) goto L46;
        r142.add(r133.get(r32));
        r32 = r32 + 1;
        goto L44
    L46:
        LinkedHashSet r33 = new LinkedHashSet();
        int r8 = r133.size();
        int r152 = r125.size();
        int r42 = 0;
        int r9 = 0;
        int r20 = 0;
    L47:
        if (r9 >= r152) goto L155;
        M r7 = (M) r125.get(r9);
        boolean r21 = r142.contains(r7);
        C1609r r104 = r55.f6439e;
        HashSet r232 = r142;
        int r143 = r55.f6436b;
        if (r21 == false) goto L50;
        int r212 = r152;
        char r153 = 3;
        if (r33.contains(r7) == true) goto L55;
        if (r42 >= r8) goto L154;
        M r154 = (M) r133.get(r42);
        if (r154 == r7) goto L148;
        H r72 = (H) r104.f(r154.f6366c);
        if (r72 == null) goto L66;
        int r73 = r72.f6334b;
    L67:
        r33.add(r154);
        LinkedHashSet r222 = r33;
        int r34 = r20;
        if (r73 == r34) goto L146;
        C0471g0 r202 = r55;
        H r56 = (H) r104.f(r154.f6366c);
        if (r56 == null) goto L73;
        int r57 = r56.f6335c;
    L72:
        int r25 = r8;
        int r82 = r73 + r143;
        int r144 = r143 + r34;
        if (r57 <= 0) goto L85;
        ArrayList r26 = r133;
        int r134 = r114.f6832l;
        if (r134 <= 0) goto L83;
        ArrayList r27 = r62;
        C0139v r28 = r12;
        if (r114.j == (r82 - r134)) goto L81;
    L84:
        r114.c();
        r114.j = r82;
        r114.f6831k = r144;
        r114.f6832l = r57;
    L86:
        char r16 = 7;
        if (r73 <= r34) goto L116;
        Object[] r83 = r104.f15051c;
        long[] r135 = r104.f15049a;
        int r145 = r135.length - 2;
        if (r145 < 0) goto L114;
        C0516b r35 = r114;
        ArrayList r36 = r125;
        int r63 = 0;
    L91:
        long r115 = r135[r63];
        int r38 = r9;
        C1609r r37 = r104;
        if (((((~r115) << r16) & r115) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L111;
        int r92 = 8 - ((~(r63 - r145)) >>> 31);
        int r105 = 0;
    L94:
        if (r105 >= r92) goto L108;
        if ((r115 & 255) >= 128) goto L106;
        H r17 = (H) r83[(r63 << 3) + r105];
        Object[] r39 = r83;
        int r84 = r17.f6334b;
        long[] r41 = r135;
        if (r73 <= r84) goto L100;
    L102:
        if (r34 > r84) goto L107;
        if (r84 >= r73) goto L107;
        r17.f6334b = r84 + r57;
    L107:
        r115 = r115 >> 8;
        r105 = r105 + 1;
        r83 = r39;
        r135 = r41;
        goto L94
    L100:
        if (r84 >= (r73 + r57)) goto L102;
        r17.f6334b = (r84 - r73) + r34;
        goto L107
    L106:
        r39 = r83;
        r41 = r135;
        goto L107
    L108:
        Object[] r392 = r83;
        long[] r412 = r135;
        if (r92 != 8) goto L115;
    L112:
        if (r63 == r145) goto L115;
        r63 = r63 + 1;
        r104 = r37;
        r9 = r38;
        r83 = r392;
        r135 = r412;
        r16 = 7;
    L115:
        int r413 = r23;
        C1609r r18 = r37;
    L147:
        r9 = r38;
    L149:
        r42 = r42 + 1;
        H r19 = (H) r18.f(r154.f6366c);
        if (r19 == null) goto L152;
        int r110 = r19.f6335c;
    L153:
        int r111 = r110 + r34;
        r55 = r202;
        r152 = r212;
        r33 = r222;
        r142 = r232;
        r8 = r25;
        r133 = r26;
        r62 = r27;
        r114 = r35;
        r125 = r36;
        r23 = r413;
        r20 = r111;
        r12 = r28;
        goto L47
    L152:
        r110 = r154.f6367d;
        goto L153
    L111:
        r392 = r83;
        r412 = r135;
        goto L112
    L114:
        r38 = r9;
        r37 = r104;
        r35 = r114;
        r36 = r125;
        goto L115
    L116:
        r38 = r9;
        r37 = r104;
        r35 = r114;
        r36 = r125;
        if (r34 <= r73) goto L115;
        r18 = r37;
        Object[] r64 = r18.f15051c;
        long[] r85 = r18.f15049a;
        int r93 = r85.length - 2;
        if (r93 < 0) goto L145;
        int r106 = 0;
    L121:
        long r116 = r85[r106];
        if (((((~r116) << 7) & r116) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L142;
        int r136 = 8 - ((~(r106 - r93)) >>> 31);
        int r146 = 0;
    L124:
        if (r146 >= r136) goto L139;
        if ((r116 & 255) >= 128) goto L137;
        Object[] r40 = r64;
        H r65 = (H) r64[(r106 << 3) + r146];
        long[] r393 = r85;
        int r86 = r65.f6334b;
        int r414 = r23;
        if (r73 > r86) goto L133;
        if (r86 >= (r73 + r57)) goto L133;
        r65.f6334b = (r86 - r73) + r34;
    L138:
        r116 = r116 >> 8;
        r146 = r146 + 1;
        r85 = r393;
        r64 = r40;
        r23 = r414;
    L133:
        if ((r73 + 1) > r86) goto L138;
        if (r86 >= r34) goto L138;
        r65.f6334b = r86 - r57;
        goto L138
    L137:
        r414 = r23;
        r40 = r64;
        r393 = r85;
        goto L138
    L139:
        r413 = r23;
        Object[] r402 = r64;
        long[] r394 = r85;
        if (r136 != 8) goto L147;
    L143:
        if (r106 == r93) goto L147;
        r106 = r106 + 1;
        r85 = r394;
        r64 = r402;
        r23 = r413;
        goto L121
    L142:
        r413 = r23;
        r402 = r64;
        r394 = r85;
        goto L143
    L145:
        r413 = r23;
        goto L147
    L81:
        if (r114.f6831k != (r144 - r134)) goto L84;
        r114.f6832l = r134 + r57;
        goto L86
    L83:
        r28 = r12;
        r27 = r62;
        goto L84
    L85:
        r28 = r12;
        r27 = r62;
        r26 = r133;
        r114.getClass();
        goto L86
    L73:
        r57 = r154.f6367d;
        goto L72
    L146:
        r28 = r12;
        r413 = r23;
        r202 = r55;
        r27 = r62;
        r25 = r8;
        r38 = r9;
        r18 = r104;
        r35 = r114;
        r36 = r125;
        r26 = r133;
        goto L147
    L66:
        r73 = -1;
        goto L67
    L148:
        r28 = r12;
        r413 = r23;
        r222 = r33;
        r27 = r62;
        r25 = r8;
        r18 = r104;
        r35 = r114;
        r36 = r125;
        r26 = r133;
        r34 = r20;
        r202 = r55;
        r9 = r9 + 1;
        goto L149
    L154:
        r152 = r212;
        r33 = r33;
    L56:
        r142 = r232;
    L55:
        r9 = r9 + 1;
        r152 = r212;
        goto L56
    L50:
        r212 = r152;
        H r107 = (H) r104.f(r7.f6366c);
        if (r107 == null) goto L53;
        int r108 = r107.f6334b;
    L54:
        r114.e(r108 + r143, r7.f6367d);
        int r74 = r7.f6366c;
        r55.a(r74, 0);
        r114.f6828f = (r74 - r114.f6823a.f6489F.g) + r114.f6828f;
        r02.f6489F.k(r74);
        F();
        r02.f6489F.l();
        r153 = 3;
        C0464d.s(r74, r02.f6489F.f6599b[(r74 * 5) + 3] + r74, r62);
        goto L55
    L53:
        r108 = -1;
        goto L54
    L155:
        C0139v r282 = r12;
        int r415 = r23;
        ArrayList r272 = r62;
        C0516b r352 = r114;
        r352.c();
        if (r125.size() <= 0) goto L158;
        x0 r117 = r02.f6489F;
        int r24 = r117.f6604h;
        C0516b r310 = r352;
        r310.f6828f = (r24 - r310.f6823a.f6489F.g) + r310.f6828f;
        r117.m();
    L160:
        int r118 = r02.j;
    L161:
        x0 r29 = r02.f6489F;
        if (r29.f6606k > 0) goto L166;
        int r44 = r29.g;
        if (r44 == r29.f6604h) goto L166;
        C0488p r210 = r02;
        F();
        r310.e(r118, r210.f6489F.l());
        ArrayList r109 = r272;
        C0464d.s(r44, r210.f6489F.g, r109);
        r02 = r210;
        r415 = r415;
        r272 = r109;
    L166:
        boolean r119 = r02.f6495O;
        String r58 = " object arguments (";
        if (r119 == false) goto L325;
        if (r43 == false) goto L186;
        C0517c r126 = r02.N;
        T.D r137 = r126.f6833k;
        if (r137.e0() == true) goto L172;
        C0464d.x("Cannot end node insertion, there are no pending operations that can be realized.");
        throw null;
    L172:
        if (r137.d0() == true) goto L183;
        T.C[] r147 = r137.j;
        int r155 = r137.f6816k - 1;
        r137.f6816k = r155;
        T.C r148 = r147[r155];
        kotlin.jvm.internal.l.d(r148);
        r137.j[r137.f6816k] = null;
        T.D r211 = r126.j;
        r211.h0(r148);
        int r127 = r137.f6820o;
        int r156 = r211.f6820o;
        boolean r213 = r119;
        String r223 = ").";
        int r120 = 0;
    L174:
        int r45 = r148.f6815b;
        if (r120 >= r45) goto L177;
        r156 = r156 - 1;
        r127 = r127 - 1;
        Object[] r46 = r211.f6819n;
        String r233 = r58;
        Object[] r59 = r137.f6819n;
        r46[r156] = r59[r127];
        r59[r127] = null;
        r120 = r120 + 1;
        r58 = r233;
        goto L174
    L177:
        String r234 = r58;
        int r121 = r137.f6818m;
        int r510 = r211.f6818m;
        int r128 = 0;
    L178:
        int r157 = r148.f6814a;
        if (r128 >= r157) goto L181;
        r510 = r510 - 1;
        r121 = r121 - 1;
        int[] r158 = r211.f6817l;
        T.D r242 = r211;
        int[] r214 = r137.f6817l;
        r158[r510] = r214[r121];
        r214[r121] = 0;
        r128 = r128 + 1;
        r211 = r242;
        goto L178
    L181:
        r137.f6820o -= r45;
        r137.f6818m -= r157;
        int r215 = 1;
    L187:
        x0 r129 = r02.f6489F;
        int r47 = r129.f6606k;
        if (r47 <= 0) goto L323;
        r129.f6606k = r47 - 1;
        A0 r130 = r02.f6491H;
        int r48 = r130.f6313v;
        r130.i();
        if (r02.f6489F.f6606k <= 0) goto L192;
        C0488p r1210 = r02;
        int r03 = r215;
    L304:
        C0488p r216 = r1210;
    L407:
        ArrayList r131 = r216.f6503h.f6391b;
        C0471g0 r138 = (C0471g0) r131.remove(r131.size() - 1);
        if (r138 == null) goto L411;
        if (r213 == true) goto L411;
        r138.f6437c++;
    L411:
        r216.f6504i = r138;
        r216.j = r282.b() + r03;
        r216.f6506l = r282.b();
        r216.f6505k = r282.b() + r03;
        return;
    L192:
        int r49 = (-2) - r48;
        r02.f6491H.j();
        r02.f6491H.e(true);
        C0462c r511 = r02.M;
        if (r02.N.j.d0() == false) goto L257;
        y0 r1211 = r02.f6490G;
        r310.b();
        r310.d(false);
        x0 r139 = r310.f6823a.f6489F;
        if (r139.f6600c <= 0) goto L232;
        int r149 = r139.f6605i;
        C0139v r159 = r310.f6826d;
        int r140 = r159.f1321b;
        int r243 = r215;
        if (r140 <= 0) goto L199;
        int r217 = r159.f1320a[r140 - 1];
    L200:
        if (r217 != r149) goto L202;
    L231:
        int r432 = r49;
    L212:
        String r141 = r223;
        String r410 = r234;
        r310.c();
        C0515a r218 = r310.f6824b;
        r218.getClass();
        T.n r311 = T.n.f6847c;
        T.D r219 = r218.j;
        r219.h0(r311);
        AbstractC0552a.W(r219, 0, r511);
        AbstractC0552a.W(r219, 1, r1211);
        int r512 = r219.f6821p;
        int r1212 = r311.f6814a;
        int r1310 = T.D.a0(r219, r1212);
        int r1410 = r311.f6815b;
        if (r512 == r1310) goto L236;
    L239:
        StringBuilder r513 = new StringBuilder();
        int r1311 = 0;
        int r1510 = 0;
    L240:
        if (r1311 >= r1212) goto L247;
        int r192 = r1212;
        if (((1 << r1311) & r219.f6821p) == 0) goto L246;
        if (r1510 <= 0) goto L245;
        r513.append(", ");
    L245:
        r513.append(r311.b(r1311));
        r1510 = r1510 + 1;
    L246:
        r1311 = r1311 + 1;
        r1212 = r192;
        goto L240
    L247:
        String r514 = r513.toString();
        StringBuilder r1213 = AbstractC0028w.r(r514, "StringBuilder().apply(builderAction).toString()");
        int r04 = 0;
        int r1312 = 0;
    L248:
        if (r1312 >= r1410) goto L255;
        int r193 = r1410;
        if (((1 << r1312) & r219.f6822q) == 0) goto L254;
        if (r1510 <= 0) goto L253;
        r1213.append(", ");
    L253:
        r1213.append(r311.c(r1312));
        r04 = r04 + 1;
    L254:
        r1312 = r1312 + 1;
        r1410 = r193;
        goto L248
    L255:
        String r220 = r1213.toString();
        kotlin.jvm.internal.l.f(r220, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r1010 = new StringBuilder("Error while pushing ");
        r1010.append(r311);
        r1010.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r1010, r1510, " int arguments (", r514, ") and ");
        AbstractC0028w.v(r1010, r04, r410, r220, r141);
        throw null;
    L236:
        if (r219.f6822q != T.D.a0(r219, r1410)) goto L239;
        r1210 = r02;
    L300:
        r1210.f6495O = false;
        if (r1210.f6499c.f6611b != 0) goto L303;
        r03 = r243;
        goto L304
    L303:
        int r221 = r432;
        r1210.Z(r221, 0);
        r03 = r243;
        r1210.a0(r221, r03);
        goto L304
    L202:
        if (r310.f6825c == false) goto L204;
    L206:
        if (r149 <= 0) goto L231;
        C0462c r150 = r139.a(r149);
        r159.c(r149);
        r310.d(false);
        C0515a r1313 = r310.f6824b;
        r1313.getClass();
        T.k r1411 = T.k.f6841c;
        T.D r1314 = r1313.j;
        r1314.h0(r1411);
        AbstractC0552a.W(r1314, 0, r150);
        int r151 = r1314.f6821p;
        int r224 = r1411.f6814a;
        int r1511 = T.D.a0(r1314, r224);
        r432 = r49;
        int r411 = r1411.f6815b;
        if (r151 == r1511) goto L210;
    L213:
        int r160 = 1;
        StringBuilder r312 = new StringBuilder();
        int r515 = 0;
        int r1214 = 0;
    L214:
        if (r515 >= r224) goto L221;
        if ((r1314.f6821p & (r160 << r515)) == 0) goto L220;
        if (r1214 <= 0) goto L219;
        r312.append(", ");
    L219:
        r312.append(r1411.b(r515));
        r1214 = r1214 + 1;
    L220:
        r515 = r515 + 1;
        r160 = 1;
        goto L214
    L221:
        String r161 = r312.toString();
        StringBuilder r225 = AbstractC0028w.r(r161, "StringBuilder().apply(builderAction).toString()");
        int r313 = 0;
        int r516 = 0;
    L222:
        if (r313 >= r411) goto L229;
        if (((1 << r313) & r1314.f6822q) == 0) goto L228;
        if (r1214 <= 0) goto L227;
        r225.append(", ");
    L227:
        r225.append(r1411.c(r313));
        r516 = r516 + 1;
    L228:
        r313 = r313 + 1;
        goto L222
    L229:
        String r226 = r225.toString();
        kotlin.jvm.internal.l.f(r226, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r314 = new StringBuilder("Error while pushing ");
        r314.append(r1411);
        r314.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r314, r1214, " int arguments (", r161, ") and ");
        AbstractC0028w.v(r314, r516, r234, r226, r223);
        throw null;
    L210:
        if (r1314.f6822q != T.D.a0(r1314, r411)) goto L213;
        r310.f6825c = true;
        goto L212
    L204:
        if (r310.f6827e == false) goto L206;
        r310.d(false);
        C0515a r162 = r310.f6824b;
        r162.getClass();
        r162.j.g0(T.l.f6842c);
        r310.f6825c = true;
        goto L206
    L199:
        r217 = -2;
        goto L200
    L232:
        r243 = r215;
        goto L231
    L257:
        r243 = r215;
        r432 = r49;
        String r163 = r223;
        String r416 = r234;
        y0 r227 = r02.f6490G;
        C0517c r1215 = r02.N;
        r310.b();
        r310.d(false);
        x0 r1315 = r310.f6823a.f6489F;
        if (r1315.f6600c <= 0) goto L294;
        int r1412 = r1315.f6605i;
        C0139v r1512 = r310.f6826d;
        int r05 = r1512.f1321b;
        C0517c r182 = r1215;
        if (r05 <= 0) goto L262;
        int r06 = r1512.f1320a[r05 - 1];
    L263:
        if (r06 != r1412) goto L265;
    L293:
        y0 r228 = r227;
    L295:
        r310.c();
        C0515a r07 = r310.f6824b;
        r07.getClass();
        T.o r229 = T.o.f6848c;
        T.D r08 = r07.j;
        r08.h0(r229);
        AbstractC0552a.W(r08, 0, r511);
        AbstractC0552a.W(r08, 1, r228);
        AbstractC0552a.W(r08, 2, r182);
        int r315 = r08.f6821p;
        int r517 = r229.f6814a;
        int r1216 = T.D.a0(r08, r517);
        int r1316 = r229.f6815b;
        if (r315 == r1216) goto L298;
    L305:
        StringBuilder r316 = new StringBuilder();
        int r1413 = 0;
        int r1513 = 0;
    L306:
        if (r1413 >= r517) goto L313;
        int r194 = r517;
        if (((1 << r1413) & r08.f6821p) == 0) goto L312;
        if (r1513 <= 0) goto L311;
        r316.append(", ");
    L311:
        r316.append(r229.b(r1413));
        r1513 = r1513 + 1;
    L312:
        r1413 = r1413 + 1;
        r517 = r194;
        goto L306
    L313:
        String r317 = r316.toString();
        StringBuilder r518 = AbstractC0028w.r(r317, "StringBuilder().apply(builderAction).toString()");
        int r1217 = 0;
        int r1414 = 0;
    L314:
        if (r1414 >= r1316) goto L321;
        int r195 = r1316;
        if (((1 << r1414) & r08.f6822q) == 0) goto L320;
        if (r1513 <= 0) goto L319;
        r518.append(", ");
    L319:
        r518.append(r229.c(r1414));
        r1217 = r1217 + 1;
    L320:
        r1414 = r1414 + 1;
        r1316 = r195;
        goto L314
    L321:
        String r09 = r518.toString();
        kotlin.jvm.internal.l.f(r09, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r519 = new StringBuilder("Error while pushing ");
        r519.append(r229);
        r519.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r519, r1513, " int arguments (", r317, ") and ");
        AbstractC0028w.v(r519, r1217, r416, r09, r163);
        throw null;
    L298:
        if (r08.f6822q != T.D.a0(r08, r1316)) goto L305;
        r1210 = this;
        r1210.N = new C0517c();
        goto L300
    L265:
        if (r310.f6825c == false) goto L267;
    L269:
        if (r1412 <= 0) goto L293;
        C0462c r010 = r1315.a(r1412);
        r1512.c(r1412);
        r310.d(false);
        C0515a r1317 = r310.f6824b;
        r1317.getClass();
        T.k r1415 = T.k.f6841c;
        T.D r1318 = r1317.j;
        r1318.h0(r1415);
        AbstractC0552a.W(r1318, 0, r010);
        int r011 = r1318.f6821p;
        int r1218 = r1415.f6814a;
        int r1514 = T.D.a0(r1318, r1218);
        r228 = r227;
        int r230 = r1415.f6815b;
        if (r011 == r1514) goto L273;
    L275:
        int r012 = 1;
        StringBuilder r318 = new StringBuilder();
        int r520 = 0;
        int r1515 = 0;
    L276:
        if (r520 >= r1218) goto L283;
        if (((r012 << r520) & r1318.f6821p) == 0) goto L282;
        if (r1515 <= 0) goto L281;
        r318.append(", ");
    L281:
        r318.append(r1415.b(r520));
        r1515 = r1515 + 1;
    L282:
        r520 = r520 + 1;
        r012 = 1;
        goto L276
    L283:
        String r013 = r318.toString();
        StringBuilder r319 = AbstractC0028w.r(r013, "StringBuilder().apply(builderAction).toString()");
        int r521 = 0;
        int r1219 = 0;
    L284:
        if (r521 >= r230) goto L291;
        int r203 = r230;
        if (((1 << r521) & r1318.f6822q) == 0) goto L290;
        if (r1515 <= 0) goto L289;
        r319.append(", ");
    L289:
        r319.append(r1415.c(r521));
        r1219 = r1219 + 1;
    L290:
        r521 = r521 + 1;
        r230 = r203;
        goto L284
    L291:
        String r231 = r319.toString();
        kotlin.jvm.internal.l.f(r231, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r320 = new StringBuilder("Error while pushing ");
        r320.append(r1415);
        r320.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r320, r1515, " int arguments (", r013, ") and ");
        AbstractC0028w.v(r320, r1219, r416, r231, r163);
        throw null;
    L273:
        if (r1318.f6822q != T.D.a0(r1318, r230)) goto L275;
        r310.f6825c = true;
        goto L295
    L267:
        if (r310.f6827e == false) goto L269;
        r310.d(false);
        C0515a r014 = r310.f6824b;
        r014.getClass();
        r014.j.g0(T.l.f6842c);
        r310.f6825c = true;
        goto L269
    L262:
        r06 = -2;
        goto L263
    L294:
        r228 = r227;
        r182 = r1215;
        goto L295
    L323:
        C0464d.U("Unbalanced begin/end empty");
        throw null;
    L183:
        throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
    L186:
        r213 = r119;
        r223 = ").";
        r234 = " object arguments (";
        r215 = r415;
        goto L187
    L325:
        r213 = r119;
        if (r43 == false) goto L328;
        r310.a();
    L328:
        x0 r235 = this.f6489F;
        int r522 = r235.f6608m - r235.f6607l;
        if (r522 <= 0) goto L391;
        if (r522 <= 0) goto L390;
        r310.d(false);
        x0 r236 = r310.f6823a.f6489F;
        if (r236.f6600c <= 0) goto L367;
        int r1220 = r236.f6605i;
        C0139v r1319 = r310.f6826d;
        int r1416 = r1319.f1321b;
        if (r1416 <= 0) goto L336;
        int r1417 = r1319.f1320a[r1416 - 1];
    L337:
        if (r1417 == r1220) goto L367;
        if (r310.f6825c == false) goto L341;
    L343:
        if (r1220 <= 0) goto L367;
        C0462c r237 = r236.a(r1220);
        r1319.c(r1220);
        r310.d(false);
        C0515a r1320 = r310.f6824b;
        r1320.getClass();
        T.k r1418 = T.k.f6841c;
        T.D r1321 = r1320.j;
        r1321.h0(r1418);
        AbstractC0552a.W(r1321, 0, r237);
        int r238 = r1321.f6821p;
        int r1221 = r1418.f6814a;
        int r1516 = T.D.a0(r1321, r1221);
        int r015 = r1418.f6815b;
        if (r238 == r1516) goto L347;
    L349:
        int r239 = 1;
        StringBuilder r321 = new StringBuilder();
        int r523 = 0;
        int r1517 = 0;
    L350:
        if (r523 >= r1221) goto L357;
        if (((r239 << r523) & r1321.f6821p) == 0) goto L356;
        if (r1517 <= 0) goto L355;
        r321.append(", ");
    L355:
        r321.append(r1418.b(r523));
        r1517 = r1517 + 1;
    L356:
        r523 = r523 + 1;
        r239 = 1;
        goto L350
    L357:
        String r240 = r321.toString();
        StringBuilder r322 = AbstractC0028w.r(r240, "StringBuilder().apply(builderAction).toString()");
        int r524 = 0;
        int r1222 = 0;
    L358:
        if (r524 >= r015) goto L365;
        int r196 = r015;
        if (((1 << r524) & r1321.f6822q) == 0) goto L364;
        if (r1517 <= 0) goto L363;
        r322.append(", ");
    L363:
        r322.append(r1418.c(r524));
        r1222 = r1222 + 1;
    L364:
        r524 = r524 + 1;
        r015 = r196;
        goto L358
    L365:
        String r016 = r322.toString();
        kotlin.jvm.internal.l.f(r016, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r323 = new StringBuilder("Error while pushing ");
        r323.append(r1418);
        r323.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r323, r1517, " int arguments (", r240, ") and ");
        AbstractC0028w.v(r323, r1222, " object arguments (", r016, ").");
        throw null;
    L347:
        if (r1321.f6822q != T.D.a0(r1321, r015)) goto L349;
        r310.f6825c = true;
        goto L367
    L341:
        if (r310.f6827e == false) goto L343;
        r310.d(false);
        C0515a r1419 = r310.f6824b;
        r1419.getClass();
        r1419.j.g0(T.l.f6842c);
        r310.f6825c = true;
        goto L343
    L336:
        r1417 = -2;
    L367:
        C0515a r017 = r310.f6824b;
        r017.getClass();
        T.x r241 = T.x.f6857c;
        T.D r018 = r017.j;
        r018.h0(r241);
        AbstractC0552a.V(r018, 0, r522);
        int r525 = r018.f6821p;
        int r1223 = r241.f6814a;
        int r1322 = T.D.a0(r018, r1223);
        int r1420 = r241.f6815b;
        if (r525 == r1322) goto L370;
    L372:
        StringBuilder r324 = new StringBuilder();
        int r526 = 0;
        int r1323 = 0;
    L373:
        if (r526 >= r1223) goto L380;
        if (((1 << r526) & r018.f6821p) == 0) goto L379;
        if (r1323 <= 0) goto L378;
        r324.append(", ");
    L378:
        r324.append(r241.b(r526));
        r1323 = r1323 + 1;
    L379:
        r526 = r526 + 1;
        goto L373
    L380:
        String r325 = r324.toString();
        StringBuilder r527 = AbstractC0028w.r(r325, "StringBuilder().apply(builderAction).toString()");
        int r1224 = 0;
        int r1518 = 0;
    L381:
        if (r1224 >= r1420) goto L388;
        int r197 = r1420;
        if (((1 << r1224) & r018.f6822q) == 0) goto L387;
        if (r1323 <= 0) goto L386;
        r527.append(", ");
    L386:
        r527.append(r241.c(r1224));
        r1518 = r1518 + 1;
    L387:
        r1224 = r1224 + 1;
        r1420 = r197;
        goto L381
    L388:
        String r019 = r527.toString();
        kotlin.jvm.internal.l.f(r019, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r528 = new StringBuilder("Error while pushing ");
        r528.append(r241);
        r528.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r528, r1323, " int arguments (", r325, ") and ");
        AbstractC0028w.v(r528, r1518, " object arguments (", r019, ").");
        throw null;
    L370:
        if (r018.f6822q != T.D.a0(r018, r1420)) goto L372;
    L390:
        r310.getClass();
    L391:
        int r020 = r310.f6823a.f6489F.f6605i;
        C0139v r164 = r310.f6826d;
        int r244 = r164.f1321b;
        if (r244 <= 0) goto L394;
        int r417 = r164.f1320a[r244 - 1];
    L395:
        if (r417 > r020) goto L413;
        if (r244 <= 0) goto L398;
        int r94 = r164.f1320a[r244 - 1];
    L399:
        if (r94 != r020) goto L401;
        r310.d(false);
        r164.b();
        C0515a r021 = r310.f6824b;
        r021.getClass();
        r021.j.g0(T.i.f6839c);
    L401:
        r216 = this;
        int r022 = r216.f6489F.f6605i;
        int r66 = r415;
        if (r66 == r216.e0(r022)) goto L404;
        r216.a0(r022, r66);
    L404:
        if (r43 == false) goto L406;
        r66 = 1;
    L406:
        r216.f6489F.d();
        r310.c();
        r03 = r66;
        goto L407
    L398:
        r94 = -1;
        goto L399
    L413:
        C0464d.x("Missed recording an endGroup");
        throw null;
    L394:
        r417 = -1;
        goto L395
    L158:
        r310 = r352;
    L159:
        r282 = r12;
        r415 = r23;
        r272 = r62;
        r310 = r114;
    L18:
        int r245 = Integer.rotateRight(r22 ^ r02.f6496P, 3) ^ r54;
    L19:
        r02.f6496P = Integer.rotateRight(r245, 3);
        goto L39
    L21:
        if ((r113 instanceof Enum) == false) goto L24;
        int r246 = ((Enum) r113).ordinal();
    L23:
        r245 = r246 ^ Integer.rotateRight(r02.f6496P, 3);
        goto L19
    L24:
        r246 = r113.hashCode();
        goto L23
    L11:
        r103 = r6;
        goto L12
    L7:
        r113 = null;
        goto L8
    L25:
        x0 r529 = r02.f6489F;
        int r1011 = r529.f6605i;
        int[] r1225 = r529.f6599b;
        int r1110 = r1225[r1011 * 5];
        Object r530 = r529.j(r1225, r1011);
        x0 r1226 = r02.f6489F;
        Object r1012 = r1226.b(r1226.f6599b, r1011);
        if (r530 != null) goto L35;
        if (r1012 == null) goto L32;
        if (r1110 != 207) goto L32;
        if (r1012.equals(r6) == true) goto L32;
        r02.f6496P = Integer.rotateRight(Integer.rotateRight(r22 ^ r02.f6496P, 3) ^ r1012.hashCode(), 3);
    L32:
        int r247 = Integer.rotateRight(r22 ^ r02.f6496P, 3) ^ r1110;
    L33:
        r02.f6496P = Integer.rotateRight(r247, 3);
        goto L39
    L35:
        if ((r530 instanceof Enum) == false) goto L38;
        int r248 = ((Enum) r530).ordinal();
    L37:
        r247 = r248 ^ Integer.rotateRight(r02.f6496P, 3);
        goto L33
    L38:
        r248 = r530.hashCode();
        goto L37
    }

    public final void q() {
        p(false);
        C0481l0 r02 = w();
        if (r02 == null) goto L8;
        int r12 = r02.f6457a;
        if ((r12 & 1) == 0) goto L9;
        r02.f6457a = r12 | 2;
        return;
    L9:
        return;
    }

    public final void r() {
        p(false);
    }

    public final C0481l0 s() {
        P0 r12 = this.f6487D;
        if (r12.f6391b.isEmpty() == true) goto L5;
        ArrayList r13 = r12.f6391b;
        C0481l0 r14 = (C0481l0) r13.remove(r13.size() - 1);
    L6:
        if (r14 == null) goto L9;
        r14.f6457a &= -9;
    L9:
        int r22 = 0;
        if (r14 == null) goto L38;
        int r52 = this.f6484A;
        r.w r6 = r14.f6462f;
        if (r6 != null) goto L14;
    L32:
        G.l0 r32 = null;
    L33:
        if (r32 == null) goto L38;
        C0515a r42 = this.L.f6824b;
        r42.getClass();
        T.h r53 = T.h.f6838c;
        T.D r43 = r42.j;
        r43.h0(r53);
        AbstractC0552a.W(r43, 0, r32);
        AbstractC0552a.W(r43, 1, this.g);
        int r33 = r43.f6821p;
        int r62 = r53.f6814a;
        int r7 = T.D.a0(r43, r62);
        int r8 = r53.f6815b;
        if (r33 == r7) goto L37;
    L39:
        StringBuilder r15 = new StringBuilder();
        int r34 = 0;
        int r72 = 0;
    L41:
        if (r34 >= r62) goto L48;
        if ((r43.f6821p & (1 << r34)) == 0) goto L47;
        if (r72 <= 0) goto L46;
        r15.append(", ");
    L46:
        r15.append(r53.b(r34));
        r72 = r72 + 1;
    L47:
        r34 = r34 + 1;
        goto L41
    L48:
        String r16 = r15.toString();
        StringBuilder r63 = AbstractC0028w.r(r16, "StringBuilder().apply(builderAction).toString()");
        int r10 = 0;
    L49:
        if (r22 >= r8) goto L56;
        if ((r43.f6822q & (1 << r22)) == 0) goto L55;
        if (r72 <= 0) goto L54;
        r63.append(", ");
    L54:
        r63.append(r53.c(r22));
        r10 = r10 + 1;
    L55:
        r22 = r22 + 1;
        goto L49
    L56:
        String r23 = r63.toString();
        kotlin.jvm.internal.l.f(r23, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r35 = new StringBuilder("Error while pushing ");
        r35.append(r53);
        r35.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r35, r72, " int arguments (", r16, ") and ");
        AbstractC0028w.v(r35, r10, " object arguments (", r23, ").");
        throw null;
    L37:
        if (r43.f6822q != T.D.a0(r43, r8)) goto L39;
    L14:
        if ((r14.f6457a & 16) != 0) goto L32;
        Object[] r73 = r6.f15078b;
        int[] r82 = r6.f15079c;
        long[] r9 = r6.f15077a;
        int r102 = r9.length - 2;
        if (r102 < 0) goto L32;
        int r11 = 0;
    L19:
        long r122 = r9[r11];
        if (((((~r122) << 7) & r122) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L30;
        int r142 = 8 - ((~(r11 - r102)) >>> 31);
        int r36 = 0;
    L22:
        if (r36 >= r142) goto L29;
        if ((r122 & 255) >= 128) goto L28;
        int r17 = (r11 << 3) + r36;
        Object r18 = r73[r17];
        if (r82[r17] == r52) goto L28;
        r32 = new G.l0(r14, r52, 1, r6);
    L28:
        r122 = r122 >> 8;
        r36 = r36 + 1;
        goto L22
    L29:
        if (r142 != 8) goto L32;
    L30:
        if (r11 == r102) goto L32;
        r11 = r11 + 1;
    L38:
        C0481l0 r37 = null;
        if (r14 == null) goto L75;
        int r44 = r14.f6457a;
        if ((r44 & 16) != 0) goto L75;
        if ((r44 & 1) != 0) goto L68;
        if (this.f6510p == false) goto L75;
    L68:
        if (r14.f6459c == null) goto L70;
    L74:
        r14.f6457a &= -5;
        r37 = r14;
        goto L75
    L70:
        if (this.f6495O == false) goto L72;
        A0 r38 = this.f6491H;
        C0462c r39 = r38.b(r38.f6313v);
    L73:
        r14.f6459c = r39;
        goto L74
    L72:
        x0 r310 = this.f6489F;
        r39 = r310.a(r310.f6605i);
    L75:
        p(false);
        return r37;
    L5:
        r14 = null;
        goto L6
    }

    public final void t() {
        boolean r02 = false;
        p(false);
        this.f6498b.b();
        p(false);
        C0516b r12 = this.L;
        if (r12.f6825c == false) goto L5;
        r12.d(false);
        r12.d(false);
        C0515a r22 = r12.f6824b;
        r22.getClass();
        r22.j.g0(T.i.f6839c);
        r12.f6825c = false;
    L5:
        r12.b();
        if (r12.f6826d.f1321b != 0) goto L8;
        boolean r13 = true;
    L10:
        if (r13 == true) goto L12;
        C0464d.x("Missed recording an endGroup()");
        throw null;
    L12:
        if (this.f6503h.f6391b.isEmpty() == false) goto L18;
        i();
        this.f6489F.c();
        if (this.f6517w.b() == 0) goto L16;
        r02 = true;
    L16:
        this.f6516v = r02;
        return;
    L18:
        C0464d.x("Start/end imbalance");
        throw null;
    L8:
        r13 = false;
        goto L10
    }

    public final void u(boolean r32, C0471g0 r42) {
        C0471g0 r02 = this.f6504i;
        this.f6503h.f6391b.add(r02);
        this.f6504i = r42;
        int r43 = this.f6505k;
        C0139v r03 = this.f6507m;
        r03.c(r43);
        r03.c(this.f6506l);
        r03.c(this.j);
        if (r32 == false) goto L5;
        this.j = 0;
    L5:
        this.f6505k = 0;
        this.f6506l = 0;
    }

    public final void v() {
        y0 r02 = new y0();
        if (this.f6485B == false) goto L6;
        r02.e();
    L6:
        if (this.f6498b.c() == false) goto L8;
        r02.f6619o = new C1609r();
    L8:
        this.f6490G = r02;
        A0 r03 = r02.l();
        r03.e(true);
        this.f6491H = r03;
    }

    public final C0481l0 w() {
        if (this.f6520z != 0) goto L7;
        P0 r02 = this.f6487D;
        if (r02.f6391b.isEmpty() == true) goto L7;
        return (C0481l0) r02.f6391b.get(r0.size() - 1);
    L7:
        return null;
    }

    public final boolean x() {
        if (z() == true) goto L5;
    L12:
        return true;
    L5:
        if (this.f6516v == true) goto L12;
        C0481l0 r02 = w();
        if (r02 != null) goto L9;
    L11:
        return false;
    L9:
        if ((r02.f6457a & 4) == 0) goto L11;
        goto L11
    }

    public final boolean y() {
        return this.f6495O;
    }

    public final boolean z() {
        if (this.f6495O == false) goto L5;
    L14:
        return false;
    L5:
        if (this.f6518x == true) goto L14;
        if (this.f6516v == true) goto L14;
        C0481l0 r02 = w();
        if (r02 == null) goto L14;
        if ((r02.f6457a & 8) != 0) goto L14;
        return true;
    }
}
