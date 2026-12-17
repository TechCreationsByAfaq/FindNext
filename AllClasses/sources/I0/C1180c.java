package i0;

import A.x0;
import B0.InterfaceC0066p;
import G.C0230b0;
import L5.C0309n;
import S.C0461b0;
import T3.A;
import Y0.k;
import a.AbstractC0552a;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import d4.AbstractC0984a;
import k0.C1243c;
import k0.C1244d;
import k0.C1245e;
import k0.C1246f;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import l0.C1275c;
import l0.C1278f;
import l0.C1279g;
import l0.C1281i;
import l0.C1284l;
import l0.C1285m;
import l0.C1286n;
import l0.C1292u;
import l0.E;
import l0.H;
import l0.I;
import l0.J;
import l0.K;
import l0.L;
import l0.M;
import l0.O;
import l0.T;
import l0.U;
import l0.r;
import m0.AbstractC1336c;
import m0.C1337d;
import n0.AbstractC1390e;
import n0.C1386a;
import n0.C1387b;
import n0.C1392g;
import n0.C1393h;
import n0.InterfaceC1389d;
import o0.C1485b;
import o5.C1514n;
import r0.AbstractC1615C;
import r0.C1625c;
import u.C1764q;
import v.AbstractC1812s;
import v.C1790A;
import v.C1810p;
import v.C1811q;
import v.C1813t;
import v.C1814u;
import v.w0;
import w.AbstractC1840h;
import w.C1842j;
import w.l;
import x.C1888k0;
import x.C1903s0;
import x0.C1927p;
import x0.y;

/* renamed from: i0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1180c extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12477a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12478b;

    public /* synthetic */ C1180c(Object r12, int r22) {
        this.f12477a = r22;
        this.f12478b = r12;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r1v14, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r1v19, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // B5.c
    public final Object invoke(Object r35) {
        switch(this.f12477a) {
            case 0: goto L222;
            case 1: goto L217;
            case 2: goto L202;
            case 3: goto L188;
            case 4: goto L184;
            case 5: goto L178;
            case 6: goto L148;
            case 7: goto L31;
            case 8: goto L26;
            case 9: goto L17;
            case 10: goto L15;
            case 11: goto L13;
            case 12: goto L11;
            case 13: goto L9;
            default: goto L4;
        };
    L4:
        Throwable r02 = (Throwable) r35;
        y r22 = (y) this.f12478b;
        C0309n r32 = r22.f16788c;
        if (r32 == null) goto L7;
        r32.f(r02);
    L7:
        r22.f16788c = null;
        return C1514n.f14137a;
    L9:
        long r23 = ((C1243c) r35).f12873a;
        C1903s0 r03 = (C1903s0) this.f12478b;
        return new C1243c(C1903s0.a(r03, r03.f16648h, r23, r03.g));
    L11:
        ((C1888k0) this.f12478b).f16587J.f16575x = (InterfaceC0066p) r35;
        return C1514n.f14137a;
    L13:
        C1927p r04 = (C1927p) r35;
        ((C0230b0) this.f12478b).invoke();
        return C1514n.f14137a;
    L15:
        ((l) this.f12478b).f16307a.setValue(new C1842j(((C1243c) r35).f12873a));
        return C1514n.f14137a;
    L17:
        float r05 = ((Number) r35).floatValue();
        w0 r24 = (w0) this.f12478b;
        float r33 = (r24.f16097a.f() + r05) + r24.f16101e;
        float r42 = AbstractC0984a.v(r33, 0.0f, r24.f16100d.f());
        if (r33 != r42) goto L20;
        boolean r34 = true;
    L21:
        C0461b0 r52 = r24.f16097a;
        float r43 = r42 - r52.f();
        int r6 = Math.round(r43);
        r52.g(r52.f() + r6);
        r24.f16101e = r43 - r6;
        if (r34 == true) goto L25;
        r05 = r43;
    L25:
        return Float.valueOf(r05);
    L20:
        r34 = false;
        goto L21
    L26:
        long r25 = ((C1243c) r35).f12873a;
        C1790A r06 = (C1790A) this.f12478b;
        if (r06.f15898y == false) goto L30;
        r06.f15899z.invoke();
    L30:
        return C1514n.f14137a;
    L31:
        C1181d r07 = (C1181d) r35;
        C1814u r26 = (C1814u) this.f12478b;
        if ((r07.b() * r26.f16087v) < 0.0f) goto L147;
        if (C1246f.c(r07.f12479a.e()) <= 0.0f) goto L147;
        if (Y0.e.a(r26.f16087v, 0.0f) == false) goto L38;
        float r36 = 1.0f;
    L39:
        float r53 = 2;
        float r37 = Math.min(r36, (float) Math.ceil(C1246f.c(r07.f12479a.e()) / r53));
        float r44 = r37 / r53;
        long r13 = I2.b.j(r44, r44);
        long r15 = AbstractC0552a.r(C1246f.d(r07.f12479a.e()) - r37, C1246f.b(r07.f12479a.e()) - r37);
        float r7 = r37 * r53;
        boolean r11 = false;
        if (r7 <= C1246f.c(r07.f12479a.e())) goto L42;
        boolean r54 = true;
    L43:
        K r62 = r26.f16089x.e(r07.f12479a.e(), r07.f12479a.getLayoutDirection(), r07);
        if ((r62 instanceof H) == false) goto L118;
        U r38 = r26.f16088w;
        H r63 = (H) r62;
        if (r54 == false) goto L49;
        return r07.a(new C1286n(5, r63, r38));
    L49:
        if ((r38 instanceof U) == false) goto L55;
        long r8 = r38.f13033a;
        if (Build.VERSION.SDK_INT < 29) goto L53;
        ColorFilter r10 = C1285m.f13058a.a(r8, 5);
    L54:
        C1284l r45 = new C1284l(r8, 5, r10);
        int r82 = 1;
    L56:
        C1281i r9 = r63.f12993a;
        C1244d r132 = r9.a();
        if (r26.f16086u != null) goto L59;
        r26.f16086u = new C1810p();
    L59:
        C1810p r102 = r26.f16086u;
        kotlin.jvm.internal.l.d(r102);
        C1281i r14 = r102.f16059d;
        C1281i r142 = r14;
        if (r14 != null) goto L62;
        C1281i r143 = M.h();
        r102.f16059d = r143;
        r142 = r143;
    L62:
        r142.c();
        f5.f.b(r142, r132);
        r142.b(r142, r9, 0);
        x r152 = new x();
        long r232 = I2.b.g((int) Math.ceil(r132.c()), (int) Math.ceil(r132.b()));
        C1810p r27 = r26.f16086u;
        kotlin.jvm.internal.l.d(r27);
        C1279g r55 = r27.f16056a;
        C1275c r64 = r27.f16057b;
        if (r55 == null) goto L65;
        E r103 = new E(r55.a());
    L66:
        if (r103 != null) goto L68;
        boolean r92 = false;
    L69:
        if (r92 == true) goto L81;
        if (r55 == null) goto L72;
        E r104 = new E(r55.a());
    L74:
        if ((r104 instanceof E) == true) goto L77;
    L75:
        boolean r93 = false;
    L80:
        if (r93 == true) goto L81;
    L82:
        if (r55 == null) goto L91;
        if (r64 == null) goto L91;
        float r94 = C1246f.d(r07.f12479a.e());
        Bitmap r105 = r55.f13048a;
        if (r94 > r105.getWidth()) goto L91;
        if (C1246f.b(r07.f12479a.e()) > r105.getHeight()) goto L91;
        if (r11 == false) goto L91;
    L90:
        C1275c r12 = r64;
        C1387b r65 = r27.f16058c;
        if (r65 != null) goto L95;
        r65 = new C1387b();
        r27.f16058c = r65;
    L95:
        C1387b r28 = r65;
        long r83 = I2.b.V(r232);
        k r66 = r07.f12479a.getLayoutDirection();
        C1386a r112 = r28.f13597a;
        Y0.b r106 = r112.f13593a;
        k r107 = r112.f13594b;
        r r108 = r112.f13595c;
        C1284l r272 = r45;
        C1279g r282 = r55;
        long r46 = r112.f13596d;
        r112.f13593a = r07;
        r112.f13594b = r66;
        r112.f13595c = r12;
        r112.f13596d = r83;
        r12.p();
        f5.f.k(r28, C1292u.f13066b, r83, 58);
        float r95 = -r132.f12875a;
        float r84 = -r132.f12876b;
        C1278f r67 = r28.f13598b;
        ((C.y) r67.f13045a).A(r95, r84);
        f5.f.i(r28, r63.f12993a, r38, 0.0f, new C1393h(r7, 0.0f, 0, 0, 30), 52);     // Catch: Throwable -> L111
        float r72 = 1;
        float r68 = (C1246f.d(r67.z()) + r72) / C1246f.d(r67.z());     // Catch: Throwable -> L111
        float r85 = (C1246f.b(r67.z()) + r72) / C1246f.b(r67.z());     // Catch: Throwable -> L111
        long r96 = r28.M();     // Catch: Throwable -> L111
        long r47 = r67.z();     // Catch: Throwable -> L111
        r67.o().p();     // Catch: Throwable -> L111
        C1278f r73 = r67;
        ((C.y) r73.f13045a).z(r68, r85, r96);     // Catch: Throwable -> L105
        f5.f.i(r28, r142, r38, 0.0f, null, 28);     // Catch: Throwable -> L105
        r73.o().m();     // Catch: Throwable -> L103
        r73.N(r47);     // Catch: Throwable -> L103
        ((C.y) r73.f13045a).A(-r95, -r84);
        r12.m();
        r112.f13593a = r106;
        r112.f13594b = r107;
        r112.f13595c = r108;
        r112.f13596d = r46;
        r282.f13048a.prepareToDraw();
        r152.f12981a = r282;
        return r07.a(new M0.m(r132, r152, r232, r272));
    L103:
        th = th;
    L104:
        float r69 = r84;
        float r39 = r95;
    L115:
        ((C.y) r73.f13045a).A(-r39, -r69);
        throw th;
    L105:
        th = move-exception;
        r69 = r84;
        r39 = r95;
        r73.o().m();     // Catch: Throwable -> L109
        r73.N(r47);     // Catch: Throwable -> L109
        throw th;     // Catch: Throwable -> L109
    L109:
        th = th;
    L111:
        th = th;
        r73 = r67;
    L113:
        th = th;
        r73 = r67;
        r69 = r84;
        r39 = r95;
    L91:
        r55 = M.f((int) (r232 >> 32), (int) (r232 & 4294967295L), r82);
        r27.f16056a = r55;
        r64 = M.a(r55);
        r27.f16057b = r64;
        goto L90
    L77:
        if (r82 != r104.f12988a) goto L75;
        r93 = true;
        goto L80
    L72:
        r104 = null;
    L81:
        r11 = true;
        goto L82
    L68:
        r92 = E.a(r103.f12988a, 0);
        goto L69
    L65:
        r103 = null;
        goto L66
    L53:
        r10 = new PorterDuffColorFilter(M.D(r8), M.G(5));
        goto L54
    L55:
        r82 = 0;
        r45 = null;
        goto L56
    L118:
        if ((r62 instanceof J) == false) goto L133;
        U r16 = r26.f16088w;
        C1245e r122 = ((J) r62).f12995a;
        if (A.D(r122) == false) goto L123;
        return r07.a(new C1813t(r54, r16, r122.f12883e, r44, r37, r13, r15, new C1393h(r37, 0.0f, 0, 0, 30)));
    L123:
        if (r26.f16086u != null) goto L125;
        r26.f16086u = new C1810p();
    L125:
        C1810p r29 = r26.f16086u;
        kotlin.jvm.internal.l.d(r29);
        C1281i r48 = r29.f16059d;
        C1281i r49 = r48;
        if (r48 != null) goto L128;
        C1281i r410 = M.h();
        r29.f16059d = r410;
        r49 = r410;
    L128:
        r49.c();
        f5.f.c(r49, r122);
        if (r54 == true) goto L239;
        L r210 = M.h();
        f5.f.c(r210, new C1245e(r37, r37, r122.b() - r37, r122.a() - r37, AbstractC1812s.d(r37, r122.f12883e), AbstractC1812s.d(r37, r122.f12884f), AbstractC1812s.d(r37, r122.g), AbstractC1812s.d(r37, r122.f12885h)));
        r49.b(r49, r210, 0);
    L239:
        return r07.a(new C1286n(6, r49, r16));
    L133:
        if ((r62 instanceof I) == false) goto L145;
        U r17 = r26.f16088w;
        if (r54 == false) goto L137;
        r13 = 0;
    L137:
        if (r54 == false) goto L139;
        r15 = r07.f12479a.e();
    L139:
        if (r54 == false) goto L142;
        AbstractC1390e r211 = C1392g.f13602a;
    L240:
        return r07.a(new v.r(r17, r13, r15, r211));
    L142:
        r211 = new C1393h(r37, 0.0f, 0, 0, 30);
        goto L240
    L145:
        throw new I0.f();
    L42:
        r54 = false;
        goto L43
    L38:
        float r310 = r26.f16087v;
        r36 = (float) Math.ceil(r07.b() * r310);
    L147:
        return r07.a(C1811q.f16061b);
    L148:
        C1764q r08 = (C1764q) r35;
        float r18 = r08.f15812b;
        float r212 = 0.0f;
        if (r18 >= 0.0f) goto L151;
        r18 = 0.0f;
    L151:
        float r311 = 1.0f;
        if (r18 <= 1.0f) goto L154;
        r18 = 1.0f;
    L154:
        float r411 = r08.f15813c;
        float r56 = -0.5f;
        if (r411 >= (-0.5f)) goto L157;
        r411 = -0.5f;
    L157:
        float r610 = 0.5f;
        if (r411 <= 0.5f) goto L160;
        r411 = 0.5f;
    L160:
        float r74 = r08.f15814d;
        if (r74 < (-0.5f)) goto L165;
        r56 = r74;
    L165:
        if (r56 > 0.5f) goto L168;
        r610 = r56;
    L168:
        float r09 = r08.f15811a;
        if (r09 < 0.0f) goto L173;
        r212 = r09;
    L173:
        if (r212 > 1.0f) goto L177;
        r311 = r212;
    L177:
        return new C1292u(C1292u.a(M.b(r18, r411, r610, r311, C1337d.f13347t), (AbstractC1336c) this.f12478b));
    L178:
        AbstractC1615C r010 = (AbstractC1615C) r35;
        C1625c r19 = (C1625c) this.f12478b;
        r19.g(r010);
        ?? r110 = r19.f15154i;
        if (r110 == 0) goto L182;
        r110.invoke(r010);
    L182:
        return C1514n.f14137a;
    L188:
        InterfaceC1389d r011 = (InterfaceC1389d) r35;
        C1485b r111 = (C1485b) this.f12478b;
        C1281i r312 = r111.f14000l;
        if (r111.f14002n == true) goto L191;
    L199:
        r111.f13994d.invoke(r011);
    L201:
        return C1514n.f14137a;
    L191:
        if (r111.f14010v == false) goto L199;
        if (r312 == null) goto L199;
        ?? r113 = r111.f13994d;
        C1278f r412 = r011.w();
        long r57 = r412.z();
        r412.o().p();
        ((C1278f) ((C.y) r412.f13045a).f877b).o().s(r312);     // Catch: Throwable -> L196
        r113.invoke(r011);     // Catch: Throwable -> L196
        f5.f.z(r412, r57);
    L196:
        th = move-exception;
        f5.f.z(r412, r57);
        throw th;
    L202:
        O r012 = (O) r35;
        T r114 = (T) this.f12478b;
        r012.d(r114.f13025s);
        r012.f(r114.f13026t);
        r012.a(r114.f13027u);
        r012.g(r114.f13028v);
        float r313 = r114.f13029w;
        if (r012.f13008m == r313) goto L206;
        r012.f13001a |= 2048;
        r012.f13008m = r313;
    L206:
        r012.k(r114.f13030x);
        r012.h(r114.f13031y);
        boolean r314 = r114.f13032z;
        if (r012.f13011p == r314) goto L210;
        r012.f13001a |= 16384;
        r012.f13011p = r314;
    L210:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L212;
        r012.f13001a |= 131072;
    L212:
        r012.c(r114.f13022A);
        r012.j(r114.f13023B);
        if (M.o(0) == true) goto L216;
        r012.f13001a |= 32768;
    L216:
        return C1514n.f14137a;
    L217:
        O r013 = (O) r35;
        ShadowGraphicsLayerElement r115 = (ShadowGraphicsLayerElement) this.f12478b;
        r115.getClass();
        r013.g(r013.f13013r.b() * AbstractC1840h.f16297d);
        r013.h(r115.f9053a);
        boolean r315 = r013.f13011p;
        boolean r413 = r115.f9054b;
        if (r315 == r413) goto L220;
        r013.f13001a |= 16384;
        r013.f13011p = r413;
    L220:
        r013.c(r115.f9055c);
        r013.j(r115.f9056d);
        return C1514n.f14137a;
    L222:
        D0.H r014 = (D0.H) r35;
        ((x0) this.f12478b).invoke(r014);
        r014.a();
        return C1514n.f14137a;
    L184:
        if (r35 != ((r.x) this.f12478b)) goto L187;
        return "(this)";
    L187:
        return String.valueOf(r35);
    }
}
