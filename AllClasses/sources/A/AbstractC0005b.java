package A;

import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import a.AbstractC0552a;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0998i;
import e0.InterfaceC1006q;
import j1.C1226c;
import java.util.List;

/* renamed from: A.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0005b {

    /* renamed from: a, reason: collision with root package name */
    public static final T f101a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final T f102b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final int f103c = 9;

    /* renamed from: d, reason: collision with root package name */
    public static final int f104d = 6;

    /* renamed from: e, reason: collision with root package name */
    public static final int f105e = 10;

    /* renamed from: f, reason: collision with root package name */
    public static final int f106f = 5;
    public static final int g = 15;

    static {
        f101a = new T(1);
        f102b = new T(2);
    }

    public static final void a(InterfaceC1006q r9, C0998i r10, a0.a r11, C0488p r12, int r13, int r14) {
        r12.U(1781813501);
        if ((r13 & 6) == 0) goto L5;
        int r22 = r13;
    L10:
        int r32 = r14 & 2;
        if (r32 == 0) goto L14;
        r22 = r22 | 48;
    L20:
        int r23 = r22 | 384;
        if ((r23 & 1171) == 1170) goto L23;
    L26:
        if (r32 == 0) goto L28;
        C0998i r33 = C0991b.f11140a;
    L29:
        B0.F r42 = AbstractC0019m.e(r33, false);
        boolean r52 = r12.f(r42);
        Object r6 = r12.I();
        if (r52 == false) goto L32;
    L33:
        r6 = new C0023q(r42, r11, 1);
        r12.c0(r6);
    L34:
        B0.W.c(r9, (B5.e) r6, r12, r23 & 14);
        C0998i r24 = r33;
    L35:
        C0481l0 r7 = r12.s();
        if (r7 == null) goto L39;
        r7.f6460d = new r(r9, r24, r11, r13, r14, 0);
        return;
    L39:
        return;
    L32:
        if (r6 != C0480l.f6456a) goto L34;
    L28:
        r33 = r10;
        goto L29
    L23:
        if (r12.z() == false) goto L26;
        r12.N();
        r24 = r10;
        goto L35
    L14:
        if ((r13 & 48) != 0) goto L20;
        if (r12.f(r10) == false) goto L18;
        int r53 = 32;
    L19:
        r22 = r22 | r53;
        goto L20
    L18:
        r53 = 16;
        goto L19
    L5:
        if (r12.f(r9) == false) goto L7;
        int r25 = 4;
    L8:
        r22 = r25 | r13;
        goto L10
    L7:
        r25 = 2;
        goto L8
    }

    public static final void b(C0488p r52, InterfaceC1006q r6) {
        C0018l r02 = C0018l.f155c;
        int r12 = r52.f6496P;
        InterfaceC1006q r62 = AbstractC0990a.d(r52, r6);
        InterfaceC0473h0 r22 = r52.m();
        InterfaceC0129k.g.getClass();
        C0127i r32 = C0128j.f1283b;
        B.O r42 = r52.f6497a;
        r52.W();
        if (r52.f6495O == false) goto L5;
        r52.l(r32);
    L6:
        C0464d.T(C0128j.f1287f, r52, r02);
        C0464d.T(C0128j.f1286e, r52, r22);
        C0464d.T(C0128j.f1285d, r52, r62);
        C0126h r63 = C0128j.g;
        if (r52.f6495O == false) goto L9;
    L10:
        f5.f.w(r12, r52, r12, r63);
    L11:
        r52.p(true);
        return;
    L9:
        if (kotlin.jvm.internal.l.c(r52.I(), Integer.valueOf(r12)) == true) goto L11;
    L5:
        r52.f0();
        goto L6
    }

    public static long d(int r42, long r52) {
        if (r42 != 1) goto L5;
        int r12 = Y0.a.j(r52);
    L6:
        if (r42 != 1) goto L8;
        int r22 = Y0.a.h(r52);
    L9:
        if (r42 != 1) goto L11;
        int r32 = Y0.a.i(r52);
    L12:
        if (r42 != 1) goto L14;
        int r43 = Y0.a.g(r52);
    L16:
        return AbstractC0552a.k(r12, r22, r32, r43);
    L14:
        r43 = Y0.a.h(r52);
        goto L16
    L11:
        r32 = Y0.a.j(r52);
        goto L12
    L8:
        r22 = Y0.a.g(r52);
        goto L9
    L5:
        r12 = Y0.a.i(r52);
        goto L6
    }

    public static long e(int r22, long r32) {
        int r02 = Y0.a.h(r32);
        if ((r22 & 4) == 0) goto L5;
        int r23 = Y0.a.i(r32);
    L7:
        return AbstractC0552a.k(0, r02, r23, Y0.a.g(r32));
    L5:
        r23 = 0;
        goto L7
    }

    public static final k0 f(B0.E r12) {
        Object r13 = r12.j();
        if ((r13 instanceof k0) == true) goto L7;
        return null;
    L7:
        return (k0) r13;
    }

    public static final float g(k0 r02) {
        if (r02 != null) goto L6;
        return 0.0f;
    L6:
        return r02.f151a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v49 */
    public static final B0.G h(j0 r44, int r45, int r46, int r47, int r48, int r49, B0.H r50, List r51, B0.O[] r52, int r53, int r54, int[] r55, int r56) {
        List r57 = r51;
        int r10 = r54;
        long r6 = r49;
        int r8 = r10 - r53;
        int[] r9 = new int[r8];
        int r13 = r53;
        float r12 = 0.0f;
        int r14 = 0;
        int r15 = 0;
        int r16 = 0;
        int r17 = 0;
    L3:
        if (r13 >= r10) goto L24;
        B0.E r11 = (B0.E) r57.get(r13);
        float r19 = g(f(r11));
        if (r19 <= 0.0f) goto L7;
        r12 = r12 + r19;
        r14 = r14 + 1;
        long r21 = r6;
        int r20 = r8;
    L23:
        r13 = r13 + 1;
        r57 = r51;
        r8 = r20;
        r6 = r21;
        goto L3
    L7:
        int r162 = r47 - r15;
        B0.O r192 = r52[r13];
        if (r192 != null) goto L18;
        r20 = r8;
        if (r47 != Integer.MAX_VALUE) goto L12;
        r21 = r6;
        ?? r18 = 0;
        int r82 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L16:
        r192 = r11.a(r44.g(r18, r82, r48, r18));
    L17:
        B0.O r110 = r192;
        int r58 = r44.b(r110);
        int r62 = r44.f(r110);
        r9[r13 - r53] = r58;
        int r7 = r162 - r58;
        if (r7 >= 0) goto L22;
        r7 = 0;
    L22:
        r16 = Math.min(r49, r7);
        r15 = r15 + (r58 + r16);
        int r59 = Math.max(r17, r62);
        r52[r13] = r110;
        r17 = r59;
        goto L23
    L12:
        if (r162 >= 0) goto L14;
        r82 = 0;
    L15:
        r21 = r6;
        r18 = 0;
        goto L16
    L14:
        r82 = r162;
        goto L15
    L18:
        r21 = r6;
        r20 = r8;
        goto L17
    L24:
        long r212 = r6;
        int r202 = r8;
        int r510 = r17;
        if (r14 != 0) goto L28;
        int r152 = r15 - r16;
        int r72 = r45;
        int[] r163 = r9;
        int r111 = 0;
        int r22 = 0;
        j0 r92 = r44;
    L70:
        int r112 = r111 + r152;
        if (r112 >= 0) goto L73;
        r112 = r22;
    L73:
        int r02 = Math.max(r112, r72);
        int r63 = Math.max(r510, Math.max(r46, r22));
        int[] r42 = new int[r202];
        int r32 = r22;
    L74:
        if (r32 >= r202) goto L76;
        r42[r32] = r22;
        r32 = r32 + 1;
        goto L74
    L76:
        r92.h(r02, r50, r163, r42);
        return r44.a(r52, r50, r42, r02, r63, r55, r56, r53, r54);
    L28:
        if (r47 == Integer.MAX_VALUE) goto L30;
        int r113 = r47;
    L31:
        long r64 = (r14 - 1) * r212;
        int[] r114 = r9;
        long r43 = AbstractC0984a.q((r113 - r15) - r64, 0);
        float r83 = r43 / r12;
        int r93 = r53;
        long r23 = r43;
    L32:
        r163 = r114;
        String r172 = "weightedSize ";
        float r25 = r12;
        String r33 = "weightChildrenCount ";
        long r27 = r43;
        String r410 = "arrangementSpacingPx ";
        String r29 = "remainingToTarget ";
        if (r93 >= r10) goto L40;
        float r102 = g(f((B0.E) r51.get(r93)));
        long r30 = r64;
        float r65 = r83 * r102;
        r23 = r23 - Math.round(r65);
        r93 = r93 + 1;
        r10 = r54;
        r114 = r163;
        r12 = r25;
        r43 = r27;
        r64 = r30;
    L37:
        e = move-exception;
        throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + r47 + "mainAxisMin " + r45 + "targetSpace " + r113 + "arrangementSpacingPx " + r212 + "weightChildrenCount " + r14 + "fixedSpace " + r15 + "arrangementSpacingTotal " + r30 + r29 + r27 + "totalWeight " + r25 + "weightUnitSpace " + r83 + "itemWeight " + r102 + r172 + r65).initCause(e);
    L40:
        List r03 = r51;
        long r322 = r64;
        String r36 = "weightUnitSpace ";
        long r94 = r212;
        String r193 = "totalWeight ";
        long r34 = r27;
        r72 = r45;
        String r222 = "fixedSpace ";
        int r213 = r15;
        int r66 = 0;
        int r122 = r53;
        int r153 = r54;
        int r115 = r510;
        String r492 = "arrangementSpacingTotal ";
    L41:
        if (r122 >= r153) goto L69;
        if (r52[r122] != null) goto L67;
        B0.E r04 = (B0.E) r03.get(r122);
        k0 r154 = f(r04);
        int r26 = r14;
        float r142 = g(r154);
        if (r142 <= 0.0f) goto L66;
        String r272 = r33;
        int r35 = Long.signum(r23);
        long r302 = r94;
        r23 = r23 - r35;
        float r95 = r83 * r142;
        int r103 = Math.max(0, Math.round(r95) + r35);
        if (r154 != null) goto L78;
        boolean r155 = true;
    L53:
        if (r155 == false) goto L59;
        if (r103 == Integer.MAX_VALUE) goto L59;
        String r39 = r410;
        float r38 = r83;
        int r156 = r103;
        float r37 = r142;
        String r84 = r193;
    L57:
        float r194 = r95;
        B0.O r05 = r04.a(r44.g(r156, r103, r48, true));
        int r310 = r44.b(r05);
        int r411 = r44.f(r05);
        r163[r122 - r53] = r310;
        r66 = r66 + r310;
        int r311 = Math.max(r115, r411);
        r52[r122] = r05;
        r115 = r311;
        String r28 = r172;
        int r173 = r213;
        float r195 = r25;
        int r104 = r26;
        long r312 = r302;
        long r252 = r34;
        String r157 = r39;
        String r31 = r492;
        String r303 = r29;
        String r292 = r36;
        long r40 = r322;
        String r323 = r222;
        String r332 = r272;
        long r214 = r40;
        float r273 = r38;
    L68:
        r122 = r122 + 1;
        r03 = r51;
        r14 = r104;
        r34 = r252;
        r36 = r292;
        r29 = r303;
        r492 = r31;
        r94 = r312;
        r410 = r157;
        r25 = r195;
        r33 = r332;
        r153 = r54;
        r193 = r84;
        r83 = r273;
        long r402 = r214;
        r213 = r173;
        r172 = r28;
        r222 = r323;
        r322 = r402;
    L62:
        e = e;
    L64:
        throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + r47 + "mainAxisMin " + r72 + "targetSpace " + r113 + r39 + r302 + r272 + r26 + r222 + r213 + r492 + r322 + r29 + r34 + r84 + r25 + r36 + r38 + "weight " + r37 + r172 + r194 + "crossAxisDesiredSize nullremainderUnit " + r35 + "childMainAxisSize " + r103).initCause(e);
    L59:
        r39 = r410;
        r38 = r83;
        r37 = r142;
        r84 = r193;
        r156 = 0;
        goto L57
    L78:
        r155 = r154.f152b;     // Catch: IllegalArgumentException -> L50
    L50:
        e = e;
        r39 = r410;
        r38 = r83;
        r37 = r142;
        r84 = r193;
        r194 = r95;
        goto L64
    L66:
        throw new IllegalStateException("All weights <= 0 should have placeables");
    L67:
        r31 = r492;
        r157 = r410;
        r273 = r83;
        r28 = r172;
        r84 = r193;
        r173 = r213;
        r195 = r25;
        r303 = r29;
        r252 = r34;
        r292 = r36;
        r104 = r14;
        long r422 = r322;
        r332 = r33;
        r312 = r94;
        r323 = r222;
        r214 = r422;
        goto L68
    L69:
        r92 = r44;
        int r174 = r213;
        r22 = 0;
        r111 = AbstractC0984a.w((int) (r66 + r322), 0, r47 - r174);
        r510 = r115;
        r152 = r174;
        goto L70
    L30:
        r113 = r45;
        goto L31
    }

    public static /* synthetic */ B0.G i(j0 r13, int r14, int r15, int r16, int r17, int r18, B0.H r19, List r20, B0.O[] r21, int r22) {
        return h(r13, r14, r15, r16, r17, r18, r19, r20, r21, 0, r22, null, 0);
    }

    public static final InterfaceC1006q j(InterfaceC1006q r32) {
        return AbstractC0990a.b(r32, new Q(3, 4));
    }

    public static final long k(long r32) {
        return AbstractC0552a.k(Y0.a.j(r32), Y0.a.h(r32), Y0.a.i(r32), Y0.a.g(r32));
    }

    public static final C0004a0 l(C1226c r42) {
        int r12 = r42.f12668a;
        int r22 = r42.f12671d;
        return new C0004a0(r12, r42.f12669b, r42.f12670c, r22);
    }

    public static final void m(StringBuilder r12, String r22) {
        if (r12.length() <= 0) goto L5;
        r12.append('+');
    L5:
        r12.append(r22);
    }

    public abstract int c(int r12, Y0.k r22);
}
