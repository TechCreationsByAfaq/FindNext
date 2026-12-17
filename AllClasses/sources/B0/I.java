package B0;

import A.AbstractC0005b;
import A.C0017k;
import A.C0031z;
import A.InterfaceC0012f;
import D0.AbstractC0124f;
import a.AbstractC0552a;
import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p5.AbstractC1545k;
import p5.C1553s;
import p5.C1554t;
import r.AbstractC1601j;
import r.C1599h;
import r.C1608q;
import r.C1609r;

/* loaded from: classes.dex */
public final class I implements F {

    /* renamed from: a, reason: collision with root package name */
    public final A.S f415a;

    public I(A.S r12) {
        this.f415a = r12;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [B5.f, kotlin.jvm.internal.m] */
    @Override // B0.F
    public final int c(InterfaceC0063m r12, List r13, int r14) {
        ArrayList r132 = AbstractC0124f.l(r12);
        A.S r02 = this.f415a;
        r02.getClass();
        List r15 = (List) AbstractC1545k.w0(1, r132);
        E r22 = null;
        if (r15 == null) goto L5;
        E r16 = (E) AbstractC1545k.v0(r15);
    L6:
        List r32 = (List) AbstractC1545k.w0(2, r132);
        if (r32 == null) goto L9;
        r22 = (E) AbstractC1545k.v0(r32);
    L9:
        r02.f71f.b(r16, r22, AbstractC0552a.l(0, r14, 7));
        List r133 = (List) AbstractC1545k.v0(r132);
        if (r133 != null) goto L12;
        r133 = C1553s.f14914a;
    L12:
        int r122 = r12.G(r02.f68c);
        ?? r03 = r02.g;
        int r17 = r133.size();
        int r23 = 0;
        int r33 = 0;
        int r52 = 0;
        int r6 = 0;
    L13:
        if (r23 >= r17) goto L22;
        int r7 = ((Number) r03.invoke((E) r133.get(r23), Integer.valueOf(r23), Integer.valueOf(r14))).intValue() + r122;
        int r8 = r23 + 1;
        if ((r8 - r52) != Integer.MAX_VALUE) goto L17;
    L20:
        r33 = Math.max(r33, (r6 + r7) - r122);
        r52 = r23;
        r6 = 0;
    L21:
        r23 = r8;
        goto L13
    L17:
        if (r8 == r133.size()) goto L20;
        r6 = r6 + r7;
        goto L21
    L22:
        return r33;
    L5:
        r16 = null;
        goto L6
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [B5.f, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r3v5, types: [B5.f, kotlin.jvm.internal.m] */
    @Override // B0.F
    public final int d(InterfaceC0063m r9, List r10, int r11) {
        ArrayList r102 = AbstractC0124f.l(r9);
        A.S r02 = this.f415a;
        r02.getClass();
        List r12 = (List) AbstractC1545k.w0(1, r102);
        E r22 = null;
        if (r12 == null) goto L5;
        E r13 = (E) AbstractC1545k.v0(r12);
    L6:
        List r32 = (List) AbstractC1545k.w0(2, r102);
        if (r32 == null) goto L9;
        r22 = (E) AbstractC1545k.v0(r32);
    L9:
        r02.f71f.b(r13, r22, AbstractC0552a.l(r11, 0, 13));
        List r103 = (List) AbstractC1545k.v0(r102);
        if (r103 != null) goto L13;
        r103 = C1553s.f14914a;
    L13:
        return (int) (A.M.b(r103, r02.f73i, r02.f72h, r11, r9.G(r02.f68c), r9.G(r02.f70e), r02.f71f) >> 32);
    L5:
        r13 = null;
        goto L6
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [B5.f, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r9v4, types: [B5.f, kotlin.jvm.internal.m] */
    @Override // B0.F
    public final int e(InterfaceC0063m r20, List r21, int r22) {
        ArrayList r23 = AbstractC0124f.l(r20);
        A.S r42 = this.f415a;
        r42.getClass();
        List r6 = (List) AbstractC1545k.w0(1, r23);
        E r7 = null;
        if (r6 == null) goto L5;
        E r62 = (E) AbstractC1545k.v0(r6);
    L6:
        List r9 = (List) AbstractC1545k.w0(2, r23);
        if (r9 == null) goto L9;
        r7 = (E) AbstractC1545k.v0(r9);
    L9:
        r42.f71f.b(r62, r7, AbstractC0552a.l(0, r22, 7));
        List r24 = (List) AbstractC1545k.v0(r23);
        if (r24 != null) goto L12;
        r24 = C1553s.f14914a;
    L12:
        int r63 = r20.G(r42.f68c);
        int r02 = r20.G(r42.f70e);
        ?? r72 = r42.f73i;
        ?? r92 = r42.f72h;
        if (r24.isEmpty() == true) goto L117;
        int r11 = r24.size();
        int[] r15 = new int[r11];
        int r12 = 0;
    L16:
        if (r12 >= r11) goto L18;
        r15[r12] = 0;
        r12 = r12 + 1;
        goto L16
    L18:
        int r122 = r24.size();
        int[] r14 = new int[r122];
        int r13 = 0;
    L19:
        if (r13 >= r122) goto L21;
        r14[r13] = 0;
        r13 = r13 + 1;
        goto L19
    L21:
        int r132 = r24.size();
        int r8 = 0;
    L22:
        if (r8 >= r132) goto L24;
        E r10 = (E) r24.get(r8);
        int r32 = ((Number) r72.invoke(r10, Integer.valueOf(r8), Integer.valueOf(r22))).intValue();
        r15[r8] = r32;
        r14[r8] = ((Number) r92.invoke(r10, Integer.valueOf(r8), Integer.valueOf(r32))).intValue();
        r8 = r8 + 1;
        goto L22
    L24:
        int r33 = r24.size();
        A.O r43 = r42.f71f;
        if (Integer.MAX_VALUE >= r33) goto L28;
        r43.getClass();
    L28:
        if (Integer.MAX_VALUE < r24.size()) goto L30;
        r43.getClass();
    L30:
        int r34 = Math.min(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, r24.size());
        int r52 = 0;
        int r73 = 0;
    L31:
        if (r52 >= r11) goto L33;
        r73 = r73 + r15[r52];
        r52 = r52 + 1;
        goto L31
    L33:
        boolean r82 = true;
        int r53 = ((r24.size() - 1) * r63) + r73;
        if (r122 == 0) goto L96;
        int r93 = r14[0];
        H5.g r74 = new H5.g(1, r122 - 1, 1);
        int r102 = r74.f2833c;
        int r75 = r74.f2832b;
        if (r102 <= 0) goto L40;
        if (1 <= r75) goto L42;
    L39:
        r82 = false;
    L42:
        if (r82 == false) goto L44;
        int r123 = 1;
    L45:
        if (r82 == false) goto L56;
        if (r123 != r75) goto L51;
        if (r82 == false) goto L50;
        int r133 = r123;
        r82 = false;
    L52:
        int r124 = r14[r123];
        if (r93 >= r124) goto L55;
        r93 = r124;
    L55:
        r123 = r133;
        goto L45
    L50:
        throw new NoSuchElementException();
    L51:
        r133 = r123 + r102;
        goto L52
    L56:
        if (r11 == 0) goto L94;
        int r76 = r15[0];
        int r125 = 1;
        H5.g r103 = new H5.g(1, r11 - 1, 1);
        int r112 = r103.f2833c;
        int r104 = r103.f2832b;
        if (r112 <= 0) goto L62;
        if (1 > r104) goto L61;
    L60:
        boolean r134 = true;
    L64:
        if (r134 == true) goto L67;
        r125 = r104;
    L67:
        if (r134 == false) goto L78;
        if (r125 != r104) goto L73;
        if (r134 == false) goto L72;
        r134 = false;
        int r16 = r125;
    L74:
        int r126 = r15[r125];
        if (r76 >= r126) goto L77;
        r76 = r126;
    L77:
        r125 = r16;
        goto L67
    L72:
        throw new NoSuchElementException();
    L73:
        r16 = r125 + r112;
        goto L74
    L78:
        int r105 = r53;
    L79:
        if (r76 > r53) goto L120;
        if (r93 == r22) goto L118;
        r105 = (r76 + r53) / 2;
        int[] r83 = r14;
        int[] r18 = r15;
        long r113 = A.M.b(r24, new A.K(r15, 0), new A.K(r14, 1), r105, r63, r02, r43);
        int r135 = (int) (r113 >> 32);
        int r114 = (int) (r113 & 4294967295L);
        if (r135 > r22) goto L89;
        if (r114 < r34) goto L89;
        if (r135 >= r22) goto L119;
        r53 = r105 - 1;
    L88:
        r14 = r83;
        r93 = r135;
        r15 = r18;
        goto L79
    L119:
        return r105;
    L89:
        r76 = r105 + 1;
        if (r76 <= r53) goto L88;
        return r76;
    L118:
        return r105;
    L120:
        return r105;
    L61:
        r134 = false;
        goto L64
    L62:
        if (1 < r104) goto L61;
    L94:
        throw new NoSuchElementException();
    L44:
        r123 = r75;
        goto L45
    L40:
        if (1 < r75) goto L39;
        r82 = true;
        goto L42
    L96:
        throw new NoSuchElementException();
    L117:
        return 0;
    L5:
        r62 = null;
        goto L6
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof I) == true) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(this.f415a, ((I) r42).f415a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f415a.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B0.F
    public final G i(H r56, List r57, long r58) {
        ArrayList r22 = AbstractC0124f.l(r56);
        A.S r11 = this.f415a;
        r11.getClass();
        boolean r32 = r22.isEmpty();
        C1554t r10 = C1554t.f14915a;
        if (r32 == true) goto L122;
        int r33 = Y0.a.g(r58);
        A.O r42 = r11.f71f;
        if (r33 != 0) goto L8;
        r42.getClass();
        goto L122
    L8:
        List r34 = (List) AbstractC1545k.u0(r22);
        if (r34.isEmpty() == true) goto L136;
        List r52 = (List) AbstractC1545k.w0(1, r22);
        if (r52 == null) goto L14;
        E r53 = (E) AbstractC1545k.v0(r52);
    L15:
        List r23 = (List) AbstractC1545k.w0(2, r22);
        if (r23 == null) goto L18;
        E r24 = (E) AbstractC1545k.v0(r23);
    L19:
        r34.size();
        r42.getClass();
        long r7 = AbstractC0005b.k(AbstractC0005b.e(10, AbstractC0005b.d(1, r58)));
        if (r53 == null) goto L22;
        A.M.c(r53, r11, r7, new A.N(r42, r11, 0));
        r42.f47a = r53;
    L22:
        if (r24 == null) goto L24;
        A.M.c(r24, r11, r7, new A.N(r42, r11, 1));
        r42.f49c = r24;
    L24:
        Iterator r25 = r34.iterator();
        long r222 = AbstractC0005b.d(1, r58);
        U.d r9 = new U.d(new G[16]);
        int r02 = Y0.a.h(r222);
        int r12 = Y0.a.j(r222);
        int r35 = Y0.a.g(r222);
        C1609r r43 = AbstractC1601j.f15031a;
        C1609r r44 = new C1609r();
        ArrayList r8 = new ArrayList();
        int r72 = (int) Math.ceil(r56.t(r11.f68c));
        int r54 = (int) Math.ceil(r56.t(r11.f70e));
        long r122 = AbstractC0552a.k(0, r02, 0, r35);
        long r14 = AbstractC0005b.k(AbstractC0005b.e(14, r122));
        kotlin.jvm.internal.x r6 = new kotlin.jvm.internal.x();
        if (r25.hasNext() == true) goto L27;
        int r582 = r12;
        E r13 = null;
    L32:
        if (r13 == null) goto L34;
        U.d r59 = r9;
        C1554t r322 = r10;
        E r332 = r13;
        C1599h r15 = new C1599h(A.M.c(r13, r11, r14, new A.J(r6, 1)));
    L35:
        long r45 = r122;
        if (r15 == null) goto L38;
        Integer r102 = Integer.valueOf((int) (r15.f15029a >> 32));
    L39:
        Integer r48 = r102;
        if (r15 == null) goto L42;
        Integer r92 = Integer.valueOf((int) (r15.f15029a & 4294967295L));
    L43:
        C1608q r103 = new C1608q();
        C1608q r123 = new C1608q();
        Integer r49 = r92;
        A.O r93 = r11.f71f;
        A.G r132 = new A.G(r93, r222, r72, r54);
        C1608q r16 = r103;
        A.F r104 = r132.b(r25.hasNext(), 0, C1599h.a(r02, r35), r15, 0, 0, 0, false, false);
        if (r104.f21b == false) goto L49;
        if (r15 == null) goto L47;
        boolean r26 = true;
    L48:
        A.E r17 = r132.a(r104, r26, -1, 0, r02, 0);
    L50:
        int r252 = r02;
        int r50 = r252;
        int r03 = r35;
        A.F r55 = r104;
        C1608q r20 = r123;
        int r36 = 0;
        int r124 = 0;
        int r18 = 0;
        int r21 = 0;
        int r242 = 0;
        int r105 = r582;
        A.E r583 = r17;
        E r19 = r332;
        int r333 = 0;
    L52:
        if (r55.f21b == true) goto L90;
        if (r19 == null) goto L90;
        kotlin.jvm.internal.l.d(r48);
        int r510 = r48.intValue();
        kotlin.jvm.internal.l.d(r49);
        int r262 = r105;
        A.G r482 = r132;
        int r133 = r18 + r510;
        int r37 = Math.max(r36, r49.intValue());
        int r511 = r252 - r510;
        int r134 = r124 + 1;
        r93.getClass();
        r8.add(r19);
        r44.i(r124, r6.f12981a);
        int r30 = r134 - r21;
        if (r25.hasNext() == true) goto L58;
    L56:
        r19 = null;
    L61:
        r6.f12981a = null;
        if (r19 == null) goto L64;
        A.O r492 = r93;
        C1599h r125 = new C1599h(A.M.c(r19, r11, r14, new A.J(r6, 0)));
    L65:
        if (r125 == null) goto L67;
        Integer r94 = Integer.valueOf(((int) (r125.f15029a >> 32)) + r72);
    L68:
        long r51 = r14;
        if (r125 == null) goto L71;
        Integer r106 = Integer.valueOf((int) (r125.f15029a & 4294967295L));
    L72:
        boolean r352 = r25.hasNext();
        long r372 = C1599h.a(r511, r03);
        if (r125 != null) goto L75;
        int r253 = r03;
        C1599h r39 = null;
    L76:
        A.F r04 = r482.b(r352, r30, r372, r39, r333, r242, r37, false, false);
        int r152 = r133;
        if (r04.f20a == false) goto L88;
        int r142 = Math.max(r262, r152);
        int r153 = r50;
        int r143 = Math.min(r142, r153);
        int r182 = r242 + r37;
        if (r125 == null) goto L81;
        boolean r263 = true;
    L82:
        A.E r512 = r482.a(r04, r263, r333, r182, r511, r30);
        C1608q r126 = r20;
        r126.a(r37);
        int r38 = (r03 - r182) - r54;
        A.F r202 = r04;
        C1608q r05 = r16;
        r05.a(r134);
        if (r94 == null) goto L86;
        Integer r95 = Integer.valueOf(r94.intValue() - r72);
    L87:
        r333 = r333 + 1;
        Integer r264 = r95;
        r21 = r134;
        r252 = r153;
        r242 = r182 + r54;
        int r96 = 0;
        int r183 = r252;
        r152 = 0;
    L89:
        r16 = r05;
        r03 = r38;
        r583 = r512;
        r36 = r96;
        r50 = r183;
        r55 = r202;
        r93 = r492;
        r49 = r106;
        r20 = r126;
        r124 = r134;
        r105 = r143;
        r18 = r152;
        r132 = r482;
        r14 = r51;
        r48 = r264;
        goto L52
    L86:
        r95 = null;
        goto L87
    L81:
        r263 = false;
        goto L82
    L88:
        r126 = r20;
        r143 = r262;
        r183 = r50;
        r202 = r04;
        r05 = r16;
        r264 = r94;
        r96 = r37;
        r38 = r253;
        r252 = r511;
        r512 = r583;
        goto L89
    L75:
        kotlin.jvm.internal.l.d(r94);
        int r144 = r94.intValue();
        kotlin.jvm.internal.l.d(r106);
        r253 = r03;
        r39 = new C1599h(C1599h.a(r144, r106.intValue()));
        goto L76
    L71:
        r106 = null;
        goto L72
    L67:
        r94 = null;
        goto L68
    L64:
        r492 = r93;
        r125 = null;
        goto L65
    L58:
        C0031z r110 = A.M.f43a;
        r19 = (E) r25.next();     // Catch: IndexOutOfBoundsException -> L123
    L90:
        int r145 = r105;
        C1608q r06 = r16;
        C1608q r127 = r20;
        if (r583 == null) goto L104;
        A.E r111 = r583;
        r8.add(r111.f16a);
        r44.i(r8.size() - 1, r111.f17b);
        int r27 = r06.f15048b - 1;
        boolean r310 = r111.f19d;
        long r97 = r111.f18c;
        if (r310 == false) goto L99;
        r127.e(r27, Math.max(r127.c(r27), (int) (r97 & 4294967295L)));
        int r112 = r06.f15048b;
        if (r112 == 0) goto L98;
        r06.e(r27, r06.f15047a[r112 - 1] + 1);
        goto L104
    L98:
        throw new NoSuchElementException("IntList is empty.");
    L99:
        r127.a((int) (4294967295L & r97));
        int r113 = r06.f15048b;
        if (r113 == 0) goto L103;
        r06.a(r06.f15047a[r113 - 1] + 1);
        goto L104
    L103:
        throw new NoSuchElementException("IntList is empty.");
    L104:
        int r114 = r8.size();
        O[] r135 = new O[r114];
        int r28 = 0;
    L105:
        if (r28 >= r114) goto L107;
        r135[r28] = r44.f(r28);
        r28 = r28 + 1;
        goto L105
    L107:
        int r115 = r06.f15048b;
        int[] r154 = new int[r115];
        int r29 = 0;
    L108:
        if (r29 >= r115) goto L110;
        r154[r29] = 0;
        r29 = r29 + 1;
        goto L108
    L110:
        int r31 = 0;
        int r116 = r06.f15048b;
        int[] r107 = new int[r116];
        int r210 = 0;
    L111:
        if (r210 >= r116) goto L113;
        r107[r210] = r31;
        r210 = r210 + 1;
        r31 = 0;
        goto L111
    L113:
        int[] r98 = r06.f15047a;
        int r62 = r06.f15048b;
        int r46 = r145;
        int r513 = 0;
        int r146 = 0;
        int r162 = 0;
        O[] r136 = r135;
    L114:
        if (r513 >= r62) goto L116;
        int r172 = r98[r513];
        int r184 = r127.c(r513);
        int r185 = r513;
        int r514 = r72;
        int r203 = r72;
        ArrayList r73 = r8;
        ArrayList r212 = r8;
        O[] r82 = r136;
        int[] r254 = r98;
        O[] r243 = r136;
        U.d r137 = r59;
        int r99 = r146;
        int[] r147 = r107;
        G r07 = AbstractC0005b.h(r11, r46, Y0.a.i(r45), Y0.a.h(r45), r184, r514, r56, r73, r82, r99, r172, r154, r185);
        int r117 = r07.o();
        int r211 = r07.g();
        r147[r185] = r211;
        r162 = r162 + r211;
        r46 = Math.max(r46, r117);
        r137.b(r07);
        r513 = r185 + 1;
        r59 = r137;
        r107 = r147;
        r146 = r172;
        r62 = r62;
        r72 = r203;
        r8 = r212;
        r136 = r243;
        r98 = r254;
        r45 = r45;
        r127 = r127;
        r11 = r11;
        goto L114
    L116:
        U.d r138 = r59;
        int r213 = r46;
        int[] r148 = r107;
        A.S r542 = r11;
        if (r138.l() == false) goto L119;
        A.S r08 = r542;
        int r108 = 0;
        r162 = 0;
    L120:
        InterfaceC0012f r09 = r08.f67b;
        int r118 = AbstractC0984a.w(((r138.f6956c - 1) * r56.G(r09.a())) + r162, Y0.a.i(r222), Y0.a.g(r222));
        r09.c(r118, r56, r148, r154);
        return r56.i(AbstractC0984a.w(r108, Y0.a.j(r222), Y0.a.h(r222)), r118, r322, new A.L(0, r138));
    L119:
        r108 = r213;
        r08 = r542;
        goto L120
    L47:
        r26 = false;
        goto L48
    L49:
        r17 = null;
        goto L50
    L42:
        r92 = null;
        goto L43
    L38:
        r102 = null;
        goto L39
    L34:
        r332 = r13;
        r59 = r9;
        r322 = r10;
        r15 = null;
        goto L35
    L27:
        C0031z r163 = A.M.f43a;
        E r164 = (E) r25.next();     // Catch: IndexOutOfBoundsException -> L30
    L31:
        r582 = r12;
        r13 = r164;
    L30:
        r164 = null;
        goto L31
    L18:
        r24 = null;
        goto L19
    L14:
        r53 = null;
        goto L15
    L136:
        return r56.i(0, 0, r10, C0017k.f148e);
    L122:
        return r56.i(0, 0, r10, C0017k.f147d);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [B5.f, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r3v5, types: [B5.f, kotlin.jvm.internal.m] */
    @Override // B0.F
    public final int j(InterfaceC0063m r9, List r10, int r11) {
        ArrayList r102 = AbstractC0124f.l(r9);
        A.S r02 = this.f415a;
        r02.getClass();
        List r12 = (List) AbstractC1545k.w0(1, r102);
        E r22 = null;
        if (r12 == null) goto L5;
        E r13 = (E) AbstractC1545k.v0(r12);
    L6:
        List r32 = (List) AbstractC1545k.w0(2, r102);
        if (r32 == null) goto L9;
        r22 = (E) AbstractC1545k.v0(r32);
    L9:
        r02.f71f.b(r13, r22, AbstractC0552a.l(r11, 0, 13));
        List r103 = (List) AbstractC1545k.v0(r102);
        if (r103 != null) goto L13;
        r103 = C1553s.f14914a;
    L13:
        return (int) (A.M.b(r103, r02.f73i, r02.f72h, r11, r9.G(r02.f68c), r9.G(r02.f70e), r02.f71f) >> 32);
    L5:
        r13 = null;
        goto L6
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f415a + ')';
    }
}
