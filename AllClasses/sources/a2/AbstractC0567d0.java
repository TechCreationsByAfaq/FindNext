package a2;

import A.AbstractC0019m;
import B3.C0093s;
import B3.C0095u;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import Q2.C0457l;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import a.AbstractC0552a;
import android.graphics.Bitmap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import h4.AbstractC1143b;
import h4.C1142a;
import i4.C1209a;
import i4.C1210b;
import j4.C1232b;
import j4.EnumC1231a;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import k4.AbstractC1268b;
import k4.C1267a;
import l0.C1278f;
import l0.C1279g;
import t3.C1714b;
import t3.C1718f;
import t5.EnumC1740a;
import u.AbstractC1756i;
import u5.AbstractC1783c;

/* renamed from: a2.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0567d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final K5.e f8225a = null;

    static {
        f8225a = new K5.e("[A-Za-z0-9]{20}");
    }

    public static final void a(String r43, C0488p r44, int r45) {
        String r02 = r43;
        C0488p r7 = r44;
        int r8 = r45;
        char r12 = 2;
        int r13 = 1;
        kotlin.jvm.internal.l.g(r02, "code");
        r7.U(-1270174114);
        if (r7.f(r02) == false) goto L5;
        int r14 = 4;
    L6:
        int r142 = r14 | r8;
        if ((r142 & 3) == 2) goto L9;
    L12:
        r7.T(196858283);
        if ((r142 & 14) != 4) goto L15;
        boolean r143 = true;
    L16:
        Object r15 = r44.I();
        if (r143 == true) goto L21;
        if (r15 == C0480l.f6456a) goto L21;
    L513:
        C1279g r16 = (C1279g) r15;
        r7.p(false);
        C1003n r03 = C1003n.f11167a;
        InterfaceC1006q r22 = androidx.compose.foundation.layout.b.j(androidx.compose.foundation.layout.c.f8990a, 0.0f, 12, 1);
        B0.F r32 = AbstractC0019m.e(C0991b.f11144e, false);
        int r42 = r7.f6496P;
        InterfaceC0473h0 r52 = r44.m();
        InterfaceC1006q r23 = AbstractC0990a.d(r7, r22);
        InterfaceC0129k.g.getClass();
        C0127i r6 = C0128j.f1283b;
        r44.W();
        if (r7.f6495O == false) goto L516;
        r7.l(r6);
    L517:
        C0464d.T(C0128j.f1287f, r7, r32);
        C0464d.T(C0128j.f1286e, r7, r52);
        C0126h r33 = C0128j.g;
        if (r7.f6495O == false) goto L520;
    L521:
        f5.f.w(r42, r7, r42, r33);
    L522:
        C0464d.T(C0128j.f1285d, r7, r23);
        v.U.b(r16, "Family circle invite QR code", androidx.compose.foundation.layout.c.i(r03, 184), r44, 432, 248);
        r7.p(true);
    L523:
        C0481l0 r04 = r44.s();
        if (r04 == null) goto L675;
        r04.f6460d = new K5.n(r43, r45, 3);
        return;
    L675:
        return;
    L520:
        if (kotlin.jvm.internal.l.c(r44.I(), Integer.valueOf(r42)) == true) goto L522;
    L516:
        r44.f0();
    L21:
        if (r43.isEmpty() == true) goto L548;
        Charset r144 = AbstractC1268b.f12961b;
        EnumC1231a r152 = EnumC1231a.f12791e;
        Charset r53 = AbstractC1143b.f12240b;
        if (r53 != null) goto L25;
    L44:
        int r24 = 0;
        boolean r34 = false;
        boolean r46 = false;
    L46:
        if (r24 >= r43.length()) goto L59;
        char r54 = r02.charAt(r24);
        if (r54 >= '0') goto L50;
    L52:
        if (r54 >= '`') goto L54;
        int r35 = AbstractC1268b.f12960a[r54];
    L55:
        if (r35 == (-1)) goto L58;
        r34 = true;
    L57:
        r24 = r24 + 1;
    L58:
        EnumC1231a r25 = r152;
    L63:
        C1142a r36 = new C1142a();
        r36.b(r25.f12795b, 4);
        C1142a r47 = new C1142a();
        int r55 = r25.ordinal();
        if (r55 == 1) goto L119;
        if (r55 == 2) goto L99;
        if (r55 != 4) goto L68;
        byte[] r17 = r02.getBytes(r144);
        int r56 = r17.length;
        int r62 = 0;
    L97:
        if (r62 >= r56) goto L129;
        r47.b(r17[r62], 8);
        r62 = r62 + 1;
    L129:
        int r18 = (r25.a(C1232b.a(1)) + r36.f12238b) + r47.f12238b;
        int r57 = 1;
    L131:
        if (r57 > 40) goto L546;
        C1232b r9 = C1232b.a(r57);
        if (AbstractC1268b.a(r18, r9, r13) == true) goto L134;
        r57 = r57 + 1;
        r02 = r02;
        r8 = r8;
        r13 = r13;
        r12 = r12;
        goto L131
    L134:
        int r58 = (r25.a(r9) + r36.f12238b) + r47.f12238b;
        int r19 = r13;
        int r92 = 40;
    L135:
        if (r19 > r92) goto L543;
        C1232b r93 = C1232b.a(r19);
        if (AbstractC1268b.a(r58, r93, r13) == true) goto L138;
        r19 = r19 + 1;
        r92 = 40;
        r02 = r02;
        r8 = r8;
        r13 = r13;
        r12 = r12;
        goto L135
    L138:
        C1142a r110 = new C1142a();
        int r59 = r36.f12238b;
        r110.d(r59);
        int r63 = 0;
    L139:
        if (r63 >= r59) goto L141;
        r110.a(r36.f(r63));
        r63 = r63 + r13;
        goto L139
    L141:
        if (r25 != r152) goto L143;
        int r37 = r47.g();
    L144:
        int r26 = r25.a(r93);
        int r510 = r13 << r26;
        if (r37 >= r510) goto L539;
        r110.b(r37, r26);
        int r27 = r47.f12238b;
        r110.d(r110.f12238b + r27);
        int r38 = 0;
    L147:
        if (r38 >= r27) goto L149;
        r110.a(r47.f(r38));
        r38 = r38 + r13;
        goto L147
    L149:
        C0093s r28 = r93.f12798b[AbstractC1756i.e(r13)];
        G.A0[] r39 = (G.A0[]) r28.f658c;
        int r48 = r39.length;
        int r511 = 0;
        int r64 = 0;
    L150:
        if (r511 >= r48) goto L152;
        r64 = r64 + r39[r511].f2317a;
        r511 = r511 + r13;
        goto L150
    L152:
        int r65 = r64 * r28.f657b;
        int r310 = r93.f12799c;
        int r49 = r310 - r65;
        int r10 = r49 * 8;
        if (r110.f12238b > r10) goto L538;
        int r512 = 0;
    L156:
        if (r512 >= 4) goto L160;
        if (r110.f12238b >= r10) goto L160;
        r110.a(false);
        r512 = r512 + r13;
    L160:
        boolean r66 = false;
        int r513 = r110.f12238b & 7;
        if (r513 > 0) goto L163;
    L165:
        int r514 = r49 - r110.g();
        int r67 = 0;
    L166:
        if (r67 >= r514) goto L174;
        if ((r67 & 1) != 0) goto L171;
        int r11 = 236;
    L172:
        r110.b(r11, 8);
        r67 = r67 + r13;
        goto L166
    L171:
        r11 = 17;
        goto L172
    L174:
        if (r110.f12238b != r10) goto L536;
        G.A0[] r29 = (G.A0[]) r28.f658c;
        int r515 = r29.length;
        int r68 = 0;
        int r102 = 0;
    L176:
        if (r68 >= r515) goto L179;
        r102 = r102 + r29[r68].f2317a;
        r68 = r68 + r13;
        goto L176
    L179:
        if (r110.g() != r49) goto L534;
        ArrayList r210 = new ArrayList(r102);
        int r516 = 0;
        int r69 = 0;
        int r145 = 0;
        int r153 = 0;
    L181:
        if (r516 >= r102) goto L322;
        int[] r112 = new int[r13];
        int[] r122 = new int[r13];
        if (r516 >= r102) goto L321;
        int r262 = r310 % r102;
        int r05 = r102 - r262;
        int r272 = r310 / r102;
        int r292 = r49 / r102;
        int r30 = r292 + 1;
        int r132 = r272 - r292;
        int r82 = (r272 + 1) - r30;
        if (r132 != r82) goto L319;
        if (r102 != (r05 + r262)) goto L317;
        if (r310 != (((r30 + r82) * r262) + ((r292 + r132) * r05))) goto L315;
        if (r516 >= r05) goto L192;
        char r06 = 0;
        r112[0] = r292;
        r122[0] = r132;
    L193:
        int r72 = r112[r06];
        byte[] r07 = new byte[r72];
        int r133 = r69 * 8;
        int r83 = 0;
    L194:
        if (r83 >= r72) goto L203;
        int r282 = r310;
        C1232b r273 = r93;
        int r263 = r102;
        int r311 = 8;
        int r94 = 0;
        int r103 = 0;
    L196:
        if (r103 >= r311) goto L202;
        if (r110.f(r133) == false) goto L200;
        int r312 = 1;
        r94 = r94 | (1 << (7 - r103));
    L201:
        r133 = r133 + r312;
        r103 = r103 + r312;
        r311 = 8;
        goto L196
    L200:
        r312 = 1;
        goto L201
    L202:
        r07[r83] = (byte) r94;
        r83 = r83 + 1;
        r102 = r263;
        r93 = r273;
        r310 = r282;
        goto L194
    L203:
        int r283 = r310;
        C1232b r274 = r93;
        int r264 = r102;
        int r95 = r122[0];
        int r84 = r72 + r95;
        int[] r104 = new int[r84];
        int r123 = 0;
    L204:
        if (r123 >= r72) goto L206;
        r104[r123] = r07[r123] & 255;
        r123 = r123 + 1;
        goto L204
    L206:
        C1209a r124 = C1209a.g;
        ArrayList r134 = new ArrayList();
        C1142a r293 = r110;
        int r302 = r49;
        r134.add(new C1210b(r124, new int[]{1}));
        if (r95 == 0) goto L313;
        int r85 = r84 - r95;
        if (r85 <= 0) goto L311;
        if (r95 < r134.size()) goto L245;
        C1210b r111 = (C1210b) r134.get(r134.size() - 1);
        int r322 = r516;
        int r517 = r134.size();
    L213:
        if (r517 > r95) goto L243;
        int r342 = r69;
        int[] r313 = {1, r124.f12612a[(r517 - 1) + r124.f12617f]};
        if (r313[0] != 0) goto L224;
        int[] r332 = r112;
        int r610 = 1;
    L217:
        if (r610 >= 2) goto L221;
        if (r313[r610] != 0) goto L221;
        r610 = r610 + 1;
    L221:
        if (r610 != 2) goto L223;
        r313 = new int[]{0};
        int r372 = r145;
        int r362 = r153;
        char r146 = 0;
    L225:
        r111.getClass();
        C1209a r611 = r111.f12618a;
        if (r611.equals(r124) == false) goto L242;
        if (r111.c() == false) goto L230;
    L231:
        ArrayList r352 = r210;
        int r147 = 1;
        r111 = r611.f12614c;
    L240:
        r134.add(r111);
        r517 = r517 + r147;
        r112 = r332;
        r69 = r342;
        r210 = r352;
        r153 = r362;
        r145 = r372;
        goto L213
    L230:
        if (r313[r146] == 0) goto L231;
        int[] r113 = r111.f12619b;
        int r114 = r113.length;
        int r148 = r313.length;
        int[] r154 = new int[(r114 + r148) - 1];
        r352 = r210;
        int r211 = 0;
    L233:
        if (r211 >= r114) goto L238;
        int r382 = r114;
        int r115 = r113[r211];
        int[] r392 = r113;
        int r116 = 0;
    L235:
        if (r116 >= r148) goto L237;
        int r40 = r211 + r116;
        r154[r40] = r154[r40] ^ r611.a(r115, r313[r116]);
        r116 = r116 + 1;
        r148 = r148;
        goto L235
    L237:
        r211 = r211 + 1;
        r114 = r382;
        r113 = r392;
        r148 = r148;
        goto L233
    L238:
        r147 = 1;
        r111 = new C1210b(r611, r154);
        goto L240
    L242:
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    L223:
        r362 = r153;
        int r155 = 2 - r610;
        int[] r117 = new int[r155];
        r372 = r145;
        r146 = 0;
        System.arraycopy(r313, r610, r117, 0, r155);
        r313 = r117;
        goto L225
    L224:
        r332 = r112;
        r372 = r145;
        r362 = r153;
        r146 = 0;
        goto L225
    L243:
        ArrayList r353 = r210;
    L244:
        int r343 = r69;
        int[] r333 = r112;
        int r373 = r145;
        int r363 = r153;
        C1210b r118 = (C1210b) r134.get(r95);
        int[] r212 = new int[r85];
        System.arraycopy(r104, 0, r212, 0, r85);
        if (r85 == 0) goto L309;
        if (r85 > 1) goto L251;
    L260:
        if (r95 < 0) goto L307;
        int r314 = r212.length;
        int[] r518 = new int[r314 + r95];
        int r612 = 0;
    L262:
        if (r612 >= r314) goto L264;
        r518[r612] = r124.a(r212[r612], 1);
        r612 = r612 + 1;
        goto L262
    L264:
        C1210b r213 = new C1210b(r124, r518);
        if (r124.equals(r118.f12618a) == false) goto L305;
        if (r118.c() == true) goto L303;
        int r315 = r118.b();
        int[] r410 = r118.f12619b;
        int r316 = r410[(r410.length - 1) - r315];
        if (r316 == 0) goto L301;
        int r317 = r124.f12612a[(r124.f12615d - r124.f12613b[r316]) - 1];
        C1210b r519 = r124.f12614c;
        C1210b r613 = r519;
    L272:
        if (r213.b() < r118.b()) goto L293;
        if (r213.c() == true) goto L293;
        int r119 = r213.b() - r118.b();
        int r135 = r213.b();
        int r136 = r124.a(r213.f12619b[(r14.length - 1) - r135], r317);
        if (r119 < 0) goto L292;
        C1209a r149 = r118.f12618a;
        if (r136 != 0) goto L280;
        C1210b r1410 = r149.f12614c;
        C1210b r383 = r118;
        int r393 = r317;
        C1210b r402 = r519;
        int r520 = 1;
    L284:
        if (r119 < 0) goto L290;
        if (r136 != 0) goto L287;
        C1210b r318 = r402;
    L288:
        r613 = r613.a(r318);
        r213 = r213.a(r1410);
        r118 = r383;
        r317 = r393;
        r519 = r402;
        goto L272
    L287:
        int[] r120 = new int[r119 + r520];
        r120[0] = r136;
        r318 = new C1210b(r124, r120);
        goto L288
    L290:
        throw new IllegalArgumentException();
    L280:
        int r156 = r410.length;
        r383 = r118;
        int[] r121 = new int[r156 + r119];
        r393 = r317;
        int r319 = 0;
    L281:
        if (r319 >= r156) goto L283;
        r121[r319] = r149.a(r410[r319], r136);
        r319 = r319 + 1;
        r519 = r519;
        goto L281
    L283:
        r402 = r519;
        r520 = 1;
        r1410 = new C1210b(r149, r121);
        goto L284
    L292:
        throw new IllegalArgumentException();
    L293:
        int[] r214 = new C1210b[]{r613, r213}[1].f12619b;
        int r320 = r95 - r214.length;
        int r411 = 0;
    L294:
        if (r411 >= r320) goto L296;
        r104[r85 + r411] = 0;
        r411 = r411 + 1;
        goto L294
    L296:
        System.arraycopy(r214, 0, r104, r85 + r320, r214.length);
        byte[] r125 = new byte[r95];
        int r215 = 0;
    L297:
        if (r215 >= r95) goto L299;
        r125[r215] = (byte) r104[r72 + r215];
        r215 = r215 + 1;
        goto L297
    L299:
        C1267a r216 = new C1267a(r07, r125);
        ArrayList r08 = r353;
        r08.add(r216);
        r145 = Math.max(r373, r72);
        r153 = Math.max(r363, r95);
        r69 = r343 + r333[0];
        r516 = r322 + 1;
        r210 = r08;
        r13 = 1;
        r102 = r264;
        r93 = r274;
        r310 = r283;
        r110 = r293;
        r49 = r302;
        goto L181
    L301:
        throw new ArithmeticException();
    L303:
        throw new IllegalArgumentException("Divide by 0");
    L305:
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    L307:
        throw new IllegalArgumentException();
    L251:
        if (r212[0] != 0) goto L260;
        int r614 = 1;
    L253:
        if (r614 >= r85) goto L257;
        if (r212[r614] != 0) goto L257;
        r614 = r614 + 1;
    L257:
        if (r614 != r85) goto L259;
        r212 = new int[]{0};
        goto L260
    L259:
        int r521 = r85 - r614;
        int[] r1110 = new int[r521];
        System.arraycopy(r212, r614, r1110, 0, r521);
        r212 = r1110;
        goto L260
    L309:
        throw new IllegalArgumentException();
    L245:
        r353 = r210;
        r322 = r516;
        goto L244
    L311:
        throw new IllegalArgumentException("No data bytes provided");
    L313:
        throw new IllegalArgumentException("No error correction bytes");
    L192:
        r06 = 0;
        r112[0] = r30;
        r122[0] = r82;
        goto L193
    L315:
        throw new C4.b("Total bytes mismatch");
    L317:
        throw new C4.b("RS blocks mismatch");
    L319:
        throw new C4.b("EC bytes mismatch");
    L321:
        throw new C4.b("Block ID too large");
    L322:
        ArrayList r09 = r210;
        int r284 = r310;
        C1232b r275 = r93;
        int r126 = r145;
        int r217 = r153;
        if (r49 != r69) goto L532;
        C1142a r321 = new C1142a();
        int r412 = 0;
    L325:
        if (r412 >= r126) goto L333;
        Iterator r522 = r09.iterator();
    L328:
        if (r522.hasNext() == false) goto L332;
        byte[] r615 = ((C1267a) r522.next()).f12958a;
        if (r412 >= r615.length) goto L328;
        r321.b(r615[r412], 8);
        goto L328
    L332:
        r412 = r412 + 1;
        goto L325
    L333:
        int r127 = 0;
    L334:
        if (r127 >= r217) goto L343;
        Iterator r413 = r09.iterator();
    L337:
        if (r413.hasNext() == false) goto L341;
        byte[] r523 = ((C1267a) r413.next()).f12959b;
        if (r127 >= r523.length) goto L337;
        r321.b(r523[r127], 8);
        goto L337
    L341:
        r127 = r127 + 1;
        goto L334
    L343:
        if (r284 != r321.g()) goto L529;
        C1232b r010 = r275;
        int r128 = (r010.f12797a * 4) + 17;
        C0457l r218 = new C0457l(r128, r128, 2);
        int r129 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        int r414 = 0;
        int r524 = -1;
    L345:
        int r616 = r218.f5799b;
        int r73 = r218.f5800c;
        if (r414 >= 8) goto L470;
        k4.c.b(r321, 1, r010, r414, r218);
        int r1111 = k4.c.a(r218, false) + k4.c.a(r218, true);
        int r96 = 0;
        int r105 = 0;
    L348:
        int r1210 = r73 - 1;
        byte[][] r137 = (byte[][]) r218.f5801d;
        if (r96 >= r1210) goto L362;
        byte[] r1211 = r137[r96];
        int r1411 = 0;
    L352:
        if (r1411 >= (r616 - 1)) goto L361;
        byte r157 = r1211[r1411];
        int r242 = r1411 + 1;
        C1232b r276 = r010;
        if (r157 != r1211[r242]) goto L360;
        byte[] r011 = r137[r96 + 1];
        if (r157 != r011[r1411]) goto L360;
        if (r157 != r011[r242]) goto L360;
        r105 = r105 + 1;
    L360:
        r1411 = r242;
        r010 = r276;
        goto L352
    L361:
        r96 = r96 + 1;
        goto L348
    L362:
        C1232b r277 = r010;
        int r106 = (r105 * 3) + r1111;
        int r012 = 0;
        int r86 = 0;
    L363:
        if (r012 >= r73) goto L457;
        int r97 = 0;
    L365:
        if (r97 >= r616) goto L456;
        byte[] r1112 = r137[r012];
        int r1412 = r97 + 6;
        if (r1412 < r616) goto L369;
    L409:
        int r1212 = r012 + 6;
        if (r1212 < r73) goto L412;
        int r1413 = 1;
    L455:
        r97 = r97 + r1413;
        goto L365
    L412:
        if (r137[r012][r97] == 1) goto L414;
    L452:
        r1413 = 1;
        goto L455
    L414:
        if (r137[r012 + 1][r97] != 0) goto L452;
        if (r137[r012 + 2][r97] != 1) goto L452;
        if (r137[r012 + 3][r97] != 1) goto L452;
        if (r137[r012 + 4][r97] != 1) goto L452;
        if (r137[r012 + 5][r97] != 0) goto L452;
        if (r137[r1212][r97] != 1) goto L452;
        int r1113 = r012 - 4;
        if (r1113 >= 0) goto L428;
    L433:
        boolean r1114 = false;
    L436:
        if (r1114 == true) goto L450;
        int r1213 = r012 + 7;
        int r158 = r012 + 11;
        if (r1213 >= 0) goto L440;
    L441:
        r1413 = 1;
    L445:
        boolean r1115 = false;
    L448:
        if (r1115 == false) goto L455;
    L451:
        r86 = r86 + r1413;
        goto L455
    L440:
        if (r137.length < r158) goto L441;
    L442:
        if (r1213 >= r158) goto L447;
        r1413 = 1;
        if (r137[r1213][r97] == 1) goto L445;
        r1213 = r1213 + 1;
        goto L442
    L447:
        r1413 = 1;
        r1115 = true;
        goto L448
    L450:
        r1413 = 1;
        goto L451
    L428:
        if (r137.length < r012) goto L433;
    L430:
        if (r1113 >= r012) goto L435;
        if (r137[r1113][r97] == 1) goto L433;
        r1113 = r1113 + 1;
        goto L430
    L435:
        r1114 = true;
        goto L436
    L369:
        if (r1112[r97] != 1) goto L409;
        if (r1112[r97 + 1] != 0) goto L409;
        if (r1112[r97 + 2] != 1) goto L409;
        if (r1112[r97 + 3] != 1) goto L409;
        if (r1112[r97 + 4] != 1) goto L409;
        if (r1112[r97 + 5] != 0) goto L409;
        if (r1112[r1412] != 1) goto L409;
        int r1414 = r97 - 4;
        if (r1414 >= 0) goto L385;
    L390:
        boolean r1214 = false;
    L393:
        if (r1214 == true) goto L407;
        int r1415 = r97 + 7;
        int r159 = r97 + 11;
        if (r1415 >= 0) goto L397;
    L398:
        int r1116 = 1;
    L402:
        boolean r1215 = false;
    L405:
        if (r1215 == false) goto L409;
    L408:
        r86 = r86 + r1116;
        goto L409
    L397:
        if (r1112.length < r159) goto L398;
    L399:
        if (r1415 >= r159) goto L404;
        byte r1216 = r1112[r1415];
        byte[] r243 = r1112;
        r1116 = 1;
        if (r1216 == 1) goto L402;
        r1415 = r1415 + 1;
        r1112 = r243;
        goto L399
    L404:
        r1116 = 1;
        r1215 = true;
        goto L405
    L407:
        r1116 = 1;
        goto L408
    L385:
        if (r1112.length < r97) goto L390;
    L387:
        if (r1414 >= r97) goto L392;
        if (r1112[r1414] == 1) goto L390;
        r1414 = r1414 + 1;
        goto L387
    L392:
        r1214 = true;
        goto L393
    L456:
        r012 = r012 + 1;
        goto L363
    L457:
        int r87 = (r86 * 40) + r106;
        int r98 = 0;
        int r107 = 0;
    L458:
        if (r98 >= r73) goto L466;
        byte[] r1117 = r137[r98];
        int r1217 = 0;
    L460:
        if (r1217 >= r616) goto L465;
        if (r1117[r1217] != 1) goto L464;
        r107 = r107 + 1;
    L464:
        r1217 = r1217 + 1;
        goto L460
    L465:
        r98 = r98 + 1;
        goto L458
    L466:
        int r74 = r73 * r616;
        int r617 = (((Math.abs((r107 * 2) - r74) * 10) / r74) * 10) + r87;
        if (r617 >= r129) goto L469;
        r524 = r414;
        r129 = r617;
    L469:
        r414 = r414 + 1;
        r010 = r277;
        goto L345
    L470:
        k4.c.b(r321, 1, r010, r524, r218);
        int r108 = r616 + 8;
        int r013 = r73 + 8;
        int r323 = Math.max(256, r108);
        int r130 = Math.max(256, r013);
        int r014 = Math.min(r323 / r108, r130 / r013);
        int r415 = (r323 - (r616 * r014)) / 2;
        int r525 = (r130 - (r73 * r014)) / 2;
        byte r88 = 1;
        if (r323 < 1) goto L528;
        if (r130 < 1) goto L528;
        int r99 = (r323 + 31) / 32;
        int[] r109 = new int[r99 * r130];
        int r1118 = 0;
    L474:
        if (r1118 >= r73) goto L502;
        int r138 = r415;
        int r1218 = 0;
    L476:
        if (r1218 >= r616) goto L501;
        if (r218.a(r1218, r1118) != r88) goto L499;
        if (r525 < 0) goto L498;
        if (r138 < 0) goto L498;
        if (r014 < r88) goto L496;
        if (r014 < r88) goto L496;
        int r89 = r138 + r014;
        int r1416 = r525 + r014;
        if (r1416 > r130) goto L494;
        if (r89 > r323) goto L494;
        int r1510 = r525;
    L487:
        if (r1510 >= r1416) goto L492;
        int r172 = r1510 * r99;
        C0457l r192 = r218;
        int r219 = r138;
    L489:
        if (r219 >= r89) goto L491;
        int r182 = (r219 / 32) + r172;
        r109[r182] = r109[r182] | (1 << (r219 & 31));
        r219 = r219 + 1;
        goto L489
    L491:
        r1510 = r1510 + 1;
        r218 = r192;
        goto L487
    L492:
        C0457l r193 = r218;
        byte r220 = 1;
    L500:
        r1218 = r1218 + r220;
        r138 = r138 + r014;
        r88 = r220;
        r218 = r193;
    L494:
        throw new IllegalArgumentException("The region must fit inside the matrix");
    L496:
        throw new IllegalArgumentException("Height and width must be at least 1");
    L498:
        throw new IllegalArgumentException("Left and top must be nonnegative");
    L499:
        r193 = r218;
        r220 = r88;
        goto L500
    L501:
        r1118 = r1118 + r88;
        r525 = r525 + r014;
        r218 = r218;
        r88 = 1;
        goto L474
    L502:
        int r015 = r323 * r130;
        int[] r221 = new int[r015];
        int r416 = 0;
    L503:
        if (r416 >= r015) goto L512;
        int r526 = r416 % r323;
        if (((r109[(r526 / 32) + ((r416 / r323) * r99)] >>> (r526 & 31)) & 1) == 0) goto L507;
        boolean r527 = true;
    L508:
        if (r527 == false) goto L510;
        int r528 = -16777216;
    L511:
        r221[r416] = r528;
        r416 = r416 + 1;
        goto L503
    L510:
        r528 = -1;
        goto L511
    L507:
        r527 = false;
        goto L508
    L512:
        Bitmap r016 = Bitmap.createBitmap(r221, r323, r130, Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.l.f(r016, "createBitmap(...)");
        r15 = new C1279g(r016);
        r7 = r44;
        r7.c0(r15);
    L528:
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    L529:
        StringBuilder r131 = f5.f.u("Interleaving error: ", r284, " and ");
        r131.append(r321.g());
        r131.append(" differ.");
        throw new C4.b(r131.toString());
    L532:
        throw new C4.b("Data bytes does not match offset");
    L534:
        throw new C4.b("Number of bits and data bytes does not match");
    L536:
        throw new C4.b("Bits size does not equal capacity");
    L163:
        if (r513 >= 8) goto L165;
        r110.a(r66);
        r513 = r513 + r13;
        r66 = false;
        goto L163
    L538:
        throw new C4.b("data bits cannot fit in the QR Code" + r110.f12238b + " > " + r10);
    L539:
        StringBuilder r139 = new StringBuilder();
        r139.append(r37);
        r139.append(" is bigger than ");
        r139.append(r510 - 1);
        throw new C4.b(r139.toString());
    L143:
        r37 = r43.length();
        goto L144
    L543:
        throw new C4.b("Data too big");
    L546:
        throw new C4.b("Data too big");
    L68:
        if (r55 != 6) goto L95;
        Charset r140 = AbstractC1143b.f12240b;
        if (r140 == null) goto L93;
        byte[] r141 = r02.getBytes(r140);
        if ((r141.length % 2) != 0) goto L91;
        int r529 = r141.length - 1;
        int r618 = 0;
    L74:
        if (r618 >= r529) goto L129;
        int r1010 = ((r141[r618] & 255) << 8) | (r141[r618 + 1] & 255);
        if (r1010 < 33088) goto L81;
        if (r1010 > 40956) goto L81;
        int r1011 = r1010 - 33088;
    L86:
        if (r1011 == (-1)) goto L89;
        r47.b(((r1011 >> 8) * 192) + (r1011 & 255), 13);
        r618 = r618 + 2;
        goto L74
    L89:
        throw new C4.b("Invalid byte sequence");
    L81:
        if (r1010 >= 57408) goto L83;
    L85:
        r1011 = -1;
        goto L86
    L83:
        if (r1010 > 60351) goto L85;
        r1011 = r1010 - 49472;
        goto L86
    L91:
        throw new C4.b("Kanji byte size not even");
    L93:
        throw new C4.b("SJIS Charset not supported on this platform");
    L95:
        throw new C4.b("Invalid mode: " + r25);
    L99:
        int r530 = r43.length();
        int r619 = 0;
    L100:
        if (r619 >= r530) goto L129;
        char r910 = r02.charAt(r619);
        int[] r1012 = AbstractC1268b.f12960a;
        if (r910 >= '`') goto L104;
        int r911 = r1012[r910];
    L105:
        if (r911 == (-1)) goto L118;
        int r1417 = r619 + 1;
        if (r1417 < r530) goto L108;
        r47.b(r911, 6);
        r619 = r1417;
        goto L100
    L108:
        char r1418 = r02.charAt(r1417);
        if (r1418 >= '`') goto L111;
        int r1013 = r1012[r1418];
    L112:
        if (r1013 == (-1)) goto L115;
        r47.b((r911 * 45) + r1013, 11);
        r619 = r619 + 2;
        goto L100
    L115:
        throw new C4.b();
    L111:
        r1013 = -1;
        goto L112
    L118:
        throw new C4.b();
    L104:
        r911 = -1;
        goto L105
    L119:
        int r150 = r43.length();
        int r531 = 0;
    L120:
        if (r531 >= r150) goto L129;
        int r912 = r02.charAt(r531) - '0';
        int r1014 = r531 + 2;
        if (r1014 >= r150) goto L124;
        r47.b((((r02.charAt(r531 + 1) - '0') * 10) + (r912 * 100)) + (r02.charAt(r1014) - '0'), 10);
        r531 = r531 + 3;
        goto L120
    L124:
        r531 = r531 + 1;
        if (r531 >= r150) goto L127;
        r47.b((r912 * 10) + (r02.charAt(r531) - '0'), 7);
        r531 = r1014;
        goto L120
    L127:
        r47.b(r912, 4);
        goto L120
    L54:
        r35 = -1;
        goto L55
    L50:
        if (r54 > '9') goto L52;
        r46 = true;
        goto L57
    L59:
        if (r34 == false) goto L61;
        r25 = EnumC1231a.f12790d;
        goto L63
    L61:
        if (r46 == false) goto L58;
        r25 = EnumC1231a.f12789c;
        goto L63
    L25:
        if (r53.equals(r144) == false) goto L44;
        byte[] r532 = r02.getBytes(AbstractC1143b.f12240b);
        int r222 = r532.length;
        if ((r222 % 2) == 0) goto L29;
    L28:
        boolean r223 = false;
    L42:
        if (r223 == false) goto L44;
        r25 = EnumC1231a.f12792f;
        goto L63
    L29:
        int r324 = 0;
    L30:
        if (r324 >= r222) goto L41;
        int r1015 = r532[r324] & 255;
        if (r1015 < 129) goto L36;
        if (r1015 > 159) goto L36;
    L40:
        r324 = r324 + 2;
    L36:
        if (r1015 < 224) goto L28;
        if (r1015 <= 235) goto L40;
    L41:
        r223 = true;
        goto L42
    L548:
        throw new IllegalArgumentException("Found empty contents");
    L15:
        r143 = false;
        goto L16
    L9:
        if (r44.z() == false) goto L12;
        r44.N();
        goto L523
    L5:
        r14 = 2;
        goto L6
    }

    public static final Object b(FirebaseFirestore r14, String r15, N1 r16, String r17, AbstractC1783c r18) {
        int r9 = 1;
        if ((r18 instanceof C0563c0) == false) goto L8;
        C0563c0 r22 = (C0563c0) r18;
        int r42 = r22.f8209c;
        if ((r42 & Integer.MIN_VALUE) == 0) goto L8;
        r22.f8209c = r42 - Integer.MIN_VALUE;
    L7:
        C0563c0 r10 = r22;
        Object r12 = r10.f8208b;
        EnumC1740a r11 = EnumC1740a.f15587a;
        int r23 = r10.f8209c;
        if (r23 == 0) goto L15;
        if (r23 != 1) goto L14;
        C1718f r02 = r10.f8207a;
        K2.h.R(r12);
    L32:
        String r03 = r02.f15547a.f17072a.f();
        kotlin.jvm.internal.l.f(r03, "getId(...)");
        return r03;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        K2.h.R(r12);
        C1714b r13 = r14.a("findnextCircles");
        if (r17 == null) goto L19;
        C1718f r19 = r13.c(r17);
    L18:
        C1718f r122 = r19;
        Y r132 = new Y(r14.a("findnextMemberships").c(r15), r17, r122, r15, r122.c("members").c(r15), r16);
        ThreadPoolExecutor r110 = v3.B.f16148f;
        r14.f10688i.m();
        C0095u r24 = new C0095u(r14, r110, r132, 8);
        C1278f r111 = r14.f10688i;
        monitor-enter(r111);
        r111.m();     // Catch: Throwable -> L34
        v3.o r04 = (v3.o) r111.f13046b;     // Catch: Throwable -> L34
        r04.c();     // Catch: Throwable -> L34
        C3.e r32 = r04.f16227d.f926a;     // Catch: Throwable -> L34
        N3.d r43 = new N3.d(r9, r04, r24);     // Catch: Throwable -> L34
        TaskCompletionSource r05 = new TaskCompletionSource();     // Catch: Throwable -> L34
        r32.execute(new C3.a(r43, r32, r05, 0));     // Catch: Throwable -> L34
        Task r06 = r05.getTask();     // Catch: Throwable -> L34
        monitor-exit(r111);
        kotlin.jvm.internal.l.f(r06, "runTransaction(...)");
        r10.f8207a = r122;
        r10.f8209c = 1;
        if (AbstractC0552a.w(r06, r10) != r11) goto L31;
        return r11;
    L31:
        r02 = r122;
    L34:
        th = move-exception;
        throw th;
    L19:
        SecureRandom r25 = C3.v.f960a;
        StringBuilder r26 = new StringBuilder();
        int r44 = 0;
    L21:
        if (r44 >= 20) goto L23;
        r26.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(C3.v.f960a.nextInt(62)));
        r44 = r44 + 1;
        goto L21
    L23:
        r19 = r13.c(r26.toString());
    L8:
        r22 = new C0563c0(r18);
        goto L7
    }
}
