package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.AbstractC0028w;
import A.C0024s;
import A.C0027v;
import A.C0029x;
import D0.C0126h;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.foundation.layout.FillElement;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0996g;
import e0.C0997h;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.Iterator;
import java.util.Locale;
import l0.C1292u;
import o5.C1514n;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class L2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0622r0 f7880a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f7881b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f7882c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.a f7883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f7884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5.c f7885f;

    public L2(C0622r0 r12, B5.a r22, boolean r32, B5.a r42, String r52, B5.c r6) {
        this.f7880a = r12;
        this.f7881b = r22;
        this.f7882c = r32;
        this.f7883d = r42;
        this.f7884e = r52;
        this.f7885f = r6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B5.f
    public final Object invoke(Object r52, Object r53, Object r54) {
        C0024s r12 = (C0024s) r52;
        C0488p r122 = (C0488p) r53;
        int r22 = ((Number) r54).intValue();
        kotlin.jvm.internal.l.g(r12, "$this$BoxWithConstraints");
        if ((r22 & 6) != 0) goto L10;
        if (r122.f(r12) == false) goto L7;
        int r32 = 4;
    L8:
        r22 = r22 | r32;
        goto L10
    L7:
        r32 = 2;
    L10:
        if ((r22 & 19) != 18) goto L16;
        if (r122.z() == false) goto L16;
        r122.N();
    L123:
        return C1514n.f14137a;
    L16:
        if (Float.compare(r12.a(), 360) >= 0) goto L18;
        Object[] r23 = true;
    L19:
        C1003n r42 = C1003n.f11167a;
        InterfaceC1006q r13 = androidx.compose.foundation.layout.b.j(androidx.compose.foundation.layout.c.o(r42, 0.0f, 620, 1).e(androidx.compose.foundation.layout.c.f8992c), AbstractC0590j.d(r12.b()), 0.0f, 2);
        A.T r24 = AbstractC0014h.f133c;
        C0996g r33 = C0991b.f11152r;
        C0027v r25 = AbstractC0025t.a(r24, r33, r122, 0);
        int r9 = r122.f6496P;
        InterfaceC0473h0 r10 = r122.m();
        InterfaceC1006q r14 = AbstractC0990a.d(r122, r13);
        InterfaceC0129k.g.getClass();
        B5.a r15 = C0128j.f1283b;
        r122.W();
        if (r122.f6495O == false) goto L22;
        r122.l(r15);
    L23:
        C0126h r142 = C0128j.f1287f;
        C0464d.T(r142, r122, r25);
        C0126h r26 = C0128j.f1286e;
        C0464d.T(r26, r122, r10);
        C0126h r11 = C0128j.g;
        if (r122.f6495O == false) goto L26;
    L27:
        f5.f.w(r9, r122, r9, r11);
    L28:
        C0126h r55 = C0128j.f1285d;
        C0464d.T(r55, r122, r14);
        C0029x r16 = C0029x.f217a;
        if (r23 == false) goto L31;
        float r92 = 4;
    L32:
        AbstractC0005b.b(r122, androidx.compose.foundation.layout.c.d(r42, r92));
        FillElement r93 = androidx.compose.foundation.layout.c.f8990a;
        C0997h r102 = C0991b.f11150p;
        float r7 = 8;
        A.n0 r8 = A.l0.b(AbstractC0014h.g(r7), r102, r122, 54);
        int r6 = r122.f6496P;
        InterfaceC0473h0 r132 = r122.m();
        InterfaceC1006q r94 = AbstractC0990a.d(r122, r93);
        r122.W();
        if (r122.f6495O == false) goto L35;
        r122.l(r15);
    L36:
        C0464d.T(r142, r122, r8);
        C0464d.T(r26, r122, r132);
        if (r122.f6495O == false) goto L39;
    L40:
        f5.f.w(r6, r122, r6, r11);
    L41:
        C0464d.T(r55, r122, r94);
        r122.T(-1277794447);
        if (this.f7882c == false) goto L44;
        X0.g(D5.b.u(), "Back", this.f7883d, r122, 48);
    L44:
        r122.p(false);
        C0622r0 r133 = this.f7880a;
        C0997h r34 = r102;
        float r522 = r7;
        P.r1.b(r133.f8535d, AbstractC0028w.x(1.0f), X0.f8100b, K2.h.B(20), R0.k.f6249l, 0, null, K2.h.B(24), 2, false, 2, 0, null, r122, 200064, 3126, 119760);
        C0488p r82 = r122;
        int r62 = 1;
        r82.p(true);
        C1003n r72 = r42;
        AbstractC0005b.b(r82, androidx.compose.foundation.layout.c.d(r72, 16));
        boolean r56 = false;
        InterfaceC1006q r17 = K0.k.a(w3.b.e(AbstractC0028w.y(r16, r72, 1.0f), w3.b.d(r82)), false, E.a.f1696a);
        C0996g r152 = r33;
        C0027v r27 = AbstractC0025t.a(AbstractC0014h.g(r522), r152, r82, 6);
        int r35 = r82.f6496P;
        InterfaceC0473h0 r95 = r82.m();
        InterfaceC1006q r18 = AbstractC0990a.d(r82, r17);
        r82.W();
        if (r82.f6495O == false) goto L48;
        r82.l(r15);
    L49:
        C0464d.T(r142, r82, r27);
        C0464d.T(r26, r82, r95);
        if (r82.f6495O == true) goto L55;
        if (kotlin.jvm.internal.l.c(r82.I(), Integer.valueOf(r35)) == false) goto L55;
    L56:
        C0464d.T(r55, r82, r18);
        r82.T(-1277770179);
        Iterator r19 = W2.f8096a.iterator();
    L58:
        if (r19.hasNext() == false) goto L116;
        C0622r0 r28 = (C0622r0) r19.next();
        boolean r143 = r28.f8532a.equals(this.f7884e);
        InterfaceC1006q r36 = androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.f8990a, 56, Float.NaN);
        F.d r96 = X0.g;
        InterfaceC1006q r37 = AbstractC0984a.n(r36, r96);
        if (r143 == false) goto L62;
        long r103 = X0.f8103e;
    L63:
        InterfaceC1006q r38 = androidx.compose.foundation.a.b(r37, r103, l0.M.f12997a);
        float r104 = r62;
        if (r143 == false) goto L66;
        long r112 = X0.f8099a;
    L67:
        InterfaceC1006q r39 = AbstractC1812s.b(r38, r104, r112, r96);
        K0.g r97 = new K0.g(3);
        r82.T(-121829095);
        Object r105 = this.f7885f;
        boolean r113 = r82.f(r105) | r82.f(r28);
        Object r123 = r82.I();
        if (r113 == false) goto L70;
    L71:
        r123 = new C0603m0(6, r105, r28);
        r82.c0(r123);
    L72:
        r82.p(r56);
        float r124 = r522;
        InterfaceC1006q r310 = androidx.compose.foundation.layout.b.i(androidx.compose.foundation.selection.c.b(r39, r143, r97, (B5.a) r123), 12, r124);
        float r106 = 10;
        C0996g r392 = r152;
        C0997h r134 = r34;
        A.n0 r114 = A.l0.b(AbstractC0014h.g(r106), r134, r82, 54);
        int r43 = r82.f6496P;
        InterfaceC0473h0 r63 = r82.m();
        InterfaceC1006q r311 = AbstractC0990a.d(r82, r310);
        InterfaceC0129k.g.getClass();
        B5.a r153 = C0128j.f1283b;
        r82.W();
        if (r82.f6495O == false) goto L75;
        r82.l(r153);
    L76:
        C0126h r98 = C0128j.f1287f;
        C0464d.T(r98, r82, r114);
        C0126h r115 = C0128j.f1286e;
        C0464d.T(r115, r82, r63);
        C0126h r64 = C0128j.g;
        if (r82.f6495O == true) goto L81;
        Iterator r532 = r19;
        if (kotlin.jvm.internal.l.c(r82.I(), Integer.valueOf(r43)) == false) goto L82;
    L83:
        C0126h r110 = C0128j.f1285d;
        C0464d.T(r110, r82, r311);
        InterfaceC1006q r312 = androidx.compose.foundation.layout.c.i(r72, 36);
        if (r143 == false) goto L86;
        long r44 = X0.f8099a;
    L87:
        InterfaceC1006q r313 = androidx.compose.foundation.a.b(r312, r44, F.e.a(r106));
        B0.F r45 = AbstractC0019m.e(C0991b.f11144e, false);
        int r107 = r82.f6496P;
        InterfaceC0473h0 r57 = r82.m();
        InterfaceC1006q r314 = AbstractC0990a.d(r82, r313);
        r82.W();
        C1003n r40 = r72;
        if (r82.f6495O == false) goto L90;
        r82.l(r153);
    L91:
        C0464d.T(r98, r82, r45);
        C0464d.T(r115, r82, r57);
        if (r82.f6495O == false) goto L94;
    L95:
        f5.f.w(r107, r82, r107, r64);
    L96:
        C0464d.T(r110, r82, r314);
        String r46 = r28.f8532a.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(r46, "toUpperCase(...)");
        if (r143 == false) goto L100;
        long r162 = C1292u.f13067c;
    L99:
        long r242 = r162;
        long r262 = K2.h.B(12);
        R0.k r282 = R0.k.f6248f;
        C0488p r523 = r82;
        P.r1.b(r46, null, r242, r262, r282, 0, null, 0, 0, false, 0, 0, null, r523, 199680, 0, 131026);
        r523.p(true);
        InterfaceC1006q r29 = AbstractC0028w.x(1.0f);
        C0027v r315 = AbstractC0025t.a(AbstractC0014h.f133c, r392, r523, 0);
        int r65 = r523.f6496P;
        InterfaceC0473h0 r73 = r523.m();
        InterfaceC1006q r210 = AbstractC0990a.d(r523, r29);
        r523.W();
        if (r523.f6495O == false) goto L105;
        r523.l(r153);
    L106:
        C0464d.T(r98, r523, r315);
        C0464d.T(r115, r523, r73);
        if (r523.f6495O == false) goto L109;
    L110:
        f5.f.w(r65, r523, r65, r64);
    L111:
        C0464d.T(r110, r523, r210);
        long r243 = X0.f8100b;
        String r144 = r28.f8534c;
        P.r1.b(r144, null, r243, 0, r282, 0, null, 0, 0, false, 0, 0, null, r523, 196992, 0, 131034);
        r523.T(609847892);
        String r111 = r28.f8533b;
        if (r144.equals(r111) == true) goto L114;
        boolean r99 = false;
        X0.a(r111, null, r523, 0, 2);
    L115:
        r523.p(r99);
        r523.p(true);
        P.C0.a(r143, androidx.compose.foundation.layout.c.i(r40, 24), false, null, r523, 432);
        r523.p(true);
        r62 = 1;
        r56 = r99;
        r82 = r523;
        r72 = r40;
        r152 = r392;
        r34 = r134;
        r522 = r124;
        r19 = r532;
        goto L58
    L114:
        r99 = false;
        goto L115
    L109:
        if (kotlin.jvm.internal.l.c(r523.I(), Integer.valueOf(r65)) == true) goto L111;
    L105:
        r523.f0();
        goto L106
    L100:
        r162 = X0.f8099a;
        goto L99
    L94:
        if (kotlin.jvm.internal.l.c(r82.I(), Integer.valueOf(r107)) == true) goto L96;
    L90:
        r82.f0();
        goto L91
    L86:
        r44 = X0.f8103e;
    L82:
        f5.f.w(r43, r82, r43, r64);
        goto L83
    L81:
        r532 = r19;
        goto L82
    L75:
        r82.f0();
        goto L76
    L70:
        if (r123 != C0480l.f6456a) goto L72;
    L66:
        r112 = C1292u.f13067c;
        goto L67
    L62:
        r103 = C1292u.f13067c;
        goto L63
    L116:
        boolean r116 = r62;
        C0488p r108 = r82;
        r108.p(r56);
        r108.p(r116);
        FillElement r211 = androidx.compose.foundation.layout.c.f8990a;
        if (r23 == false) goto L120;
        int r316 = 4;
    L121:
        X0.f(r133.f8536e, androidx.compose.foundation.layout.b.j(r211, 0.0f, r316, r116 ? 1 : 0), null, false, this.f7881b, r108, 0, 12);
        r108.p(r116);
        goto L123
    L120:
        r316 = 14;
    L55:
        f5.f.w(r35, r82, r35, r11);
        goto L56
    L48:
        r82.f0();
        goto L49
    L39:
        if (kotlin.jvm.internal.l.c(r122.I(), Integer.valueOf(r6)) == true) goto L41;
    L35:
        r122.f0();
        goto L36
    L31:
        r92 = 22;
        goto L32
    L26:
        if (kotlin.jvm.internal.l.c(r122.I(), Integer.valueOf(r9)) == true) goto L28;
    L22:
        r122.f0();
        goto L23
    L18:
        r23 = false;
        goto L19
    }
}
