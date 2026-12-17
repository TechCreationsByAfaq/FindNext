package S;

import T.C0515a;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import o5.C1507g;
import r.C1584B;
import r.C1585C;
import r.C1609r;

/* renamed from: S.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0495t implements InterfaceC0490q {

    /* renamed from: a, reason: collision with root package name */
    public final r f6569a;

    /* renamed from: b, reason: collision with root package name */
    public final B.O f6570b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference f6571c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6572d;

    /* renamed from: e, reason: collision with root package name */
    public final C1584B f6573e;

    /* renamed from: f, reason: collision with root package name */
    public final y0 f6574f;

    /* renamed from: l, reason: collision with root package name */
    public final C.y f6575l;

    /* renamed from: m, reason: collision with root package name */
    public final C1585C f6576m;

    /* renamed from: n, reason: collision with root package name */
    public final C1585C f6577n;

    /* renamed from: o, reason: collision with root package name */
    public final C.y f6578o;

    /* renamed from: p, reason: collision with root package name */
    public final C0515a f6579p;

    /* renamed from: q, reason: collision with root package name */
    public final C0515a f6580q;

    /* renamed from: r, reason: collision with root package name */
    public final C.y f6581r;

    /* renamed from: s, reason: collision with root package name */
    public C.y f6582s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6583t;

    /* renamed from: u, reason: collision with root package name */
    public final Q f6584u;

    /* renamed from: v, reason: collision with root package name */
    public final C0488p f6585v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6586w;

    public C0495t(r r10, B.O r11) {
        this.f6569a = r10;
        this.f6570b = r11;
        this.f6571c = new AtomicReference(null);
        this.f6572d = new Object();
        C1584B r52 = new C1584B(new C1585C());
        this.f6573e = r52;
        y0 r42 = new y0();
        if (r10.c() == false) goto L6;
        r42.f6619o = new C1609r();
    L6:
        if (r10.e() == false) goto L8;
        r42.e();
    L8:
        this.f6574f = r42;
        this.f6575l = new C.y(8);
        this.f6576m = new C1585C();
        this.f6577n = new C1585C();
        this.f6578o = new C.y(8);
        C0515a r6 = new C0515a();
        this.f6579p = r6;
        C0515a r7 = new C0515a();
        this.f6580q = r7;
        this.f6581r = new C.y(8);
        this.f6582s = new C.y(8);
        this.f6584u = new Q(6);
        C0488p r02 = new C0488p(r11, r10, r42, r52, r6, r7, this);
        r10.k(r02);
        this.f6585v = r02;
        boolean r102 = r10 instanceof C0494s0;
        a0.a r103 = AbstractC0474i.f6444a;
    }

    public final void a() {
        this.f6571c.set(null);
        this.f6579p.j.b0();
        this.f6580q.j.b0();
        C1584B r02 = this.f6573e;
        if (r02.f14994a.g() == true) goto L17;
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (r02.f14994a.g() == true) goto L21;
        Trace.beginSection("Compose:abandons");
        Iterator r03 = r02.iterator();     // Catch: Throwable -> L12
    L8:
        J5.h r12 = (J5.h) r03;     // Catch: Throwable -> L12
        if (r12.hasNext() == false) goto L14;
        InterfaceC0496t0 r22 = (InterfaceC0496t0) r12.next();     // Catch: Throwable -> L12
        r12.remove();     // Catch: Throwable -> L12
        r22.b();     // Catch: Throwable -> L12
        goto L8
    L14:
        Trace.endSection();
        return;
    L12:
        th = move-exception;
        Trace.endSection();
        throw th;
    L21:
        return;
    }

    public final void b(Object r21, boolean r22) {
        Object r23 = ((r.z) this.f6575l.f877b).e(r21);
        if (r23 == null) goto L46;
        boolean r32 = r23 instanceof C1585C;
        C1585C r52 = this.f6576m;
        C1585C r6 = this.f6577n;
        C.y r7 = this.f6581r;
        if (r32 == false) goto L31;
        C1585C r24 = (C1585C) r23;
        Object[] r33 = r24.f14997b;
        long[] r25 = r24.f14996a;
        int r8 = r25.length - 2;
        if (r8 < 0) goto L47;
        int r10 = 0;
    L9:
        long r11 = r25[r10];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L29;
        int r14 = 8;
        int r13 = 8 - ((~(r10 - r8)) >>> 31);
        int r15 = 0;
    L12:
        if (r15 >= r13) goto L28;
        if ((r11 & 255) >= 128) goto L25;
        C0481l0 r9 = (C0481l0) r33[(r10 << 3) + r15];
        if (r7.w(r21, r9) == false) goto L18;
    L24:
        int r92 = 8;
    L26:
        r11 = r11 >> r92;
        r15 = r15 + 1;
        r14 = r92;
        goto L12
    L18:
        if (r9.c(r21) == 1) goto L24;
        if (r9.g == null) goto L23;
        if (r22 == true) goto L23;
        r6.a(r9);
    L23:
        r52.a(r9);
        goto L24
    L25:
        r92 = r14;
        goto L26
    L28:
        if (r13 == r14) goto L29;
        return;
    L29:
        if (r10 == r8) goto L52;
        r10 = r10 + 1;
        goto L9
    L52:
        return;
    L47:
        return;
    L31:
        C0481l0 r26 = (C0481l0) r23;
        if (r7.w(r21, r26) == false) goto L34;
        return;
    L34:
        if (r26.c(r21) != 1) goto L36;
        return;
    L36:
        if (r26.g == null) goto L39;
        if (r22 == true) goto L39;
        r6.a(r26);
        return;
    L39:
        r52.a(r26);
        return;
    }

    public final void c(Set r33, boolean r34) {
        boolean r32 = r33 instanceof U.f;
        C.y r42 = this.f6578o;
        char r10 = 7;
        long r11 = -9187201950435737472L;
        int r14 = 8;
        if (r32 == false) goto L46;
        C1585C r12 = ((U.f) r33).f6967a;
        Object[] r35 = r12.f14997b;
        long[] r13 = r12.f14996a;
        int r15 = r13.length - 2;
        if (r15 < 0) goto L73;
        int r132 = 0;
    L7:
        long r52 = r13[r132];
        if (((((~r52) << r10) & r52) & r11) == r11) goto L43;
        int r7 = 8 - ((~(r132 - r15)) >>> 31);
        int r8 = 0;
    L10:
        if (r8 >= r7) goto L40;
        if ((r52 & 255) >= 128) goto L38;
        Object r9 = r35[(r132 << 3) + r8];
        if ((r9 instanceof C0481l0) == false) goto L17;
        ((C0481l0) r9).c(null);
    L16:
        Object[] r332 = r35;
        C.y r24 = r42;
        int r25 = r7;
        int r26 = r8;
    L37:
        int r36 = 8;
    L39:
        r52 = r52 >> r36;
        r8 = r26 + 1;
        r14 = r36;
        r42 = r24;
        r7 = r25;
        r10 = 7;
        r35 = r332;
        goto L10
    L17:
        b(r9, r34);
        Object r92 = ((r.z) r42.f877b).e(r9);
        if (r92 == null) goto L16;
        if ((r92 instanceof C1585C) == false) goto L36;
        C1585C r93 = (C1585C) r92;
        Object[] r142 = r93.f14997b;
        long[] r94 = r93.f14996a;
        int r112 = r94.length - 2;
        if (r112 < 0) goto L16;
        r332 = r35;
        r24 = r42;
        int r122 = 0;
    L24:
        long r37 = r94[r122];
        r25 = r7;
        r26 = r8;
        if (((((~r37) << r10) & r37) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L34;
        int r72 = 8 - ((~(r122 - r112)) >>> 31);
        int r82 = 0;
    L27:
        if (r82 >= r72) goto L33;
        if ((r37 & 255) >= 128) goto L31;
        b((C) r142[(r122 << 3) + r82], r34);
    L31:
        r37 = r37 >> 8;
        r82 = r82 + 1;
        goto L27
    L33:
        if (r72 != 8) goto L37;
    L34:
        if (r122 == r112) goto L37;
        r122 = r122 + 1;
        r7 = r25;
        r8 = r26;
        r10 = 7;
        goto L24
    L36:
        r332 = r35;
        r24 = r42;
        r25 = r7;
        r26 = r8;
        b((C) r92, r34);
        goto L37
    L38:
        r332 = r35;
        r24 = r42;
        r25 = r7;
        r26 = r8;
        r36 = r14;
        goto L39
    L40:
        Object[] r333 = r35;
        C.y r242 = r42;
        if (r7 != r14) goto L73;
    L44:
        if (r132 == r15) goto L73;
        r132 = r132 + 1;
        r35 = r333;
        r42 = r242;
        r10 = 7;
        r11 = -9187201950435737472L;
        r14 = 8;
        goto L7
    L43:
        r333 = r35;
        r242 = r42;
    L73:
        String r43 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        C.y r53 = this.f6575l;
        C1585C r6 = this.f6576m;
        if (r34 == false) goto L132;
        C1585C r22 = this.f6577n;
        if (r22.h() == false) goto L132;
        r.z r54 = (r.z) r53.f877b;
        long[] r73 = r54.f15089a;
        int r83 = r73.length - 2;
        if (r83 < 0) goto L131;
        int r95 = 0;
    L80:
        long r102 = r73[r95];
        if (((((~r102) << 7) & r102) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L128;
        int r143 = 8 - ((~(r95 - r83)) >>> 31);
        int r123 = 0;
    L83:
        if (r123 >= r143) goto L125;
        if ((r102 & 255) >= 128) goto L123;
        int r133 = (r95 << 3) + r123;
        Object r152 = r54.f15090b[r133];
        Object r153 = r54.f15091c[r133];
        if ((r153 instanceof C1585C) == false) goto L113;
        kotlin.jvm.internal.l.e(r153, r43);
        C1585C r154 = (C1585C) r153;
        Object[] r16 = r154.f14997b;
        long[] r02 = r154.f14996a;
        long[] r162 = r73;
        int r74 = r02.length - 2;
        String r243 = r43;
        int r342 = r83;
        int r252 = r95;
        if (r74 < 0) goto L111;
        int r44 = 0;
    L91:
        long r84 = r02[r44];
        long r262 = r102;
        if (((((~r84) << 7) & r84) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L108;
        int r103 = 8 - ((~(r44 - r74)) >>> 31);
        int r113 = 0;
    L94:
        if (r113 >= r103) goto L105;
        if ((r84 & 255) >= 128) goto L103;
        long[] r30 = r02;
        int r03 = (r44 << 3) + r113;
        Object[] r31 = r16;
        C0481l0 r17 = (C0481l0) r16[r03];
        if (r22.c(r17) == false) goto L100;
    L101:
        r154.k(r03);
    L104:
        r84 = r84 >> 8;
        r113 = r113 + 1;
        r02 = r30;
        r16 = r31;
        goto L94
    L100:
        if (r6.c(r17) == false) goto L104;
    L103:
        r30 = r02;
        r31 = r16;
        goto L104
    L105:
        long[] r302 = r02;
        Object[] r312 = r16;
        if (r103 != 8) goto L112;
    L109:
        if (r44 == r74) goto L112;
        r44 = r44 + 1;
        r102 = r262;
        r02 = r302;
        r16 = r312;
    L112:
        boolean r04 = r154.g();
    L120:
        if (r04 == false) goto L124;
        r54.h(r133);
    L124:
        r102 = r262 >> 8;
        r123 = r123 + 1;
        r83 = r342;
        r73 = r162;
        r43 = r243;
        r95 = r252;
        goto L83
    L108:
        r302 = r02;
        r312 = r16;
        goto L109
    L111:
        r262 = r102;
        goto L112
    L113:
        r243 = r43;
        r162 = r73;
        r342 = r83;
        r252 = r95;
        r262 = r102;
        kotlin.jvm.internal.l.e(r153, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
        C0481l0 r155 = (C0481l0) r153;
        if (r22.c(r155) == false) goto L116;
    L119:
        r04 = true;
        goto L120
    L116:
        if (r6.c(r155) == true) goto L119;
        r04 = false;
        goto L120
    L123:
        r243 = r43;
        r162 = r73;
        r342 = r83;
        r252 = r95;
        r262 = r102;
        goto L124
    L125:
        String r244 = r43;
        long[] r163 = r73;
        int r343 = r83;
        int r253 = r95;
        if (r143 != 8) goto L131;
        r83 = r343;
        int r05 = r253;
    L129:
        if (r05 == r83) goto L131;
        r95 = r05 + 1;
        r73 = r163;
        r43 = r244;
        goto L80
    L128:
        r244 = r43;
        r163 = r73;
        r05 = r95;
    L131:
        r22.b();
        h();
        return;
    L132:
        String r245 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (r6.h() == false) goto L221;
        r.z r06 = (r.z) r53.f877b;
        long[] r18 = r06.f15089a;
        int r23 = r18.length - 2;
        if (r23 < 0) goto L186;
        int r45 = 0;
    L137:
        long r75 = r18[r45];
        if (((((~r75) << 7) & r75) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L183;
        int r144 = 8 - ((~(r45 - r23)) >>> 31);
        int r55 = 0;
    L140:
        if (r55 >= r144) goto L180;
        if ((r75 & 255) >= 128) goto L144;
        boolean r96 = true;
    L145:
        if (r96 == false) goto L178;
        int r97 = (r45 << 3) + r55;
        Object r104 = r06.f15090b[r97];
        Object r105 = r06.f15091c[r97];
        if ((r105 instanceof C1585C) == false) goto L174;
        String r114 = r245;
        kotlin.jvm.internal.l.e(r105, r114);
        C1585C r106 = (C1585C) r105;
        Object[] r124 = r106.f14997b;
        long[] r134 = r106.f14996a;
        int r156 = r134.length - 2;
        long[] r164 = r18;
        int r344 = r45;
        int r246 = r55;
        if (r156 < 0) goto L172;
        int r19 = 0;
    L151:
        long r46 = r134[r19];
        long[] r263 = r134;
        int r254 = r144;
        if (((((~r46) << 7) & r46) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L169;
        int r135 = 8 - ((~(r19 - r156)) >>> 31);
        int r145 = 0;
    L154:
        if (r145 >= r135) goto L166;
        if ((r46 & 255) >= 128) goto L158;
        boolean r28 = true;
    L159:
        if (r28 == false) goto L164;
        String r29 = r114;
        int r115 = (r19 << 3) + r145;
        Object[] r303 = r124;
        if (r6.c((C0481l0) r124[r115]) == false) goto L165;
        r106.k(r115);
    L165:
        r46 = r46 >> 8;
        r145 = r145 + 1;
        r114 = r29;
        r124 = r303;
        goto L154
    L164:
        r29 = r114;
        r303 = r124;
        goto L165
    L158:
        r28 = false;
        goto L159
    L166:
        String r292 = r114;
        Object[] r304 = r124;
        if (r135 != 8) goto L173;
    L170:
        if (r19 == r156) goto L173;
        r19 = r19 + 1;
        r144 = r254;
        r134 = r263;
        r114 = r292;
        r124 = r304;
    L173:
        boolean r110 = r106.g();
    L175:
        if (r110 == false) goto L179;
        r06.h(r97);
    L179:
        r75 = r75 >> 8;
        r55 = r246 + 1;
        r45 = r344;
        r18 = r164;
        r144 = r254;
        r245 = r292;
        goto L140
    L169:
        r292 = r114;
        r304 = r124;
        goto L170
    L172:
        r292 = r114;
        r254 = r144;
        goto L173
    L174:
        r164 = r18;
        r344 = r45;
        r254 = r144;
        r292 = r245;
        r246 = r55;
        kotlin.jvm.internal.l.e(r105, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
        r110 = r6.c((C0481l0) r105);
        goto L175
    L178:
        r164 = r18;
        r344 = r45;
        r254 = r144;
        r292 = r245;
        r246 = r55;
        goto L179
    L144:
        r96 = false;
        goto L145
    L180:
        long[] r165 = r18;
        int r345 = r45;
        String r293 = r245;
        if (r144 != 8) goto L186;
        r45 = r345;
    L184:
        if (r45 == r23) goto L186;
        r45 = r45 + 1;
        r18 = r165;
        r245 = r293;
        goto L137
    L183:
        r165 = r18;
        r293 = r245;
    L186:
        h();
        r6.b();
        return;
    L221:
        return;
    L46:
        C.y r247 = r42;
        Iterator r111 = r33.iterator();
    L48:
        if (r111.hasNext() == false) goto L73;
        Object r38 = r111.next();
        if ((r38 instanceof C0481l0) == false) goto L52;
        ((C0481l0) r38).c(null);
        C.y r56 = r247;
    L72:
        r247 = r56;
        goto L48
    L52:
        b(r38, r34);
        r56 = r247;
        Object r39 = ((r.z) r56.f877b).e(r38);
        if (r39 == null) goto L72;
        if ((r39 instanceof C1585C) == false) goto L71;
        C1585C r310 = (C1585C) r39;
        Object[] r62 = r310.f14997b;
        long[] r311 = r310.f14996a;
        int r76 = r311.length - 2;
        if (r76 < 0) goto L72;
        int r85 = 0;
    L59:
        long r98 = r311[r85];
        if (((((~r98) << 7) & r98) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L69;
        int r146 = 8 - ((~(r85 - r76)) >>> 31);
        int r116 = 0;
    L62:
        if (r116 >= r146) goto L68;
        if ((r98 & 255) >= 128) goto L66;
        b((C) r62[(r85 << 3) + r116], r34);
    L66:
        r98 = r98 >> 8;
        r116 = r116 + 1;
        goto L62
    L68:
        if (r146 != 8) goto L72;
    L69:
        if (r85 == r76) goto L72;
        r85 = r85 + 1;
        goto L59
    L71:
        b((C) r39, r34);
        goto L72
    }

    public final void d() {
        Object r02 = this.f6572d;
        monitor-enter(r02);
        e(this.f6579p);     // Catch: Throwable -> L7
        n();     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
    L25:
        e = move-exception;
        a();     // Catch: Throwable -> L23
        throw e;     // Catch: Throwable -> L23
    L9:
        if (this.f6573e.f14994a.g() == true) goto L27;
        C1584B r22 = this.f6573e;     // Catch: Throwable -> L23 Exception -> L25
        new ArrayList();     // Catch: Throwable -> L23 Exception -> L25
        new ArrayList();     // Catch: Throwable -> L23 Exception -> L25
        new ArrayList();     // Catch: Throwable -> L23 Exception -> L25
        new ArrayList();     // Catch: Throwable -> L23 Exception -> L25
        if (r22.f14994a.g() == true) goto L27;
        Trace.beginSection("Compose:abandons");     // Catch: Throwable -> L23 Exception -> L25
        Iterator r23 = r22.iterator();     // Catch: Throwable -> L18
    L14:
        if (((J5.j) ((J5.h) r23).f3143b).hasNext() == false) goto L20;
        InterfaceC0496t0 r32 = (InterfaceC0496t0) ((J5.j) ((J5.h) r23).f3143b).next();     // Catch: Throwable -> L18
        ((J5.h) r23).remove();     // Catch: Throwable -> L18
        r32.b();     // Catch: Throwable -> L18
        goto L14
    L20:
        Trace.endSection();     // Catch: Throwable -> L23 Exception -> L25
    L18:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L23 Exception -> L25
        throw th;     // Catch: Throwable -> L23 Exception -> L25
    L27:
        throw th;     // Catch: Throwable -> L23 Exception -> L25
    L23:
        th = move-exception;
        throw th;
    }

    public final void e(C0515a r32) {
        B.O r22 = this.f6570b;
        C0515a r33 = this.f6580q;
        D0.Y r42 = new D0.Y(this.f6573e);
    L91:
        th = th;
    L109:
        if (r33.j.d0() == false) goto L111;
        r42.d();
    L111:
        throw th;
    L4:
        if (r32.j.d0() == true) goto L6;
        Trace.beginSection("Compose:applyChanges");     // Catch: Throwable -> L91
        A0 r52 = this.f6574f.l();     // Catch: Throwable -> L98
        int r6 = 0;
        r32.j.c0(r22, r52, r42);     // Catch: Throwable -> L101
        r52.e(true);     // Catch: Throwable -> L98
        r22.H();     // Catch: Throwable -> L98
        Trace.endSection();     // Catch: Throwable -> L91
        r42.e();     // Catch: Throwable -> L91
        ArrayList r23 = (ArrayList) r42.f1204e;     // Catch: Throwable -> L91
        if (r23.isEmpty() == true) goto L28;
        Trace.beginSection("Compose:sideeffects");     // Catch: Throwable -> L91
        int r53 = r23.size();     // Catch: Throwable -> L21
        int r7 = 0;
    L19:
        if (r7 >= r53) goto L23;
        ((B5.a) r23.get(r7)).invoke();     // Catch: Throwable -> L21
        r7 = r7 + 1;     // Catch: Throwable -> L21
        goto L19
    L23:
        r23.clear();     // Catch: Throwable -> L21
        Trace.endSection();     // Catch: Throwable -> L91
        goto L28
    L21:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L91
        throw th;     // Catch: Throwable -> L91
    L28:
        if (this.f6583t == false) goto L93;
        Trace.beginSection("Compose:unobserve");     // Catch: Throwable -> L91
        this.f6583t = false;     // Catch: Throwable -> L67
        r.z r24 = (r.z) this.f6575l.f877b;     // Catch: Throwable -> L67
        long[] r54 = r24.f15089a;     // Catch: Throwable -> L67
        int r72 = r54.length - 2;
        if (r72 < 0) goto L84;
        int r8 = 0;
    L33:
        long r9 = r54[r8];     // Catch: Throwable -> L67
        char r13 = 7;
        long r14 = -9187201950435737472L;
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L81;
        int r12 = 8;
        int r11 = 8 - ((~(r8 - r72)) >>> 31);     // Catch: Throwable -> L67
        int r02 = r6;
    L36:
        if (r02 >= r11) goto L78;
        if ((r9 & 255) >= 128) goto L76;
        int r62 = (r8 << 3) + r02;     // Catch: Throwable -> L67
        Object r122 = r24.f15090b[r62];     // Catch: Throwable -> L67
        Object r123 = r24.f15091c[r62];     // Catch: Throwable -> L67
        if ((r123 instanceof C1585C) == false) goto L69;
        kotlin.jvm.internal.l.e(r123, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");     // Catch: Throwable -> L67
        C1585C r124 = (C1585C) r123;     // Catch: Throwable -> L67
        Object[] r142 = r124.f14997b;     // Catch: Throwable -> L67
        long[] r15 = r124.f14996a;     // Catch: Throwable -> L67
        int r132 = r15.length - 2;
        D0.Y r25 = r42;
        long[] r26 = r54;
        if (r132 < 0) goto L65;
        int r16 = 0;
    L112:
        long r43 = r15[r16];     // Catch: Throwable -> L54
        int r27 = r72;
        int r28 = r8;
        char r242 = 7;
        long r222 = -9187201950435737472L;
        if (((((~r43) << 7) & r43) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L62;
        int r73 = 8 - ((~(r16 - r132)) >>> 31);     // Catch: Throwable -> L54
        int r82 = 0;
    L48:
        if (r82 >= r73) goto L59;
        if ((r43 & 255) >= 128) goto L57;
        long[] r30 = r15;
        int r152 = (r16 << 3) + r82;     // Catch: Throwable -> L54
        if (((C0481l0) r142[r152]).b() == true) goto L58;
        r124.k(r152);     // Catch: Throwable -> L54
    L58:
        r43 = r43 >> 8;     // Catch: Throwable -> L54
        r82 = r82 + 1;     // Catch: Throwable -> L54
        r15 = r30;
        goto L48
    L57:
        r30 = r15;
        goto L58
    L59:
        long[] r302 = r15;
        if (r73 != 8) goto L66;
    L63:
        if (r16 == r132) goto L66;
        r16 = r16 + 1;     // Catch: Throwable -> L54
        r72 = r27;
        r8 = r28;
        r15 = r302;
    L66:
        boolean r17 = r124.g();     // Catch: Throwable -> L54
    L73:
        if (r17 == false) goto L75;
        r24.h(r62);     // Catch: Throwable -> L54
    L75:
        int r18 = 8;
    L77:
        r9 = r9 >> r18;     // Catch: Throwable -> L54
        r02 = r02 + 1;     // Catch: Throwable -> L54
        r12 = r18;
        r14 = r222;
        r13 = r242;
        r42 = r25;
        r54 = r26;
        r72 = r27;
        r8 = r28;
        goto L36
    L62:
        r302 = r15;
    L54:
        th = th;
    L87:
        Trace.endSection();     // Catch: Throwable -> L89
        throw th;     // Catch: Throwable -> L89
    L65:
        r27 = r72;
        r28 = r8;
        r222 = -9187201950435737472L;
        r242 = 7;
        goto L66
    L69:
        r25 = r42;
        r26 = r54;
        r27 = r72;
        r28 = r8;
        r242 = r13;
        r222 = -9187201950435737472L;
        kotlin.jvm.internal.l.e(r123, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");     // Catch: Throwable -> L54
        if (((C0481l0) r123).b() == true) goto L72;
        r17 = true;
        goto L73
    L72:
        r17 = false;
        goto L73
    L76:
        r25 = r42;
        r26 = r54;
        r27 = r72;
        r28 = r8;
        r242 = r13;
        r222 = r14;
        r18 = r12;
        goto L77
    L78:
        D0.Y r252 = r42;
        long[] r262 = r54;
        int r272 = r72;
        int r282 = r8;
        if (r11 != r12) goto L85;
        r72 = r272;
        int r63 = r282;
    L82:
        if (r63 == r72) goto L85;
        r8 = r63 + 1;     // Catch: Throwable -> L54
        r42 = r252;
        r54 = r262;
        r6 = 0;
    L85:
        h();     // Catch: Throwable -> L54
        Trace.endSection();     // Catch: Throwable -> L89
    L95:
        if (r33.j.d0() == false) goto L136;
        r252.d();
        return;
    L136:
        return;
    L81:
        r252 = r42;
        r262 = r54;
        r63 = r8;
        goto L82
    L84:
        r252 = r42;
    L67:
        th = th;
        goto L87
    L93:
        r252 = r42;
    L101:
        th = move-exception;
        r52.e(false);     // Catch: Throwable -> L105
        throw th;     // Catch: Throwable -> L105
    L105:
        th = th;
    L106:
        Trace.endSection();     // Catch: Throwable -> L89
        throw th;     // Catch: Throwable -> L89
    L98:
        th = th;
    L89:
        th = th;
        goto L109
    L6:
        if (r33.j.d0() == false) goto L135;
        r42.d();
        return;
    }

    public final void f() {
        Object r02 = this.f6572d;
        monitor-enter(r02);
    L8:
        th = move-exception;
    L27:
        th = move-exception;
        throw th;
    L29:
        e = move-exception;
        a();     // Catch: Throwable -> L27
        throw e;     // Catch: Throwable -> L27
    L13:
        if (this.f6573e.f14994a.g() == true) goto L31;
        C1584B r22 = this.f6573e;     // Catch: Throwable -> L27 Exception -> L29
        new ArrayList();     // Catch: Throwable -> L27 Exception -> L29
        new ArrayList();     // Catch: Throwable -> L27 Exception -> L29
        new ArrayList();     // Catch: Throwable -> L27 Exception -> L29
        new ArrayList();     // Catch: Throwable -> L27 Exception -> L29
        if (r22.f14994a.g() == true) goto L31;
        Trace.beginSection("Compose:abandons");     // Catch: Throwable -> L27 Exception -> L29
        Iterator r23 = r22.iterator();     // Catch: Throwable -> L22
    L18:
        if (((J5.j) ((J5.h) r23).f3143b).hasNext() == false) goto L24;
        InterfaceC0496t0 r32 = (InterfaceC0496t0) ((J5.j) ((J5.h) r23).f3143b).next();     // Catch: Throwable -> L22
        ((J5.h) r23).remove();     // Catch: Throwable -> L22
        r32.b();     // Catch: Throwable -> L22
        goto L18
    L24:
        Trace.endSection();     // Catch: Throwable -> L27 Exception -> L29
    L22:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L27 Exception -> L29
        throw th;     // Catch: Throwable -> L27 Exception -> L29
    L31:
        throw th;     // Catch: Throwable -> L27 Exception -> L29
    L5:
        if (this.f6580q.j.e0() == false) goto L10;
        e(this.f6580q);     // Catch: Throwable -> L8
    L10:
        monitor-exit(r02);
    }

    public final void g() {
        Object r02 = this.f6572d;
        monitor-enter(r02);
        this.f6585v.f6515u = null;     // Catch: Throwable -> L19
        if (this.f6573e.f14994a.g() == true) goto L21;
        C1584B r12 = this.f6573e;     // Catch: Throwable -> L19
        new ArrayList();     // Catch: Throwable -> L19
        new ArrayList();     // Catch: Throwable -> L19
        new ArrayList();     // Catch: Throwable -> L19
        new ArrayList();     // Catch: Throwable -> L19
        if (r12.f14994a.g() == true) goto L21;
        Trace.beginSection("Compose:abandons");     // Catch: Throwable -> L19
        Iterator r13 = r12.iterator();     // Catch: Throwable -> L14
    L10:
        J5.h r22 = (J5.h) r13;     // Catch: Throwable -> L14
        if (r22.hasNext() == false) goto L16;
        InterfaceC0496t0 r32 = (InterfaceC0496t0) r22.next();     // Catch: Throwable -> L14
        r22.remove();     // Catch: Throwable -> L14
        r32.b();     // Catch: Throwable -> L14
        goto L10
    L16:
        Trace.endSection();     // Catch: Throwable -> L19
        goto L21
    L14:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L19
        throw th;     // Catch: Throwable -> L19
    L21:
        monitor-exit(r02);
        return;
    L19:
        th = move-exception;
    L40:
        e = move-exception;
        a();     // Catch: Throwable -> L38
        throw e;     // Catch: Throwable -> L38
    L24:
        if (this.f6573e.f14994a.g() == true) goto L42;
        C1584B r23 = this.f6573e;     // Catch: Throwable -> L38 Exception -> L40
        new ArrayList();     // Catch: Throwable -> L38 Exception -> L40
        new ArrayList();     // Catch: Throwable -> L38 Exception -> L40
        new ArrayList();     // Catch: Throwable -> L38 Exception -> L40
        new ArrayList();     // Catch: Throwable -> L38 Exception -> L40
        if (r23.f14994a.g() == true) goto L42;
        Trace.beginSection("Compose:abandons");     // Catch: Throwable -> L38 Exception -> L40
        Iterator r24 = r23.iterator();     // Catch: Throwable -> L33
    L29:
        J5.h r33 = (J5.h) r24;     // Catch: Throwable -> L33
        if (r33.hasNext() == false) goto L35;
        InterfaceC0496t0 r42 = (InterfaceC0496t0) r33.next();     // Catch: Throwable -> L33
        r33.remove();     // Catch: Throwable -> L33
        r42.b();     // Catch: Throwable -> L33
        goto L29
    L35:
        Trace.endSection();     // Catch: Throwable -> L38 Exception -> L40
    L33:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L38 Exception -> L40
        throw th;     // Catch: Throwable -> L38 Exception -> L40
    L42:
        throw th;     // Catch: Throwable -> L38 Exception -> L40
    L38:
        th = move-exception;
        throw th;
    }

    public final void h() {
        C0495t r02 = this;
        r.z r12 = (r.z) r02.f6578o.f877b;
        long[] r22 = r12.f15089a;
        int r32 = r22.length - 2;
        long r8 = 255;
        char r10 = 7;
        long r11 = -9187201950435737472L;
        int r13 = 8;
        if (r32 < 0) goto L52;
        int r14 = 0;
    L5:
        long r42 = r22[r14];
        if (((((~r42) << r10) & r42) & r11) == r11) goto L49;
        int r6 = 8 - ((~(r14 - r32)) >>> 31);
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L45;
        if ((r42 & r8) >= 128) goto L43;
        int r15 = (r14 << 3) + r7;
        Object r82 = r12.f15090b[r15];
        Object r83 = r12.f15091c[r15];
        boolean r9 = r83 instanceof C1585C;
        C.y r132 = r02.f6575l;
        if (r9 == false) goto L36;
        kotlin.jvm.internal.l.e(r83, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
        C1585C r84 = (C1585C) r83;
        Object[] r92 = r84.f14997b;
        long[] r112 = r84.f14996a;
        int r122 = r112.length - 2;
        long[] r25 = r22;
        int r26 = r32;
        if (r122 < 0) goto L34;
        int r102 = 0;
    L16:
        long r23 = r112[r102];
        int r27 = r6;
        int r28 = r7;
        if (((((~r23) << 7) & r23) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L31;
        int r62 = 8 - ((~(r102 - r122)) >>> 31);
        int r72 = 0;
    L19:
        if (r72 >= r62) goto L28;
        if ((r23 & 255) >= 128) goto L26;
        long[] r30 = r112;
        int r113 = (r102 << 3) + r72;
        Object[] r31 = r92;
        if (((r.z) r132.f877b).b((C) r92[r113]) == true) goto L27;
        r84.k(r113);
    L27:
        r23 = r23 >> 8;
        r72 = r72 + 1;
        r112 = r30;
        r92 = r31;
        goto L19
    L26:
        r31 = r92;
        r30 = r112;
        goto L27
    L28:
        Object[] r312 = r92;
        long[] r302 = r112;
        if (r62 != 8) goto L35;
    L32:
        if (r102 == r122) goto L35;
        r102 = r102 + 1;
        r6 = r27;
        r7 = r28;
        r112 = r302;
        r92 = r312;
    L35:
        boolean r03 = r84.g();
    L40:
        if (r03 == false) goto L42;
        r12.h(r15);
    L42:
        int r04 = 8;
    L44:
        r42 = r42 >> r04;
        r7 = r28 + 1;
        r13 = r04;
        r22 = r25;
        r32 = r26;
        r6 = r27;
        r8 = 255;
        r02 = this;
        goto L8
    L31:
        r312 = r92;
        r302 = r112;
        goto L32
    L34:
        r27 = r6;
        r28 = r7;
        goto L35
    L36:
        r25 = r22;
        r26 = r32;
        r27 = r6;
        r28 = r7;
        kotlin.jvm.internal.l.e(r83, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
        if (((r.z) r132.f877b).b((C) r83) == true) goto L39;
        r03 = true;
        goto L40
    L39:
        r03 = false;
        goto L40
    L43:
        r25 = r22;
        r26 = r32;
        r27 = r6;
        r28 = r7;
        r04 = r13;
        goto L44
    L45:
        long[] r252 = r22;
        int r262 = r32;
        if (r6 != r13) goto L52;
        r32 = r262;
    L50:
        if (r14 == r32) goto L52;
        r14 = r14 + 1;
        r02 = this;
        r22 = r252;
        r8 = 255;
        r10 = 7;
        r11 = -9187201950435737472L;
        r13 = 8;
        goto L5
    L49:
        r252 = r22;
    L52:
        C1585C r16 = this.f6577n;
        if (r16.h() == false) goto L79;
        Object[] r24 = r16.f14997b;
        long[] r33 = r16.f14996a;
        int r43 = r33.length - 2;
        if (r43 < 0) goto L94;
        int r52 = 0;
    L57:
        long r63 = r33[r52];
        if (((((~r63) << 7) & r63) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L77;
        int r133 = 8 - ((~(r52 - r43)) >>> 31);
        int r85 = 0;
    L60:
        if (r85 >= r133) goto L74;
        if ((r63 & 255) >= 128) goto L64;
        boolean r93 = true;
    L65:
        if (r93 == false) goto L72;
        int r94 = (r52 << 3) + r85;
        if (((C0481l0) r24[r94]).g == null) goto L69;
        boolean r103 = true;
    L70:
        if (r103 == true) goto L72;
        r16.k(r94);
        goto L72
    L69:
        r103 = false;
    L72:
        r63 = r63 >> 8;
        r85 = r85 + 1;
        goto L60
    L64:
        r93 = false;
        goto L65
    L74:
        if (r133 == 8) goto L77;
        return;
    L77:
        if (r52 == r43) goto L96;
        r52 = r52 + 1;
        goto L57
    L96:
        return;
    L94:
        return;
    }

    public final void i(a0.a r52) {
        Object r02 = this.f6572d;     // Catch: Throwable -> L10
        monitor-enter(r02);     // Catch: Throwable -> L10
        m();     // Catch: Throwable -> L14
        C.y r12 = this.f6582s;     // Catch: Throwable -> L14
        this.f6582s = new C.y(8);     // Catch: Throwable -> L14
        t();     // Catch: Throwable -> L14 Exception -> L16
        C0488p r22 = this.f6585v;     // Catch: Throwable -> L14 Exception -> L16
        if (r22.f6501e.j.d0() == false) goto L12;
        r22.n(r12, r52);     // Catch: Throwable -> L14 Exception -> L16
        monitor-exit(r02);     // Catch: Throwable -> L10
        return;
    L12:
        C0464d.x("Expected applyChanges() to have been called");     // Catch: Throwable -> L14 Exception -> L16
        throw null;     // Catch: Throwable -> L14 Exception -> L16
    L16:
        e = move-exception;
        this.f6582s = r12;     // Catch: Throwable -> L14
        throw e;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
    L36:
        e = move-exception;
        a();
        throw e;
    L22:
        if (this.f6573e.f14994a.g() == true) goto L38;
        C1584B r03 = this.f6573e;     // Catch: Exception -> L36
        new ArrayList();     // Catch: Exception -> L36
        new ArrayList();     // Catch: Exception -> L36
        new ArrayList();     // Catch: Exception -> L36
        new ArrayList();     // Catch: Exception -> L36
        if (r03.f14994a.g() == true) goto L38;
        Trace.beginSection("Compose:abandons");     // Catch: Exception -> L36
        Iterator r04 = r03.iterator();     // Catch: Throwable -> L31
    L27:
        if (((J5.j) ((J5.h) r04).f3143b).hasNext() == false) goto L33;
        InterfaceC0496t0 r13 = (InterfaceC0496t0) ((J5.j) ((J5.h) r04).f3143b).next();     // Catch: Throwable -> L31
        ((J5.h) r04).remove();     // Catch: Throwable -> L31
        r13.b();     // Catch: Throwable -> L31
        goto L27
    L33:
        Trace.endSection();     // Catch: Exception -> L36
        goto L38
    L31:
        th = move-exception;
        Trace.endSection();     // Catch: Exception -> L36
        throw th;     // Catch: Exception -> L36
    L38:
        throw th;     // Catch: Exception -> L36
    }

    public final void j(a0.a r22) {
        if (this.f6586w == true) goto L6;
        this.f6569a.a(this, r22);
        return;
    L6:
        C0464d.V("The composition is disposed");
        throw null;
    }

    public final void k() {
        Object r02 = this.f6572d;
        monitor-enter(r02);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.f6574f.f6611b <= 0) goto L7;
        boolean r12 = true;
    L8:
        if (r12 == false) goto L10;
    L14:
        Trace.beginSection("Compose:deactivate");     // Catch: Throwable -> L12
        D0.Y r42 = new D0.Y(this.f6573e);     // Catch: Throwable -> L20
        if (r12 == false) goto L25;
        A0 r13 = this.f6574f.l();     // Catch: Throwable -> L20
        C0464d.C(r13, r42);     // Catch: Throwable -> L22
        r13.e(true);     // Catch: Throwable -> L20
        this.f6570b.H();     // Catch: Throwable -> L20
        r42.e();     // Catch: Throwable -> L20
        goto L25
    L22:
        th = move-exception;
        r13.e(false);     // Catch: Throwable -> L20
        throw th;     // Catch: Throwable -> L20
    L25:
        r42.d();     // Catch: Throwable -> L20
        Trace.endSection();     // Catch: Throwable -> L12
    L27:
        ((r.z) this.f6575l.f877b).a();     // Catch: Throwable -> L12
        ((r.z) this.f6578o.f877b).a();     // Catch: Throwable -> L12
        ((r.z) this.f6582s.f877b).a();     // Catch: Throwable -> L12
        this.f6579p.j.b0();     // Catch: Throwable -> L12
        this.f6580q.j.b0();     // Catch: Throwable -> L12
        C0488p r14 = this.f6585v;     // Catch: Throwable -> L12
        r14.f6487D.f6391b.clear();     // Catch: Throwable -> L12
        r14.f6512r.clear();     // Catch: Throwable -> L12
        r14.f6501e.j.b0();     // Catch: Throwable -> L12
        r14.f6515u = null;     // Catch: Throwable -> L12
        monitor-exit(r02);
        return;
    L20:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L10:
        if (this.f6573e.f14994a.g() == true) goto L27;
    L7:
        r12 = false;
        goto L8
    }

    public final void l() {
        Object r02 = this.f6572d;
        monitor-enter(r02);
        C0488p r12 = this.f6585v;     // Catch: Throwable -> L11
        if (r12.f6488E == false) goto L7;
        C0464d.V("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");     // Catch: Throwable -> L11
        throw null;     // Catch: Throwable -> L11
    L7:
        if (this.f6586w == true) goto L35;
        this.f6586w = true;     // Catch: Throwable -> L11
        a0.a r42 = AbstractC0474i.f6445b;     // Catch: Throwable -> L11
        C0515a r13 = r12.f6494K;     // Catch: Throwable -> L11
        if (r13 == null) goto L14;
        e(r13);     // Catch: Throwable -> L11
    L14:
        if (this.f6574f.f6611b <= 0) goto L16;
        boolean r14 = true;
    L17:
        if (r14 == false) goto L19;
    L20:
        D0.Y r52 = new D0.Y(this.f6573e);     // Catch: Throwable -> L11
        if (r14 == false) goto L28;
        A0 r15 = this.f6574f.l();     // Catch: Throwable -> L11
        C0464d.Q(r15, r52);     // Catch: Throwable -> L25
        r15.e(true);     // Catch: Throwable -> L11
        this.f6570b.l();     // Catch: Throwable -> L11
        this.f6570b.H();     // Catch: Throwable -> L11
        r52.e();     // Catch: Throwable -> L11
        goto L28
    L25:
        th = move-exception;
        r15.e(false);     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L28:
        r52.d();     // Catch: Throwable -> L11
    L29:
        C0488p r16 = this.f6585v;     // Catch: Throwable -> L11
        r16.getClass();     // Catch: Throwable -> L11
        Trace.beginSection("Compose:Composer.dispose");     // Catch: Throwable -> L11
        r16.f6498b.n(r16);     // Catch: Throwable -> L32
        r16.f6487D.f6391b.clear();     // Catch: Throwable -> L32
        r16.f6512r.clear();     // Catch: Throwable -> L32
        r16.f6501e.j.b0();     // Catch: Throwable -> L32
        r16.f6515u = null;     // Catch: Throwable -> L32
        r16.f6497a.l();     // Catch: Throwable -> L32
        Trace.endSection();     // Catch: Throwable -> L11
        goto L35
    L32:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L19:
        if (this.f6573e.f14994a.g() == true) goto L29;
    L16:
        r14 = false;
    L35:
        monitor-exit(r02);
        this.f6569a.o(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final void m() {
        AtomicReference r02 = this.f6571c;
        Object r12 = C0464d.g;
        Object r22 = r02.getAndSet(r12);
        if (r22 != null) goto L5;
        return;
    L5:
        if (r22.equals(r12) == false) goto L7;
        C0464d.y("pending composition has not been applied");
        throw null;
    L7:
        if ((r22 instanceof Set) == false) goto L10;
        c((Set) r22, true);
        return;
    L10:
        if ((r22 instanceof Object[]) == false) goto L14;
        Set[] r23 = (Set[]) r22;
        int r03 = r23.length;
        int r13 = 0;
    L12:
        if (r13 >= r03) goto L21;
        c(r23[r13], true);
        r13 = r13 + 1;
        goto L12
    L21:
        return;
    L14:
        C0464d.y("corrupt pendingModifications drain: " + r02);
        throw null;
    }

    public final void n() {
        AtomicReference r02 = this.f6571c;
        Object r22 = r02.getAndSet(null);
        if (kotlin.jvm.internal.l.c(r22, C0464d.g) == false) goto L5;
        return;
    L5:
        if ((r22 instanceof Set) == false) goto L8;
        c((Set) r22, false);
        return;
    L8:
        if ((r22 instanceof Object[]) == false) goto L12;
        Set[] r23 = (Set[]) r22;
        int r03 = r23.length;
        int r12 = 0;
    L10:
        if (r12 >= r03) goto L20;
        c(r23[r12], false);
        r12 = r12 + 1;
        goto L10
    L20:
        return;
    L12:
        if (r22 != null) goto L15;
        C0464d.y("calling recordModificationsOf and applyChanges concurrently is not supported");
        throw null;
    L15:
        C0464d.y("corrupt pendingModifications drain: " + r02);
        throw null;
    }

    public final void o(ArrayList r42) {
        if (r42.size() > 0) goto L33;
        C0464d.R(true);
        C0488p r02 = this.f6585v;     // Catch: Throwable -> L12
        r02.getClass();     // Catch: Throwable -> L12
        r02.A(r42);     // Catch: Throwable -> L9
        r02.i();     // Catch: Throwable -> L12
        return;
    L9:
        th = move-exception;
        r02.a();     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        C1584B r03 = this.f6573e;
    L30:
        e = move-exception;
        a();
        throw e;
    L15:
        if (r03.f14994a.g() == true) goto L29;
        new ArrayList();     // Catch: Exception -> L30
        new ArrayList();     // Catch: Exception -> L30
        new ArrayList();     // Catch: Exception -> L30
        new ArrayList();     // Catch: Exception -> L30
        if (r03.f14994a.g() == true) goto L29;
        Trace.beginSection("Compose:abandons");     // Catch: Exception -> L30
        Iterator r04 = r03.iterator();     // Catch: Throwable -> L24
    L20:
        J5.h r12 = (J5.h) r04;     // Catch: Throwable -> L24
        if (r12.hasNext() == false) goto L26;
        InterfaceC0496t0 r22 = (InterfaceC0496t0) r12.next();     // Catch: Throwable -> L24
        r12.remove();     // Catch: Throwable -> L24
        r22.b();     // Catch: Throwable -> L24
        goto L20
    L26:
        Trace.endSection();     // Catch: Exception -> L30
        goto L29
    L24:
        th = move-exception;
        Trace.endSection();     // Catch: Exception -> L30
        throw th;     // Catch: Exception -> L30
    L29:
        throw th;     // Catch: Exception -> L30
    L33:
        ((V) ((C1507g) r42.get(0)).f14126a).getClass();
        throw null;
    }

    public final int p(C0481l0 r7, Object r8) {
        int r02 = r7.f6457a;
        if ((r02 & 2) == 0) goto L5;
        r7.f6457a = r02 | 4;
    L5:
        C0462c r03 = r7.f6459c;
        if (r03 != null) goto L8;
    L27:
        return 1;
    L8:
        if (r03.a() == false) goto L27;
        y0 r22 = this.f6574f;
        r22.getClass();
        if (r03.a() == false) goto L17;
        ArrayList r32 = r22.f6617m;
        int r33 = C0464d.S(r03.f6411a, r22.f6611b, r32);
        if (r33 < 0) goto L17;
        if (kotlin.jvm.internal.l.c(r22.f6617m.get(r33), r03) == false) goto L17;
        boolean r23 = true;
    L18:
        if (r23 == true) goto L24;
        Object r72 = this.f6572d;
        monitor-enter(r72);
        monitor-exit(r72);
        return 1;
    L24:
        if (r7.f6460d == null) goto L27;
        return r(r7, r03, r8);
    L17:
        r23 = false;
        goto L18
    }

    public final void q() {
        Object r02 = this.f6572d;
        monitor-enter(r02);
        Object[] r12 = this.f6574f.f6612c;     // Catch: Throwable -> L9
        int r22 = r12.length;     // Catch: Throwable -> L9
        int r32 = 0;
    L5:
        if (r32 >= r22) goto L17;
        Object r42 = r12[r32];     // Catch: Throwable -> L9
        if ((r42 instanceof C0481l0) == false) goto L11;
        C0481l0 r43 = (C0481l0) r42;     // Catch: Throwable -> L9
    L12:
        if (r43 == null) goto L16;
        C0495t r52 = r43.f6458b;     // Catch: Throwable -> L9
        if (r52 == null) goto L16;
        r52.p(r43, null);     // Catch: Throwable -> L9
    L16:
        r32 = r32 + 1;
        goto L5
    L11:
        r43 = null;
        goto L12
    L17:
        monitor-exit(r02);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final int r(C0481l0 r21, C0462c r22, Object r23) {
        Object r32 = this.f6572d;
        monitor-enter(r32);
        C0488p r6 = this.f6585v;     // Catch: Throwable -> L18
        if (r6.f6488E == true) goto L8;
    L10:
        boolean r62 = false;
    L11:
        if (r62 == false) goto L15;
        monitor-exit(r32);
        return 4;
    L15:
        t();     // Catch: Throwable -> L18
        if (r23 != null) goto L21;
        C.y r24 = this.f6582s;     // Catch: Throwable -> L18
        ((r.z) r24.f877b).i(r21, Q.f6395e);     // Catch: Throwable -> L18
    L47:
        monitor-exit(r32);
        this.f6569a.i(this);
        if (this.f6585v.f6488E == false) goto L51;
        return 3;
    L51:
        return 2;
    L21:
        if ((r23 instanceof C) == true) goto L23;
        C.y r25 = this.f6582s;     // Catch: Throwable -> L18
        ((r.z) r25.f877b).i(r21, Q.f6395e);     // Catch: Throwable -> L18
        goto L47
    L23:
        Object r63 = ((r.z) this.f6582s.f877b).e(r21);     // Catch: Throwable -> L18
        if (r63 != null) goto L26;
    L46:
        this.f6582s.c(r21, r23);     // Catch: Throwable -> L18
        goto L47
    L26:
        if ((r63 instanceof C1585C) == false) goto L44;
        C1585C r64 = (C1585C) r63;     // Catch: Throwable -> L18
        Object[] r7 = r64.f14997b;     // Catch: Throwable -> L18
        long[] r65 = r64.f14996a;     // Catch: Throwable -> L18
        int r9 = r65.length - 2;     // Catch: Throwable -> L18
        if (r9 < 0) goto L46;
        int r10 = 0;
    L30:
        long r11 = r65[r10];     // Catch: Throwable -> L18
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L41;
        int r13 = 8 - ((~(r10 - r9)) >>> 31);     // Catch: Throwable -> L18
        int r15 = 0;
    L33:
        if (r15 >= r13) goto L40;
        if ((r11 & 255) >= 128) goto L39;
        if (r7[(r10 << 3) + r15] == Q.f6395e) goto L47;
    L39:
        r11 = r11 >> 8;     // Catch: Throwable -> L18
        r15 = r15 + 1;     // Catch: Throwable -> L18
        goto L33
    L40:
        if (r13 != 8) goto L46;
    L41:
        if (r10 == r9) goto L46;
        r10 = r10 + 1;     // Catch: Throwable -> L18
        goto L30
    L44:
        if (r63 != Q.f6395e) goto L46;
    L8:
        if (r6.Y(r21, r23) == false) goto L10;
        r62 = true;
    L18:
        th = move-exception;
        throw th;
    }

    public final void s(Object r19) {
        Object r22 = ((r.z) this.f6575l.f877b).e(r19);
        if (r22 == null) goto L32;
        boolean r32 = r22 instanceof C1585C;
        C.y r42 = this.f6581r;
        if (r32 == false) goto L22;
        C1585C r23 = (C1585C) r22;
        Object[] r33 = r23.f14997b;
        long[] r24 = r23.f14996a;
        int r6 = r24.length - 2;
        if (r6 < 0) goto L33;
        int r8 = 0;
    L9:
        long r9 = r24[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L20;
        int r11 = 8 - ((~(r8 - r6)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L19;
        if ((255 & r9) >= 128) goto L18;
        C0481l0 r14 = (C0481l0) r33[(r8 << 3) + r13];
        if (r14.c(r19) != 4) goto L18;
        r42.c(r19, r14);
    L18:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L12
    L19:
        if (r11 == 8) goto L20;
        return;
    L20:
        if (r8 == r6) goto L36;
        r8 = r8 + 1;
        goto L9
    L36:
        return;
    L33:
        return;
    L22:
        C0481l0 r25 = (C0481l0) r22;
        if (r25.c(r19) != 4) goto L34;
        r42.c(r19, r25);
        return;
    L34:
        return;
    }

    public final void t() {
        this.f6584u.getClass();
        this.f6569a.getClass();
        kotlin.jvm.internal.l.c(null, null);
    }

    public final boolean u(Set r19) {
        boolean r22 = r19 instanceof U.f;
        C.y r32 = this.f6578o;
        C.y r42 = this.f6575l;
        if (r22 == false) goto L22;
        C1585C r12 = ((U.f) r19).f6967a;
        Object[] r23 = r12.f14997b;
        long[] r13 = r12.f14996a;
        int r7 = r13.length - 2;
        if (r7 < 0) goto L30;
        int r8 = 0;
    L7:
        long r9 = r13[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L20;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
        int r132 = 0;
    L10:
        if (r132 >= r11) goto L19;
        if ((255 & r9) >= 128) goto L18;
        Object r14 = r23[(r8 << 3) + r132];
        if (((r.z) r42.f877b).b(r14) == true) goto L17;
        if (((r.z) r32.f877b).b(r14) == false) goto L18;
    L17:
        return true;
    L18:
        r9 = r9 >> 8;
        r132 = r132 + 1;
        goto L10
    L19:
        if (r11 != 8) goto L30;
    L20:
        if (r8 == r7) goto L30;
        r8 = r8 + 1;
    L30:
        return false;
    L22:
        Iterator r15 = r19.iterator();
    L24:
        if (r15.hasNext() == false) goto L30;
        Object r24 = r15.next();
        if (((r.z) r42.f877b).b(r24) == true) goto L29;
        if (((r.z) r32.f877b).b(r24) == false) goto L24;
    L29:
        return true;
    }

    public final boolean v() {
        Object r02 = this.f6572d;
        monitor-enter(r02);
        m();     // Catch: Throwable -> L33
        C.y r12 = this.f6582s;     // Catch: Throwable -> L10
        this.f6582s = new C.y(8);     // Catch: Throwable -> L10
        t();     // Catch: Throwable -> L10 Exception -> L12
        boolean r22 = this.f6585v.D(r12);     // Catch: Throwable -> L10 Exception -> L12
        if (r22 == true) goto L14;
        n();     // Catch: Throwable -> L10 Exception -> L12
    L14:
        monitor-exit(r02);
        return r22;
    L12:
        e = move-exception;
        this.f6582s = r12;     // Catch: Throwable -> L10
        throw e;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
    L35:
        e = move-exception;
        a();     // Catch: Throwable -> L33
        throw e;     // Catch: Throwable -> L33
    L19:
        if (this.f6573e.f14994a.g() == true) goto L37;
        C1584B r23 = this.f6573e;     // Catch: Throwable -> L33 Exception -> L35
        new ArrayList();     // Catch: Throwable -> L33 Exception -> L35
        new ArrayList();     // Catch: Throwable -> L33 Exception -> L35
        new ArrayList();     // Catch: Throwable -> L33 Exception -> L35
        new ArrayList();     // Catch: Throwable -> L33 Exception -> L35
        if (r23.f14994a.g() == true) goto L37;
        Trace.beginSection("Compose:abandons");     // Catch: Throwable -> L33 Exception -> L35
        Iterator r24 = r23.iterator();     // Catch: Throwable -> L28
    L24:
        if (((J5.j) ((J5.h) r24).f3143b).hasNext() == false) goto L30;
        InterfaceC0496t0 r32 = (InterfaceC0496t0) ((J5.j) ((J5.h) r24).f3143b).next();     // Catch: Throwable -> L28
        ((J5.h) r24).remove();     // Catch: Throwable -> L28
        r32.b();     // Catch: Throwable -> L28
        goto L24
    L30:
        Trace.endSection();     // Catch: Throwable -> L33 Exception -> L35
    L28:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L33 Exception -> L35
        throw th;     // Catch: Throwable -> L33 Exception -> L35
    L37:
        throw th;     // Catch: Throwable -> L33 Exception -> L35
    L33:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Set[]] */
    public final void w(U.f r52) {
    L2:
        Object r02 = this.f6571c.get();
        if (r02 != null) goto L5;
        boolean r22 = true;
    L6:
        if (r22 == false) goto L9;
        U.f r23 = r52;
    L14:
        AtomicReference r12 = this.f6571c;
    L16:
        if (r12.compareAndSet(r02, r23) == true) goto L17;
        if (r12.get() == r02) goto L16;
    L17:
        if (r02 != null) goto L26;
        Object r53 = this.f6572d;
        monitor-enter(r53);
        n();     // Catch: Throwable -> L23
        monitor-exit(r53);
        return;
    L23:
        th = move-exception;
        throw th;
    L26:
        return;
    L9:
        if ((r02 instanceof Set) == false) goto L12;
        r23 = new Set[]{r02, r52};
        goto L14
    L12:
        if ((r02 instanceof Object[]) == false) goto L31;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
        Set[] r13 = (Set[]) r02;
        kotlin.jvm.internal.l.g(r13, "<this>");
        int r24 = r13.length;
        ?? r14 = Arrays.copyOf(r13, r24 + 1);
        r14[r24] = r52;
        r23 = r14;
        goto L14
    L31:
        throw new IllegalStateException(("corrupt pendingModifications: " + this.f6571c).toString());
    L5:
        r22 = r02.equals(C0464d.g);
        goto L6
    }

    public final void x(Object r22) {
        C0488p r23 = this.f6585v;
        if (r23.f6520z > 0) goto L59;
        C0481l0 r24 = r23.w();
        if (r24 == null) goto L57;
        boolean r42 = true;
        int r32 = r24.f6457a | 1;
        r24.f6457a = r32;
        if ((r32 & 32) != 0) goto L21;
        r.w r33 = r24.f6462f;
        if (r33 != null) goto L13;
        r33 = new r.w();
        r24.f6462f = r33;
    L13:
        int r52 = r24.f6461e;
        int r6 = r33.b(r22);
        if (r6 >= 0) goto L16;
        r6 = ~r6;
        int r7 = -1;
    L17:
        r33.f15078b[r6] = r22;
        r33.f15079c[r6] = r52;
        if (r7 != r24.f6461e) goto L21;
        return;
    L16:
        r7 = r33.f15079c[r6];
    L21:
        if ((r22 instanceof c0.z) == false) goto L23;
        ((c0.z) r22).d(1);
    L23:
        this.f6575l.c(r22, r24);
        if ((r22 instanceof C) == false) goto L58;
        C r34 = (C) r22;
        B r53 = r34.g();
        C.y r62 = this.f6578o;
        r62.x(r22);
        r.w r72 = r53.f6319e;
        Object[] r8 = r72.f15078b;
        long[] r73 = r72.f15077a;
        int r9 = r73.length - 2;
        if (r9 < 0) goto L47;
        int r11 = 0;
    L28:
        long r12 = r73[r11];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L44;
        int r15 = 8;
        int r14 = 8 - ((~(r11 - r9)) >>> 31);
        int r10 = 0;
    L31:
        if (r10 >= r14) goto L41;
        if ((r12 & 255) >= 128) goto L39;
        c0.y r152 = (c0.y) r8[(r11 << 3) + r10];
        if ((r152 instanceof c0.z) == false) goto L37;
        boolean r02 = true;
        ((c0.z) r152).d(1);
    L38:
        r62.c(r152, r22);
        int r43 = 8;
    L40:
        r12 = r12 >> r43;
        r10 = r10 + 1;
        r15 = r43;
        r42 = r02;
        goto L31
    L37:
        r02 = true;
        goto L38
    L39:
        r02 = r42;
        r43 = r15;
        goto L40
    L41:
        boolean r03 = r42;
        if (r14 != r15) goto L47;
    L45:
        if (r11 == r9) goto L47;
        r11 = r11 + 1;
        r42 = r03;
        goto L28
    L44:
        r03 = r42;
    L47:
        Object r04 = r53.f6320f;
        r.z r13 = r24.g;
        if (r13 != null) goto L50;
        r13 = new r.z();
        r24.g = r13;
    L50:
        r13.i(r34, r04);
        return;
    L58:
        return;
    L57:
        return;
    }

    public final void y(Object r15) {
        Object r02 = this.f6572d;
        monitor-enter(r02);
        s(r15);     // Catch: Throwable -> L18
        Object r152 = ((r.z) this.f6578o.f877b).e(r15);     // Catch: Throwable -> L18
        if (r152 != null) goto L7;
    L25:
        monitor-exit(r02);
        return;
    L7:
        if ((r152 instanceof C1585C) == false) goto L24;
        C1585C r153 = (C1585C) r152;     // Catch: Throwable -> L18
        Object[] r12 = r153.f14997b;     // Catch: Throwable -> L18
        long[] r154 = r153.f14996a;     // Catch: Throwable -> L18
        int r22 = r154.length - 2;
        if (r22 < 0) goto L25;
        int r42 = 0;
    L11:
        long r52 = r154[r42];     // Catch: Throwable -> L18
        if (((((~r52) << 7) & r52) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        int r7 = 8 - ((~(r42 - r22)) >>> 31);     // Catch: Throwable -> L18
        int r9 = 0;
    L14:
        if (r9 >= r7) goto L21;
        if ((255 & r52) >= 128) goto L20;
        s((C) r12[(r42 << 3) + r9]);     // Catch: Throwable -> L18
    L20:
        r52 = r52 >> 8;     // Catch: Throwable -> L18
        r9 = r9 + 1;     // Catch: Throwable -> L18
        goto L14
    L21:
        if (r7 != 8) goto L25;
    L22:
        if (r42 == r22) goto L25;
        r42 = r42 + 1;     // Catch: Throwable -> L18
        goto L11
    L24:
        s((C) r152);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }
}
