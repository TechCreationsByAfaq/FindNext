package Q;

import A.h0;
import B0.C0067q;
import B0.E;
import B0.O;
import B3.C0098x;
import E0.C0173b0;
import G.C0227a;
import M0.C0327f;
import P.AbstractC0428q0;
import P.M;
import P.n1;
import P.w1;
import P.x1;
import S.C0464d;
import S.C0467e0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.Q;
import S.Q0;
import S.X;
import S0.J;
import a.AbstractC0552a;
import e0.C1003n;
import e0.InterfaceC1006q;
import i0.C1180c;
import k0.C1246f;
import l0.C1292u;
import m0.AbstractC1336c;
import t.C1701c;
import u.AbstractC1751d;
import u.InterfaceC1743B;
import u.N;
import u.c0;
import u.f0;
import u.j0;
import u.k0;
import u.l0;
import u.m0;
import u.n0;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final long f5727a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final float f5728b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public static final float f5729c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f5730d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public static final float f5731e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public static final float f5732f = 0.0f;
    public static final float g = 0.0f;

    /* renamed from: h, reason: collision with root package name */
    public static final float f5733h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    public static final InterfaceC1006q f5734i = null;

    static {
        f5727a = AbstractC0552a.k(0, 0, 0, 0);
        float r02 = 16;
        f5728b = r02;
        f5729c = 12;
        f5730d = 4;
        f5731e = 2;
        f5732f = 24;
        g = r02;
        f5733h = r02;
        float r12 = 48;
        f5734i = androidx.compose.foundation.layout.c.a(C1003n.f11167a, r12, r12);
    }

    public static final void a(String r48, B5.e r49, C0098x r50, a0.a r51, a0.a r52, a0.a r53, a0.a r54, boolean r55, boolean r56, z.j r57, h0 r58, n1 r59, a0.a r60, C0488p r61, int r62, int r63) {
        C1701c r22 = C1701c.f15475a;
        u r32 = u.f5735a;
        r61.U(1514469103);
        if ((r62 & 6) == 0) goto L5;
        int r33 = r62;
    L11:
        int r19 = 16;
        if ((r62 & 48) == 0) goto L14;
    L18:
        int r222 = 128;
        if ((r62 & 384) != 0) goto L26;
        if (r61.h(r49) == false) goto L23;
        int r31 = 256;
    L24:
        r33 = r33 | r31;
        goto L26
    L23:
        r31 = 128;
    L26:
        int r312 = 1024;
        if ((r62 & 3072) != 0) goto L34;
        if (r61.f(r50) == false) goto L31;
        int r332 = 2048;
    L32:
        r33 = r33 | r332;
        goto L34
    L31:
        r332 = 1024;
    L34:
        int r34 = 8192;
        if ((r62 & 24576) == 0) goto L37;
    L41:
        int r37 = 65536;
        if ((r62 & 196608) == 0) goto L44;
    L48:
        int r40 = 524288;
        if ((r62 & 1572864) == 0) goto L51;
    L55:
        int r43 = 4194304;
        if ((r62 & 12582912) != 0) goto L63;
        if (r61.h(null) == false) goto L60;
        int r42 = 8388608;
    L61:
        r33 = r33 | r42;
        goto L63
    L60:
        r42 = 4194304;
    L63:
        if ((r62 & 100663296) != 0) goto L70;
        if (r61.h(r54) == false) goto L67;
        int r422 = 67108864;
    L68:
        r33 = r33 | r422;
        goto L70
    L67:
        r422 = 33554432;
    L70:
        if ((r62 & 805306368) != 0) goto L77;
        if (r61.h(null) == false) goto L74;
        int r423 = 536870912;
    L75:
        r33 = r33 | r423;
        goto L77
    L74:
        r423 = 268435456;
    L77:
        if ((r63 & 6) == 0) goto L79;
        int r20 = r63;
    L86:
        if ((r63 & 48) != 0) goto L92;
        if (r61.g(r55) == false) goto L90;
        r19 = 32;
    L90:
        r20 = r20 | r19;
    L92:
        if ((r63 & 384) != 0) goto L98;
        if (r61.g(r56) == false) goto L96;
        r222 = 256;
    L96:
        r20 = r20 | r222;
    L98:
        if ((r63 & 3072) != 0) goto L104;
        if (r61.g(false) == false) goto L102;
        r312 = 2048;
    L102:
        r20 = r20 | r312;
    L104:
        if ((r63 & 24576) != 0) goto L110;
        if (r61.f(r57) == false) goto L108;
        r34 = 16384;
    L108:
        r20 = r20 | r34;
    L110:
        if ((196608 & r63) != 0) goto L116;
        if (r61.f(r58) == false) goto L114;
        r37 = 131072;
    L114:
        r20 = r20 | r37;
    L116:
        if ((r63 & 1572864) != 0) goto L122;
        if (r61.f(r59) == false) goto L120;
        r40 = 1048576;
    L120:
        r20 = r20 | r40;
    L122:
        if ((r63 & 12582912) == 0) goto L124;
    L127:
        int r30 = r20;
        if ((306783379 & r33) != 306783378) goto L136;
        if ((r30 & 4793491) != 4793490) goto L136;
        if (r61.z() == false) goto L136;
        r61.N();
    L345:
        C0481l0 r15 = r61.s();
        if (r15 == null) goto L349;
        r15.f6460d = new p(r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r62, r63);
        return;
    L349:
        return;
    L136:
        if ((r33 & 112) != 32) goto L138;
        boolean r23 = true;
    L139:
        int r313 = r33;
        if ((r33 & 7168) != 2048) goto L142;
        boolean r35 = true;
    L143:
        boolean r24 = r23 | r35;
        Object r36 = r61.I();
        Q r44 = C0480l.f6456a;
        if (r24 == true) goto L146;
        if (r36 == r44) goto L146;
    L147:
        String r510 = ((J) r36).f6654a.f3739a;
        boolean r333 = ((Boolean) w3.b.a(r57, r61, (r30 >> 12) & 14).getValue()).booleanValue();
        if (r333 == false) goto L151;
        f r25 = f.f5676a;
    L154:
        if (r56 == true) goto L156;
        String r342 = r510;
        long r511 = r59.f5342z;
    L160:
        w1 r38 = (w1) r61.k(x1.f5513a);
        M0.J r12 = r38.j;
        long r8 = r12.b();
        long r122 = C1292u.g;
        boolean r82 = C1292u.c(r8, r122);
        M0.J r9 = r38.f5497l;
        if (r82 == false) goto L165;
        if (C1292u.c(r9.b(), r122) == true) goto L165;
    L168:
        boolean r83 = true;
    L170:
        long r123 = r9.b();
        if (r83 == true) goto L173;
    L176:
        long r14 = r12.b();
        if (r83 == true) goto L179;
    L182:
        if (r51 == null) goto L184;
        boolean r39 = true;
    L185:
        int r16 = k0.f15785a;
        long r352 = r123;
        Object r124 = r61.I();
        if (r124 != r44) goto L188;
        r124 = new f0(new N(r25));
        r61.c0(r124);
    L188:
        f0 r125 = (f0) r124;
        r125.a(r25, r61, 48);
        Object r26 = r61.I();
        if (r26 != r44) goto L191;
        r26 = new j0(r125, 1);
        r61.c0(r26);
    L191:
        C0464d.c(r125, (B5.c) r26, r61);
        m0 r27 = n0.f15798a;
        f r13 = (f) r125.c();
        long r372 = r14;
        r61.T(-2036730335);
        int r132 = r13.ordinal();
        if (r132 != 0) goto L194;
    L197:
        float r133 = 1.0f;
    L202:
        r61.p(false);
        Float r17 = Float.valueOf(r133);
        C0467e0 r134 = r125.f15741b;
        f r142 = (f) r134.getValue();
        r61.T(-2036730335);
        int r143 = r142.ordinal();
        if (r143 != 0) goto L205;
    L208:
        float r144 = 1.0f;
    L213:
        r61.p(false);
        Float r18 = Float.valueOf(r144);
        r125.d();
        r61.T(1276209157);
        l0 r192 = AbstractC1751d.o(150, 6, null);
        r61.p(false);
        c0 r145 = k0.a(r125, r17, r18, r192, r27, r61, 196608);
        r r152 = r.f5725a;
        f r162 = (f) r125.c();
        r61.T(1435837472);
        int r02 = r162.ordinal();
        if (r02 != 0) goto L216;
    L225:
        float r03 = 1.0f;
    L226:
        r61.p(false);
        Float r172 = Float.valueOf(r03);
        f r04 = (f) r134.getValue();
        r61.T(1435837472);
        int r05 = r04.ordinal();
        if (r05 != 0) goto L229;
    L238:
        float r06 = 1.0f;
    L239:
        r61.p(false);
        boolean r242 = r83;
        c0 r07 = k0.a(r125, r172, Float.valueOf(r06), (InterfaceC1743B) r152.invoke(r125.d(), r61, 0), r27, r61, 196608);
        f r84 = (f) r125.c();
        r61.T(1128033978);
        int r85 = r84.ordinal();
        if (r85 != 0) goto L242;
    L245:
        float r86 = 1.0f;
    L251:
        r61.p(false);
        Float r173 = Float.valueOf(r86);
        f r87 = (f) r134.getValue();
        r61.T(1128033978);
        int r88 = r87.ordinal();
        if (r88 != 0) goto L254;
    L257:
        boolean r310 = false;
        float r402 = 1.0f;
    L262:
        r61.p(r310);
        Float r182 = Float.valueOf(r402);
        r125.d();
        r61.T(-1868044898);
        l0 r193 = AbstractC1751d.o(150, 6, null);
        r61.p(r310);
        c0 r11 = k0.a(r125, r173, r182, r193, r27, r61, 196608);
        f r28 = (f) r134.getValue();
        r61.T(-107432127);
        int[] r89 = s.f5726a;
        if (r89[r28.ordinal()] != 1) goto L266;
        long r153 = r352;
    L267:
        r61.p(false);
        AbstractC1336c r29 = C1292u.f(r153);
        boolean r154 = r61.f(r29);
        Object r311 = r61.I();
        if (r154 == true) goto L272;
        if (r311 == r44) goto L272;
        C1701c r155 = r22;
    L273:
        m0 r202 = (m0) r311;
        f r210 = (f) r125.c();
        r61.T(-107432127);
        if (r89[r210.ordinal()] != 1) goto L277;
        c0 r232 = r11;
        long r211 = r352;
    L278:
        r61.p(false);
        C1292u r112 = new C1292u(r211);
        f r212 = (f) r134.getValue();
        r61.T(-107432127);
        if (r89[r212.ordinal()] != 1) goto L282;
        long r213 = r352;
    L283:
        r61.p(false);
        C1292u r810 = new C1292u(r213);
        r125.d();
        r61.T(1528582156);
        l0 r194 = AbstractC1751d.o(150, 6, null);
        r61.p(false);
        c0 r08 = k0.a(r125, r112, r810, r194, r202, r61, 196608);
        f r214 = (f) r134.getValue();
        r61.T(1023351670);
        r61.p(false);
        AbstractC1336c r314 = C1292u.f(r511);
        boolean r811 = r61.f(r314);
        Object r113 = r61.I();
        if (r811 == true) goto L286;
        if (r113 == r44) goto L286;
    L287:
        m0 r203 = (m0) r113;
        f r315 = (f) r125.c();
        r61.T(1023351670);
        r61.p(false);
        C1292u r812 = new C1292u(r511);
        f r114 = (f) r134.getValue();
        r61.T(1023351670);
        r61.p(false);
        C1292u r215 = new C1292u(r511);
        r125.d();
        r61.T(-543659263);
        l0 r195 = AbstractC1751d.o(150, 6, null);
        r61.p(false);
        c0 r813 = k0.a(r125, r812, r215, r195, r203, r61, 196608);
        float r115 = ((Number) r145.f15711m.getValue()).floatValue();
        r61.T(-156998101);
        if (r51 != null) goto L290;
        n1 r10 = r59;
        Q r156 = r44;
        boolean r09 = false;
        C0488p r146 = r61;
        String r163 = r342;
        int r135 = 1;
        a0.a r183 = null;
    L291:
        r146.p(r09);
        if (r56 == true) goto L295;
        long r216 = r10.f5308D;
    L294:
        long r45 = r216;
        Object r010 = r61.I();
        Q r814 = Q.f6396f;
        if (r010 != r156) goto L301;
        c0 r316 = r07;
        r010 = C0464d.F(new o(r316, 0), r814);
        r146.c0(r010);
    L302:
        Q0 r011 = (Q0) r010;
        r146.T(-156965270);
        if (r52 != null) goto L305;
    L309:
        boolean r012 = false;
        a0.a r174 = null;
    L310:
        r146.p(r012);
        if (r56 == true) goto L314;
        long r217 = r10.L;
    L313:
        long r46 = r217;
        Object r013 = r61.I();
        if (r013 != r156) goto L320;
        c0 r317 = r232;
        r013 = C0464d.F(new o(r317, r135), r814);
        r146.c0(r013);
    L321:
        Q0 r014 = (Q0) r013;
        r146.T(-156940524);
        if (r54 != null) goto L324;
    L326:
        boolean r015 = false;
        a0.a r21 = null;
    L327:
        r146.p(r015);
        r146.T(-156921964);
        r146.p(r015);
        if (r56 == true) goto L330;
        long r016 = r10.f5334r;
    L333:
        r146.T(-156902962);
        if (r53 != null) goto L336;
        boolean r017 = false;
        a0.a r196 = null;
    L337:
        r146.p(r017);
        r146.T(-156893937);
        r146.p(r017);
        r146.T(-156884470);
        r146.p(r017);
        r146.T(-567018607);
        Object r018 = r61.I();
        if (r018 != r156) goto L340;
        r018 = C0464d.M(new C1246f(0), r814);
        r146.c0(r018);
    L340:
        X r019 = (X) r018;
        a0.a r262 = a0.f.b(157291737, new C0173b0(r019, r58, r60, 6), r146);
        boolean r110 = r146.c(r115);
        Object r47 = r61.I();
        if (r110 == true) goto L343;
        if (r47 == r156) goto L343;
    L344:
        AbstractC0428q0.b(r49, r174, r183, r196, null, r21, null, r55, r115, (B5.c) r47, r262, null, r58, r61, (((r313 >> 3) & 112) | 6) | ((r30 << 21) & 234881024), ((r30 >> 6) & 7168) | 48);
        r146.p(false);
    L343:
        r47 = new j(r115, r019);
        r146.c0(r47);
        goto L344
    L336:
        r196 = a0.f.b(-130107406, new C0227a(r53, r135, r016), r146);
        r017 = false;
        goto L337
    L330:
        if (r333 == false) goto L332;
        r016 = r10.f5332p;
        goto L333
    L332:
        r016 = r10.f5333q;
        goto L333
    L324:
        if (((Boolean) r014.getValue()).booleanValue() == false) goto L326;
        r21 = a0.f.b(274398694, new n(r317, r46, r12, r54), r146);
        r015 = false;
        goto L327
    L320:
        r317 = r232;
        goto L321
    L314:
        if (r333 == false) goto L316;
        r217 = r10.f5314J;
        goto L313
    L316:
        r217 = r10.f5315K;
        goto L313
    L305:
        if (r163.length() != 0) goto L309;
        if (((Boolean) r011.getValue()).booleanValue() == false) goto L309;
        r174 = a0.f.b(-660524084, new m(r316, r45, r12, r52), r146);
        r012 = false;
        goto L310
    L301:
        r316 = r07;
        goto L302
    L295:
        if (r333 == false) goto L297;
        r216 = r10.f5306B;
        goto L294
    L297:
        r216 = r10.f5307C;
        goto L294
    L290:
        r156 = r44;
        r163 = r342;
        r146 = r61;
        r10 = r59;
        r135 = 1;
        r183 = a0.f.b(-1236585568, new k(r12, r9, r115, r813, r51, r242, r08), r146);
        r09 = false;
    L286:
        r113 = new m0(r155, new C1180c(r314, 6));
        r61.c0(r113);
        goto L287
    L282:
        r213 = r372;
        goto L283
    L277:
        r232 = r11;
        r211 = r372;
    L272:
        r155 = r22;
        m0 r218 = new m0(r155, new C1180c(r29, 6));
        r61.c0(r218);
        r311 = r218;
        goto L273
    L266:
        r153 = r372;
        goto L267
    L254:
        if (r88 != 1) goto L256;
        if (r39 == false) goto L257;
        r310 = false;
        r402 = 0.0f;
        goto L262
    L256:
        if (r88 == 2) goto L257;
        throw new I0.f();
    L242:
        if (r85 != 1) goto L244;
        if (r39 == false) goto L245;
        r86 = 0.0f;
        goto L251
    L244:
        if (r85 == 2) goto L245;
        throw new I0.f();
    L229:
        if (r05 != 1) goto L231;
        if (r39 == false) goto L238;
    L232:
        r06 = 0.0f;
        goto L239
    L231:
        if (r05 == 2) goto L232;
        throw new I0.f();
    L216:
        if (r02 != 1) goto L218;
        if (r39 == false) goto L225;
    L219:
        r03 = 0.0f;
        goto L226
    L218:
        if (r02 == 2) goto L219;
        throw new I0.f();
    L205:
        if (r143 != 1) goto L207;
        r144 = 0.0f;
        goto L213
    L207:
        if (r143 == 2) goto L208;
        throw new I0.f();
    L194:
        if (r132 != 1) goto L196;
        r133 = 0.0f;
        goto L202
    L196:
        if (r132 == 2) goto L197;
        throw new I0.f();
    L184:
        r39 = false;
        goto L185
    L179:
        if (r14 != 16) goto L182;
        r14 = r511;
        goto L182
    L173:
        if (r123 != 16) goto L176;
        r123 = r511;
    L165:
        if (C1292u.c(r12.b(), r122) == false) goto L167;
    L169:
        r83 = false;
        goto L170
    L167:
        if (C1292u.c(r9.b(), r122) == false) goto L169;
    L156:
        r342 = r510;
        if (r333 == false) goto L159;
        r511 = r59.f5340x;
        goto L160
    L159:
        r511 = r59.f5341y;
        goto L160
    L151:
        if (r510.length() != 0) goto L153;
        r25 = f.f5677b;
        goto L154
    L153:
        r25 = f.f5678c;
    L146:
        C0327f r219 = new C0327f(6, r48, null);
        r50.getClass();
        r36 = new J(r219, S0.u.f6701a);
        r61.c0(r36);
        goto L147
    L142:
        r35 = false;
        goto L143
    L138:
        r23 = false;
        goto L139
    L124:
        if (r61.h(r60) == false) goto L126;
        r43 = 8388608;
    L126:
        r20 = r20 | r43;
        goto L127
    L79:
        if (r61.h(null) == false) goto L81;
        int r204 = 4;
    L82:
        r20 = r63 | r204;
        goto L86
    L81:
        r204 = 2;
        goto L82
    L51:
        if (r61.h(r53) == false) goto L53;
        int r392 = 1048576;
    L54:
        r33 = r33 | r392;
        goto L55
    L53:
        r392 = 524288;
        goto L54
    L44:
        if (r61.h(r52) == false) goto L46;
        int r362 = 131072;
    L47:
        r33 = r33 | r362;
        goto L48
    L46:
        r362 = 65536;
        goto L47
    L37:
        if (r61.h(r51) == false) goto L39;
        int r220 = 16384;
    L40:
        r33 = r33 | r220;
        goto L41
    L39:
        r220 = 8192;
        goto L40
    L14:
        if (r61.f(r48) == false) goto L16;
        int r2110 = 32;
    L17:
        r33 = r33 | r2110;
        goto L18
    L16:
        r2110 = 16;
        goto L17
    L5:
        if (r61.f(r32) == false) goto L7;
        int r318 = 4;
    L8:
        r33 = r318 | r62;
        goto L11
    L7:
        r318 = 2;
        goto L8
    }

    public static final void b(long r8, M0.J r10, B5.e r11, C0488p r12, int r13) {
        r12.U(1208685580);
        if ((r13 & 6) == 0) goto L5;
        int r02 = r13;
    L11:
        if ((r13 & 48) != 0) goto L18;
        if (r12.f(r10) == false) goto L15;
        int r14 = 32;
    L16:
        r02 = r02 | r14;
        goto L18
    L15:
        r14 = 16;
    L18:
        if ((r13 & 384) != 0) goto L25;
        if (r12.h(r11) == false) goto L22;
        int r15 = 256;
    L23:
        r02 = r02 | r15;
        goto L25
    L22:
        r15 = 128;
    L25:
        if ((r02 & 147) == 146) goto L27;
    L30:
        c.a(r8, r10, r11, r12, r02 & 1022);
    L31:
        C0481l0 r122 = r12.s();
        if (r122 == null) goto L35;
        r122.f6460d = new i(r8, r10, r11, r13, 1);
        return;
    L35:
        return;
    L27:
        if (r12.z() == false) goto L30;
        r12.N();
        goto L31
    L5:
        if (r12.e(r8) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r13;
        goto L11
    L7:
        r03 = 2;
        goto L8
    }

    public static final void c(long r32, B5.e r52, C0488p r6, int r7) {
        r6.U(660142980);
        if ((r7 & 6) == 0) goto L5;
        int r02 = r7;
    L11:
        if ((r7 & 48) != 0) goto L18;
        if (r6.h(r52) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r02 & 19) == 18) goto L20;
    L23:
        C0464d.a(M.f4922a.a(new C1292u(r32)), r52, r6, (r02 & 112) | 8);
    L24:
        C0481l0 r62 = r6.s();
        if (r62 == null) goto L28;
        r62.f6460d = new q(r32, r52, r7);
        return;
    L28:
        return;
    L20:
        if (r6.z() == false) goto L23;
        r6.N();
        goto L24
    L5:
        if (r6.e(r32) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r7;
        goto L11
    L7:
        r03 = 2;
        goto L8
    }

    public static final Object d(E r22) {
        Object r23 = r22.j();
        if ((r23 instanceof C0067q) == false) goto L5;
        C0067q r24 = (C0067q) r23;
    L6:
        if (r24 != null) goto L8;
        return null;
    L8:
        return r24.f474s;
    L5:
        r24 = null;
        goto L6
    }

    public static final int e(O r02) {
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.f424b;
    }

    public static final int f(O r02) {
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.f423a;
    }
}
