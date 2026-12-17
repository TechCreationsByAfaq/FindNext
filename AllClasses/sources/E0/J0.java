package E0;

import A.C0016j;
import B.C0045n;
import a.AbstractC0552a;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import d4.AbstractC0984a;
import k0.AbstractC1241a;
import k0.C1242b;
import k0.C1243c;
import k0.C1244d;
import k0.C1245e;
import l0.AbstractC1276d;
import l0.C1278f;
import l0.C1281i;
import l0.C1292u;
import n0.C1387b;
import o0.C1485b;
import o0.InterfaceC1487d;
import r.AbstractC1589G;
import r.C1585C;

/* loaded from: classes.dex */
public final class J0 implements D0.i0 {

    /* renamed from: a, reason: collision with root package name */
    public C1485b f1835a;

    /* renamed from: b, reason: collision with root package name */
    public final l0.C f1836b;

    /* renamed from: c, reason: collision with root package name */
    public final B f1837c;

    /* renamed from: d, reason: collision with root package name */
    public C0016j f1838d;

    /* renamed from: e, reason: collision with root package name */
    public B.J f1839e;

    /* renamed from: f, reason: collision with root package name */
    public long f1840f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1841l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f1842m;

    /* renamed from: n, reason: collision with root package name */
    public float[] f1843n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1844o;

    /* renamed from: p, reason: collision with root package name */
    public Y0.b f1845p;

    /* renamed from: q, reason: collision with root package name */
    public Y0.k f1846q;

    /* renamed from: r, reason: collision with root package name */
    public final C1387b f1847r;

    /* renamed from: s, reason: collision with root package name */
    public int f1848s;

    /* renamed from: t, reason: collision with root package name */
    public long f1849t;

    /* renamed from: u, reason: collision with root package name */
    public l0.K f1850u;

    /* renamed from: v, reason: collision with root package name */
    public C1281i f1851v;

    /* renamed from: w, reason: collision with root package name */
    public O5.K f1852w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f1853x;

    /* renamed from: y, reason: collision with root package name */
    public final C0045n f1854y;

    public J0(C1485b r12, l0.C r22, B r32, C0016j r42, B.J r52) {
        this.f1835a = r12;
        this.f1836b = r22;
        this.f1837c = r32;
        this.f1838d = r42;
        this.f1839e = r52;
        this.f1840f = I2.b.g(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        this.f1842m = l0.G.a();
        this.f1845p = AbstractC0984a.a();
        this.f1846q = Y0.k.f7360a;
        this.f1847r = new C1387b();
        this.f1849t = l0.W.f13035b;
        this.f1854y = new C0045n(this, 9);
    }

    @Override // D0.i0
    public final long a(long r12, boolean r32) {
        if (r32 == false) goto L8;
        float[] r33 = m();
        if (r33 != null) goto L9;
        return 9187343241974906880L;
    L9:
        return l0.G.b(r12, r33);
    L8:
        return l0.G.b(r12, n());
    }

    @Override // D0.i0
    public final void b(long r32) {
        if (Y0.j.a(r32, this.f1840f) == true) goto L12;
        this.f1840f = r32;
        if (this.f1844o == false) goto L7;
        return;
    L7:
        if (this.f1841l == true) goto L14;
        B r33 = this.f1837c;
        r33.invalidate();
        if (true == this.f1844o) goto L15;
        this.f1844o = true;
        r33.y(this, true);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // D0.i0
    public final void c(l0.O r15) {
        int r02 = r15.f13001a | this.f1848s;
        this.f1846q = r15.f13014s;
        this.f1845p = r15.f13013r;
        int r12 = r02 & 4096;
        if (r12 == 0) goto L6;
        this.f1849t = r15.f13009n;
    L6:
        if ((r02 & 1) == 0) goto L12;
        C1485b r22 = this.f1835a;
        float r32 = r15.f13002b;
        InterfaceC1487d r23 = r22.f13991a;
        if (r23.e() == r32) goto L12;
        r23.i(r32);
    L12:
        if ((r02 & 2) == 0) goto L18;
        C1485b r24 = this.f1835a;
        float r33 = r15.f13003c;
        InterfaceC1487d r25 = r24.f13991a;
        if (r25.G() == r33) goto L18;
        r25.m(r33);
    L18:
        if ((r02 & 4) == 0) goto L24;
        C1485b r26 = this.f1835a;
        float r34 = r15.f13004d;
        InterfaceC1487d r27 = r26.f13991a;
        if (r27.a() == r34) goto L24;
        r27.c(r34);
    L24:
        if ((r02 & 8) == 0) goto L30;
        InterfaceC1487d r28 = this.f1835a.f13991a;
        if (r28.x() == 0.0f) goto L30;
        r28.k();
    L30:
        if ((r02 & 16) == 0) goto L35;
        InterfaceC1487d r29 = this.f1835a.f13991a;
        if (r29.n() == 0.0f) goto L35;
        r29.f();
    L35:
        boolean r42 = true;
        if ((r02 & 32) == 0) goto L49;
        C1485b r210 = this.f1835a;
        float r52 = r15.f13005e;
        InterfaceC1487d r6 = r210.f13991a;
        if (r6.F() == r52) goto L42;
        r6.g(r52);
        r210.g = true;
        r210.a();
    L42:
        if (r15.f13005e <= 0.0f) goto L49;
        if (this.f1853x == true) goto L49;
        B.J r211 = this.f1839e;
        if (r211 == null) goto L49;
        r211.invoke();
    L49:
        if ((r02 & 64) == 0) goto L54;
        C1485b r212 = this.f1835a;
        long r53 = r15.f13006f;
        InterfaceC1487d r213 = r212.f13991a;
        if (C1292u.c(r53, r213.K()) == true) goto L54;
        r213.s(r53);
    L54:
        if ((r02 & 128) == 0) goto L59;
        C1485b r214 = this.f1835a;
        long r54 = r15.f13007l;
        InterfaceC1487d r215 = r214.f13991a;
        if (C1292u.c(r54, r215.r()) == true) goto L59;
        r215.C(r54);
    L59:
        if ((r02 & 1024) == 0) goto L65;
        InterfaceC1487d r216 = this.f1835a.f13991a;
        if (r216.H() == 0.0f) goto L65;
        r216.l();
    L65:
        if ((r02 & 256) == 0) goto L71;
        InterfaceC1487d r217 = this.f1835a.f13991a;
        if (r217.A() == 0.0f) goto L71;
        r217.b();
    L71:
        if ((r02 & 512) == 0) goto L77;
        InterfaceC1487d r218 = this.f1835a.f13991a;
        if (r218.E() == 0.0f) goto L77;
        r218.h();
    L77:
        if ((r02 & 2048) == 0) goto L83;
        C1485b r219 = this.f1835a;
        float r55 = r15.f13008m;
        InterfaceC1487d r220 = r219.f13991a;
        if (r220.v() == r55) goto L83;
        r220.p(r55);
    L83:
        if (r12 == 0) goto L93;
        long r13 = this.f1849t;
        if (r13 != l0.W.f13035b) goto L89;
        C1485b r14 = this.f1835a;
        if (C1243c.b(r14.f14009u, 9205357640488583168L) == true) goto L93;
        r14.f14009u = 9205357640488583168L;
        r14.f13991a.J(9205357640488583168L);
        goto L93
    L89:
        C1485b r7 = this.f1835a;
        long r16 = I2.b.j(l0.W.a(r13) * ((int) (this.f1840f >> 32)), l0.W.b(this.f1849t) * ((int) (this.f1840f & 4294967295L)));
        if (C1243c.b(r7.f14009u, r16) == true) goto L93;
        r7.f14009u = r16;
        r7.f13991a.J(r16);
    L93:
        if ((r02 & 16384) == 0) goto L98;
        C1485b r17 = this.f1835a;
        boolean r221 = r15.f13011p;
        if (r17.f14010v == r221) goto L98;
        r17.f14010v = r221;
        r17.g = true;
        r17.a();
    L98:
        if ((131072 & r02) == 0) goto L103;
        InterfaceC1487d r18 = this.f1835a.f13991a;
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L103;
        r18.d();
    L103:
        if ((32768 & r02) == 0) goto L118;
        C1485b r19 = this.f1835a;
        if (l0.M.o(0) == false) goto L108;
        int r8 = 0;
    L112:
        InterfaceC1487d r110 = r19.f13991a;
        if (v0.c.F(r110.z(), r8) == true) goto L118;
        r110.B(r8);
        goto L118
    L108:
        if (l0.M.o(1) == false) goto L110;
        r8 = 1;
        goto L112
    L110:
        r8 = 2;
        if (l0.M.o(2) == true) goto L112;
        throw new IllegalStateException("Not supported composition strategy");
    L118:
        if (kotlin.jvm.internal.l.c(this.f1850u, r15.f13015t) == true) goto L141;
        l0.K r111 = r15.f13015t;
        this.f1850u = r111;
        if (r111 == null) goto L142;
        C1485b r82 = this.f1835a;
        if ((r111 instanceof l0.I) == false) goto L126;
        C1244d r222 = ((l0.I) r111).f12994a;
        r82.f(I2.b.j(r222.f12875a, r222.f12876b), AbstractC0552a.r(r222.c(), r222.b()), 0.0f);
    L135:
        if ((r111 instanceof l0.H) == false) goto L142;
        if (Build.VERSION.SDK_INT >= 33) goto L142;
        B.J r112 = this.f1839e;
        if (r112 == null) goto L142;
        r112.invoke();
        goto L142
    L126:
        if ((r111 instanceof l0.H) == false) goto L129;
        r82.f13999k = null;
        r82.f13998i = 9205357640488583168L;
        r82.f13997h = 0;
        r82.j = 0.0f;
        r82.g = true;
        r82.f14002n = false;
        r82.f14000l = ((l0.H) r111).f12993a;
        r82.a();
        goto L135
    L129:
        if ((r111 instanceof l0.J) == false) goto L135;
        l0.J r9 = (l0.J) r111;
        C1281i r122 = r9.f12996b;
        if (r122 == null) goto L133;
        r82.f13999k = null;
        r82.f13998i = 9205357640488583168L;
        r82.f13997h = 0;
        r82.j = 0.0f;
        r82.g = true;
        r82.f14002n = false;
        r82.f14000l = r122;
        r82.a();
        goto L135
    L133:
        C1245e r223 = r9.f12995a;
        r82.f(I2.b.j(r223.f12879a, r223.f12880b), AbstractC0552a.r(r223.b(), r223.a()), AbstractC1241a.b(r223.f12885h));
    L142:
        this.f1848s = r15.f13001a;
        if (r02 != 0) goto L145;
        if (r42 == true) goto L145;
        return;
    L145:
        int r152 = Build.VERSION.SDK_INT;
        B r113 = this.f1837c;
        if (r152 < 26) goto L148;
        F1.f1815a.a(r113);
        return;
    L148:
        r113.invalidate();
        return;
    L141:
        r42 = false;
        goto L142
    }

    @Override // D0.i0
    public final void d(C1242b r12, boolean r22) {
        if (r22 == false) goto L7;
        float[] r23 = m();
        if (r23 != null) goto L6;
        r12.f12869a = 0.0f;
        r12.f12870b = 0.0f;
        r12.f12871c = 0.0f;
        r12.f12872d = 0.0f;
        return;
    L6:
        l0.G.c(r23, r12);
        return;
    L7:
        l0.G.c(n(), r12);
    }

    @Override // D0.i0
    public final void e(float[] r22) {
        l0.G.g(r22, n());
    }

    @Override // D0.i0
    public final void f(l0.r r21, C1485b r22) {
        Canvas r23 = AbstractC1276d.a(r21);
        if (r23.isHardwareAccelerated() == false) goto L84;
        j();
        if (this.f1835a.f13991a.F() <= 0.0f) goto L7;
        boolean r24 = true;
    L8:
        this.f1853x = r24;
        C1387b r25 = this.f1847r;
        C1278f r11 = r25.f13598b;
        r11.J(r21);
        r11.f13046b = r22;
        C1485b r12 = this.f1835a;
        C1278f r26 = r25.f13598b;
        l0.r r112 = r26.o();
        C1485b r27 = (C1485b) r26.f13046b;
        if (r12.f14006r == true) goto L116;
        r12.a();
        InterfaceC1487d r122 = r12.f13991a;
        if (r122.q() == true) goto L15;
        r12.e();     // Catch: Throwable -> L111
    L15:
        if (r122.F() <= 0.0f) goto L17;
        boolean r32 = true;
    L18:
        if (r32 == false) goto L20;
        r112.u();
    L20:
        Canvas r15 = AbstractC1276d.a(r112);
        boolean r19 = r15.isHardwareAccelerated();
        if (r19 == true) goto L35;
        r15.save();
        long r13 = r12.f14007s;
        float r8 = (int) (r13 >> 32);
        float r9 = (int) (r13 & 4294967295L);
        long r132 = r12.f14008t;
        l0.r r212 = r112;
        float r16 = r8 + ((int) (r132 >> 32));
        float r17 = r9 + ((int) (4294967295L & r132));
        float r52 = r122.a();
        int r6 = r122.I();
        if (r52 >= 1.0f) goto L25;
    L30:
        O5.K r42 = r12.f14003o;
        if (r42 != null) goto L33;
        r42 = l0.M.g();
        r12.f14003o = r42;
    L33:
        r42.f(r52);
        r42.g(r6);
        r42.i(null);
        Paint r18 = (Paint) r42.f4658b;
        Canvas r43 = r15;
        r15.saveLayer(r8, r9, r16, r17, r18);
    L34:
        r43.translate(r8, r9);
        r43.concat(r122.D());
    L36:
        if (r19 == false) goto L38;
    L40:
        boolean r7 = false;
    L41:
        if (r7 == false) goto L55;
        r212.p();
        l0.K r53 = r12.c();
        if ((r53 instanceof l0.I) == false) goto L45;
        l0.r r62 = r212;
        r62.j(r53.a());
    L56:
        if (r27 == null) goto L77;
        O.D r28 = r27.f14005q;
        if (r28.f4358a == false) goto L76;
        C1585C r54 = (C1585C) r28.f4361d;
        if (r54 == null) goto L63;
        r54.a(r12);
    L66:
        C1585C r55 = (C1585C) r28.f4362e;
        if (r55 == null) goto L69;
        boolean r29 = r55.j(r12);
        int r56 = 1;
        boolean r92 = !r29;
    L73:
        if (r92 == false) goto L77;
        r12.f14004p += r56;
        goto L77
    L69:
        r56 = 1;
        if (((C1485b) r28.f4360c) == r12) goto L72;
        r92 = true;
        goto L73
    L72:
        r28.f4360c = null;
        r92 = false;
        goto L73
    L63:
        if (((C1485b) r28.f4359b) == null) goto L65;
        int r57 = AbstractC1589G.f15004a;
        C1585C r58 = new C1585C();
        C1485b r82 = (C1485b) r28.f4359b;
        kotlin.jvm.internal.l.d(r82);
        r58.a(r82);
        r58.a(r12);
        r28.f4361d = r58;
        r28.f4359b = null;
        goto L66
    L65:
        r28.f4359b = r12;
        goto L66
    L76:
        throw new IllegalArgumentException("Only add dependencies during a tracking");
    L77:
        r122.o(r62);
        if (r7 == false) goto L80;
        r62.m();
    L80:
        if (r32 == false) goto L82;
        r62.q();
    L82:
        if (r19 == true) goto L114;
        r43.restore();
        return;
    L114:
        return;
    L45:
        r62 = r212;
        if ((r53 instanceof l0.J) == false) goto L53;
        C1281i r83 = r12.f14001m;
        if (r83 == null) goto L50;
        r83.f13051a.rewind();
    L51:
        f5.f.c(r83, ((l0.J) r53).f12995a);
        r62.s(r83);
        goto L56
    L50:
        r83 = l0.M.h();
        r12.f14001m = r83;
        goto L51
    L53:
        if ((r53 instanceof l0.H) == false) goto L56;
        r62.s(((l0.H) r53).f12993a);
        goto L56
    L55:
        r62 = r212;
        goto L56
    L38:
        if (r12.f14010v == false) goto L40;
        r7 = true;
        goto L41
    L25:
        if (l0.M.p(r6, 3) == false) goto L30;
        if (v0.c.F(r122.z(), 1) == true) goto L30;
        r15.save();
        r43 = r15;
        goto L34
    L35:
        r212 = r112;
        r43 = r15;
        goto L36
    L17:
        r32 = false;
        goto L18
    L116:
        return;
    L7:
        r24 = false;
        goto L8
    L84:
        C1485b r33 = this.f1835a;
        long r84 = r33.f14007s;
        float r10 = (int) (r84 >> 32);
        float r85 = (int) (r84 & 4294967295L);
        long r113 = this.f1840f;
        float r72 = ((int) (r113 >> 32)) + r10;
        float r63 = r85 + ((int) (4294967295L & r113));
        if (r33.f13991a.a() >= 1.0f) goto L90;
        O5.K r34 = this.f1852w;
        if (r34 != null) goto L89;
        r34 = l0.M.g();
        this.f1852w = r34;
    L89:
        r34.f(this.f1835a.f13991a.a());
        r23.saveLayer(r10, r85, r72, r63, (Paint) r34.f4658b);
    L91:
        r21.i(r10, r85);
        r21.t(n());
        C1485b r210 = this.f1835a;
        boolean r35 = r210.f14010v;
        if (r35 == false) goto L106;
        if (r35 == false) goto L106;
        l0.K r211 = r210.c();
        if ((r211 instanceof l0.I) == false) goto L98;
        r21.j(((l0.I) r211).f12994a);
        goto L106
    L98:
        if ((r211 instanceof l0.J) == false) goto L104;
        C1281i r36 = this.f1851v;
        if (r36 != null) goto L102;
        r36 = l0.M.h();
        this.f1851v = r36;
    L102:
        r36.c();
        f5.f.c(r36, ((l0.J) r211).f12995a);
        r21.s(r36);
        goto L106
    L104:
        if ((r211 instanceof l0.H) == false) goto L106;
        r21.s(((l0.H) r211).f12993a);
    L106:
        C0016j r213 = this.f1838d;
        if (r213 == null) goto L109;
        r213.invoke(r21, null);
    L109:
        r21.m();
        return;
    L90:
        r21.p();
        goto L91
    }

    @Override // D0.i0
    public final void g(float[] r22) {
        float[] r02 = m();
        if (r02 == null) goto L6;
        l0.G.g(r22, r02);
        return;
    }

    @Override // D0.i0
    public final void h() {
        this.f1838d = null;
        this.f1839e = null;
        this.f1841l = true;
        boolean r02 = this.f1844o;
        B r12 = this.f1837c;
        if (r02 == false) goto L5;
        this.f1844o = false;
        r12.y(this, false);
    L5:
        l0.C r03 = this.f1836b;
        if (r03 == null) goto L9;
        r03.f(this.f1835a);
        r12.G(this);
        return;
    }

    @Override // D0.i0
    public final void i(long r7) {
        C1485b r02 = this.f1835a;
        if (Y0.h.a(r02.f14007s, r7) == true) goto L5;
        r02.f14007s = r7;
        int r32 = (int) (r7 >> 32);
        InterfaceC1487d r8 = r02.f13991a;
        r8.w(r32, r02.f14008t, (int) (r7 & 4294967295L));
    L5:
        int r72 = Build.VERSION.SDK_INT;
        B r03 = this.f1837c;
        if (r72 < 26) goto L8;
        F1.f1815a.a(r03);
        return;
    L8:
        r03.invalidate();
    }

    @Override // D0.i0
    public final void invalidate() {
        if (this.f1844o == false) goto L5;
        return;
    L5:
        if (this.f1841l == true) goto L11;
        B r02 = this.f1837c;
        r02.invalidate();
        if (true == this.f1844o) goto L12;
        this.f1844o = true;
        r02.y(this, true);
        return;
    L12:
        return;
    }

    @Override // D0.i0
    public final void j() {
        if (this.f1844o == true) goto L5;
        return;
    L5:
        if (this.f1849t != l0.W.f13035b) goto L8;
    L12:
        C1485b r02 = this.f1835a;
        Y0.b r42 = this.f1845p;
        Y0.k r52 = this.f1846q;
        long r6 = this.f1840f;
        if (Y0.j.a(r02.f14008t, r6) == true) goto L17;
        r02.f14008t = r6;
        long r8 = r02.f14007s;
        r02.f13991a.w((int) (r8 >> 32), r6, (int) (4294967295L & r8));
        if (r02.f13998i != 9205357640488583168L) goto L17;
        r02.g = true;
        r02.a();
    L17:
        r02.f13992b = r42;
        r02.f13993c = r52;
        r02.f13994d = this.f1854y;
        r02.e();
        if (this.f1844o == false) goto L22;
        this.f1844o = false;
        this.f1837c.y(this, false);
        return;
    L22:
        return;
    L8:
        if (Y0.j.a(this.f1835a.f14008t, this.f1840f) == true) goto L12;
        C1485b r03 = this.f1835a;
        long r43 = I2.b.j(l0.W.a(this.f1849t) * ((int) (this.f1840f >> 32)), l0.W.b(this.f1849t) * ((int) (this.f1840f & 4294967295L)));
        if (C1243c.b(r03.f14009u, r43) == true) goto L12;
        r03.f14009u = r43;
        r03.f13991a.J(r43);
        goto L12
    }

    @Override // D0.i0
    public final void k(C0016j r32, B.J r42) {
        l0.C r02 = this.f1836b;
        if (r02 == null) goto L11;
        if (this.f1835a.f14006r == false) goto L9;
        this.f1835a = r02.g();
        this.f1841l = false;
        this.f1838d = r32;
        this.f1839e = r42;
        this.f1849t = l0.W.f13035b;
        this.f1853x = false;
        this.f1840f = I2.b.g(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        this.f1850u = null;
        this.f1848s = 0;
        return;
    L9:
        throw new IllegalArgumentException("layer should have been released before reuse");
    L11:
        throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
    }

    @Override // D0.i0
    public final boolean l(long r32) {
        float r02 = C1243c.d(r32);
        float r33 = C1243c.e(r32);
        C1485b r42 = this.f1835a;
        if (r42.f14010v == true) goto L5;
        return true;
    L5:
        return Y.t(r42.c(), r02, r33);
    }

    public final float[] m() {
        float[] r02 = n();
        float[] r12 = this.f1843n;
        if (r12 != null) goto L6;
        r12 = l0.G.a();
        this.f1843n = r12;
    L6:
        if (Y.r(r02, r12) == true) goto L10;
        return null;
    L10:
        return r12;
    }

    public final float[] n() {
        C1485b r12 = this.f1835a;
        if (I2.b.J(r12.f14009u) == false) goto L5;
        long r22 = AbstractC0552a.H(I2.b.V(this.f1840f));
    L6:
        float[] r42 = this.f1842m;
        l0.G.d(r42);
        float[] r52 = l0.G.a();
        l0.G.h(r52, -C1243c.d(r22), -C1243c.e(r22));
        l0.G.g(r42, r52);
        float[] r53 = l0.G.a();
        InterfaceC1487d r13 = r12.f13991a;
        l0.G.h(r53, r13.x(), r13.n());
        double r6 = (r13.A() * 3.141592653589793d) / 180.0d;
        float r122 = (float) Math.cos(r6);
        float r62 = (float) Math.sin(r6);
        float r132 = r53[1];
        float r15 = r53[2];
        float r16 = (r132 * r122) - (r15 * r62);
        float r17 = r53[5];
        float r19 = r53[6];
        float r20 = (r17 * r122) - (r19 * r62);
        float r21 = r53[9];
        float r23 = r53[10];
        float r24 = (r21 * r122) - (r23 * r62);
        float r25 = r53[13];
        float r27 = r53[14];
        float r28 = (r25 * r122) - (r27 * r62);
        r53[1] = r16;
        r53[2] = (r15 * r122) + (r132 * r62);
        r53[5] = r20;
        r53[6] = (r19 * r122) + (r17 * r62);
        r53[9] = r24;
        r53[10] = (r23 * r122) + (r21 * r62);
        r53[13] = r28;
        r53[14] = (r27 * r122) + (r25 * r62);
        double r63 = (r13.E() * 3.141592653589793d) / 180.0d;
        float r8 = (float) Math.cos(r63);
        float r64 = (float) Math.sin(r63);
        float r9 = r53[0];
        float r10 = r53[2];
        float r123 = (r10 * r64) + (r9 * r8);
        float r11 = r53[4];
        float r133 = r53[6];
        float r162 = (r133 * r64) + (r11 * r8);
        float r134 = (r133 * r8) + ((-r11) * r64);
        float r152 = r53[8];
        float r172 = r53[10];
        float r202 = (r172 * r64) + (r152 * r8);
        float r112 = r53[12];
        float r212 = r53[14];
        float r242 = (r212 * r64) + (r112 * r8);
        r53[0] = r123;
        r53[2] = (r10 * r8) + ((-r9) * r64);
        r53[4] = r162;
        r53[6] = r134;
        r53[8] = r202;
        r53[10] = (r172 * r8) + ((-r152) * r64);
        r53[12] = r242;
        r53[14] = (r212 * r8) + ((-r112) * r64);
        l0.G.e(r53, r13.H());
        l0.G.f(r53, r13.e(), r13.G());
        l0.G.g(r42, r53);
        float[] r14 = l0.G.a();
        l0.G.h(r14, C1243c.d(r22), C1243c.e(r22));
        l0.G.g(r42, r14);
        return r42;
    L5:
        r22 = r12.f14009u;
        goto L6
    }
}
