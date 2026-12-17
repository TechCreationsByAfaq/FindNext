package androidx.datastore.preferences.protobuf;

import K.C0272m;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class N implements X {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f9177n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final Unsafe f9178o = null;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f9179a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f9180b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9181c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9182d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0660a f9183e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9184f;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public final int f9185h;

    /* renamed from: i, reason: collision with root package name */
    public final int f9186i;
    public final P j;

    /* renamed from: k, reason: collision with root package name */
    public final C f9187k;

    /* renamed from: l, reason: collision with root package name */
    public final f0 f9188l;

    /* renamed from: m, reason: collision with root package name */
    public final J f9189m;

    static {
        f9177n = new int[0];
        f9178o = k0.i();
    }

    public N(int[] r12, Object[] r22, int r32, int r42, AbstractC0660a r52, int[] r6, int r7, int r8, P r9, C r10, f0 r11, C0674o r122, J r13) {
        this.f9179a = r12;
        this.f9180b = r22;
        this.f9181c = r32;
        this.f9182d = r42;
        this.f9184f = r52 instanceof AbstractC0680v;
        this.g = r6;
        this.f9185h = r7;
        this.f9186i = r8;
        this.j = r9;
        this.f9187k = r10;
        this.f9188l = r11;
        this.f9183e = r52;
        this.f9189m = r13;
    }

    public static long A(long r12, Object r32) {
        return ((Long) k0.f9261c.h(r12, r32)).longValue();
    }

    public static Field G(Class r52, String r6) {
        return r52.getDeclaredField(r6);
    L4:
        Field[] r02 = r52.getDeclaredFields();
        int r12 = r02.length;
        int r22 = 0;
    L5:
        if (r22 >= r12) goto L10;
        Field r32 = r02[r22];
        if (r6.equals(r32.getName()) == true) goto L8;
        r22 = r22 + 1;
        goto L5
    L8:
        return r32;
    L10:
        StringBuilder r62 = S0.r.v("Field ", r6, " for ");
        r62.append(r52.getName());
        r62.append(" not found. Known fields are ");
        r62.append(Arrays.toString(r02));
        throw new RuntimeException(r62.toString());
    }

    public static int L(int r12) {
        return (r12 & 267386880) >>> 20;
    }

    public static boolean p(Object r12) {
        if (r12 != null) goto L6;
        return false;
    L6:
        if ((r12 instanceof AbstractC0680v) == true) goto L8;
        return true;
    L8:
        return ((AbstractC0680v) r12).i();
    }

    public static N x(W r33, P r34, C r35, f0 r36, C0674o r37, J r38) {
        String r02 = r33.c();
        int r12 = r02.length();
        char r52 = 55296;
        if (r02.charAt(0) < 55296) goto L8;
        int r32 = 1;
    L5:
        int r6 = r32 + 1;
        if (r02.charAt(r32) < 55296) goto L9;
        r32 = r6;
    L9:
        int r39 = r6 + 1;
        int r62 = r02.charAt(r6);
        if (r62 < 55296) goto L16;
        int r63 = r62 & 8191;
        int r8 = 13;
    L12:
        int r9 = r39 + 1;
        char r310 = r02.charAt(r39);
        if (r310 < 55296) goto L15;
        r63 = r63 | ((r310 & 8191) << r8);
        r8 = r8 + 13;
        r39 = r9;
        goto L12
    L15:
        r62 = r63 | (r310 << r8);
        r39 = r9;
    L16:
        if (r62 != 0) goto L18;
        int r82 = 0;
        int r10 = 0;
        int r11 = 0;
        int r122 = 0;
        int r13 = 0;
        int r15 = 0;
        int[] r14 = f9177n;
        int r64 = 0;
    L75:
        Unsafe r92 = f9178o;
        Object[] r16 = r33.b();
        Class<?> r22 = r33.a().getClass();
        int[] r7 = new int[r10 * 3];
        Object[] r102 = new Object[r10 * 2];
        int r19 = r15 + r11;
        int r21 = r15;
        int r222 = r19;
        int r112 = 0;
        int r20 = 0;
    L76:
        if (r39 >= r12) goto L200;
        int r23 = r39 + 1;
        int r311 = r02.charAt(r39);
        if (r311 < r52) goto L84;
        int r312 = r311 & 8191;
        int r42 = r23;
        int r232 = 13;
    L80:
        int r25 = r42 + 1;
        char r43 = r02.charAt(r42);
        if (r43 < r52) goto L83;
        r312 = r312 | ((r43 & 8191) << r232);
        r232 = r232 + 13;
        r42 = r25;
        goto L80
    L83:
        r311 = r312 | (r43 << r232);
        int r44 = r25;
    L85:
        int r233 = r44 + 1;
        int r45 = r02.charAt(r44);
        if (r45 < r52) goto L92;
        int r46 = r45 & 8191;
        int r53 = r233;
        int r234 = 13;
    L88:
        int r26 = r53 + 1;
        char r54 = r02.charAt(r53);
        int r27 = r12;
        if (r54 < 55296) goto L91;
        r46 = r46 | ((r54 & 8191) << r234);
        r234 = r234 + 13;
        r53 = r26;
        r12 = r27;
        goto L88
    L91:
        r45 = r46 | (r54 << r234);
        int r17 = r26;
    L93:
        int r55 = r45 & 255;
        int r235 = r15;
        if ((r45 & 1024) == 0) goto L97;
        r14[r112] = r20;
        r112 = r112 + 1;
    L97:
        if (r55 < 51) goto L130;
        int r152 = r17 + 1;
        int r18 = r02.charAt(r17);
        int r262 = r112;
        char r113 = 55296;
        if (r18 < 55296) goto L105;
        int r110 = r18 & 8191;
        int r30 = 13;
    L101:
        int r31 = r152 + 1;
        char r153 = r02.charAt(r152);
        if (r153 < r113) goto L104;
        r110 = r110 | ((r153 & 8191) << r30);
        r30 = r30 + 13;
        r152 = r31;
        r113 = 55296;
        goto L101
    L104:
        r18 = r110 | (r153 << r30);
        r152 = r31;
    L105:
        int r114 = r55 - 51;
        int r302 = r152;
        if (r114 != 9) goto L108;
    L118:
        int r154 = r82 + 1;
        r102[((r20 / 3) * 2) + 1] = r16[r82];
    L117:
        r82 = r154;
    L119:
        int r111 = r18 * 2;
        Object r115 = r16[r111];
        if ((r115 instanceof Field) == false) goto L123;
        Field r116 = (Field) r115;
    L122:
        int r155 = r122;
        int r117 = (int) r92.objectFieldOffset(r116);
        int r118 = r111 + 1;
        Object r123 = r16[r118];
        int r28 = r82;
        if ((r123 instanceof Field) == false) goto L128;
        Field r124 = (Field) r123;
    L129:
        int r83 = (int) r92.objectFieldOffset(r124);
        int r119 = r117;
        int r252 = r302;
        int r120 = 0;
        int r303 = r13;
        int r282 = r155;
        int r156 = r28;
    L186:
        int r125 = r20 + 1;
        r7[r20] = r311;
        int r313 = r20 + 2;
        if ((r45 & 512) == 0) goto L189;
        int r132 = 536870912;
    L190:
        String r29 = r02;
        if ((r45 & 256) == 0) goto L193;
        int r03 = 268435456;
    L194:
        int r04 = r03 | r132;
        if ((r45 & 2048) == 0) goto L197;
        int r47 = Integer.MIN_VALUE;
    L198:
        r7[r125] = ((r04 | r47) | (r55 << 20)) | r119;
        r20 = r20 + 3;
        r7[r313] = (r120 << 20) | r83;
        r82 = r156;
        r15 = r235;
        r39 = r252;
        r112 = r262;
        r12 = r27;
        r122 = r282;
        r02 = r29;
        r13 = r303;
        r52 = 55296;
        goto L76
    L197:
        r47 = 0;
        goto L198
    L193:
        r03 = 0;
        goto L194
    L189:
        r132 = 0;
        goto L190
    L128:
        r124 = G(r22, (String) r123);
        r16[r118] = r124;
        goto L129
    L123:
        r116 = G(r22, (String) r115);
        r16[r111] = r116;
        goto L122
    L108:
        if (r114 == 17) goto L118;
        if (r114 != 12) goto L119;
        if (AbstractC1756i.c(r33.d(), 1) == false) goto L115;
    L116:
        r154 = r82 + 1;
        r102[((r20 / 3) * 2) + 1] = r16[r82];
        goto L117
    L115:
        if ((r45 & 2048) == 0) goto L119;
    L130:
        r262 = r112;
        int r157 = r122;
        int r1110 = r82 + 1;
        Field r126 = G(r22, (String) r16[r82]);
        r303 = r13;
        if (r55 != 9) goto L133;
    L134:
        r282 = r157;
        r102[((r20 / 3) * 2) + 1] = r126.getType();
    L162:
        int r84 = (int) r92.objectFieldOffset(r126);
        if ((r45 & 4096) != 0) goto L165;
    L179:
        r156 = r1110;
        int r1111 = 1048575;
        r252 = r17;
        r120 = 0;
    L181:
        if (r55 >= 18) goto L183;
    L185:
        int r322 = r1111;
        r119 = r84;
        r83 = r322;
        goto L186
    L183:
        if (r55 > 49) goto L185;
        r14[r222] = r84;
        r222 = r222 + 1;
        goto L185
    L165:
        if (r55 > 17) goto L179;
        int r127 = r17 + 1;
        int r121 = r02.charAt(r17);
        if (r121 < 55296) goto L173;
        int r128 = r121 & 8191;
        int r24 = 13;
    L169:
        int r253 = r127 + 1;
        char r129 = r02.charAt(r127);
        if (r129 < 55296) goto L172;
        r128 = r128 | ((r129 & 8191) << r24);
        r24 = r24 + 13;
        r127 = r253;
        goto L169
    L172:
        r121 = r128 | (r129 << r24);
        r127 = r253;
    L173:
        int r254 = (r121 / 32) + (r64 * 2);
        Object r133 = r16[r254];
        if ((r133 instanceof Field) == false) goto L177;
        Field r134 = (Field) r133;
    L176:
        r156 = r1110;
        r252 = r127;
        r1111 = (int) r92.objectFieldOffset(r134);
        r120 = r121 % 32;
        goto L181
    L177:
        r134 = G(r22, (String) r133);
        r16[r254] = r134;
        goto L176
    L133:
        if (r55 == 17) goto L134;
        if (r55 != 27) goto L138;
    L139:
        r282 = r157;
        int r85 = r82 + 2;
        r102[((r20 / 3) * 2) + 1] = r16[r1110];
    L159:
        r1110 = r85;
        goto L162
    L138:
        if (r55 == 49) goto L139;
        if (r55 != 12) goto L143;
    L154:
        r282 = r157;
        if (r33.d() != 1) goto L157;
    L158:
        r85 = r82 + 2;
        r102[((r20 / 3) * 2) + 1] = r16[r1110];
        goto L159
    L157:
        if ((r45 & 2048) == 0) goto L162;
    L143:
        if (r55 == 30) goto L154;
        if (r55 == 44) goto L154;
        if (r55 != 50) goto L152;
        int r135 = r21 + 1;
        r14[r21] = r20;
        int r212 = (r20 / 3) * 2;
        int r283 = r82 + 2;
        r102[r212] = r16[r1110];
        if ((r45 & 2048) == 0) goto L153;
        r1110 = r82 + 3;
        r102[r212 + 1] = r16[r283];
        r21 = r135;
        goto L152
    L153:
        r21 = r135;
        r1110 = r283;
    L152:
        r282 = r157;
        goto L162
    L92:
        r27 = r12;
        r17 = r233;
        goto L93
    L84:
        r44 = r23;
        goto L85
    L200:
        return new N(r7, r102, r122, r13, r33.a(), r14, r15, r19, r34, r35, r36, r37, r38);
    L18:
        int r65 = r39 + 1;
        int r314 = r02.charAt(r39);
        if (r314 < 55296) goto L25;
        int r315 = r314 & 8191;
        int r86 = 13;
    L21:
        int r93 = r65 + 1;
        char r66 = r02.charAt(r65);
        if (r66 < 55296) goto L24;
        r315 = r315 | ((r66 & 8191) << r86);
        r86 = r86 + 13;
        r65 = r93;
        goto L21
    L24:
        r314 = r315 | (r66 << r86);
        r65 = r93;
    L25:
        int r87 = r65 + 1;
        int r67 = r02.charAt(r65);
        if (r67 < 55296) goto L32;
        int r68 = r67 & 8191;
        int r94 = 13;
    L28:
        int r103 = r87 + 1;
        char r88 = r02.charAt(r87);
        if (r88 < 55296) goto L31;
        r68 = r68 | ((r88 & 8191) << r94);
        r94 = r94 + 13;
        r87 = r103;
        goto L28
    L31:
        r67 = r68 | (r88 << r94);
        r87 = r103;
    L32:
        int r95 = r87 + 1;
        int r89 = r02.charAt(r87);
        if (r89 < 55296) goto L39;
        int r810 = r89 & 8191;
        int r104 = 13;
    L35:
        int r1112 = r95 + 1;
        char r96 = r02.charAt(r95);
        if (r96 < 55296) goto L38;
        r810 = r810 | ((r96 & 8191) << r104);
        r104 = r104 + 13;
        r95 = r1112;
        goto L35
    L38:
        r89 = r810 | (r96 << r104);
        r95 = r1112;
    L39:
        int r105 = r95 + 1;
        int r97 = r02.charAt(r95);
        if (r97 < 55296) goto L46;
        int r98 = r97 & 8191;
        int r1113 = 13;
    L42:
        int r1210 = r105 + 1;
        char r106 = r02.charAt(r105);
        if (r106 < 55296) goto L45;
        r98 = r98 | ((r106 & 8191) << r1113);
        r1113 = r1113 + 13;
        r105 = r1210;
        goto L42
    L45:
        r97 = r98 | (r106 << r1113);
        r105 = r1210;
    L46:
        int r1114 = r105 + 1;
        r10 = r02.charAt(r105);
        if (r10 < 55296) goto L53;
        int r107 = r10 & 8191;
        int r1211 = 13;
    L49:
        int r136 = r1114 + 1;
        char r1115 = r02.charAt(r1114);
        if (r1115 < 55296) goto L52;
        r107 = r107 | ((r1115 & 8191) << r1211);
        r1211 = r1211 + 13;
        r1114 = r136;
        goto L49
    L52:
        r10 = r107 | (r1115 << r1211);
        r1114 = r136;
    L53:
        int r1212 = r1114 + 1;
        r11 = r02.charAt(r1114);
        if (r11 < 55296) goto L60;
        int r1116 = r11 & 8191;
        int r137 = 13;
    L56:
        int r142 = r1212 + 1;
        char r1213 = r02.charAt(r1212);
        if (r1213 < 55296) goto L59;
        r1116 = r1116 | ((r1213 & 8191) << r137);
        r137 = r137 + 13;
        r1212 = r142;
        goto L56
    L59:
        r11 = r1116 | (r1213 << r137);
        r1212 = r142;
    L60:
        int r138 = r1212 + 1;
        int r1214 = r02.charAt(r1212);
        if (r1214 < 55296) goto L67;
        int r1215 = r1214 & 8191;
        int r143 = 13;
    L63:
        int r158 = r138 + 1;
        char r139 = r02.charAt(r138);
        if (r139 < 55296) goto L66;
        r1215 = r1215 | ((r139 & 8191) << r143);
        r143 = r143 + 13;
        r138 = r158;
        goto L63
    L66:
        r1214 = r1215 | (r139 << r143);
        r138 = r158;
    L67:
        int r144 = r138 + 1;
        int r1310 = r02.charAt(r138);
        if (r1310 < 55296) goto L74;
        int r1311 = r1310 & 8191;
        int r159 = 13;
    L70:
        int r162 = r144 + 1;
        char r145 = r02.charAt(r144);
        if (r145 < 55296) goto L73;
        r1311 = r1311 | ((r145 & 8191) << r159);
        r159 = r159 + 13;
        r144 = r162;
        goto L70
    L73:
        r1310 = r1311 | (r145 << r159);
        r144 = r162;
    L74:
        int r1510 = (r314 * 2) + r67;
        r64 = r314;
        r39 = r144;
        r14 = new int[(r1310 + r11) + r1214];
        r122 = r89;
        r82 = r1510;
        r15 = r1310;
        r13 = r97;
        goto L75
    L8:
        r6 = 1;
        goto L9
    }

    public static long y(int r22) {
        return r22 & 1048575;
    }

    public static int z(long r12, Object r32) {
        return ((Integer) k0.f9261c.h(r12, r32)).intValue();
    }

    public final int B(int r8) {
        if (r8 >= this.f9181c) goto L5;
        return -1;
    L5:
        if (r8 > this.f9182d) goto L22;
        int[] r02 = this.f9179a;
        int r22 = (r02.length / 3) - 1;
        int r32 = 0;
    L7:
        if (r32 > r22) goto L24;
        int r42 = (r22 + r32) >>> 1;
        int r52 = r42 * 3;
        int r6 = r02[r52];
        if (r8 == r6) goto L23;
        if (r8 < r6) goto L12;
        r32 = r42 + 1;
        goto L7
    L12:
        r22 = r42 - 1;
        goto L7
    L23:
        return r52;
    L24:
        return -1;
    L22:
        return -1;
    }

    public final void C(Object r22, long r32, C0272m r52, X r6, C0673n r7) {
        this.f9187k.getClass();
        InterfaceC0681w r23 = C.b(r32, r22);
        int r33 = r52.f3276b;
        if ((r33 & 7) != 3) goto L14;
    L4:
        AbstractC0680v r42 = r6.d();
        r52.f(r42, r6, r7);
        r6.b(r42);
        ((V) r23).add(r42);
        AbstractC0669j r43 = (AbstractC0669j) r52.f3279e;
        if (r43.c() == true) goto L19;
        if (r52.f3278d != 0) goto L20;
        int r44 = r43.u();
        if (r44 == r33) goto L4;
        r52.f3278d = r44;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw C0684z.b();
    }

    public final void D(Object r32, int r42, C0272m r52, X r6, C0673n r7) {
        this.f9187k.getClass();
        InterfaceC0681w r33 = C.b(r42 & 1048575, r32);
        int r43 = r52.f3276b;
        if ((r43 & 7) != 2) goto L14;
    L4:
        AbstractC0680v r02 = r6.d();
        r52.h(r02, r6, r7);
        r6.b(r02);
        ((V) r33).add(r02);
        AbstractC0669j r03 = (AbstractC0669j) r52.f3279e;
        if (r03.c() == true) goto L19;
        if (r52.f3278d != 0) goto L20;
        int r04 = r03.u();
        if (r04 == r43) goto L4;
        r52.f3278d = r04;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw C0684z.b();
    }

    public final void E(int r52, C0272m r6, Object r7) {
        if ((536870912 & r52) == 0) goto L5;
        boolean r02 = true;
    L7:
        if (r02 == false) goto L10;
        r6.U(2);
        k0.o(r7, r52 & 1048575, ((AbstractC0669j) r6.f3279e).t());
        return;
    L10:
        if (this.f9184f == false) goto L12;
        r6.U(2);
        k0.o(r7, r52 & 1048575, ((AbstractC0669j) r6.f3279e).s());
        return;
    L12:
        k0.o(r7, r52 & 1048575, r6.l());
        return;
    L5:
        r02 = false;
        goto L7
    }

    public final void F(int r6, C0272m r7, Object r8) {
        if ((536870912 & r6) == 0) goto L5;
        boolean r02 = true;
    L6:
        C r42 = this.f9187k;
        if (r02 == false) goto L9;
        r42.getClass();
        r7.N(C.b(r6 & 1048575, r8), true);
        return;
    L9:
        r42.getClass();
        r7.N(C.b(r6 & 1048575, r8), false);
        return;
    L5:
        r02 = false;
        goto L6
    }

    public final void H(int r52, Object r6) {
        int r53 = this.f9179a[r52 + 2];
        long r02 = 1048575 & r53;
        if (r02 != 1048575) goto L5;
        return;
    L5:
        k0.m(r6, (1 << (r53 >>> 20)) | k0.f9261c.f(r02, r6), r02);
    }

    public final void I(Object r32, int r42, int r52) {
        int[] r02 = this.f9179a;
        k0.m(r32, r42, r02[r52 + 2] & 1048575);
    }

    public final void J(Object r42, int r52, AbstractC0660a r6) {
        f9178o.putObject(r42, M(r52) & 1048575, r6);
        H(r52, r42);
    }

    public final void K(Object r42, int r52, int r6, AbstractC0660a r7) {
        f9178o.putObject(r42, M(r6) & 1048575, r7);
        I(r42, r52, r6);
    }

    public final int M(int r22) {
        int[] r02 = this.f9179a;
        return r02[r22 + 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(Object r32, F r33) {
        N r6 = this;
        Object r7 = r32;
        int r9 = 1;
        int[] r11 = r6.f9179a;
        int r12 = r11.length;
        Unsafe r13 = f9178o;
        int r14 = 1048575;
        int r02 = 1048575;
        int r15 = 0;
        int r52 = 0;
    L3:
        if (r52 >= r12) goto L241;
        int r22 = r6.M(r52);
        int r42 = r11[r52];
        int r34 = L(r22);
        if (r34 > 17) goto L13;
        int r152 = r11[r52 + 2];
        int r10 = r152 & r14;
        if (r10 == r02) goto L12;
        if (r10 != r14) goto L10;
        r15 = 0;
    L11:
        r02 = r10;
        goto L12
    L10:
        r15 = r13.getInt(r7, r10);
    L12:
        int r102 = r9 << (r152 >>> 20);
        int r153 = r15;
        int r17 = r102;
        int r103 = r02;
    L14:
        long r16 = r22 & r14;
        switch(r34) {
            case 0: goto L237;
            case 1: goto L234;
            case 2: goto L231;
            case 3: goto L228;
            case 4: goto L225;
            case 5: goto L222;
            case 6: goto L219;
            case 7: goto L216;
            case 8: goto L210;
            case 9: goto L207;
            case 10: goto L204;
            case 11: goto L201;
            case 12: goto L198;
            case 13: goto L195;
            case 14: goto L192;
            case 15: goto L189;
            case 16: goto L186;
            case 17: goto L183;
            case 18: goto L182;
            case 19: goto L181;
            case 20: goto L180;
            case 21: goto L179;
            case 22: goto L178;
            case 23: goto L177;
            case 24: goto L176;
            case 25: goto L175;
            case 26: goto L174;
            case 27: goto L173;
            case 28: goto L172;
            case 29: goto L171;
            case 30: goto L170;
            case 31: goto L169;
            case 32: goto L168;
            case 33: goto L167;
            case 34: goto L166;
            case 35: goto L165;
            case 36: goto L164;
            case 37: goto L163;
            case 38: goto L162;
            case 39: goto L161;
            case 40: goto L160;
            case 41: goto L159;
            case 42: goto L158;
            case 43: goto L157;
            case 44: goto L156;
            case 45: goto L155;
            case 46: goto L154;
            case 47: goto L153;
            case 48: goto L152;
            case 49: goto L151;
            case 50: goto L75;
            case 51: goto L73;
            case 52: goto L70;
            case 53: goto L67;
            case 54: goto L64;
            case 55: goto L61;
            case 56: goto L58;
            case 57: goto L55;
            case 58: goto L52;
            case 59: goto L46;
            case 60: goto L43;
            case 61: goto L40;
            case 62: goto L37;
            case 63: goto L34;
            case 64: goto L31;
            case 65: goto L28;
            case 66: goto L25;
            case 67: goto L22;
            case 68: goto L19;
            default: goto L16;
        };
    L16:
        N r92 = r6;
        int r23 = r12;
        int r26 = r153;
    L17:
        int r122 = r52;
    L240:
        r52 = r122 + 3;
        r6 = r92;
        r02 = r103;
        r12 = r23;
        r15 = r26;
        r9 = 1;
        r14 = 1048575;
        goto L3
    L75:
        Object r03 = r13.getObject(r7, r16);
        if (r03 == null) goto L150;
        Object r18 = r6.f9180b[(r52 / 3) * 2];
        r6.f9189m.getClass();
        G r19 = ((H) r18).f9171a;
        C0671l r24 = (C0671l) r33.f9167a;
        r24.getClass();
        Iterator r04 = ((I) r03).entrySet().iterator();
    L79:
        if (r04.hasNext() == false) goto L150;
        Map.Entry r35 = (Map.Entry) r04.next();
        r24.Q0(r42, 2);
        Object r142 = r35.getKey();
        Object r93 = r35.getValue();
        int r172 = C0676q.f9276c;
        int r192 = C0671l.w0(1);
        Iterator r173 = r04;
        p0 r05 = s0.f9287d;
        int r20 = r42;
        o0 r43 = r19.f9168a;
        if (r43 != r05) goto L83;
        r192 = r192 * 2;
    L83:
        int r232 = r12;
        int r262 = r153;
        switch(r43.ordinal()) {
            case 0: goto L114;
            case 1: goto L113;
            case 2: goto L112;
            case 3: goto L111;
            case 4: goto L110;
            case 5: goto L109;
            case 6: goto L108;
            case 7: goto L107;
            case 8: goto L104;
            case 9: goto L102;
            case 10: goto L101;
            case 11: goto L97;
            case 12: goto L95;
            case 13: goto L94;
            case 14: goto L92;
            case 15: goto L90;
            case 16: goto L89;
            case 17: goto L87;
            default: goto L86;
        };
    L87:
        long r27 = ((Long) r142).longValue();
        int r143 = C0671l.A0((r27 << 1) ^ (r27 >> 63));
    L88:
        int r62 = r143;
    L115:
        int r63 = r62 + r192;
        int r144 = C0671l.w0(2);
        q0 r154 = r19.f9169b;
        if (r154 != r05) goto L119;
        r144 = r144 * 2;
    L119:
        switch(r154.ordinal()) {
            case 0: goto L148;
            case 1: goto L147;
            case 2: goto L146;
            case 3: goto L145;
            case 4: goto L144;
            case 5: goto L143;
            case 6: goto L142;
            case 7: goto L141;
            case 8: goto L137;
            case 9: goto L136;
            case 10: goto L135;
            case 11: goto L130;
            case 12: goto L129;
            case 13: goto L128;
            case 14: goto L126;
            case 15: goto L124;
            case 16: goto L123;
            case 17: goto L122;
            default: goto L121;
        };
    L122:
        long r242 = ((Long) r93).longValue();
        G r72 = r19;
        int r06 = C0671l.A0((r242 << 1) ^ (r242 >> 63));
    L149:
        r24.S0((r06 + r144) + r63);
        Object r07 = r35.getKey();
        Object r110 = r35.getValue();
        C0676q.b(r24, r43, 1, r07);
        C0676q.b(r24, r154, 2, r110);
        r19 = r72;
        r04 = r173;
        r42 = r20;
        r12 = r232;
        r153 = r262;
        goto L79
    L123:
        int r73 = ((Integer) r93).intValue();
        r06 = C0671l.y0((r73 >> 31) ^ (r73 << 1));
        r72 = r19;
        goto L149
    L124:
        ((Long) r93).getClass();
        r72 = r19;
    L125:
        r06 = 8;
        goto L149
    L126:
        ((Integer) r93).getClass();
        r72 = r19;
    L127:
        r06 = 4;
        goto L149
    L128:
        r72 = r19;
        r06 = C0671l.A0(((Integer) r93).intValue());
        goto L149
    L129:
        r72 = r19;
        r06 = C0671l.y0(((Integer) r93).intValue());
        goto L149
    L130:
        r72 = r19;
        if ((r93 instanceof C0666g) == false) goto L134;
        int r08 = ((C0666g) r93).size();
        int r111 = C0671l.y0(r08);
    L133:
        r06 = r08 + r111;
        goto L149
    L134:
        r08 = ((byte[]) r93).length;
        r111 = C0671l.y0(r08);
        goto L133
    L135:
        r72 = r19;
        r08 = ((AbstractC0680v) ((AbstractC0660a) r93)).a(null);
        r111 = C0671l.y0(r08);
        goto L133
    L136:
        r72 = r19;
        r06 = ((AbstractC0680v) ((AbstractC0660a) r93)).a(null);
        goto L149
    L137:
        r72 = r19;
        if ((r93 instanceof C0666g) == false) goto L140;
        r08 = ((C0666g) r93).size();
        r111 = C0671l.y0(r08);
        goto L133
    L140:
        r06 = C0671l.v0((String) r93);
        goto L149
    L141:
        r72 = r19;
        ((Boolean) r93).getClass();
        r06 = 1;
        goto L149
    L142:
        r72 = r19;
        ((Integer) r93).getClass();
        goto L127
    L143:
        r72 = r19;
        ((Long) r93).getClass();
        goto L125
    L144:
        r72 = r19;
        r06 = C0671l.A0(((Integer) r93).intValue());
        goto L149
    L145:
        r72 = r19;
        r06 = C0671l.A0(((Long) r93).longValue());
        goto L149
    L146:
        r72 = r19;
        r06 = C0671l.A0(((Long) r93).longValue());
        goto L149
    L147:
        r72 = r19;
        ((Float) r93).getClass();
        goto L127
    L148:
        r72 = r19;
        ((Double) r93).getClass();
        goto L125
    L121:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L89:
        int r145 = ((Integer) r142).intValue();
        r143 = C0671l.y0((r145 << 1) ^ (r145 >> 31));
        goto L88
    L90:
        ((Long) r142).getClass();
    L91:
        r62 = 8;
        goto L115
    L92:
        ((Integer) r142).getClass();
    L93:
        r62 = 4;
        goto L115
    L94:
        r62 = C0671l.A0(((Integer) r142).intValue());
        goto L115
    L95:
        r62 = C0671l.y0(((Integer) r142).intValue());
        goto L115
    L101:
        int r64 = ((AbstractC0680v) ((AbstractC0660a) r142)).a(null);
        int r74 = C0671l.y0(r64);
    L99:
        r62 = r64 + r74;
        goto L115
    L102:
        r62 = ((AbstractC0680v) ((AbstractC0660a) r142)).a(null);
        goto L115
    L107:
        ((Boolean) r142).getClass();
        r62 = 1;
        goto L115
    L108:
        ((Integer) r142).getClass();
        goto L93
    L109:
        ((Long) r142).getClass();
        goto L91
    L110:
        r62 = C0671l.A0(((Integer) r142).intValue());
        goto L115
    L111:
        r62 = C0671l.A0(((Long) r142).longValue());
        goto L115
    L112:
        r62 = C0671l.A0(((Long) r142).longValue());
        goto L115
    L113:
        ((Float) r142).getClass();
        goto L93
    L114:
        ((Double) r142).getClass();
        goto L91
    L97:
        if ((r142 instanceof C0666g) == false) goto L100;
        r64 = ((C0666g) r142).size();
        r74 = C0671l.y0(r64);
        goto L99
    L100:
        r64 = ((byte[]) r142).length;
        r74 = C0671l.y0(r64);
        goto L99
    L104:
        if ((r142 instanceof C0666g) == false) goto L106;
        r64 = ((C0666g) r142).size();
        r74 = C0671l.y0(r64);
        goto L99
    L106:
        r62 = C0671l.v0((String) r142);
        goto L115
    L86:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L150:
        r23 = r12;
        r26 = r153;
        r92 = this;
        r7 = r32;
        goto L17
    L151:
        r23 = r12;
        r26 = r153;
        r7 = r32;
        r92 = this;
        Y.J(r11[r52], (List) r13.getObject(r7, r16), r33, r92.m(r52));
        goto L17
    L152:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        Y.Q(r11[r52], (List) r13.getObject(r7, r16), r33, true);
        goto L17
    L153:
        r23 = r12;
        r26 = r153;
        boolean r123 = r9;
        r92 = r6;
        Y.P(r11[r52], (List) r13.getObject(r7, r16), r33, r123);
        goto L17
    L154:
        r23 = r12;
        r26 = r153;
        boolean r124 = r9;
        r92 = r6;
        Y.O(r11[r52], (List) r13.getObject(r7, r16), r33, r124);
        goto L17
    L155:
        r23 = r12;
        r26 = r153;
        boolean r125 = r9;
        r92 = r6;
        Y.N(r11[r52], (List) r13.getObject(r7, r16), r33, r125);
        goto L17
    L156:
        r23 = r12;
        r26 = r153;
        boolean r126 = r9;
        r92 = r6;
        Y.F(r11[r52], (List) r13.getObject(r7, r16), r33, r126);
        goto L17
    L157:
        r23 = r12;
        r26 = r153;
        boolean r127 = r9;
        r92 = r6;
        Y.S(r11[r52], (List) r13.getObject(r7, r16), r33, r127);
        goto L17
    L158:
        r23 = r12;
        r26 = r153;
        boolean r128 = r9;
        r92 = r6;
        Y.C(r11[r52], (List) r13.getObject(r7, r16), r33, r128);
        goto L17
    L159:
        r23 = r12;
        r26 = r153;
        boolean r129 = r9;
        r92 = r6;
        Y.G(r11[r52], (List) r13.getObject(r7, r16), r33, r129);
        goto L17
    L160:
        r23 = r12;
        r26 = r153;
        boolean r1210 = r9;
        r92 = r6;
        Y.H(r11[r52], (List) r13.getObject(r7, r16), r33, r1210);
        goto L17
    L161:
        r23 = r12;
        r26 = r153;
        boolean r1211 = r9;
        r92 = r6;
        Y.K(r11[r52], (List) r13.getObject(r7, r16), r33, r1211);
        goto L17
    L162:
        r23 = r12;
        r26 = r153;
        boolean r1212 = r9;
        r92 = r6;
        Y.T(r11[r52], (List) r13.getObject(r7, r16), r33, r1212);
        goto L17
    L163:
        r23 = r12;
        r26 = r153;
        boolean r1213 = r9;
        r92 = r6;
        Y.L(r11[r52], (List) r13.getObject(r7, r16), r33, r1213);
        goto L17
    L164:
        r23 = r12;
        r26 = r153;
        boolean r1214 = r9;
        r92 = r6;
        Y.I(r11[r52], (List) r13.getObject(r7, r16), r33, r1214);
        goto L17
    L165:
        r23 = r12;
        r26 = r153;
        boolean r1215 = r9;
        r92 = r6;
        Y.E(r11[r52], (List) r13.getObject(r7, r16), r33, r1215);
        goto L17
    L166:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.Q(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L167:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.P(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L168:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.O(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L169:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.N(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L170:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.F(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L171:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.S(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L172:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.D(r11[r52], (List) r13.getObject(r7, r16), r33);
        goto L17
    L173:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.M(r11[r52], (List) r13.getObject(r7, r16), r33, r92.m(r52));
        goto L17
    L174:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.R(r11[r52], (List) r13.getObject(r7, r16), r33);
        goto L17
    L175:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.C(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L176:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.G(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L177:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.H(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L178:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.K(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L179:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.T(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L180:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.L(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L181:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.I(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L182:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        Y.E(r11[r52], (List) r13.getObject(r7, r16), r33, false);
        goto L17
    L183:
        r23 = r12;
        r26 = r153;
        r92 = r6;
        r122 = r52;
        if (o(r32, r52, r103, r26, r17) == false) goto L240;
        r33.h(r42, r13.getObject(r7, r16), r92.m(r122));
        goto L240
    L186:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.o(r42, r13.getLong(r7, r16));
        goto L240
    L189:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.n(r42, r13.getInt(r7, r16));
        goto L240
    L192:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.m(r42, r13.getLong(r7, r16));
        goto L240
    L195:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.l(r42, r13.getInt(r7, r16));
        goto L240
    L198:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.d(r42, r13.getInt(r7, r16));
        goto L240
    L201:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.p(r42, r13.getInt(r7, r16));
        goto L240
    L204:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.b(r42, (C0666g) r13.getObject(r7, r16));
        goto L240
    L207:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.k(r42, r13.getObject(r7, r16), r92.m(r122));
        goto L240
    L210:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        Object r09 = r13.getObject(r7, r16);
        if ((r09 instanceof String) == false) goto L215;
        ((C0671l) r33.f9167a).O0(r42, (String) r09);
        goto L240
    L215:
        r33.b(r42, (C0666g) r09);
        goto L240
    L216:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.a(r42, k0.f9261c.c(r16, r7));
        goto L240
    L219:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.e(r42, r13.getInt(r7, r16));
        goto L240
    L222:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.f(r42, r13.getLong(r7, r16));
        goto L240
    L225:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.i(r42, r13.getInt(r7, r16));
        goto L240
    L228:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.q(r42, r13.getLong(r7, r16));
        goto L240
    L231:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.j(r42, r13.getLong(r7, r16));
        goto L240
    L234:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.g(r42, k0.f9261c.e(r16, r7));
        goto L240
    L237:
        r92 = r6;
        r23 = r12;
        r26 = r153;
        r122 = r52;
        if (o(r32, r122, r103, r26, r17) == false) goto L240;
        r33.c(k0.f9261c.d(r16, r7), r42);
        goto L240
    L19:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.h(r42, r13.getObject(r7, r16), r6.m(r52));
        goto L16
    L22:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.o(r42, A(r16, r7));
        goto L16
    L25:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.n(r42, z(r16, r7));
        goto L16
    L28:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.m(r42, A(r16, r7));
        goto L16
    L31:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.l(r42, z(r16, r7));
        goto L16
    L34:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.d(r42, z(r16, r7));
        goto L16
    L37:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.p(r42, z(r16, r7));
        goto L16
    L40:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.b(r42, (C0666g) r13.getObject(r7, r16));
        goto L16
    L43:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.k(r42, r13.getObject(r7, r16), r6.m(r52));
        goto L16
    L46:
        if (r6.q(r7, r42, r52) == false) goto L16;
        Object r010 = r13.getObject(r7, r16);
        if ((r010 instanceof String) == false) goto L50;
        ((C0671l) r33.f9167a).O0(r42, (String) r010);
        goto L16
    L50:
        r33.b(r42, (C0666g) r010);
        goto L16
    L52:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.a(r42, ((Boolean) k0.f9261c.h(r16, r7)).booleanValue());
        goto L16
    L55:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.e(r42, z(r16, r7));
        goto L16
    L58:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.f(r42, A(r16, r7));
        goto L16
    L61:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.i(r42, z(r16, r7));
        goto L16
    L64:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.q(r42, A(r16, r7));
        goto L16
    L67:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.j(r42, A(r16, r7));
        goto L16
    L70:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.g(r42, ((Float) k0.f9261c.h(r16, r7)).floatValue());
        goto L16
    L73:
        if (r6.q(r7, r42, r52) == false) goto L16;
        r33.c(((Double) k0.f9261c.h(r16, r7)).doubleValue(), r42);
        goto L16
    L13:
        r103 = r02;
        r153 = r15;
        r17 = 0;
        goto L14
    L241:
        r6.f9188l.getClass();
        ((AbstractC0680v) r7).unknownFields.d(r33);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void a(Object r11, Object r12) {
        if (p(r11) == false) goto L83;
        r12.getClass();
        int r02 = 0;
    L5:
        int[] r13 = this.f9179a;
        if (r02 >= r13.length) goto L80;
        int r22 = M(r02);
        long r6 = 1048575 & r22;
        int r14 = r13[r02];
        switch(L(r22)) {
            case 0: goto L77;
            case 1: goto L74;
            case 2: goto L71;
            case 3: goto L68;
            case 4: goto L65;
            case 5: goto L62;
            case 6: goto L59;
            case 7: goto L56;
            case 8: goto L53;
            case 9: goto L51;
            case 10: goto L49;
            case 11: goto L46;
            case 12: goto L43;
            case 13: goto L40;
            case 14: goto L37;
            case 15: goto L34;
            case 16: goto L31;
            case 17: goto L29;
            case 18: goto L19;
            case 19: goto L19;
            case 20: goto L19;
            case 21: goto L19;
            case 22: goto L19;
            case 23: goto L19;
            case 24: goto L19;
            case 25: goto L19;
            case 26: goto L19;
            case 27: goto L19;
            case 28: goto L19;
            case 29: goto L19;
            case 30: goto L19;
            case 31: goto L19;
            case 32: goto L19;
            case 33: goto L19;
            case 34: goto L19;
            case 35: goto L19;
            case 36: goto L19;
            case 37: goto L19;
            case 38: goto L19;
            case 39: goto L19;
            case 40: goto L19;
            case 41: goto L19;
            case 42: goto L19;
            case 43: goto L19;
            case 44: goto L19;
            case 45: goto L19;
            case 46: goto L19;
            case 47: goto L19;
            case 48: goto L19;
            case 49: goto L19;
            case 50: goto L18;
            case 51: goto L16;
            case 52: goto L16;
            case 53: goto L16;
            case 54: goto L16;
            case 55: goto L16;
            case 56: goto L16;
            case 57: goto L16;
            case 58: goto L16;
            case 59: goto L16;
            case 60: goto L14;
            case 61: goto L12;
            case 62: goto L12;
            case 63: goto L12;
            case 64: goto L12;
            case 65: goto L12;
            case 66: goto L12;
            case 67: goto L12;
            case 68: goto L10;
            default: goto L79;
        };
    L10:
        u(r02, r11, r12);
        goto L79
    L14:
        u(r02, r11, r12);
        goto L79
    L18:
        Class r15 = Y.f9205a;
        j0 r16 = k0.f9261c;
        Object r23 = r16.h(r6, r11);
        Object r17 = r16.h(r6, r12);
        this.f9189m.getClass();
        k0.o(r11, r6, J.b(r23, r17));
        goto L79
    L19:
        this.f9187k.getClass();
        j0 r18 = k0.f9261c;
        InterfaceC0681w r24 = (InterfaceC0681w) r18.h(r6, r11);
        InterfaceC0681w r19 = (InterfaceC0681w) r18.h(r6, r12);
        V r32 = (V) r24;
        int r42 = r32.f9200c;
        int r52 = ((V) r19).f9200c;
        if (r42 <= 0) goto L26;
        if (r52 <= 0) goto L26;
        if (((AbstractC0661b) r24).f9217a == true) goto L25;
        r24 = r32.d(r52 + r42);
    L25:
        ((AbstractC0661b) r24).addAll(r19);
    L26:
        if (r42 <= 0) goto L28;
        r19 = r24;
    L28:
        k0.o(r11, r6, r19);
        goto L79
    L29:
        t(r02, r11, r12);
        goto L79
    L51:
        t(r02, r11, r12);
        goto L79
    L12:
        if (q(r12, r14, r02) == false) goto L79;
        k0.o(r11, r6, k0.f9261c.h(r6, r12));
        I(r11, r14, r02);
        goto L79
    L16:
        if (q(r12, r14, r02) == false) goto L79;
        k0.o(r11, r6, k0.f9261c.h(r6, r12));
        I(r11, r14, r02);
        goto L79
    L31:
        if (n(r02, r12) == false) goto L79;
        k0.n(r11, r6, k0.f9261c.g(r6, r12));
        H(r02, r11);
        goto L79
    L34:
        if (n(r02, r12) == false) goto L79;
        k0.m(r11, k0.f9261c.f(r6, r12), r6);
        H(r02, r11);
        goto L79
    L37:
        if (n(r02, r12) == false) goto L79;
        k0.n(r11, r6, k0.f9261c.g(r6, r12));
        H(r02, r11);
        goto L79
    L40:
        if (n(r02, r12) == false) goto L79;
        k0.m(r11, k0.f9261c.f(r6, r12), r6);
        H(r02, r11);
        goto L79
    L43:
        if (n(r02, r12) == false) goto L79;
        k0.m(r11, k0.f9261c.f(r6, r12), r6);
        H(r02, r11);
        goto L79
    L46:
        if (n(r02, r12) == false) goto L79;
        k0.m(r11, k0.f9261c.f(r6, r12), r6);
        H(r02, r11);
        goto L79
    L49:
        if (n(r02, r12) == false) goto L79;
        k0.o(r11, r6, k0.f9261c.h(r6, r12));
        H(r02, r11);
        goto L79
    L53:
        if (n(r02, r12) == false) goto L79;
        k0.o(r11, r6, k0.f9261c.h(r6, r12));
        H(r02, r11);
        goto L79
    L56:
        if (n(r02, r12) == false) goto L79;
        j0 r110 = k0.f9261c;
        r110.j(r11, r6, r110.c(r6, r12));
        H(r02, r11);
        goto L79
    L59:
        if (n(r02, r12) == false) goto L79;
        k0.m(r11, k0.f9261c.f(r6, r12), r6);
        H(r02, r11);
        goto L79
    L62:
        if (n(r02, r12) == false) goto L79;
        k0.n(r11, r6, k0.f9261c.g(r6, r12));
        H(r02, r11);
        goto L79
    L65:
        if (n(r02, r12) == false) goto L79;
        k0.m(r11, k0.f9261c.f(r6, r12), r6);
        H(r02, r11);
        goto L79
    L68:
        if (n(r02, r12) == false) goto L79;
        k0.n(r11, r6, k0.f9261c.g(r6, r12));
        H(r02, r11);
        goto L79
    L71:
        if (n(r02, r12) == false) goto L79;
        k0.n(r11, r6, k0.f9261c.g(r6, r12));
        H(r02, r11);
        goto L79
    L74:
        if (n(r02, r12) == false) goto L79;
        j0 r111 = k0.f9261c;
        r111.m(r11, r6, r111.e(r6, r12));
        H(r02, r11);
        goto L79
    L77:
        if (n(r02, r12) == false) goto L79;
        j0 r43 = k0.f9261c;
        r43.l(r11, r6, r43.d(r6, r12));
        H(r02, r11);
    L79:
        r02 = r02 + 3;
        goto L5
    L80:
        Y.A(this.f9188l, r11, r12);
        return;
    L83:
        throw new IllegalArgumentException("Mutating immutable message: " + r11);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void b(Object r9) {
        if (p(r9) == true) goto L6;
        return;
    L6:
        if ((r9 instanceof AbstractC0680v) == false) goto L8;
        AbstractC0680v r02 = (AbstractC0680v) r9;
        r02.d();
        r02.c();
        r02.j();
    L8:
        int[] r03 = this.f9179a;
        int r12 = r03.length;
        int r22 = 0;
    L9:
        if (r22 >= r12) goto L29;
        int r32 = M(r22);
        long r42 = 1048575 & r32;
        int r33 = L(r32);
        if (r33 == 9) goto L26;
        if (r33 == 60) goto L23;
        if (r33 == 68) goto L23;
        switch(r33) {
            case 17: goto L26;
            case 18: goto L21;
            case 19: goto L21;
            case 20: goto L21;
            case 21: goto L21;
            case 22: goto L21;
            case 23: goto L21;
            case 24: goto L21;
            case 25: goto L21;
            case 26: goto L21;
            case 27: goto L21;
            case 28: goto L21;
            case 29: goto L21;
            case 30: goto L21;
            case 31: goto L21;
            case 32: goto L21;
            case 33: goto L21;
            case 34: goto L21;
            case 35: goto L21;
            case 36: goto L21;
            case 37: goto L21;
            case 38: goto L21;
            case 39: goto L21;
            case 40: goto L21;
            case 41: goto L21;
            case 42: goto L21;
            case 43: goto L21;
            case 44: goto L21;
            case 45: goto L21;
            case 46: goto L21;
            case 47: goto L21;
            case 48: goto L21;
            case 49: goto L21;
            case 50: goto L18;
            default: goto L28;
        };
    L18:
        Unsafe r34 = f9178o;
        Object r6 = r34.getObject(r9, r42);
        if (r6 == null) goto L28;
        this.f9189m.getClass();
        J.c(r6);
        r34.putObject(r9, r42, r6);
        goto L28
    L21:
        this.f9187k.getClass();
        C.a(r42, r9);
    L28:
        r22 = r22 + 3;
    L23:
        if (q(r9, r03[r22], r22) == false) goto L28;
        m(r22).b(f9178o.getObject(r9, r42));
    L26:
        if (n(r22, r9) == false) goto L28;
        m(r22).b(f9178o.getObject(r9, r42));
        goto L28
    L29:
        this.f9188l.getClass();
        f0.b(r9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean c(Object r18) {
        int r02 = 1048575;
        int r12 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.f9185h) goto L67;
        int r11 = this.g[r10];
        int[] r22 = this.f9179a;
        int r122 = r22[r11];
        int r13 = M(r11);
        int r23 = r22[r11 + 2];
        int r42 = r23 & 1048575;
        int r14 = 1 << (r23 >>> 20);
        if (r42 == r02) goto L10;
        if (r42 == 1048575) goto L9;
        r12 = f9178o.getInt(r18, r42);
    L9:
        int r16 = r12;
        int r15 = r42;
    L12:
        if ((268435456 & r13) != 0) goto L14;
    L16:
        int r03 = L(r13);
        if (r03 == 9) goto L62;
        if (r03 == 17) goto L62;
        if (r03 != 27) goto L23;
    L51:
        List r04 = (List) k0.f9261c.h(r13 & 1048575, r18);
        if (r04.isEmpty() == true) goto L66;
        X r17 = m(r11);
        int r24 = 0;
    L56:
        if (r24 >= r04.size()) goto L66;
        if (r17.c(r04.get(r24)) == false) goto L59;
        r24 = r24 + 1;
        goto L56
    L59:
        return false;
    L66:
        r10 = r10 + 1;
        r02 = r15;
        r12 = r16;
        goto L4
    L23:
        if (r03 == 60) goto L47;
        if (r03 == 68) goto L47;
        if (r03 == 49) goto L51;
        if (r03 != 50) goto L66;
        Object r05 = k0.f9261c.h(r13 & 1048575, r18);
        this.f9189m.getClass();
        I r06 = (I) r05;
        if (r06.isEmpty() == true) goto L66;
        if (((H) this.f9180b[(r11 / 3) * 2]).f9171a.f9169b.f9290a != t0.f9302o) goto L66;
        Iterator r07 = r06.values().iterator();
        X r19 = null;
    L39:
        if (r07.hasNext() == false) goto L66;
        Object r25 = r07.next();
        if (r19 != null) goto L44;
        r19 = U.f9195c.a(r25.getClass());
    L44:
        if (r19.c(r25) == true) goto L39;
        return false;
    L47:
        if (q(r18, r122, r11) == false) goto L66;
        if (m(r11).c(k0.f9261c.h(r13 & 1048575, r18)) == true) goto L66;
        return false;
    L62:
        if (o(r18, r11, r15, r16, r14) == false) goto L66;
        if (m(r11).c(k0.f9261c.h(r13 & 1048575, r18)) == true) goto L66;
        return false;
    L14:
        if (o(r18, r11, r15, r16, r14) == true) goto L16;
        return false;
    L10:
        r15 = r02;
        r16 = r12;
        goto L12
    L67:
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final AbstractC0680v d() {
        this.j.getClass();
        return ((AbstractC0680v) this.f9183e).k();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void e(Object r12, F r22) {
        r22.getClass();
        N(r12, r22);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int f(AbstractC0680v r12) {
        int[] r02 = this.f9179a;
        int r13 = r02.length;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r13) goto L93;
        int r42 = M(r22);
        int r52 = r02[r22];
        long r6 = 1048575 & r42;
        int r8 = 1237;
        int r10 = 37;
        switch(L(r42)) {
            case 0: goto L91;
            case 1: goto L90;
            case 2: goto L89;
            case 3: goto L88;
            case 4: goto L87;
            case 5: goto L86;
            case 6: goto L85;
            case 7: goto L82;
            case 8: goto L81;
            case 9: goto L78;
            case 10: goto L77;
            case 11: goto L76;
            case 12: goto L75;
            case 13: goto L74;
            case 14: goto L73;
            case 15: goto L72;
            case 16: goto L71;
            case 17: goto L67;
            case 18: goto L66;
            case 19: goto L66;
            case 20: goto L66;
            case 21: goto L66;
            case 22: goto L66;
            case 23: goto L66;
            case 24: goto L66;
            case 25: goto L66;
            case 26: goto L66;
            case 27: goto L66;
            case 28: goto L66;
            case 29: goto L66;
            case 30: goto L66;
            case 31: goto L66;
            case 32: goto L66;
            case 33: goto L66;
            case 34: goto L66;
            case 35: goto L66;
            case 36: goto L66;
            case 37: goto L66;
            case 38: goto L66;
            case 39: goto L66;
            case 40: goto L66;
            case 41: goto L66;
            case 42: goto L66;
            case 43: goto L66;
            case 44: goto L66;
            case 45: goto L66;
            case 46: goto L66;
            case 47: goto L66;
            case 48: goto L66;
            case 49: goto L66;
            case 50: goto L65;
            case 51: goto L63;
            case 52: goto L60;
            case 53: goto L57;
            case 54: goto L54;
            case 55: goto L51;
            case 56: goto L48;
            case 57: goto L45;
            case 58: goto L39;
            case 59: goto L36;
            case 60: goto L33;
            case 61: goto L30;
            case 62: goto L27;
            case 63: goto L24;
            case 64: goto L21;
            case 65: goto L18;
            case 66: goto L15;
            case 67: goto L12;
            case 68: goto L8;
            default: goto L92;
        };
    L65:
        int r33 = r32 * 53;
        int r43 = k0.f9261c.h(r6, r12).hashCode();
    L10:
        r32 = r43 + r33;
        goto L92
    L66:
        r33 = r32 * 53;
        r43 = k0.f9261c.h(r6, r12).hashCode();
        goto L10
    L67:
        Object r44 = k0.f9261c.h(r6, r12);
        if (r44 == null) goto L70;
        r10 = r44.hashCode();
    L70:
        r32 = (r32 * 53) + r10;
        goto L92
    L71:
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(k0.f9261c.g(r6, r12));
        goto L10
    L72:
        r33 = r32 * 53;
        r43 = k0.f9261c.f(r6, r12);
        goto L10
    L73:
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(k0.f9261c.g(r6, r12));
        goto L10
    L74:
        r33 = r32 * 53;
        r43 = k0.f9261c.f(r6, r12);
        goto L10
    L75:
        r33 = r32 * 53;
        r43 = k0.f9261c.f(r6, r12);
        goto L10
    L76:
        r33 = r32 * 53;
        r43 = k0.f9261c.f(r6, r12);
        goto L10
    L77:
        r33 = r32 * 53;
        r43 = k0.f9261c.h(r6, r12).hashCode();
        goto L10
    L78:
        Object r45 = k0.f9261c.h(r6, r12);
        if (r45 == null) goto L70;
        r10 = r45.hashCode();
        goto L70
    L81:
        r33 = r32 * 53;
        r43 = ((String) k0.f9261c.h(r6, r12)).hashCode();
        goto L10
    L82:
        int r34 = r32 * 53;
        boolean r46 = k0.f9261c.c(r6, r12);
        Charset r53 = AbstractC0682x.f9305a;
        if (r46 == true) goto L42;
    L43:
        r32 = r8 + r34;
    L42:
        r8 = 1231;
        goto L43
    L85:
        r33 = r32 * 53;
        r43 = k0.f9261c.f(r6, r12);
        goto L10
    L86:
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(k0.f9261c.g(r6, r12));
        goto L10
    L87:
        r33 = r32 * 53;
        r43 = k0.f9261c.f(r6, r12);
        goto L10
    L88:
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(k0.f9261c.g(r6, r12));
        goto L10
    L89:
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(k0.f9261c.g(r6, r12));
        goto L10
    L90:
        r33 = r32 * 53;
        r43 = Float.floatToIntBits(k0.f9261c.e(r6, r12));
        goto L10
    L91:
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(Double.doubleToLongBits(k0.f9261c.d(r6, r12)));
        goto L10
    L8:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = k0.f9261c.h(r6, r12).hashCode();
        goto L10
    L12:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(A(r6, r12));
        goto L10
    L15:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = z(r6, r12);
        goto L10
    L18:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(A(r6, r12));
        goto L10
    L21:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = z(r6, r12);
        goto L10
    L24:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = z(r6, r12);
        goto L10
    L27:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = z(r6, r12);
        goto L10
    L30:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = k0.f9261c.h(r6, r12).hashCode();
        goto L10
    L33:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = k0.f9261c.h(r6, r12).hashCode();
        goto L10
    L36:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = ((String) k0.f9261c.h(r6, r12)).hashCode();
        goto L10
    L39:
        if (q(r12, r52, r22) == false) goto L92;
        r34 = r32 * 53;
        boolean r47 = ((Boolean) k0.f9261c.h(r6, r12)).booleanValue();
        Charset r54 = AbstractC0682x.f9305a;
        if (r47 == false) goto L43;
    L45:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = z(r6, r12);
        goto L10
    L48:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(A(r6, r12));
        goto L10
    L51:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = z(r6, r12);
        goto L10
    L54:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(A(r6, r12));
        goto L10
    L57:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(A(r6, r12));
        goto L10
    L60:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = Float.floatToIntBits(((Float) k0.f9261c.h(r6, r12)).floatValue());
        goto L10
    L63:
        if (q(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = AbstractC0682x.b(Double.doubleToLongBits(((Double) k0.f9261c.h(r6, r12)).doubleValue()));
    L92:
        r22 = r22 + 3;
        goto L3
    L93:
        this.f9188l.getClass();
        return r12.unknownFields.hashCode() + (r32 * 53);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final boolean g(AbstractC0680v r12, AbstractC0680v r13) {
        int[] r02 = this.f9179a;
        int r14 = r02.length;
        int r32 = 0;
    L3:
        boolean r42 = true;
        if (r32 >= r14) goto L108;
        int r52 = M(r32);
        long r7 = r52 & 1048575;
        switch(L(r52)) {
            case 0: goto L102;
            case 1: goto L97;
            case 2: goto L92;
            case 3: goto L87;
            case 4: goto L82;
            case 5: goto L77;
            case 6: goto L72;
            case 7: goto L67;
            case 8: goto L62;
            case 9: goto L57;
            case 10: goto L52;
            case 11: goto L47;
            case 12: goto L42;
            case 13: goto L37;
            case 14: goto L32;
            case 15: goto L27;
            case 16: goto L22;
            case 17: goto L17;
            case 18: goto L15;
            case 19: goto L15;
            case 20: goto L15;
            case 21: goto L15;
            case 22: goto L15;
            case 23: goto L15;
            case 24: goto L15;
            case 25: goto L15;
            case 26: goto L15;
            case 27: goto L15;
            case 28: goto L15;
            case 29: goto L15;
            case 30: goto L15;
            case 31: goto L15;
            case 32: goto L15;
            case 33: goto L15;
            case 34: goto L15;
            case 35: goto L15;
            case 36: goto L15;
            case 37: goto L15;
            case 38: goto L15;
            case 39: goto L15;
            case 40: goto L15;
            case 41: goto L15;
            case 42: goto L15;
            case 43: goto L15;
            case 44: goto L15;
            case 45: goto L15;
            case 46: goto L15;
            case 47: goto L15;
            case 48: goto L15;
            case 49: goto L15;
            case 50: goto L14;
            case 51: goto L8;
            case 52: goto L8;
            case 53: goto L8;
            case 54: goto L8;
            case 55: goto L8;
            case 56: goto L8;
            case 57: goto L8;
            case 58: goto L8;
            case 59: goto L8;
            case 60: goto L8;
            case 61: goto L8;
            case 62: goto L8;
            case 63: goto L8;
            case 64: goto L8;
            case 65: goto L8;
            case 66: goto L8;
            case 67: goto L8;
            case 68: goto L8;
            default: goto L105;
        };
    L8:
        long r53 = r02[r32 + 2] & 1048575;
        j0 r9 = k0.f9261c;
        if (r9.f(r53, r12) == r9.f(r53, r13)) goto L11;
    L13:
        r42 = false;
        goto L105
    L11:
        if (Y.B(r9.h(r7, r12), r9.h(r7, r13)) == false) goto L13;
    L14:
        j0 r43 = k0.f9261c;
        r42 = Y.B(r43.h(r7, r12), r43.h(r7, r13));
        goto L105
    L15:
        j0 r44 = k0.f9261c;
        r42 = Y.B(r44.h(r7, r12), r44.h(r7, r13));
    L105:
        if (r42 == false) goto L106;
        r32 = r32 + 3;
        goto L3
    L106:
        return false;
    L17:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r54 = k0.f9261c;
        if (Y.B(r54.h(r7, r12), r54.h(r7, r13)) == false) goto L13;
    L22:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r55 = k0.f9261c;
        if (r55.g(r7, r12) != r55.g(r7, r13)) goto L13;
    L27:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r56 = k0.f9261c;
        if (r56.f(r7, r12) != r56.f(r7, r13)) goto L13;
    L32:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r57 = k0.f9261c;
        if (r57.g(r7, r12) != r57.g(r7, r13)) goto L13;
    L37:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r58 = k0.f9261c;
        if (r58.f(r7, r12) != r58.f(r7, r13)) goto L13;
    L42:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r59 = k0.f9261c;
        if (r59.f(r7, r12) != r59.f(r7, r13)) goto L13;
    L47:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r510 = k0.f9261c;
        if (r510.f(r7, r12) != r510.f(r7, r13)) goto L13;
    L52:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r511 = k0.f9261c;
        if (Y.B(r511.h(r7, r12), r511.h(r7, r13)) == false) goto L13;
    L57:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r512 = k0.f9261c;
        if (Y.B(r512.h(r7, r12), r512.h(r7, r13)) == false) goto L13;
    L62:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r513 = k0.f9261c;
        if (Y.B(r513.h(r7, r12), r513.h(r7, r13)) == false) goto L13;
    L67:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r514 = k0.f9261c;
        if (r514.c(r7, r12) != r514.c(r7, r13)) goto L13;
    L72:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r515 = k0.f9261c;
        if (r515.f(r7, r12) != r515.f(r7, r13)) goto L13;
    L77:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r516 = k0.f9261c;
        if (r516.g(r7, r12) != r516.g(r7, r13)) goto L13;
    L82:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r517 = k0.f9261c;
        if (r517.f(r7, r12) != r517.f(r7, r13)) goto L13;
    L87:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r518 = k0.f9261c;
        if (r518.g(r7, r12) != r518.g(r7, r13)) goto L13;
    L92:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r519 = k0.f9261c;
        if (r519.g(r7, r12) != r519.g(r7, r13)) goto L13;
    L97:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r520 = k0.f9261c;
        if (Float.floatToIntBits(r520.e(r7, r12)) != Float.floatToIntBits(r520.e(r7, r13))) goto L13;
    L102:
        if (j(r12, r13, r32) == false) goto L13;
        j0 r521 = k0.f9261c;
        if (Double.doubleToLongBits(r521.d(r7, r12)) != Double.doubleToLongBits(r521.d(r7, r13))) goto L13;
    L108:
        this.f9188l.getClass();
        if (r12.unknownFields.equals(r13.unknownFields) == true) goto L111;
        return false;
    L111:
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final void h(Object r22, C0272m r32, C0673n r42) {
        r42.getClass();
        if (p(r22) == false) goto L7;
        r(this.f9188l, r22, r32, r42);
        return;
    L7:
        throw new IllegalArgumentException("Mutating immutable message: " + r22);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public final int i(AbstractC0680v r17) {
        Unsafe r8 = f9178o;
        int r10 = 1048575;
        int r02 = 1048575;
        int r12 = 0;
        int r11 = 0;
        int r122 = 0;
    L3:
        int[] r22 = this.f9179a;
        if (r11 >= r22.length) goto L198;
        int r32 = M(r11);
        int r42 = L(r32);
        int r13 = r22[r11];
        int r23 = r22[r11 + 2];
        int r52 = r23 & r10;
        if (r42 > 17) goto L13;
        if (r52 == r02) goto L12;
        if (r52 != r10) goto L10;
        r12 = 0;
    L11:
        r02 = r52;
        goto L12
    L10:
        r12 = r8.getInt(r17, r52);
    L12:
        int r14 = r02;
        int r15 = r12;
        int r53 = 1 << (r23 >>> 20);
    L14:
        long r24 = r32 & r10;
        if (r42 < r.f9279b.a()) goto L17;
        r.f9280c.a();
    L17:
        switch(r42) {
            case 0: goto L195;
            case 1: goto L192;
            case 2: goto L189;
            case 3: goto L186;
            case 4: goto L183;
            case 5: goto L180;
            case 6: goto L177;
            case 7: goto L174;
            case 8: goto L168;
            case 9: goto L165;
            case 10: goto L162;
            case 11: goto L159;
            case 12: goto L156;
            case 13: goto L153;
            case 14: goto L150;
            case 15: goto L147;
            case 16: goto L144;
            case 17: goto L141;
            case 18: goto L139;
            case 19: goto L138;
            case 20: goto L137;
            case 21: goto L136;
            case 22: goto L135;
            case 23: goto L134;
            case 24: goto L133;
            case 25: goto L132;
            case 26: goto L131;
            case 27: goto L130;
            case 28: goto L129;
            case 29: goto L128;
            case 30: goto L127;
            case 31: goto L126;
            case 32: goto L125;
            case 33: goto L124;
            case 34: goto L123;
            case 35: goto L120;
            case 36: goto L117;
            case 37: goto L114;
            case 38: goto L111;
            case 39: goto L108;
            case 40: goto L105;
            case 41: goto L102;
            case 42: goto L99;
            case 43: goto L96;
            case 44: goto L93;
            case 45: goto L90;
            case 46: goto L87;
            case 47: goto L84;
            case 48: goto L80;
            case 49: goto L79;
            case 50: goto L78;
            case 51: goto L76;
            case 52: goto L73;
            case 53: goto L70;
            case 54: goto L67;
            case 55: goto L64;
            case 56: goto L61;
            case 57: goto L58;
            case 58: goto L55;
            case 59: goto L48;
            case 60: goto L45;
            case 61: goto L42;
            case 62: goto L39;
            case 63: goto L36;
            case 64: goto L33;
            case 65: goto L30;
            case 66: goto L27;
            case 67: goto L24;
            case 68: goto L20;
            default: goto L197;
        };
    L78:
        Object r03 = r8.getObject(r17, r24);
        Object r16 = this.f9180b[(r11 / 3) * 2];
        this.f9189m.getClass();
        int r04 = J.a(r13, r03, r16);
    L22:
        r122 = r122 + r04;
        goto L197
    L79:
        r04 = Y.j(r13, (List) r8.getObject(r17, r24), m(r11));
        goto L22
    L80:
        int r05 = Y.t((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        int r18 = C0671l.w0(r13);
        int r25 = C0671l.y0(r05);
    L83:
        r122 = r122 + ((r25 + r18) + r05);
        goto L197
    L84:
        r05 = Y.r((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L87:
        r05 = Y.i((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L90:
        r05 = Y.g((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L93:
        r05 = Y.e((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L96:
        r05 = Y.w((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L99:
        r05 = Y.b((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L102:
        r05 = Y.g((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L105:
        r05 = Y.i((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L108:
        r05 = Y.l((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L111:
        r05 = Y.y((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L114:
        r05 = Y.n((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L117:
        r05 = Y.g((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L120:
        r05 = Y.i((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = C0671l.w0(r13);
        r25 = C0671l.y0(r05);
        goto L83
    L123:
        r04 = Y.s(r13, (List) r8.getObject(r17, r24));
        goto L22
    L124:
        r04 = Y.q(r13, (List) r8.getObject(r17, r24));
        goto L22
    L125:
        r04 = Y.h(r13, (List) r8.getObject(r17, r24));
        goto L22
    L126:
        r04 = Y.f(r13, (List) r8.getObject(r17, r24));
        goto L22
    L127:
        r04 = Y.d(r13, (List) r8.getObject(r17, r24));
        goto L22
    L128:
        r04 = Y.v(r13, (List) r8.getObject(r17, r24));
        goto L22
    L129:
        r04 = Y.c(r13, (List) r8.getObject(r17, r24));
        goto L22
    L130:
        r04 = Y.p(r13, (List) r8.getObject(r17, r24), m(r11));
        goto L22
    L131:
        r04 = Y.u(r13, (List) r8.getObject(r17, r24));
        goto L22
    L132:
        r04 = Y.a(r13, (List) r8.getObject(r17, r24));
        goto L22
    L133:
        r04 = Y.f(r13, (List) r8.getObject(r17, r24));
        goto L22
    L134:
        r04 = Y.h(r13, (List) r8.getObject(r17, r24));
        goto L22
    L135:
        r04 = Y.k(r13, (List) r8.getObject(r17, r24));
        goto L22
    L136:
        r04 = Y.x(r13, (List) r8.getObject(r17, r24));
        goto L22
    L137:
        r04 = Y.m(r13, (List) r8.getObject(r17, r24));
        goto L22
    L138:
        r04 = Y.f(r13, (List) r8.getObject(r17, r24));
        goto L22
    L139:
        r04 = Y.h(r13, (List) r8.getObject(r17, r24));
        goto L22
    L20:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.n0(r13, (AbstractC0660a) r8.getObject(r17, r24), m(r11));
        goto L22
    L24:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.t0(r13, A(r24, r17));
        goto L22
    L27:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.s0(r13, z(r24, r17));
        goto L22
    L30:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.r0(r13);
        goto L22
    L33:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.q0(r13);
        goto L22
    L36:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.j0(r13, z(r24, r17));
        goto L22
    L39:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.x0(r13, z(r24, r17));
        goto L22
    L42:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.h0(r13, (C0666g) r8.getObject(r17, r24));
        goto L22
    L45:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = Y.o(r13, r8.getObject(r17, r24), m(r11));
        goto L22
    L48:
        if (q(r17, r13, r11) == false) goto L197;
        Object r06 = r8.getObject(r17, r24);
        if ((r06 instanceof C0666g) == false) goto L53;
        int r07 = C0671l.h0(r13, (C0666g) r06);
    L52:
        r122 = r07 + r122;
        goto L197
    L53:
        r07 = C0671l.u0(r13, (String) r06);
        goto L52
    L55:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.g0(r13);
        goto L22
    L58:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.k0(r13);
        goto L22
    L61:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.l0(r13);
        goto L22
    L64:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.o0(r13, z(r24, r17));
        goto L22
    L67:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.z0(r13, A(r24, r17));
        goto L22
    L70:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.p0(r13, A(r24, r17));
        goto L22
    L73:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.m0(r13);
        goto L22
    L76:
        if (q(r17, r13, r11) == false) goto L197;
        r04 = C0671l.i0(r13);
        goto L22
    L141:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.n0(r13, (AbstractC0660a) r8.getObject(r17, r24), m(r11));
        goto L22
    L144:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.t0(r13, r8.getLong(r17, r24));
        goto L22
    L147:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.s0(r13, r8.getInt(r17, r24));
        goto L22
    L150:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.r0(r13);
        goto L22
    L153:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.q0(r13);
        goto L22
    L156:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.j0(r13, r8.getInt(r17, r24));
        goto L22
    L159:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.x0(r13, r8.getInt(r17, r24));
        goto L22
    L162:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.h0(r13, (C0666g) r8.getObject(r17, r24));
        goto L22
    L165:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = Y.o(r13, r8.getObject(r17, r24), m(r11));
        goto L22
    L168:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        Object r08 = r8.getObject(r17, r24);
        if ((r08 instanceof C0666g) == false) goto L172;
        r07 = C0671l.h0(r13, (C0666g) r08);
        goto L52
    L172:
        r07 = C0671l.u0(r13, (String) r08);
        goto L52
    L174:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.g0(r13);
        goto L22
    L177:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.k0(r13);
        goto L22
    L180:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.l0(r13);
        goto L22
    L183:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.o0(r13, r8.getInt(r17, r24));
        goto L22
    L186:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.z0(r13, r8.getLong(r17, r24));
        goto L22
    L189:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.p0(r13, r8.getLong(r17, r24));
        goto L22
    L192:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.m0(r13);
        goto L22
    L195:
        if (o(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = C0671l.i0(r13);
    L197:
        r11 = r11 + 3;
        r02 = r14;
        r12 = r15;
        r10 = 1048575;
        goto L3
    L13:
        r14 = r02;
        r15 = r12;
        r53 = 0;
        goto L14
    L198:
        this.f9188l.getClass();
        return r17.unknownFields.b() + r122;
    }

    public final boolean j(AbstractC0680v r12, AbstractC0680v r22, int r32) {
        if (n(r32, r12) != n(r32, r22)) goto L5;
        return true;
    L5:
        return false;
    }

    public final void k(int r32, Object r42, Object r52) {
        int r53 = this.f9179a[r32];
        if (k0.f9261c.h(M(r32) & 1048575, r42) != null) goto L5;
        return;
    L5:
        l(r32);
    }

    public final void l(int r22) {
        Object[] r02 = this.f9180b;
        if (r02[((r22 / 3) * 2) + 1] != null) goto L6;
        return;
    L6:
        throw new ClassCastException();
    }

    public final X m(int r42) {
        int r43 = (r42 / 3) * 2;
        Object[] r02 = this.f9180b;
        X r12 = (X) r02[r43];
        if (r12 == null) goto L5;
        return r12;
    L5:
        X r13 = U.f9195c.a((Class) r02[r43 + 1]);
        r02[r43] = r13;
        return r13;
    }

    public final boolean n(int r8, Object r9) {
        int r02 = this.f9179a[r8 + 2];
        long r22 = r02 & 1048575;
        if (r22 != 1048575) goto L83;
        int r82 = M(r8);
        long r03 = r82 & 1048575;
        switch(L(r82)) {
            case 0: goto L79;
            case 1: goto L75;
            case 2: goto L71;
            case 3: goto L67;
            case 4: goto L63;
            case 5: goto L59;
            case 6: goto L55;
            case 7: goto L53;
            case 8: goto L42;
            case 9: goto L39;
            case 10: goto L37;
            case 11: goto L33;
            case 12: goto L29;
            case 13: goto L25;
            case 14: goto L21;
            case 15: goto L17;
            case 16: goto L13;
            case 17: goto L9;
            default: goto L7;
        };
    L42:
        Object r83 = k0.f9261c.h(r03, r9);
        if ((r83 instanceof String) == false) goto L47;
        return !((String) r83).isEmpty();
    L47:
        if ((r83 instanceof C0666g) == false) goto L51;
        return !C0666g.f9239c.equals(r83);
    L51:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (k0.f9261c.h(r03, r9) != null) goto L11;
        return false;
    L11:
        return true;
    L13:
        if (k0.f9261c.g(r03, r9) != 0) goto L15;
        return false;
    L15:
        return true;
    L17:
        if (k0.f9261c.f(r03, r9) != 0) goto L19;
        return false;
    L19:
        return true;
    L21:
        if (k0.f9261c.g(r03, r9) != 0) goto L23;
        return false;
    L23:
        return true;
    L25:
        if (k0.f9261c.f(r03, r9) != 0) goto L27;
        return false;
    L27:
        return true;
    L29:
        if (k0.f9261c.f(r03, r9) != 0) goto L31;
        return false;
    L31:
        return true;
    L33:
        if (k0.f9261c.f(r03, r9) != 0) goto L35;
        return false;
    L35:
        return true;
    L37:
        return !C0666g.f9239c.equals(k0.f9261c.h(r03, r9));
    L39:
        if (k0.f9261c.h(r03, r9) != null) goto L41;
        return false;
    L41:
        return true;
    L53:
        return k0.f9261c.c(r03, r9);
    L55:
        if (k0.f9261c.f(r03, r9) != 0) goto L57;
        return false;
    L57:
        return true;
    L59:
        if (k0.f9261c.g(r03, r9) != 0) goto L61;
        return false;
    L61:
        return true;
    L63:
        if (k0.f9261c.f(r03, r9) != 0) goto L65;
        return false;
    L65:
        return true;
    L67:
        if (k0.f9261c.g(r03, r9) != 0) goto L69;
        return false;
    L69:
        return true;
    L71:
        if (k0.f9261c.g(r03, r9) != 0) goto L73;
        return false;
    L73:
        return true;
    L75:
        if (Float.floatToRawIntBits(k0.f9261c.e(r03, r9)) != 0) goto L77;
        return false;
    L77:
        return true;
    L79:
        if (Double.doubleToRawLongBits(k0.f9261c.d(r03, r9)) != 0) goto L81;
        return false;
    L81:
        return true;
    L83:
        if (((1 << (r02 >>> 20)) & k0.f9261c.f(r22, r9)) != 0) goto L85;
        return false;
    L85:
        return true;
    }

    public final boolean o(Object r22, int r32, int r42, int r52, int r6) {
        if (r42 != 1048575) goto L7;
        return n(r32, r22);
    L7:
        if ((r52 & r6) == 0) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean q(Object r32, int r42, int r52) {
        if (k0.f9261c.f(this.f9179a[r52 + 2] & 1048575, r32) != r42) goto L5;
        return true;
    L5:
        return false;
    }

    public final void r(f0 r20, Object r21, C0272m r22, C0673n r23) {
        int[] r12 = this.g;
        int r13 = this.f9186i;
        int r14 = this.f9185h;
        e0 r15 = null;
    L144:
        int r16 = r22.c();     // Catch: Throwable -> L41
        int r7 = B(r16);     // Catch: Throwable -> L41
        if (r7 < 0) goto L7;
        int r32 = M(r7);     // Catch: Throwable -> L41
        int r24 = L(r32);     // Catch: C0683y -> L31 Throwable -> L41
        AbstractC0669j r42 = (AbstractC0669j) r22.f3279e;
        C r52 = this.f9187k;
        switch(r24) {
            case 0: goto L120;
            case 1: goto L119;
            case 2: goto L118;
            case 3: goto L117;
            case 4: goto L116;
            case 5: goto L115;
            case 6: goto L114;
            case 7: goto L113;
            case 8: goto L112;
            case 9: goto L111;
            case 10: goto L110;
            case 11: goto L109;
            case 12: goto L108;
            case 13: goto L107;
            case 14: goto L106;
            case 15: goto L105;
            case 16: goto L104;
            case 17: goto L103;
            case 18: goto L102;
            case 19: goto L101;
            case 20: goto L100;
            case 21: goto L99;
            case 22: goto L98;
            case 23: goto L97;
            case 24: goto L96;
            case 25: goto L95;
            case 26: goto L94;
            case 27: goto L93;
            case 28: goto L92;
            case 29: goto L91;
            case 30: goto L90;
            case 31: goto L89;
            case 32: goto L88;
            case 33: goto L87;
            case 34: goto L86;
            case 35: goto L85;
            case 36: goto L84;
            case 37: goto L83;
            case 38: goto L82;
            case 39: goto L81;
            case 40: goto L80;
            case 41: goto L79;
            case 42: goto L78;
            case 43: goto L77;
            case 44: goto L76;
            case 45: goto L75;
            case 46: goto L74;
            case 47: goto L73;
            case 48: goto L72;
            case 49: goto L68;
            case 50: goto L148;
            case 51: goto L59;
            case 52: goto L58;
            case 53: goto L57;
            case 54: goto L56;
            case 55: goto L55;
            case 56: goto L54;
            case 57: goto L53;
            case 58: goto L52;
            case 59: goto L51;
            case 60: goto L50;
            case 61: goto L49;
            case 62: goto L48;
            case 63: goto L47;
            case 64: goto L46;
            case 65: goto L45;
            case 66: goto L44;
            case 67: goto L43;
            case 68: goto L39;
            default: goto L29;
        };
    L29:
        if (r15 != null) goto L32;
        r20.getClass();     // Catch: C0683y -> L31 Throwable -> L41
        r15 = f0.a(r21);     // Catch: C0683y -> L31 Throwable -> L41
    L32:
        r20.getClass();     // Catch: C0683y -> L31 Throwable -> L41
        if (f0.c(0, r22, r15) == false) goto L34;
    L40:
        int r18 = r14;
    L133:
        r14 = r18;
    L34:
        if (r14 >= r13) goto L36;
        k(r12[r14], r21, r15);
        r14 = r14 + 1;
        goto L34
    L36:
        if (r15 == null) goto L170;
        ((AbstractC0680v) r21).unknownFields = r15;
        return;
    L170:
        return;
    L39:
        AbstractC0660a r25 = (AbstractC0660a) w(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        X r33 = m(r7);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(3);     // Catch: C0683y -> L31 Throwable -> L41
        r22.f(r25, r33, r23);     // Catch: C0683y -> L31 Throwable -> L41
        K(r21, r16, r7, r25);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L43:
        long r26 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(0);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r26, Long.valueOf(r42.r()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L44:
        long r27 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(0);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r27, Integer.valueOf(r42.q()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L45:
        long r28 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(1);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r28, Long.valueOf(r42.p()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L46:
        long r29 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(5);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r29, Integer.valueOf(r42.o()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L47:
        r22.U(0);     // Catch: C0683y -> L31 Throwable -> L41
        int r210 = r42.i();     // Catch: C0683y -> L31 Throwable -> L41
        l(r7);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, y(r32), Integer.valueOf(r210));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L48:
        long r211 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(0);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r211, Integer.valueOf(r42.v()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L49:
        k0.o(r21, y(r32), r22.l());     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L50:
        AbstractC0660a r212 = (AbstractC0660a) w(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        X r34 = m(r7);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(2);     // Catch: C0683y -> L31 Throwable -> L41
        r22.h(r212, r34, r23);     // Catch: C0683y -> L31 Throwable -> L41
        K(r21, r16, r7, r212);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L51:
        E(r32, r22, r21);     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L52:
        long r213 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(0);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r213, Boolean.valueOf(r42.f()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L53:
        long r214 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(5);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r214, Integer.valueOf(r42.j()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L54:
        long r215 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(1);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r215, Long.valueOf(r42.k()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L55:
        long r216 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(0);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r216, Integer.valueOf(r42.m()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L56:
        long r217 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(0);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r217, Long.valueOf(r42.w()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L57:
        long r218 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(0);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r218, Long.valueOf(r42.n()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L58:
        long r219 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(5);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r219, Float.valueOf(r42.l()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L59:
        long r220 = y(r32);     // Catch: C0683y -> L31 Throwable -> L41
        r22.U(1);     // Catch: C0683y -> L31 Throwable -> L41
        k0.o(r21, r220, Double.valueOf(r42.h()));     // Catch: C0683y -> L31 Throwable -> L41
        I(r21, r16, r7);     // Catch: C0683y -> L31 Throwable -> L41
        goto L40
    L72:
        r18 = r14;
        long r17 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.L(C.b(r17, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L73:
        r18 = r14;
        long r19 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.J(C.b(r19, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L74:
        r18 = r14;
        long r110 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.H(C.b(r110, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L75:
        r18 = r14;
        long r111 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.F(C.b(r111, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L76:
        r18 = r14;
        long r221 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        InterfaceC0681w r222 = C.b(r221, r21);     // Catch: Throwable -> L70 C0683y -> L141
        r22.r(r222);     // Catch: Throwable -> L70 C0683y -> L141
        l(r7);     // Catch: Throwable -> L70 C0683y -> L141
        Y.z(r21, r16, r222, r15, r20);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L77:
        r18 = r14;
        long r112 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.P(C.b(r112, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L78:
        r18 = r14;
        long r113 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.j(C.b(r113, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L79:
        r18 = r14;
        long r114 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.v(C.b(r114, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L80:
        r18 = r14;
        long r115 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.x(C.b(r115, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L81:
        r18 = r14;
        long r116 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.B(C.b(r116, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L82:
        r18 = r14;
        long r117 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.R(C.b(r117, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L83:
        r18 = r14;
        long r118 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.D(C.b(r118, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L84:
        r18 = r14;
        long r119 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.z(C.b(r119, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L85:
        r18 = r14;
        long r120 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.p(C.b(r120, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L86:
        r18 = r14;
        long r121 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.L(C.b(r121, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L87:
        r18 = r14;
        long r122 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.J(C.b(r122, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L88:
        r18 = r14;
        long r123 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.H(C.b(r123, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L89:
        r18 = r14;
        long r124 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.F(C.b(r124, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L90:
        r18 = r14;
        long r223 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        InterfaceC0681w r224 = C.b(r223, r21);     // Catch: Throwable -> L70 C0683y -> L141
        r22.r(r224);     // Catch: Throwable -> L70 C0683y -> L141
        l(r7);     // Catch: Throwable -> L70 C0683y -> L141
        Y.z(r21, r16, r224, r15, r20);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L91:
        r18 = r14;
        long r125 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.P(C.b(r125, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L92:
        r18 = r14;
        long r126 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.n(C.b(r126, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L93:
        r18 = r14;
        D(r21, r32, r22, m(r7), r23);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L94:
        r18 = r14;
        F(r32, r22, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L95:
        r18 = r14;
        long r127 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.j(C.b(r127, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L96:
        r18 = r14;
        long r128 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.v(C.b(r128, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L97:
        r18 = r14;
        long r129 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.x(C.b(r129, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L98:
        r18 = r14;
        long r130 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.B(C.b(r130, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L99:
        r18 = r14;
        long r131 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.R(C.b(r131, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L100:
        r18 = r14;
        long r132 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.D(C.b(r132, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L101:
        r18 = r14;
        long r133 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.z(C.b(r133, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L102:
        r18 = r14;
        long r134 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r52.getClass();     // Catch: Throwable -> L70 C0683y -> L141
        r22.p(C.b(r134, r21));     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L103:
        r18 = r14;
        AbstractC0660a r135 = (AbstractC0660a) v(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        X r225 = m(r7);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(3);     // Catch: Throwable -> L70 C0683y -> L141
        r22.f(r135, r225, r23);     // Catch: Throwable -> L70 C0683y -> L141
        J(r21, r7, r135);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L104:
        r18 = r14;
        long r136 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(0);     // Catch: Throwable -> L70 C0683y -> L141
        k0.n(r21, r136, r42.r());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L105:
        r18 = r14;
        long r137 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(0);     // Catch: Throwable -> L70 C0683y -> L141
        k0.m(r21, r42.q(), r137);     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L106:
        r18 = r14;
        long r138 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(1);     // Catch: Throwable -> L70 C0683y -> L141
        k0.n(r21, r138, r42.p());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L107:
        r18 = r14;
        long r139 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(5);     // Catch: Throwable -> L70 C0683y -> L141
        k0.m(r21, r42.o(), r139);     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L108:
        r18 = r14;
        r22.U(0);     // Catch: Throwable -> L70 C0683y -> L141
        int r140 = r42.i();     // Catch: Throwable -> L70 C0683y -> L141
        l(r7);     // Catch: Throwable -> L70 C0683y -> L141
        k0.m(r21, r140, y(r32));     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L109:
        r18 = r14;
        long r141 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(0);     // Catch: Throwable -> L70 C0683y -> L141
        k0.m(r21, r42.v(), r141);     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L110:
        r18 = r14;
        k0.o(r21, y(r32), r22.l());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L111:
        r18 = r14;
        AbstractC0660a r142 = (AbstractC0660a) v(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        X r226 = m(r7);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(2);     // Catch: Throwable -> L70 C0683y -> L141
        r22.h(r142, r226, r23);     // Catch: Throwable -> L70 C0683y -> L141
        J(r21, r7, r142);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L112:
        r18 = r14;
        E(r32, r22, r21);     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L113:
        r18 = r14;
        long r143 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(0);     // Catch: Throwable -> L70 C0683y -> L141
        k0.f9261c.j(r21, r143, r42.f());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L114:
        r18 = r14;
        long r144 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(5);     // Catch: Throwable -> L70 C0683y -> L141
        k0.m(r21, r42.j(), r144);     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L115:
        r18 = r14;
        long r145 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(1);     // Catch: Throwable -> L70 C0683y -> L141
        k0.n(r21, r145, r42.k());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L116:
        r18 = r14;
        long r146 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(0);     // Catch: Throwable -> L70 C0683y -> L141
        k0.m(r21, r42.m(), r146);     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L117:
        r18 = r14;
        long r147 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(0);     // Catch: Throwable -> L70 C0683y -> L141
        k0.n(r21, r147, r42.w());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L118:
        r18 = r14;
        long r148 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(0);     // Catch: Throwable -> L70 C0683y -> L141
        k0.n(r21, r148, r42.n());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L119:
        r18 = r14;
        long r149 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(5);     // Catch: Throwable -> L70 C0683y -> L141
        k0.f9261c.m(r21, r149, r42.l());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L120:
        r18 = r14;
        long r53 = y(r32);     // Catch: Throwable -> L70 C0683y -> L141
        r22.U(1);     // Catch: Throwable -> L70 C0683y -> L141
        k0.f9261c.l(r21, r53, r42.h());     // Catch: Throwable -> L70 C0683y -> L141
        H(r7, r21);     // Catch: Throwable -> L70 C0683y -> L141
        goto L133
    L148:
        Object r43 = this.f9180b[(r7 / 3) * 2];     // Catch: Throwable -> L41 C0683y -> L66
        int r72 = 0;
        s(r21, r7, r43, r23, r22);     // Catch: Throwable -> L41 C0683y -> L140
    L65:
        r18 = r14;
        int r1410 = r72;
    L152:
        r20.getClass();     // Catch: Throwable -> L70
        if (r15 != null) goto L126;
        r15 = f0.a(r21);     // Catch: Throwable -> L70
    L126:
        if (f0.c(r1410, r22, r15) == true) goto L133;
        int r1411 = r18;
    L128:
        if (r1411 >= r13) goto L130;
        k(r12[r1411], r21, r15);
        r1411 = r1411 + 1;
        goto L128
    L130:
        if (r15 == null) goto L171;
        ((AbstractC0680v) r21).unknownFields = r15;
        return;
    L171:
        return;
    L70:
        th = th;
    L134:
        int r1412 = r18;
    L135:
        if (r1412 >= r13) goto L137;
        k(r12[r1412], r21, r15);
        r1412 = r1412 + 1;
        goto L135
    L137:
        if (r15 == null) goto L139;
        r20.getClass();
        ((AbstractC0680v) r21).unknownFields = r15;
    L139:
        throw th;
    L66:
        r72 = 0;
        goto L65
    L68:
        r18 = r14;
        r1410 = 0;
        C(r21, y(r32), r22, m(r7), r23);     // Catch: Throwable -> L70 C0683y -> L141
    L31:
        r18 = r14;
        r1410 = 0;
        goto L152
    L7:
        if (r16 == Integer.MAX_VALUE) goto L8;
        r20.getClass();     // Catch: Throwable -> L41
        if (r15 != null) goto L18;
        r15 = f0.a(r21);     // Catch: Throwable -> L41
    L18:
        if (f0.c(0, r22, r15) == true) goto L144;
    L20:
        if (r14 >= r13) goto L22;
        k(r12[r14], r21, r15);
        r14 = r14 + 1;
        goto L20
    L22:
        if (r15 == null) goto L169;
        ((AbstractC0680v) r21).unknownFields = r15;
        return;
    L169:
        return;
    L8:
        if (r14 >= r13) goto L10;
        k(r12[r14], r21, r15);
        r14 = r14 + 1;
        goto L8
    L10:
        if (r15 == null) goto L168;
        r20.getClass();
        ((AbstractC0680v) r21).unknownFields = r15;
        return;
    L168:
        return;
    L41:
        th = th;
        r18 = r14;
        goto L134
    }

    public final void s(Object r9, int r10, Object r11, C0673n r12, C0272m r13) {
        long r02 = M(r10) & 1048575;
        Object r102 = k0.f9261c.h(r02, r9);
        J r22 = this.f9189m;
        if (r102 != null) goto L5;
        r22.getClass();
        r102 = I.f9172b.f();
        k0.o(r9, r02, r102);
    L8:
        r22.getClass();
        I r103 = (I) r102;
        G r92 = ((H) r11).f9171a;
        r13.U(2);
        AbstractC0669j r03 = (AbstractC0669j) r13.f3279e;
        int r14 = r03.e(r03.v());
        Object r23 = "";
        G1.h r32 = r92.f9170c;
        Object r42 = r32;
    L37:
        int r52 = r13.c();     // Catch: Throwable -> L22
        if (r52 == Integer.MAX_VALUE) goto L32;
        if (r03.c() == true) goto L32;
        if (r52 != 1) goto L16;
        r23 = r13.t(r92.f9168a, null, null);     // Catch: Throwable -> L22 C0683y -> L27
        goto L37
    L16:
        if (r52 == 2) goto L24;
        if (r13.V() == true) goto L37;
        throw new C0684z("Unable to parse map entry.");     // Catch: Throwable -> L22 C0683y -> L27
    L28:
        if (r13.V() == true) goto L37;
        throw new C0684z("Unable to parse map entry.");     // Catch: Throwable -> L22
    L24:
        r42 = r13.t(r92.f9169b, r32.getClass(), r12);     // Catch: Throwable -> L22 C0683y -> L27
    L32:
        r103.put(r23, r42);     // Catch: Throwable -> L22
        r03.d(r14);
        return;
    L22:
        th = move-exception;
        r03.d(r14);
        throw th;
    L5:
        r22.getClass();
        if (((I) r102).f9173a == true) goto L8;
        I r33 = I.f9172b.f();
        J.b(r33, r102);
        k0.o(r9, r02, r33);
        r102 = r33;
        goto L8
    }

    public final void t(int r6, Object r7, Object r8) {
        if (n(r6, r8) == true) goto L5;
        return;
    L5:
        long r02 = M(r6) & 1048575;
        Unsafe r22 = f9178o;
        Object r32 = r22.getObject(r8, r02);
        if (r32 == null) goto L21;
        X r82 = m(r6);
        if (n(r6, r7) == false) goto L10;
        Object r62 = r22.getObject(r7, r02);
        if (p(r62) == true) goto L18;
        AbstractC0680v r42 = r82.d();
        r82.a(r42, r62);
        r22.putObject(r7, r02, r42);
        r62 = r42;
    L18:
        r82.a(r62, r32);
        return;
    L10:
        if (p(r32) == true) goto L12;
        r22.putObject(r7, r02, r32);
    L13:
        H(r6, r7);
        return;
    L12:
        AbstractC0680v r43 = r82.d();
        r82.a(r43, r32);
        r22.putObject(r7, r02, r43);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.f9179a[r6] + " is present but null: " + r8);
    }

    public final void u(int r7, Object r8, Object r9) {
        int[] r02 = this.f9179a;
        int r12 = r02[r7];
        if (q(r9, r12, r7) == true) goto L5;
        return;
    L5:
        long r22 = M(r7) & 1048575;
        Unsafe r42 = f9178o;
        Object r52 = r42.getObject(r9, r22);
        if (r52 == null) goto L21;
        X r92 = m(r7);
        if (q(r8, r12, r7) == false) goto L10;
        Object r72 = r42.getObject(r8, r22);
        if (p(r72) == true) goto L18;
        AbstractC0680v r03 = r92.d();
        r92.a(r03, r72);
        r42.putObject(r8, r22, r03);
        r72 = r03;
    L18:
        r92.a(r72, r52);
        return;
    L10:
        if (p(r52) == true) goto L12;
        r42.putObject(r8, r22, r52);
    L13:
        I(r8, r12, r7);
        return;
    L12:
        AbstractC0680v r04 = r92.d();
        r92.a(r04, r52);
        r42.putObject(r8, r22, r04);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + r02[r7] + " is present but null: " + r9);
    }

    public final Object v(int r42, Object r52) {
        X r02 = m(r42);
        long r12 = M(r42) & 1048575;
        if (n(r42, r52) == false) goto L5;
        Object r43 = f9178o.getObject(r52, r12);
        if (p(r43) == false) goto L9;
        return r43;
    L9:
        AbstractC0680v r53 = r02.d();
        if (r43 == null) goto L12;
        r02.a(r53, r43);
    L12:
        return r53;
    L5:
        return r02.d();
    }

    public final Object w(Object r42, int r52, int r6) {
        X r02 = m(r6);
        if (q(r42, r52, r6) == false) goto L5;
        Object r43 = f9178o.getObject(r42, M(r6) & 1048575);
        if (p(r43) == false) goto L9;
        return r43;
    L9:
        AbstractC0680v r53 = r02.d();
        if (r43 == null) goto L12;
        r02.a(r53, r43);
    L12:
        return r53;
    L5:
        return r02.d();
    }
}
