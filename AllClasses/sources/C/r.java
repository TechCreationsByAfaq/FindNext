package C;

import A.C0029x;
import G.r0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.C0500w;
import S.Q0;
import S.X;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import e0.InterfaceC1006q;
import k0.C1243c;
import o5.C1514n;
import u.C1750c;
import u.C1760m;
import v.V;
import v.W;
import v.Y;
import v.x0;
import w.C1833a;
import w.C1839g;
import x.C1859J;
import x.C1888k0;
import x.C1902s;
import x.EnumC1865P;
import x0.C1927p;
import y0.C1955c;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f850a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f851b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f852c;

    public /* synthetic */ r(int r12, Object r22, Object r32) {
        this.f850a = r12;
        this.f851b = r22;
        this.f852c = r32;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r11, Object r12, Object r13) {
        switch(this.f850a) {
            case 0: goto L85;
            case 1: goto L69;
            case 2: goto L53;
            case 3: goto L36;
            case 4: goto L29;
            case 5: goto L17;
            default: goto L4;
        };
    L4:
        C1927p r112 = (C1927p) r11;
        C1927p r122 = (C1927p) r12;
        long r02 = ((C1243c) r13).f12873a;
        C1888k0 r132 = (C1888k0) this.f851b;
        if (((Boolean) r132.f16590v.invoke(r112)).booleanValue() == false) goto L16;
        if (r132.f16578A == false) goto L9;
    L12:
        x0.a((C1955c) this.f852c, r112);
        long r113 = C1243c.h(r122.f16750c, r02);
        N5.c r133 = r132.f16593y;
        if (r133 == null) goto L16;
        r133.g(new C1902s(r113));
        goto L16
    L9:
        if (r132.f16593y != null) goto L11;
        r132.f16593y = I2.b.b(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, 6, null);
    L11:
        r132.f16578A = true;
        L5.F.x(r132.i0(), null, new C1859J(r132, null), 3);
    L16:
        return C1514n.f14137a;
    L17:
        C0029x r114 = (C0029x) r11;
        C0488p r123 = (C0488p) r12;
        if ((((Number) r13).intValue() & 17) == 16) goto L20;
    L23:
        Object r115 = r123.I();
        if (r115 != C0480l.f6456a) goto L26;
        r115 = new C1839g();
        r123.c0(r115);
    L26:
        C1839g r116 = (C1839g) r115;
        r116.f16293a.clear();
        ((A.x0) this.f851b).invoke(r116);
        r116.a((C1833a) this.f852c, r123, 0);
    L28:
        return C1514n.f14137a;
    L20:
        if (r123.z() == false) goto L23;
        r123.N();
        goto L28
    L29:
        InterfaceC1006q r117 = (InterfaceC1006q) r11;
        C0488p r124 = (C0488p) r12;
        ((Number) r13).intValue();
        r124.T(-353972293);
        W r118 = ((V) this.f851b).b((z.j) this.f852c, r124);
        boolean r134 = r124.f(r118);
        Object r03 = r124.I();
        if (r134 == false) goto L32;
    L33:
        r03 = new Y(r118);
        r124.c0(r03);
    L34:
        Y r04 = (Y) r03;
        r124.p(false);
        return r04;
    L32:
        if (r03 != C0480l.f6456a) goto L34;
    L36:
        M0.B r119 = (M0.B) r11;
        int r125 = ((Number) r12).intValue();
        int r135 = ((Number) r13).intValue();
        R0.o r14 = r119.f3678f;
        R0.k r22 = r119.f3675c;
        if (r22 != null) goto L39;
        r22 = R0.k.f6245c;
    L39:
        R0.i r32 = r119.f3676d;
        if (r32 == null) goto L42;
        int r33 = r32.f6242a;
    L43:
        R0.j r1110 = r119.f3677e;
        if (r1110 == null) goto L46;
        int r1111 = r1110.f6243a;
    L47:
        U0.d r42 = ((U0.c) this.f852c).f6969a;
        R0.q r1112 = ((R0.e) r42.f6974e).b(r14, r22, r33, r1111);
        if ((r1112 instanceof R0.q) == true) goto L50;
        B.O r15 = new B.O(r1112, r42.f6979o);
        r42.f6979o = r15;
        Object r1113 = r15.f320d;
        kotlin.jvm.internal.l.e(r1113, "null cannot be cast to non-null type android.graphics.Typeface");
        Typeface r1114 = (Typeface) r1113;
    L51:
        ((Spannable) this.f851b).setSpan(new P0.b(r1114, 1), r125, r135, 33);
        return C1514n.f14137a;
    L50:
        Object r1115 = r1112.f6260a;
        kotlin.jvm.internal.l.e(r1115, "null cannot be cast to non-null type android.graphics.Typeface");
        r1114 = (Typeface) r1115;
        goto L51
    L46:
        r1111 = 1;
        goto L47
    L42:
        r33 = 0;
        goto L43
    L53:
        InterfaceC1006q r1116 = (InterfaceC1006q) r11;
        C0488p r126 = (C0488p) r12;
        ((Number) r13).intValue();
        r126.T(759876635);
        Object r1117 = r126.I();
        S.Q r136 = C0480l.f6456a;
        if (r1117 != r136) goto L56;
        r1117 = C0464d.E((B5.a) this.f851b);
        r126.c0(r1117);
    L56:
        Q0 r1118 = (Q0) r1117;
        Object r05 = r126.I();
        if (r05 != r136) goto L59;
        r05 = new C1750c(new C1243c(((C1243c) r1118.getValue()).f12873a), K.G.f3177b, new C1243c(K.G.f3178c), 8);
        r126.c0(r05);
    L59:
        C1750c r06 = (C1750c) r05;
        C1514n r16 = C1514n.f14137a;
        boolean r23 = r126.h(r06);
        Object r34 = r126.I();
        if (r23 == true) goto L62;
        if (r34 == r136) goto L62;
    L63:
        C0464d.f((B5.e) r34, r126, r16);
        C1760m r1119 = r06.f15698c;
        boolean r07 = r126.f(r1119);
        Object r17 = r126.I();
        if (r07 == true) goto L66;
        if (r17 == r136) goto L66;
    L67:
        InterfaceC1006q r1120 = (InterfaceC1006q) ((B5.c) this.f852c).invoke((B5.a) r17);
        r126.p(false);
        return r1120;
    L66:
        r17 = new K.C(r1119, 0);
        r126.c0(r17);
    L62:
        r34 = new K.F(r1118, r06, null);
        r126.c0(r34);
        goto L63
    L69:
        InterfaceC1006q r1121 = (InterfaceC1006q) r11;
        C0488p r127 = (C0488p) r12;
        ((Number) r13).intValue();
        r127.T(-102778667);
        Object r1122 = r127.I();
        S.Q r137 = C0480l.f6456a;
        if (r1122 != r137) goto L72;
        C0500w r08 = new C0500w(C0464d.A(r127));
        r127.c0(r08);
        r1122 = r08;
    L72:
        Q5.c r18 = ((C0500w) r1122).f6594a;
        Object r1123 = r127.I();
        if (r1123 != r137) goto L75;
        r1123 = C0464d.M(null, S.Q.f6396f);
        r127.c0(r1123);
    L75:
        X r24 = (X) r1123;
        X r43 = C0464d.P((B5.c) this.f851b, r127);
        z.j r1124 = (z.j) this.f852c;
        boolean r09 = r127.f(r1124);
        Object r35 = r127.I();
        if (r09 == true) goto L78;
        if (r35 == r137) goto L78;
    L79:
        C0464d.c(r1124, (B5.c) r35, r127);
        boolean r010 = (r127.h(r18) | r127.f(r1124)) | r127.f(r43);
        Object r36 = r127.I();
        if (r010 == true) goto L82;
        if (r36 == r137) goto L82;
    L83:
        SuspendPointerInputElement r138 = new SuspendPointerInputElement(r1124, null, (B5.e) r36, 6);
        r127.p(false);
        return r138;
    L82:
        r0 r139 = new r0(r18, r24, (z.j) this.f852c, r43, null);
        r127.c0(r139);
        r36 = r139;
    L78:
        r35 = new A.x0(13, r24, r1124);
        r127.c0(r35);
        goto L79
    L85:
        float r1125 = ((Number) r11).floatValue();
        float r128 = ((Number) r12).floatValue();
        float r1310 = ((Number) r13).floatValue();
        C0102d r011 = (C0102d) this.f851b;
        char r37 = 0;
        if (r011.k().f709e != EnumC1865P.f16471a) goto L89;
        boolean r19 = w3.b.c(r011);
    L95:
        int r25 = r011.k().f706b;
        if (r25 != 0) goto L98;
        float r6 = 0.0f;
    L99:
        float r26 = r6 - ((int) r6);
        if (Math.abs(r1125) >= r011.f765p.t(y.l.f17032a)) goto L103;
    L106:
        if (r37 == 0) goto L108;
        if (r37 != 1) goto L120;
    L119:
        r128 = r1310;
    L124:
        return Float.valueOf(r128);
    L120:
        if (r37 == 2) goto L124;
        r128 = 0.0f;
        goto L124
    L108:
        if (Math.abs(r26) <= 0.5f) goto L112;
        if (r19 == false) goto L124;
    L112:
        if (Math.abs(r6) < Math.abs(Math.min(r011.f765p.t(S.f783a), r011.m() / 2.0f) / r011.m())) goto L116;
        if (r19 == false) goto L119;
    L116:
        if (Math.abs(r128) >= Math.abs(r1310)) goto L119;
    L103:
        if (r1125 <= 0.0f) goto L105;
        r37 = 1;
        goto L106
    L105:
        r37 = 2;
        goto L106
    L98:
        r6 = w3.b.b(r011) / r25;
        goto L99
    L89:
        if (((Y0.k) this.f852c) != Y0.k.f7360a) goto L92;
        r19 = w3.b.c(r011);
        goto L95
    L92:
        if (w3.b.c(r011) == true) goto L94;
        r19 = true;
        goto L95
    L94:
        r19 = false;
        goto L95
    }
}
