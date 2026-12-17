package C;

import A.C0011e;
import A.h0;
import A.x0;
import B.C0040i;
import B0.a0;
import S.C0459a0;
import S.C0461b0;
import a.AbstractC0552a;
import c0.AbstractC0782g;
import d4.AbstractC0984a;
import e0.C0991b;
import e0.C0996g;
import e0.C0997h;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p5.AbstractC1546l;
import p5.C1543i;
import p5.C1553s;
import s5.AbstractC1693g;
import v.AbstractC1818y;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class D extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0102d f697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f699c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0113o f700d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I5.g f701e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5.a f702f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0997h f703l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ y.m f704m;

    public D(C0102d r12, h0 r22, float r32, C0113o r42, I5.g r52, B5.a r6, C0997h r7, y.m r8, Q5.c r9) {
        this.f697a = r12;
        this.f698b = r22;
        this.f699c = r32;
        this.f700d = r42;
        this.f701e = r52;
        this.f702f = r6;
        this.f703l = r7;
        this.f704m = r8;
        super(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v41, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.ArrayList] */
    @Override // B5.e
    public final Object invoke(Object r58, Object r59) {
        D r12 = this;
        B.u r02 = (B.u) r58;
        long r42 = ((Y0.a) r59).f7344a;
        C0102d r15 = r12.f697a;
        r15.f747C.getValue();
        EnumC1865P r14 = EnumC1865P.f16472b;
        AbstractC1818y.b(r42, r14);
        Y0.k r22 = r02.f380b.getLayoutDirection();
        h0 r32 = r12.f698b;
        int r13 = r02.f380b.G(androidx.compose.foundation.layout.b.e(r32, r22));
        Y0.k r23 = r02.f380b.getLayoutDirection();
        Y0.k r122 = Y0.k.f7360a;
        if (r23 != r122) goto L5;
        float r24 = r32.b(r23);
    L6:
        int r25 = r02.f380b.G(r24);
        int r6 = r02.f380b.G(r32.f137b);
        a0 r11 = r02.f380b;
        int r7 = r11.G(r32.f139d) + r6;
        int r8 = r13 + r25;
        int r20 = r8 - r13;
        long r9 = AbstractC0552a.O(-r8, r42, -r7);
        r15.f765p = r02;
        int r19 = r11.G(r12.f699c);
        int r33 = Y0.a.h(r42) - r8;
        long r16 = D5.b.a(r13, r6);
        r12.f700d.getClass();
        if (r33 >= 0) goto L9;
        int r26 = 0;
    L10:
        Y0.k r592 = r122;
        long r21 = r9;
        r15.f775z = AbstractC0552a.l(r26, Y0.a.g(r9), 5);
        A r10 = (A) r12.f701e.invoke();
        y.m r62 = r12.f704m;
        AbstractC0782g r92 = c0.r.c();
        if (r92 == null) goto L13;
        int r242 = r33;
        B5.c r123 = r92.f();
    L14:
        AbstractC0782g r34 = c0.r.d(r92);
        int r142 = r15.j();     // Catch: Throwable -> L324
        a0 r262 = r11;
        G r112 = r15.f754c;
        int r132 = AbstractC1693g.z(r142, r10, r112.f726f);     // Catch: Throwable -> L324
        if (r142 == r132) goto L23;
        int r28 = r7;
        ((C0461b0) r112.f724d).g(r132);     // Catch: Throwable -> L324
        B.v r72 = (B.v) r112.g;     // Catch: Throwable -> L324
        int r29 = r132;
        if (r142 == r72.f384b) goto L22;
        r72.f384b = r142;     // Catch: Throwable -> L324
        int r143 = (r142 / 30) * 30;     // Catch: Throwable -> L324
        int r30 = r8;
        r72.f383a.setValue(AbstractC0984a.X(Math.max(r143 - 100, 0), r143 + 130));     // Catch: Throwable -> L324
    L24:
        r15.j();     // Catch: Throwable -> L324
        float r73 = ((C0459a0) r112.f725e).f();     // Catch: Throwable -> L324
        r15.l();     // Catch: Throwable -> L324
        r62.getClass();     // Catch: Throwable -> L324
        float r144 = 0;
        int r133 = r26 + r19;     // Catch: Throwable -> L324
        int r82 = D5.b.M(r144 - (r73 * r133));     // Catch: Throwable -> L324
        c0.r.g(r92, r34, r123);
        L3.c r35 = r15.f771v;
        boolean r63 = ((U.d) r35.f3528b).m();
        List r31 = C1553s.f14914a;
        B.x r74 = r15.f745A;
        if (r63 == false) goto L28;
    L30:
        ?? r64 = new ArrayList();
        U.d r36 = (U.d) r35.f3528b;
        if (r36.m() == true) goto L33;
        int r332 = r26;
        int r352 = r82;
        H5.g r93 = H5.g.f2838d;
    L66:
        int r27 = r74.f391a.size();
        int r83 = 0;
    L67:
        if (r83 >= r27) goto L77;
        B.w r37 = (B.w) r74.get(r83);
        int r38 = AbstractC1693g.z(r37.f387c.f(), r10, r37.f385a);
        int r124 = r93.f2831a;
        if (r38 > r93.f2832b) goto L72;
        if (r124 > r38) goto L72;
    L76:
        r83 = r83 + 1;
    L72:
        if (r38 < 0) goto L76;
        if (r38 >= r10.c()) goto L76;
        r64.add(Integer.valueOf(r38));
        goto L76
    L77:
        int r210 = r93.f2831a;
        int r39 = r93.f2832b;
        if (r210 > r39) goto L82;
    L79:
        r64.add(Integer.valueOf(r210));
        if (r210 == r39) goto L82;
        r210 = r210 + 1;
    L82:
        List r125 = r64;
    L83:
        int r113 = ((Number) r12.f702f.invoke()).intValue();
        int r84 = r332;
        int r75 = r242;
        C r94 = new C(r02, r42, r30, r28);
        if (r13 < 0) goto L323;
        if (r20 < 0) goto L321;
        if (r133 >= 0) goto L88;
        int r76 = 0;
    L89:
        y.m r65 = r12.f704m;
        if (r113 > 0) goto L93;
        E r310 = new E(r84, r19, r20, -r13, r75 + r20, r65, (B0.G) r94.invoke(Integer.valueOf(Y0.a.j(r21)), Integer.valueOf(Y0.a.i(r21)), C0101c.f794c));
        C0102d r102 = r15;
    L316:
        r102.h(r310, false);
        return r310;
    L93:
        int r43 = r13;
        long r18 = AbstractC0552a.l(r84, Y0.a.g(r21), 5);
        int r211 = r29;
    L94:
        if (r211 <= 0) goto L97;
        if (r352 <= 0) goto L97;
        r211 = r211 - 1;
        r352 = r352 - r76;
    L97:
        int r311 = r352 * (-1);
        if (r211 < r113) goto L100;
        r211 = r113 - 1;
        r311 = 0;
    L100:
        C1543i r52 = new C1543i();
        int r134 = -r43;
        if (r19 >= 0) goto L103;
        int r272 = r19;
        int r282 = r75;
    L104:
        int r152 = r134 + r272;
        int r312 = r311 + r152;
        int r382 = 0;
    L105:
        C0996g r273 = C0991b.f11153s;
        int r292 = r134;
        C0997h r135 = r12.f703l;
        if (r312 >= 0) goto L109;
        if (r211 <= 0) goto L109;
        int r353 = r211 - 1;
        B.u r212 = r02;
        int r17 = r312;
        B.u r392 = r02;
        C1543i r03 = r52;
        y.m r40 = r65;
        int r41 = r84;
        int r422 = r152;
        int r153 = r76;
        C0112n r213 = AbstractC1693g.B(r212, r353, r18, r10, r16, r14, r273, r135, r262.getLayoutDirection(), false, r41);
        r03.add(0, r213);
        r382 = Math.max(r382, r213.j);
        r312 = r17 + r153;
        r12 = this;
        r125 = r125;
        r52 = r03;
        r76 = r153;
        r10 = r10;
        r592 = r592;
        r134 = r292;
        r144 = r144;
        r211 = r353;
        r02 = r392;
        r65 = r40;
        r84 = r41;
        r152 = r422;
        r94 = r94;
        r113 = r113;
        r43 = r43;
        r262 = r262;
        r21 = r21;
    L109:
        Y0.k r232 = r592;
        B.u r393 = r02;
        int r110 = r312;
        int r47 = r43;
        C1543i r04 = r52;
        y.m r402 = r65;
        int r412 = r84;
        C r45 = r94;
        int r46 = r113;
        List r593 = r125;
        int r423 = r152;
        long r432 = r21;
        a0 r222 = r262;
        int r313 = r382;
        int r154 = r76;
        A r214 = r10;
        float r293 = r144;
        int r145 = r423;
        if (r110 >= r145) goto L112;
        r110 = r145;
    L112:
        int r111 = r110 - r145;
        int r322 = r282 + r20;
        if (r322 >= 0) goto L115;
        int r126 = 0;
    L116:
        int r44 = -r111;
        int r77 = r211;
        boolean r53 = false;
        int r66 = 0;
    L118:
        if (r66 >= r04.f14912c) goto L122;
        if (r44 >= r126) goto L120;
        r77 = r77 + 1;
        r44 = r44 + r154;
        r66 = r66 + 1;
        goto L118
    L120:
        r04.e(r66);
        r53 = true;
        goto L118
    L122:
        int r354 = r111;
        int r114 = r211;
        int r383 = r313;
        int r115 = r44;
        boolean r362 = r53;
        int r103 = r77;
        int r95 = r46;
    L123:
        if (r103 >= r95) goto L140;
        if (r115 < r126) goto L130;
        if (r115 <= 0) goto L130;
        if (r04.isEmpty() == true) goto L130;
        C1543i r146 = r04;
        int r424 = r114;
        int r05 = r95;
        int r116 = r103;
        C0997h r372 = r135;
        int r48 = r154;
        int r136 = r282;
        int r54 = r383;
        int r155 = r115;
    L141:
        if (r155 >= r136) goto L150;
        int r314 = r136 - r155;
        r155 = r155 + r314;
        int r384 = r54;
        int r127 = r354 - r314;
        int r117 = r47;
    L143:
        if (r127 >= r117) goto L146;
        if (r424 <= 0) goto L146;
        r424 = r424 - 1;
        int r51 = r384;
        int r385 = r117;
        int r283 = r116;
        C1543i r118 = r146;
        C0112n r215 = AbstractC1693g.B(r393, r424, r18, r214, r16, r14, r273, r372, r222.getLayoutDirection(), false, r412);
        r118.add(0, r215);
        r127 = r127 + r48;
        r146 = r118;
        r116 = r283;
        r117 = r385;
        r136 = r136;
        r384 = Math.max(r51, r215.j);
    L146:
        int r284 = r116;
        r354 = r127;
        int r462 = r136;
        C1543i r119 = r146;
        r54 = r384;
        int r386 = r117;
        if (r354 >= 0) goto L149;
        int r137 = r54;
        r155 = r155 + r354;
        int r128 = r424;
        int r67 = 0;
    L151:
        if (r67 < 0) goto L319;
        int r147 = -r67;
        C0112n r216 = (C0112n) r119.first();
        if (r386 > 0) goto L157;
        if (r19 < 0) goto L157;
        C0112n r104 = r216;
        int r274 = r67;
        int r1110 = r48;
    L167:
        B r522 = r9;
        int r302 = r137;
        C0112n r138 = r104;
        int r532 = r1110;
        B r96 = new B(r393, r18, r214, r16, r372, r412, 1);
        int r315 = Math.max(0, r128);
        int r129 = r128 - 1;
        if (r315 > r129) goto L175;
        int r217 = r129;
        List r1210 = null;
    L170:
        if (r1210 != null) goto L172;
        r1210 = new ArrayList();
    L172:
        B r55 = r522;
        r1210.add(r55.invoke(Integer.valueOf(r217)));
        if (r217 == r315) goto L176;
        r217 = r217 - 1;
        r522 = r55;
    L176:
        int r218 = r593.size();
        int r68 = 0;
    L177:
        if (r68 >= r218) goto L184;
        List r105 = r593;
        int r49 = ((Number) r105.get(r68)).intValue();
        if (r49 >= r315) goto L183;
        if (r1210 != null) goto L182;
        r1210 = new ArrayList();
    L182:
        r1210.add(r55.invoke(Integer.valueOf(r49)));
    L183:
        r68 = r68 + 1;
        r593 = r105;
        goto L177
    L184:
        List r106 = r593;
        if (r1210 != null) goto L187;
        r1210 = r31;
    L187:
        int r219 = r1210.size();
        int r97 = r302;
        int r69 = 0;
    L188:
        if (r69 >= r219) goto L190;
        r97 = Math.max(r97, ((C0112n) r1210.get(r69)).j);
        r69 = r69 + 1;
        goto L188
    L190:
        int r78 = ((C0112n) r119.last()).f834a;
        B r552 = r8;
        int r303 = r97;
        List r594 = r106;
        B r85 = new B(r393, r18, r214, r16, r372, r412, 0);
        int r316 = Math.min(r78, r05 - 1);
        int r79 = r78 + 1;
        if (r79 > r316) goto L198;
        List r220 = null;
    L193:
        if (r220 != null) goto L195;
        r220 = new ArrayList();
    L195:
        B r56 = r552;
        r220.add(r56.invoke(Integer.valueOf(r79)));
        if (r79 == r316) goto L199;
        r79 = r79 + 1;
        r552 = r56;
    L199:
        int r410 = r594.size();
        int r610 = 0;
    L200:
        if (r610 >= r410) goto L208;
        List r710 = r594;
        int r86 = ((Number) r710.get(r610)).intValue();
        if ((r316 + 1) > r86) goto L207;
        if (r86 >= r05) goto L207;
        if (r220 != null) goto L206;
        r220 = new ArrayList();
    L206:
        r220.add(r56.invoke(Integer.valueOf(r86)));
    L207:
        r610 = r610 + 1;
        r594 = r710;
        goto L200
    L208:
        if (r220 != null) goto L210;
        List r87 = r31;
    L211:
        int r221 = r87.size();
        int r98 = r303;
        int r611 = 0;
    L212:
        if (r611 >= r221) goto L215;
        r98 = Math.max(r98, ((C0112n) r87.get(r611)).j);
        r611 = r611 + 1;
        goto L212
    L215:
        if (kotlin.jvm.internal.l.c(r138, r119.first()) == true) goto L217;
    L221:
        long r223 = r432;
        boolean r107 = false;
    L222:
        int r1111 = AbstractC0552a.C(r155, r223);
        int r99 = AbstractC0552a.B(r98, r223);
        int r711 = r462;
        if (r155 >= Math.min(r1111, r711)) goto L225;
        boolean r612 = true;
    L226:
        if (r612 == false) goto L228;
        if (r147 == 0) goto L228;
        throw new IllegalStateException(f5.f.q(r147, "non-zero pagesScrollOffset=").toString());
    L228:
        int r224 = r147;
        ArrayList r57 = new ArrayList(r87.size() + (r1210.size() + r119.c()));
        if (r612 == true) goto L234;
        int r192 = r19;
        int r148 = r711;
        C0112n r252 = r138;
        ArrayList r139 = r57;
        int r317 = r1210.size();
        int r411 = r224;
        int r613 = 0;
    L255:
        if (r613 >= r317) goto L257;
        C0112n r510 = (C0112n) r1210.get(r613);
        r411 = r411 - r133;
        r510.b(r411, r1111, r99);
        r139.add(r510);
        r613 = r613 + 1;
        goto L255
    L257:
        int r318 = r119.c();
        int r614 = 0;
    L258:
        if (r614 >= r318) goto L260;
        C0112n r413 = (C0112n) r119.get(r614);
        r413.b(r224, r1111, r99);
        r139.add(r413);
        r224 = r224 + r133;
        r614 = r614 + 1;
        goto L258
    L260:
        int r319 = r87.size();
        int r615 = 0;
    L261:
        if (r615 >= r319) goto L263;
        C0112n r414 = (C0112n) r87.get(r615);
        r414.b(r224, r1111, r99);
        r139.add(r414);
        r224 = r224 + r133;
        r615 = r615 + 1;
    L263:
        if (r107 == false) goto L265;
        ArrayList r225 = r139;
    L274:
        if (r1210.isEmpty() == false) goto L276;
        List r320 = r31;
    L283:
        if (r87.isEmpty() == false) goto L285;
        List r415 = r31;
    L292:
        if (r225.isEmpty() == false) goto L294;
        boolean r712 = true;
        Object r1211 = null;
    L303:
        C0112n r120 = (C0112n) r1211;
        r402.getClass();
        if (r120 == null) goto L306;
        int r616 = r120.f843l;
        int r511 = r532;
    L307:
        if (r511 != 0) goto L309;
        float r512 = 0.0f;
    L310:
        r102 = r15;
        B0.G r294 = (B0.G) r45.invoke(Integer.valueOf(r1111), Integer.valueOf(r99), new x0(2, r139, r102.f746B));
        if (r284 < r05) goto L315;
        if (r155 > r148) goto L315;
        r712 = false;
    L315:
        r310 = new E(r225, r412, r192, r20, r292, r322, r252, r120, r512, r274, r712, r402, r294, r362, r320, r415);
        goto L316
    L309:
        r512 = AbstractC0984a.v((0 - r616) / r511, -0.5f, 0.5f);
        goto L310
    L306:
        r511 = r532;
        r616 = 0;
        goto L307
    L294:
        Object r513 = r225.get(0);
        int r121 = ((C0112n) r513).f843l;
        r402.getClass();
        float r130 = -Math.abs(r121 - r293);
        int r617 = AbstractC1546l.d0(r225);
        r712 = true;
        if (1 > r617) goto L302;
        int r1212 = 1;
    L297:
        Object r88 = r225.get(r1212);
        float r108 = -Math.abs(((C0112n) r88).f843l - r293);
        if (Float.compare(r130, r108) >= 0) goto L300;
        r513 = r88;
        r130 = r108;
    L300:
        if (r1212 == r617) goto L302;
        r1212 = r1212 + 1;
    L302:
        r1211 = r513;
        goto L303
    L285:
        r415 = new ArrayList(r139.size());
        int r514 = r139.size();
        int r618 = 0;
    L286:
        if (r618 >= r514) goto L292;
        Object r713 = r139.get(r618);
        if (((C0112n) r713).f834a <= ((C0112n) r119.last()).f834a) goto L290;
        r415.add(r713);
    L290:
        r618 = r618 + 1;
        goto L286
    L276:
        r320 = new ArrayList(r139.size());
        int r416 = r139.size();
        int r619 = 0;
    L277:
        if (r619 >= r416) goto L283;
        Object r515 = r139.get(r619);
        if (((C0112n) r515).f834a >= ((C0112n) r119.first()).f834a) goto L281;
        r320.add(r515);
    L281:
        r619 = r619 + 1;
        goto L277
    L265:
        r225 = new ArrayList(r139.size());
        int r321 = r139.size();
        int r620 = 0;
    L266:
        if (r620 >= r321) goto L274;
        Object r417 = r139.get(r620);
        C0112n r516 = (C0112n) r417;
        if (r516.f834a < ((C0112n) r119.first()).f834a) goto L272;
        if (r516.f834a > ((C0112n) r119.last()).f834a) goto L272;
        r225.add(r417);
    L272:
        r620 = r620 + 1;
        goto L266
    L234:
        if (r1210.isEmpty() == false) goto L253;
        if (r87.isEmpty() == false) goto L253;
        int r621 = r119.c();
        int[] r418 = new int[r621];
        int r226 = 0;
    L238:
        if (r226 >= r621) goto L240;
        r418[r226] = r412;
        r226 = r226 + 1;
        goto L238
    L240:
        int[] r323 = new int[r621];
        int r227 = 0;
    L241:
        if (r227 >= r621) goto L243;
        r323[r227] = 0;
        r227 = r227 + 1;
        goto L241
    L243:
        r252 = r138;
        C0011e r324 = new C0011e(r222.c0(r19), false, null);
        r139 = r57;
        r192 = r19;
        r148 = r711;
        r324.b(r393, r1111, r418, r232, r323);
        H5.g r228 = new H5.g(0, r621 - 1, 1);
        int r325 = r228.f2832b;
        int r229 = r228.f2833c;
        if (r229 <= 0) goto L246;
        if (r325 < 0) goto L246;
    L248:
        int r622 = 0;
    L249:
        int r419 = r323[r622];
        C0112n r517 = (C0112n) r119.get(r622);
        r517.b(r419, r1111, r99);
        r139.add(r517);
        if (r622 == r325) goto L263;
        r622 = r622 + r229;
    L246:
        if (r229 >= 0) goto L263;
        if (r325 > 0) goto L263;
    L253:
        throw new IllegalArgumentException("No extra pages");
    L225:
        r612 = false;
        goto L226
    L217:
        if (r1210.isEmpty() == false) goto L221;
        if (r87.isEmpty() == false) goto L221;
        r107 = true;
        r223 = r432;
        goto L222
    L210:
        r87 = r220;
        goto L211
    L198:
        r56 = r552;
        r220 = null;
        goto L199
    L175:
        r55 = r522;
        r1210 = null;
    L157:
        int r326 = r119.f14912c;
        int r420 = r67;
        int r623 = 0;
    L158:
        if (r623 >= r326) goto L165;
        if (r420 == 0) goto L165;
        r1110 = r48;
        if (r1110 > r420) goto L166;
        if (r623 == AbstractC1546l.d0(r119)) goto L166;
        r420 = r420 - r1110;
        r623 = r623 + 1;
        r216 = (C0112n) r119.get(r623);
        r48 = r1110;
    L166:
        r104 = r216;
        r274 = r420;
    L165:
        r1110 = r48;
        goto L166
    L319:
        throw new IllegalArgumentException("invalid currentFirstPageScrollOffset");
    L149:
        r137 = r54;
        r67 = r354;
        r128 = r424;
        goto L151
    L150:
        r284 = r116;
        r462 = r136;
        r119 = r146;
        r386 = r47;
    L130:
        int r425 = r114;
        int r131 = r383;
        C1543i r387 = r04;
        int r06 = r95;
        int r140 = r103;
        int r482 = r154;
        int r156 = r115;
        int r492 = r126;
        C0997h r373 = r135;
        int r50 = r145;
        C0112n r230 = AbstractC1693g.B(r393, r103, r18, r214, r16, r14, r273, r135, r222.getLayoutDirection(), false, r412);
        int r1112 = r06 - 1;
        if (r140 != r1112) goto L133;
        int r327 = r412;
    L134:
        int r328 = r327 + r156;
        if (r328 > r50) goto L138;
        if (r140 == r1112) goto L138;
        int r109 = r140 + 1;
        r354 = r354 - r482;
        C1543i r149 = r387;
        r383 = r131;
        r362 = true;
    L139:
        r95 = r06;
        r115 = r328;
        r04 = r149;
        r154 = r482;
        r126 = r492;
        r145 = r50;
        r135 = r373;
        int r562 = r109;
        r103 = r140 + 1;
        r114 = r562;
    L138:
        int r421 = Math.max(r131, r230.j);
        r149 = r387;
        r149.addLast(r230);
        r383 = r421;
        r109 = r425;
        goto L139
    L133:
        r327 = r482;
        goto L134
    L140:
        r146 = r04;
        r424 = r114;
        r05 = r95;
        r116 = r103;
        r372 = r135;
        r48 = r154;
        r54 = r383;
        r155 = r115;
        r136 = r282;
        goto L141
    L115:
        r126 = r322;
        goto L116
    L103:
        r282 = r75;
        r272 = 0;
        goto L104
    L88:
        r76 = r133;
        goto L89
    L321:
        throw new IllegalArgumentException("negative afterContentPadding");
    L323:
        throw new IllegalArgumentException("negative beforeContentPadding");
    L33:
        if (r36.l() == true) goto L64;
        Object[] r1113 = r36.f6954a;
        r332 = r26;
        int r231 = ((C0040i) r1113[0]).f344a;
        int r233 = r36.f6956c;
        r352 = r82;
        if (r233 <= 0) goto L44;
        int r89 = r231;
        int r342 = 0;
    L37:
        Object[] r374 = r1113;
        int r1114 = ((C0040i) r1113[r342]).f344a;
        if (r1114 >= r89) goto L40;
        r89 = r1114;
    L40:
        int r1115 = r342 + 1;
        if (r1115 >= r233) goto L42;
        r342 = r1115;
        r1113 = r374;
        goto L37
    L42:
        int r234 = r89;
    L45:
        if (r234 < 0) goto L62;
        if (r36.l() == true) goto L60;
        Object[] r810 = r36.f6954a;
        int r1213 = ((C0040i) r810[0]).f345b;
        int r329 = r36.f6956c;
        if (r329 <= 0) goto L58;
        int r1214 = 0;
        int r1116 = r1213;
    L51:
        Object[] r363 = r810;
        int r811 = ((C0040i) r810[r1214]).f345b;
        if (r811 <= r1116) goto L54;
        r1116 = r811;
    L54:
        r1214 = r1214 + 1;
        if (r1214 >= r329) goto L56;
        r810 = r363;
        goto L51
    L56:
        r1213 = r1116;
    L58:
        r93 = new H5.g(r234, Math.min(r1213, r10.c() - 1), 1);
        goto L66
    L60:
        throw new NoSuchElementException("MutableVector is empty.");
    L62:
        throw new IllegalArgumentException("negative minIndex");
    L44:
        r234 = r231;
        goto L45
    L64:
        throw new NoSuchElementException("MutableVector is empty.");
    L28:
        if (r74.f391a.isEmpty() == false) goto L30;
        r332 = r26;
        r352 = r82;
        r125 = r31;
        goto L83
    L22:
        r30 = r8;
        goto L24
    L23:
        r28 = r7;
        r30 = r8;
        r29 = r132;
    L324:
        th = move-exception;
        c0.r.g(r92, r34, r123);
        throw th;
    L13:
        r242 = r33;
        r123 = null;
        goto L14
    L9:
        r26 = r33;
        goto L10
    L5:
        r24 = r32.a(r23);
        goto L6
    }
}
