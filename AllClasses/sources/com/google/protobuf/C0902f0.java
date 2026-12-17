package com.google.protobuf;

import K.C0272m;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
import u.AbstractC1756i;

/* renamed from: com.google.protobuf.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0902f0 implements InterfaceC0927s0 {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f10798n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final Unsafe f10799o = null;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f10800a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f10801b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10802c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10803d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0891a f10804e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f10805f;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10806h;

    /* renamed from: i, reason: collision with root package name */
    public final int f10807i;
    public final C0906h0 j;

    /* renamed from: k, reason: collision with root package name */
    public final U f10808k;

    /* renamed from: l, reason: collision with root package name */
    public final D0 f10809l;

    /* renamed from: m, reason: collision with root package name */
    public final C0894b0 f10810m;

    static {
        f10798n = new int[0];
        f10799o = L0.j();
    }

    public C0902f0(int[] r12, Object[] r22, int r32, int r42, AbstractC0891a r52, int[] r6, int r7, int r8, C0906h0 r9, U r10, D0 r11, C0932v r122, C0894b0 r13) {
        this.f10800a = r12;
        this.f10801b = r22;
        this.f10802c = r32;
        this.f10803d = r42;
        this.f10805f = r52 instanceof D;
        this.g = r6;
        this.f10806h = r7;
        this.f10807i = r8;
        this.j = r9;
        this.f10808k = r10;
        this.f10809l = r11;
        this.f10804e = r52;
        this.f10810m = r13;
    }

    public static C0902f0 B(C0920o0 r12, C0906h0 r22, U r32, D0 r42, C0932v r52, C0894b0 r6) {
        if ((r12 instanceof C0920o0) == true) goto L5;
        r12.getClass();
        throw new ClassCastException();
    L5:
        return C(r12, r22, r32, r42, r52, r6);
    }

    public static C0902f0 C(C0920o0 r33, C0906h0 r34, U r35, D0 r36, C0932v r37, C0894b0 r38) {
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
        int[] r14 = f10798n;
        int r64 = 0;
    L75:
        Unsafe r92 = f10799o;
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
        r124 = O(r22, (String) r123);
        r16[r118] = r124;
        goto L129
    L123:
        r116 = O(r22, (String) r115);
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
        Field r126 = O(r22, (String) r16[r82]);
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
        r134 = O(r22, (String) r133);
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
        return new C0902f0(r7, r102, r122, r13, r33.a(), r14, r15, r19, r34, r35, r36, r37, r38);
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

    public static long D(int r22) {
        return r22 & 1048575;
    }

    public static int E(long r12, Object r32) {
        return ((Integer) L0.f10729c.k(r12, r32)).intValue();
    }

    public static long F(long r12, Object r32) {
        return ((Long) L0.f10729c.k(r12, r32)).longValue();
    }

    public static Field O(Class r52, String r6) {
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

    public static int U(int r12) {
        return (r12 & 267386880) >>> 20;
    }

    public static void l(Object r32) {
        if (t(r32) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Mutating immutable message: " + r32);
    }

    public static int m(byte[] r6, int r7, int r8, T0 r9, Class r10, A.G r11) {
        switch(r9.ordinal()) {
            case 0: goto L23;
            case 1: goto L22;
            case 2: goto L21;
            case 3: goto L21;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L28;
            case 9: goto L5;
            case 10: goto L9;
            case 11: goto L26;
            case 12: goto L20;
            case 13: goto L20;
            case 14: goto L16;
            case 15: goto L18;
            case 16: goto L7;
            case 17: goto L6;
            default: goto L5;
        };
    L6:
        int r62 = x0.N(r6, r7, r11);
        r11.f25d = Long.valueOf(AbstractC0919o.c(r11.f23b));
        return r62;
    L7:
        int r63 = x0.L(r6, r7, r11);
        r11.f25d = Integer.valueOf(AbstractC0919o.b(r11.f22a));
        return r63;
    L9:
        InterfaceC0927s0 r92 = C0916m0.f10840c.a(r10);
        D r102 = r92.d();
        int r64 = x0.T(r102, r92, r6, r7, r8, r11);
        r92.b(r102);
        r11.f25d = r102;
        return r64;
    L11:
        int r65 = x0.N(r6, r7, r11);
        if (r11.f23b == 0) goto L14;
        boolean r72 = true;
    L15:
        r11.f25d = Boolean.valueOf(r72);
        return r65;
    L14:
        r72 = false;
        goto L15
    L16:
        r11.f25d = Integer.valueOf(x0.j(r6, r7));
    L30:
        return r7 + 4;
    L18:
        r11.f25d = Long.valueOf(x0.l(r6, r7));
    L31:
        return r7 + 8;
    L20:
        int r66 = x0.L(r6, r7, r11);
        r11.f25d = Integer.valueOf(r11.f22a);
        return r66;
    L21:
        int r67 = x0.N(r6, r7, r11);
        r11.f25d = Long.valueOf(r11.f23b);
        return r67;
    L22:
        r11.f25d = Float.valueOf(x0.n(r6, r7));
        goto L30
    L23:
        r11.f25d = Double.valueOf(x0.h(r6, r7));
        goto L31
    L5:
        throw new RuntimeException("unsupported field type.");
    L26:
        return x0.f(r6, r7, r11);
    L28:
        return x0.F(r6, r7, r11);
    }

    public static boolean t(Object r12) {
        if (r12 != null) goto L6;
        return false;
    L6:
        if ((r12 instanceof D) == true) goto L8;
        return true;
    L8:
        return ((D) r12).n();
    }

    public final Object A(Object r42, int r52, int r6) {
        InterfaceC0927s0 r02 = q(r6);
        if (u(r42, r52, r6) == false) goto L5;
        Object r43 = f10799o.getObject(r42, V(r6) & 1048575);
        if (t(r43) == false) goto L9;
        return r43;
    L9:
        D r53 = r02.d();
        if (r43 == null) goto L12;
        r02.a(r53, r43);
    L12:
        return r53;
    L5:
        return r02.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public final int G(Object r18, byte[] r19, int r20, int r21, int r22, long r23, A.G r25) {
        Unsafe r42 = f10799o;
        Object r52 = p(r22);
        Object r6 = r42.getObject(r18, r23);
        this.f10810m.getClass();
        if (C0894b0.d(r6) == false) goto L5;
        C0892a0 r10 = C0894b0.f();
        C0894b0.e(r10, r6);
        r42.putObject(r18, r23, r10);
        r6 = r10;
    L5:
        Y r102 = C0894b0.a(r52);
        C0892a0 r11 = C0894b0.b(r6);
        int r12 = x0.L(r19, r20, r25);
        int r24 = r25.f22a;
        if (r24 < 0) goto L32;
        if (r24 > (r21 - r12)) goto L32;
        int r122 = r12 + r24;
        Object r13 = r102.f10784c;
        Object r14 = "";
        Object r15 = r13;
    L10:
        if (r12 >= r122) goto L26;
        int r26 = r12 + 1;
        byte r16 = r19[r12];
        if (r16 >= 0) goto L14;
        int r17 = x0.K(r16, r19, r26, r25);
        r26 = r17;
        r16 = r25.f22a;
    L14:
        int r32 = r16 >>> 3;
        int r43 = r16 & 7;
        if (r32 != 1) goto L17;
        P0 r53 = r102.f10782a;
        if (r43 != r53.f10765b) goto L25;
        r12 = m(r19, r26, r21, r53, null, r25);
        r14 = r25.f25d;
    L25:
        r12 = x0.V(r16, r19, r26, r21, r25);
        goto L10
    L17:
        if (r32 != 2) goto L25;
        T0 r54 = r102.f10783b;
        if (r43 != r54.f10765b) goto L25;
        r12 = m(r19, r26, r21, r54, r13.getClass(), r25);
        r15 = r25.f25d;
        goto L10
    L26:
        if (r12 != r122) goto L30;
        r11.put(r14, r15);
        return r122;
    L30:
        throw M.g();
    L32:
        throw M.h();
    }

    public final int H(Object r29, byte[] r30, int r31, int r32, int r33, A.G r34) {
        C0902f0 r14 = this;
        Object r15 = r29;
        byte[] r13 = r30;
        int r11 = r32;
        A.G r12 = r34;
        l(r29);
        Unsafe r10 = f10799o;
        int r02 = r31;
        int r16 = -1;
        int r22 = 0;
        int r35 = 0;
        int r52 = 0;
        int r6 = 1048575;
    L3:
        if (r02 >= r11) goto L135;
        int r36 = r02 + 1;
        byte r03 = r13[r02];
        if (r03 >= 0) goto L7;
        int r04 = x0.K(r03, r13, r36, r12);
        int r42 = r12.f22a;
        r36 = r04;
    L8:
        int r05 = r42 >>> 3;
        int r8 = r42 & 7;
        int r7 = r14.f10803d;
        int r9 = r14.f10802c;
        int r312 = r42;
        if (r05 <= r16) goto L16;
        int r23 = r22 / 3;
        if (r05 < r9) goto L14;
        if (r05 > r7) goto L14;
        int r17 = r14.R(r05, r23);
    L15:
        int r72 = r17;
        int r24 = -1;
        int r92 = 0;
    L21:
        if (r72 == r24) goto L22;
        int[] r25 = r14.f10800a;
        int r18 = r25[r72 + 1];
        int r43 = U(r18);
        long r112 = r18 & 1048575;
        if (r43 <= 17) goto L25;
        int r182 = r05;
        if (r43 != 27) goto L108;
        if (r8 != 2) goto L107;
        AbstractC0893b r06 = (AbstractC0893b) ((J) r10.getObject(r15, r112));
        boolean r19 = r06.c();
        J r07 = r06;
        if (r19 == true) goto L106;
        int r110 = r06.size();
        if (r110 != 0) goto L104;
        int r111 = 10;
    L105:
        J r08 = r06.f(r111);
        r10.putObject(r15, r112, r08);
        r07 = r08;
        goto L106
    L104:
        r111 = r110 * 2;
    L106:
        r02 = x0.q(r14.q(r72), r312, r30, r36, r32, r07, r34);
        r35 = r312;
        r11 = r32;
        r12 = r34;
        r22 = r72;
        r16 = r182;
        r52 = r52;
        r6 = r6;
        goto L3
    L107:
        int r20 = r52;
        int r21 = r6;
        int r152 = r33;
        int r142 = r36;
        int r26 = r72;
        Unsafe r27 = r10;
    L123:
        int r73 = r312;
        int r28 = r142;
    L115:
        r6 = r21;
    L127:
        if (r73 != r152) goto L131;
        if (r152 == 0) goto L131;
        Object r82 = r29;
        r02 = r28;
        r35 = r73;
        int r93 = r152;
        r52 = r20;
    L136:
        if (r6 == 1048575) goto L138;
        r27.putInt(r82, r6, r52);
    L138:
        int r210 = this.f10806h;
    L140:
        if (r210 >= this.f10807i) goto L142;
        n(this.g[r210], r82, null);
        r210 = r210 + 1;
        goto L140
    L142:
        if (r93 != 0) goto L149;
        if (r02 != r32) goto L147;
    L151:
        return r02;
    L147:
        throw M.g();
    L149:
        if (r02 > r32) goto L153;
        if (r35 == r93) goto L151;
    L153:
        throw M.g();
    L131:
        D r09 = (D) r29;
        C0 r113 = r09.unknownFields;
        if (r113 != C0.f10710f) goto L134;
        r113 = C0.c();
        r09.unknownFields = r113;
    L134:
        r02 = x0.G(r73, r30, r28, r32, r113, r34);
        r14 = this;
        r13 = r30;
        r11 = r32;
        r12 = r34;
        r35 = r73;
        r15 = r29;
        r16 = r182;
        r52 = r20;
    L113:
        r22 = r26;
        r10 = r27;
        goto L3
    L108:
        r20 = r52;
        r21 = r6;
        if (r43 > 49) goto L116;
        int r94 = r36;
        r26 = r72;
        r27 = r10;
        r152 = r33;
        r02 = J(r29, r30, r36, r32, r312, r8, r72, r18, r43, r112, r34);
        if (r02 == r94) goto L114;
    L112:
        r14 = this;
        r15 = r29;
        r13 = r30;
        r35 = r312;
        r11 = r32;
        r12 = r34;
        r16 = r182;
        r52 = r20;
        r6 = r21;
    L114:
        r73 = r312;
        r28 = r02;
        goto L115
    L116:
        r152 = r33;
        r142 = r36;
        r26 = r72;
        r27 = r10;
        if (r43 == 50) goto L119;
        r02 = I(r29, r30, r142, r32, r312, r182, r8, r18, r43, r112, r26, r34);
        if (r02 == r142) goto L114;
    L119:
        if (r8 != 2) goto L123;
        r02 = G(r29, r30, r142, r32, r26, r112, r34);
        if (r02 == r142) goto L114;
    L25:
        int r211 = r25[r72 + 2];
        int r95 = 1 << (r211 >>> 20);
        int r212 = r211 & 1048575;
        if (r212 == r6) goto L34;
        if (r6 == 1048575) goto L29;
        r10.putInt(r15, r6, r52);
        int r114 = 1048575;
    L30:
        if (r212 != r114) goto L32;
        int r53 = 0;
    L33:
        int r232 = r212;
        int r122 = r53;
    L36:
        switch(r43) {
            case 0: goto L91;
            case 1: goto L88;
            case 2: goto L85;
            case 3: goto L85;
            case 4: goto L82;
            case 5: goto L79;
            case 6: goto L75;
            case 7: goto L68;
            case 8: goto L61;
            case 9: goto L58;
            case 10: goto L55;
            case 11: goto L82;
            case 12: goto L52;
            case 13: goto L75;
            case 14: goto L79;
            case 15: goto L48;
            case 16: goto L44;
            case 17: goto L39;
            default: goto L37;
        };
    L44:
        r182 = r05;
        A.G r62 = r34;
        if (r8 != 0) goto L94;
        int r83 = x0.N(r13, r36, r62);
        r10.putLong(r29, r112, AbstractC0919o.c(r62.f23b));
    L47:
        r52 = r122 | r95;
        r35 = r312;
        r11 = r32;
        r12 = r62;
        r22 = r72;
        r02 = r83;
    L42:
        r16 = r182;
        r6 = r232;
    L94:
        r152 = r33;
        r28 = r36;
        r26 = r72;
        r27 = r10;
        r20 = r122;
        r6 = r232;
        r73 = r312;
        goto L127
    L48:
        A.G r63 = r34;
        r182 = r05;
        if (r8 != 0) goto L94;
        r02 = x0.L(r13, r36, r63);
        r10.putInt(r15, r112, AbstractC0919o.b(r63.f22a));
    L51:
        r52 = r122 | r95;
        r35 = r312;
        r11 = r32;
        r12 = r63;
    L41:
        r22 = r72;
        goto L42
    L52:
        r63 = r34;
        r182 = r05;
        if (r8 != 0) goto L94;
        r02 = x0.L(r13, r36, r63);
        int r115 = r63.f22a;
        r14.o(r72);
        r10.putInt(r15, r112, r115);
        goto L51
    L55:
        r63 = r34;
        r182 = r05;
        if (r8 != 2) goto L94;
        r02 = x0.f(r13, r36, r63);
        r10.putObject(r15, r112, r63.f25d);
        goto L51
    L58:
        r63 = r34;
        r182 = r05;
        if (r8 != 2) goto L94;
        Object r84 = r14.z(r72, r15);
        r02 = x0.T(r84, r14.q(r72), r30, r36, r32, r34);
        r14.S(r72, r15, r84);
        goto L51
    L61:
        r63 = r34;
        r182 = r05;
        if (r8 != 2) goto L94;
        if ((536870912 & r18) == 0) goto L66;
        r02 = x0.F(r13, r36, r63);
    L67:
        r10.putObject(r15, r112, r63.f25d);
        goto L51
    L66:
        r02 = x0.C(r13, r36, r63);
        goto L67
    L68:
        r63 = r34;
        r182 = r05;
        if (r8 != 0) goto L94;
        r02 = x0.N(r13, r36, r63);
        if (r63.f23b == 0) goto L73;
        boolean r116 = true;
    L74:
        L0.k(r15, r112, r116);
        goto L51
    L73:
        r116 = false;
        goto L74
    L75:
        r63 = r34;
        r182 = r05;
        if (r8 != 5) goto L94;
        r10.putInt(r15, r112, x0.j(r13, r36));
    L78:
        r02 = r36 + 4;
        goto L51
    L79:
        r63 = r34;
        r182 = r05;
        if (r8 != 1) goto L94;
        r10.putLong(r29, r112, x0.l(r13, r36));
        r02 = r36 + 8;
        goto L51
    L82:
        r63 = r34;
        r182 = r05;
        if (r8 != 0) goto L94;
        r02 = x0.L(r13, r36, r63);
        r10.putInt(r15, r112, r63.f22a);
        goto L51
    L85:
        r62 = r34;
        r182 = r05;
        if (r8 != 0) goto L94;
        r83 = x0.N(r13, r36, r62);
        r10.putLong(r29, r112, r62.f23b);
        goto L47
    L88:
        r63 = r34;
        r182 = r05;
        if (r8 != 5) goto L94;
        L0.p(r15, r112, x0.n(r13, r36));
        goto L78
    L91:
        r63 = r34;
        r182 = r05;
        if (r8 != 1) goto L94;
        L0.o(r15, r112, x0.h(r13, r36));
        r02 = r36 + 8;
        goto L51
    L39:
        if (r8 != 3) goto L43;
        Object r85 = r14.z(r72, r15);
        r182 = r05;
        r02 = x0.S(r85, r14.q(r72), r30, r36, r32, (r05 << 3) | 4, r34);
        r14.S(r72, r15, r85);
        r52 = r122 | r95;
        r35 = r312;
        r11 = r32;
        r12 = r34;
        goto L41
    L43:
        r182 = r05;
        goto L94
    L37:
        r182 = r05;
        goto L94
    L32:
        r53 = r10.getInt(r15, r212);
        goto L33
    L29:
        r114 = 1048575;
        goto L30
    L34:
        r122 = r52;
        r232 = r6;
        goto L36
    L22:
        r73 = r312;
        r152 = r33;
        r182 = r05;
        r28 = r36;
        r20 = r52;
        r26 = r92;
        r27 = r10;
    L14:
        r17 = -1;
        goto L15
    L16:
        if (r05 < r9) goto L19;
        if (r05 > r7) goto L19;
        r92 = 0;
        int r117 = r14.R(r05, 0);
    L20:
        r72 = r117;
        r24 = -1;
    L19:
        r92 = 0;
        r117 = -1;
        goto L20
    L7:
        r42 = r03;
        goto L8
    L135:
        r93 = r33;
        r27 = r10;
        r82 = r15;
        goto L136
    }

    public final int I(Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, A.G r29) {
        Unsafe r32 = f10799o;
        long r11 = this.f10800a[r28 + 2] & 1048575;
        boolean r15 = true;
        switch(r25) {
            case 51: goto L47;
            case 52: goto L45;
            case 53: goto L43;
            case 54: goto L43;
            case 55: goto L41;
            case 56: goto L39;
            case 57: goto L37;
            case 58: goto L31;
            case 59: goto L18;
            case 60: goto L16;
            case 61: goto L14;
            case 62: goto L41;
            case 63: goto L12;
            case 64: goto L37;
            case 65: goto L39;
            case 66: goto L10;
            case 67: goto L8;
            case 68: goto L6;
            default: goto L50;
        };
    L8:
        if (r23 != 0) goto L50;
        int r27 = x0.N(r18, r19, r29);
        r32.putObject(r17, r26, Long.valueOf(AbstractC0919o.c(r29.f23b)));
        r32.putInt(r17, r11, r22);
        return r27;
    L10:
        if (r23 != 0) goto L50;
        int r210 = x0.L(r18, r19, r29);
        r32.putObject(r17, r26, Integer.valueOf(AbstractC0919o.b(r29.f22a)));
        r32.putInt(r17, r11, r22);
        return r210;
    L12:
        if (r23 != 0) goto L50;
        int r211 = x0.L(r18, r19, r29);
        int r42 = r29.f22a;
        o(r28);
        r32.putObject(r17, r26, Integer.valueOf(r42));
        r32.putInt(r17, r11, r22);
        return r211;
    L14:
        if (r23 != 2) goto L50;
        int r212 = x0.f(r18, r19, r29);
        r32.putObject(r17, r26, r29.f25d);
        r32.putInt(r17, r11, r22);
        return r212;
    L16:
        if (r23 != 2) goto L50;
        Object r112 = A(r17, r22, r28);
        int r213 = x0.T(r112, q(r28), r18, r19, r20, r29);
        T(r17, r22, r28, r112);
        return r213;
    L18:
        if (r23 != 2) goto L50;
        int r214 = x0.L(r18, r19, r29);
        int r52 = r29.f22a;
        if (r52 != 0) goto L23;
        r32.putObject(r17, r26, "");
    L30:
        r32.putInt(r17, r11, r22);
        return r214;
    L23:
        if ((r24 & 536870912) != 0) goto L25;
    L29:
        r32.putObject(r17, r26, new String(r18, r214, r52, K.f10723a));
        r214 = r214 + r52;
        goto L30
    L25:
        if (O0.f(r18, r214, r214 + r52) == true) goto L29;
        throw M.c();
    L31:
        if (r23 != 0) goto L50;
        int r215 = x0.N(r18, r19, r29);
        if (r29.f23b != 0) goto L36;
        r15 = false;
    L36:
        r32.putObject(r17, r26, Boolean.valueOf(r15));
        r32.putInt(r17, r11, r22);
        return r215;
    L37:
        if (r23 != 5) goto L50;
        r32.putObject(r17, r26, Integer.valueOf(x0.j(r18, r19)));
        int r216 = r19 + 4;
        r32.putInt(r17, r11, r22);
        return r216;
    L39:
        if (r23 != 1) goto L50;
        r32.putObject(r17, r26, Long.valueOf(x0.l(r18, r19)));
        int r217 = r19 + 8;
        r32.putInt(r17, r11, r22);
        return r217;
    L41:
        if (r23 != 0) goto L50;
        int r218 = x0.L(r18, r19, r29);
        r32.putObject(r17, r26, Integer.valueOf(r29.f22a));
        r32.putInt(r17, r11, r22);
        return r218;
    L43:
        if (r23 != 0) goto L50;
        int r219 = x0.N(r18, r19, r29);
        r32.putObject(r17, r26, Long.valueOf(r29.f23b));
        r32.putInt(r17, r11, r22);
        return r219;
    L45:
        if (r23 != 5) goto L50;
        r32.putObject(r17, r26, Float.valueOf(x0.n(r18, r19)));
        int r220 = r19 + 4;
        r32.putInt(r17, r11, r22);
        return r220;
    L47:
        if (r23 != 1) goto L50;
        r32.putObject(r17, r26, Double.valueOf(x0.h(r18, r19)));
        int r221 = r19 + 8;
        r32.putInt(r17, r11, r22);
        return r221;
    L6:
        if (r23 != 3) goto L50;
        Object r113 = A(r17, r22, r28);
        int r222 = x0.S(r113, q(r28), r18, r19, r20, (r21 & (-8)) | 4, r29);
        T(r17, r22, r28, r113);
        return r222;
    L50:
        return r19;
    }

    public final int J(Object r14, byte[] r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, A.G r26) {
        Unsafe r9 = f10799o;
        AbstractC0893b r10 = (AbstractC0893b) ((J) r9.getObject(r14, r24));
        boolean r11 = r10.c();
        J r102 = r10;
        if (r11 == true) goto L10;
        int r112 = r10.size();
        if (r112 != 0) goto L7;
        int r113 = 10;
    L8:
        J r103 = r10.f(r113);
        r9.putObject(r14, r24, r103);
        r102 = r103;
        goto L10
    L7:
        r113 = r112 * 2;
    L10:
        switch(r23) {
            case 18: goto L61;
            case 19: goto L57;
            case 20: goto L53;
            case 21: goto L53;
            case 22: goto L49;
            case 23: goto L45;
            case 24: goto L41;
            case 25: goto L37;
            case 26: goto L32;
            case 27: goto L30;
            case 28: goto L28;
            case 29: goto L49;
            case 30: goto L23;
            case 31: goto L41;
            case 32: goto L45;
            case 33: goto L19;
            case 34: goto L15;
            case 35: goto L61;
            case 36: goto L57;
            case 37: goto L53;
            case 38: goto L53;
            case 39: goto L49;
            case 40: goto L45;
            case 41: goto L41;
            case 42: goto L37;
            case 43: goto L49;
            case 44: goto L23;
            case 45: goto L41;
            case 46: goto L45;
            case 47: goto L19;
            case 48: goto L15;
            case 49: goto L13;
            default: goto L66;
        };
    L15:
        if (r19 == 2) goto L68;
        if (r19 != 0) goto L66;
        return x0.B(r18, r15, r16, r17, r102, r26);
    L68:
        return x0.x(r15, r16, r102, r26);
    L19:
        if (r19 == 2) goto L70;
        if (r19 != 0) goto L66;
        return x0.A(r18, r15, r16, r17, r102, r26);
    L70:
        return x0.w(r15, r16, r102, r26);
    L23:
        if (r19 != 2) goto L25;
        int r12 = x0.y(r15, r16, r102, r26);
    L27:
        o(r20);
        Class r22 = AbstractC0929t0.f10879a;
        return r12;
    L25:
        if (r19 != 0) goto L66;
        r12 = x0.M(r18, r15, r16, r17, r102, r26);
        goto L27
    L28:
        if (r19 != 2) goto L66;
        return x0.g(r18, r15, r16, r17, r102, r26);
    L30:
        if (r19 != 2) goto L66;
        return x0.q(q(r20), r18, r15, r16, r17, r102, r26);
    L32:
        if (r19 != 2) goto L66;
        if ((r21 & 536870912) != 0) goto L76;
        return x0.D(r18, r15, r16, r17, r102, r26);
    L76:
        return x0.E(r18, r15, r16, r17, r102, r26);
    L37:
        if (r19 == 2) goto L77;
        if (r19 != 0) goto L66;
        return x0.e(r18, r15, r16, r17, r102, r26);
    L77:
        return x0.r(r15, r16, r102, r26);
    L41:
        if (r19 == 2) goto L79;
        if (r19 != 5) goto L66;
        return x0.k(r18, r15, r16, r17, r102, r26);
    L79:
        return x0.t(r15, r16, r102, r26);
    L45:
        if (r19 == 2) goto L81;
        if (r19 != 1) goto L66;
        return x0.m(r18, r15, r16, r17, r102, r26);
    L81:
        return x0.u(r15, r16, r102, r26);
    L49:
        if (r19 == 2) goto L83;
        if (r19 != 0) goto L66;
        return x0.M(r18, r15, r16, r17, r102, r26);
    L83:
        return x0.y(r15, r16, r102, r26);
    L53:
        if (r19 == 2) goto L85;
        if (r19 != 0) goto L66;
        return x0.O(r18, r15, r16, r17, r102, r26);
    L85:
        return x0.z(r15, r16, r102, r26);
    L57:
        if (r19 == 2) goto L87;
        if (r19 != 5) goto L66;
        return x0.o(r18, r15, r16, r17, r102, r26);
    L87:
        return x0.v(r15, r16, r102, r26);
    L61:
        if (r19 == 2) goto L89;
        if (r19 != 1) goto L66;
        return x0.i(r18, r15, r16, r17, r102, r26);
    L89:
        return x0.s(r15, r16, r102, r26);
    L13:
        if (r19 != 3) goto L66;
        return x0.p(q(r20), r18, r15, r16, r17, r102, r26);
    L66:
        return r16;
    }

    public final void K(Object r22, long r32, C0272m r52, InterfaceC0927s0 r6, C0930u r7) {
        List r23 = this.f10808k.c(r32, r22);
        int r33 = r52.f3276b;
        if ((r33 & 7) != 3) goto L14;
    L4:
        D r42 = r6.d();
        r52.g(r42, r6, r7);
        r6.b(r42);
        r23.add(r42);
        AbstractC0919o r43 = (AbstractC0919o) r52.f3279e;
        if (r43.e() == true) goto L19;
        if (r52.f3278d != 0) goto L20;
        int r44 = r43.x();
        if (r44 == r33) goto L4;
        r52.f3278d = r44;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw M.d();
    }

    public final void L(Object r32, int r42, C0272m r52, InterfaceC0927s0 r6, C0930u r7) {
        List r33 = this.f10808k.c(r42 & 1048575, r32);
        int r43 = r52.f3276b;
        if ((r43 & 7) != 2) goto L14;
    L4:
        D r02 = r6.d();
        r52.i(r02, r6, r7);
        r6.b(r02);
        r33.add(r02);
        AbstractC0919o r03 = (AbstractC0919o) r52.f3279e;
        if (r03.e() == true) goto L19;
        if (r52.f3278d != 0) goto L20;
        int r04 = r03.x();
        if (r04 == r43) goto L4;
        r52.f3278d = r04;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw M.d();
    }

    public final void M(int r52, C0272m r6, Object r7) {
        if ((536870912 & r52) == 0) goto L5;
        boolean r02 = true;
    L7:
        if (r02 == false) goto L10;
        r6.U(2);
        L0.s(r7, r52 & 1048575, ((AbstractC0919o) r6.f3279e).w());
        return;
    L10:
        if (this.f10805f == false) goto L12;
        r6.U(2);
        L0.s(r7, r52 & 1048575, ((AbstractC0919o) r6.f3279e).v());
        return;
    L12:
        L0.s(r7, r52 & 1048575, r6.m());
        return;
    L5:
        r02 = false;
        goto L7
    }

    public final void N(int r6, C0272m r7, Object r8) {
        if ((536870912 & r6) == 0) goto L5;
        boolean r02 = true;
    L6:
        U r42 = this.f10808k;
        if (r02 == false) goto L9;
        r7.O(r42.c(r6 & 1048575, r8), true);
        return;
    L9:
        r7.O(r42.c(r6 & 1048575, r8), false);
        return;
    L5:
        r02 = false;
        goto L6
    }

    public final void P(int r52, Object r6) {
        int r53 = this.f10800a[r52 + 2];
        long r02 = 1048575 & r53;
        if (r02 != 1048575) goto L5;
        return;
    L5:
        L0.q(r6, (1 << (r53 >>> 20)) | L0.f10729c.i(r02, r6), r02);
    }

    public final void Q(Object r32, int r42, int r52) {
        int[] r02 = this.f10800a;
        L0.q(r32, r42, r02[r52 + 2] & 1048575);
    }

    public final int R(int r6, int r7) {
        int[] r02 = this.f10800a;
        int r12 = (r02.length / 3) - 1;
    L3:
        if (r7 > r12) goto L10;
        int r22 = (r12 + r7) >>> 1;
        int r32 = r22 * 3;
        int r42 = r02[r32];
        if (r6 == r42) goto L6;
        if (r6 < r42) goto L8;
        r7 = r22 + 1;
        goto L3
    L8:
        r12 = r22 - 1;
        goto L3
    L6:
        return r32;
    L10:
        return -1;
    }

    public final void S(int r42, Object r52, Object r6) {
        f10799o.putObject(r52, V(r42) & 1048575, r6);
        P(r42, r52);
    }

    public final void T(Object r42, int r52, int r6, Object r7) {
        f10799o.putObject(r42, V(r6) & 1048575, r7);
        Q(r42, r52, r6);
    }

    public final int V(int r22) {
        int[] r02 = this.f10800a;
        return r02[r22 + 1];
    }

    public final void W(Object r20, X r21) {
        int[] r9 = this.f10800a;
        int r10 = r9.length;
        Unsafe r11 = f10799o;
        int r12 = 1048575;
        int r02 = 1048575;
        int r13 = 0;
        int r14 = 0;
    L3:
        if (r14 >= r10) goto L170;
        int r22 = V(r14);
        int r15 = r9[r14];
        int r32 = U(r22);
        if (r32 > 17) goto L13;
        int r42 = r9[r14 + 2];
        int r132 = r42 & r12;
        if (r132 == r02) goto L12;
        if (r132 != r12) goto L10;
        r13 = 0;
    L11:
        r02 = r132;
        goto L12
    L10:
        r13 = r11.getInt(r20, r132);
    L12:
        int r133 = r02;
        int r17 = r13;
        int r18 = 1 << (r42 >>> 20);
    L14:
        long r16 = r22 & r12;
        switch(r32) {
            case 0: goto L166;
            case 1: goto L163;
            case 2: goto L160;
            case 3: goto L157;
            case 4: goto L154;
            case 5: goto L151;
            case 6: goto L148;
            case 7: goto L145;
            case 8: goto L139;
            case 9: goto L136;
            case 10: goto L133;
            case 11: goto L130;
            case 12: goto L127;
            case 13: goto L124;
            case 14: goto L121;
            case 15: goto L118;
            case 16: goto L115;
            case 17: goto L112;
            case 18: goto L111;
            case 19: goto L110;
            case 20: goto L109;
            case 21: goto L108;
            case 22: goto L107;
            case 23: goto L106;
            case 24: goto L105;
            case 25: goto L104;
            case 26: goto L103;
            case 27: goto L102;
            case 28: goto L101;
            case 29: goto L100;
            case 30: goto L99;
            case 31: goto L98;
            case 32: goto L97;
            case 33: goto L96;
            case 34: goto L95;
            case 35: goto L94;
            case 36: goto L93;
            case 37: goto L92;
            case 38: goto L91;
            case 39: goto L90;
            case 40: goto L89;
            case 41: goto L88;
            case 42: goto L87;
            case 43: goto L86;
            case 44: goto L85;
            case 45: goto L84;
            case 46: goto L83;
            case 47: goto L82;
            case 48: goto L81;
            case 49: goto L80;
            case 50: goto L74;
            case 51: goto L72;
            case 52: goto L69;
            case 53: goto L66;
            case 54: goto L63;
            case 55: goto L60;
            case 56: goto L57;
            case 57: goto L54;
            case 58: goto L51;
            case 59: goto L45;
            case 60: goto L42;
            case 61: goto L39;
            case 62: goto L36;
            case 63: goto L33;
            case 64: goto L30;
            case 65: goto L27;
            case 66: goto L24;
            case 67: goto L21;
            case 68: goto L18;
            default: goto L16;
        };
    L16:
        int r162 = r133;
    L169:
        r14 = r14 + 3;
        r02 = r162;
        r13 = r17;
        r12 = 1048575;
        goto L3
    L74:
        Object r03 = r11.getObject(r20, r16);
        if (r03 == null) goto L16;
        Object r19 = p(r14);
        this.f10810m.getClass();
        Y r110 = ((Z) r19).f10785a;
        r r23 = (r) r21.f10781a;
        r23.getClass();
        Iterator r04 = ((C0892a0) r03).entrySet().iterator();
    L78:
        if (r04.hasNext() == false) goto L16;
        Map.Entry r33 = (Map.Entry) r04.next();
        r23.K0(r15, 2);
        r23.M0(Z.a(r110, r33.getKey(), r33.getValue()));
        Object r43 = r33.getKey();
        Object r34 = r33.getValue();
        C0934x.b(r23, r110.f10782a, 1, r43);
        C0934x.b(r23, r110.f10783b, 2, r34);
        goto L78
    L80:
        AbstractC0929t0.J(r9[r14], (List) r11.getObject(r20, r16), r21, q(r14));
        goto L16
    L81:
        AbstractC0929t0.Q(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L82:
        AbstractC0929t0.P(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L83:
        AbstractC0929t0.O(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L84:
        AbstractC0929t0.N(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L85:
        AbstractC0929t0.F(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L86:
        AbstractC0929t0.S(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L87:
        AbstractC0929t0.C(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L88:
        AbstractC0929t0.G(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L89:
        AbstractC0929t0.H(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L90:
        AbstractC0929t0.K(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L91:
        AbstractC0929t0.T(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L92:
        AbstractC0929t0.L(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L93:
        AbstractC0929t0.I(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L94:
        AbstractC0929t0.E(r9[r14], (List) r11.getObject(r20, r16), r21, true);
        goto L16
    L95:
        AbstractC0929t0.Q(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L96:
        AbstractC0929t0.P(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L97:
        AbstractC0929t0.O(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L98:
        AbstractC0929t0.N(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L99:
        AbstractC0929t0.F(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L100:
        AbstractC0929t0.S(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L101:
        AbstractC0929t0.D(r9[r14], (List) r11.getObject(r20, r16), r21);
        goto L16
    L102:
        AbstractC0929t0.M(r9[r14], (List) r11.getObject(r20, r16), r21, q(r14));
        goto L16
    L103:
        AbstractC0929t0.R(r9[r14], (List) r11.getObject(r20, r16), r21);
        goto L16
    L104:
        AbstractC0929t0.C(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L105:
        AbstractC0929t0.G(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L106:
        AbstractC0929t0.H(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L107:
        AbstractC0929t0.K(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L108:
        AbstractC0929t0.T(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L109:
        AbstractC0929t0.L(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L110:
        AbstractC0929t0.I(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L111:
        AbstractC0929t0.E(r9[r14], (List) r11.getObject(r20, r16), r21, false);
        goto L16
    L112:
        r162 = r133;
        if (s(r20, r14, r133, r17, r18) == false) goto L169;
        r21.i(r15, r11.getObject(r20, r16), q(r14));
        goto L169
    L115:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.p(r15, r11.getLong(r20, r16));
        goto L169
    L118:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.o(r15, r11.getInt(r20, r16));
        goto L169
    L121:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.n(r15, r11.getLong(r20, r16));
        goto L169
    L124:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.m(r15, r11.getInt(r20, r16));
        goto L169
    L127:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.e(r15, r11.getInt(r20, r16));
        goto L169
    L130:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.q(r15, r11.getInt(r20, r16));
        goto L169
    L133:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.c(r15, (AbstractC0911k) r11.getObject(r20, r16));
        goto L169
    L136:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.l(r15, r11.getObject(r20, r16), q(r14));
        goto L169
    L139:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        Object r05 = r11.getObject(r20, r16);
        if ((r05 instanceof String) == false) goto L144;
        ((r) r21.f10781a).I0(r15, (String) r05);
        goto L169
    L144:
        r21.c(r15, (AbstractC0911k) r05);
        goto L169
    L145:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.b(r15, L0.f10729c.d(r16, r20));
        goto L169
    L148:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.f(r15, r11.getInt(r20, r16));
        goto L169
    L151:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.g(r15, r11.getLong(r20, r16));
        goto L169
    L154:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.j(r15, r11.getInt(r20, r16));
        goto L169
    L157:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.r(r15, r11.getLong(r20, r16));
        goto L169
    L160:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.k(r15, r11.getLong(r20, r16));
        goto L169
    L163:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.h(r15, L0.f10729c.h(r16, r20));
        goto L169
    L166:
        r162 = r133;
        if (s(r20, r14, r162, r17, r18) == false) goto L169;
        r21.d(L0.f10729c.g(r16, r20), r15);
        goto L169
    L18:
        if (u(r20, r15, r14) == false) goto L16;
        r21.i(r15, r11.getObject(r20, r16), q(r14));
        goto L16
    L21:
        if (u(r20, r15, r14) == false) goto L16;
        r21.p(r15, F(r16, r20));
        goto L16
    L24:
        if (u(r20, r15, r14) == false) goto L16;
        r21.o(r15, E(r16, r20));
        goto L16
    L27:
        if (u(r20, r15, r14) == false) goto L16;
        r21.n(r15, F(r16, r20));
        goto L16
    L30:
        if (u(r20, r15, r14) == false) goto L16;
        r21.m(r15, E(r16, r20));
        goto L16
    L33:
        if (u(r20, r15, r14) == false) goto L16;
        r21.e(r15, E(r16, r20));
        goto L16
    L36:
        if (u(r20, r15, r14) == false) goto L16;
        r21.q(r15, E(r16, r20));
        goto L16
    L39:
        if (u(r20, r15, r14) == false) goto L16;
        r21.c(r15, (AbstractC0911k) r11.getObject(r20, r16));
        goto L16
    L42:
        if (u(r20, r15, r14) == false) goto L16;
        r21.l(r15, r11.getObject(r20, r16), q(r14));
        goto L16
    L45:
        if (u(r20, r15, r14) == false) goto L16;
        Object r06 = r11.getObject(r20, r16);
        if ((r06 instanceof String) == false) goto L49;
        ((r) r21.f10781a).I0(r15, (String) r06);
        goto L16
    L49:
        r21.c(r15, (AbstractC0911k) r06);
        goto L16
    L51:
        if (u(r20, r15, r14) == false) goto L16;
        r21.b(r15, ((Boolean) L0.f10729c.k(r16, r20)).booleanValue());
        goto L16
    L54:
        if (u(r20, r15, r14) == false) goto L16;
        r21.f(r15, E(r16, r20));
        goto L16
    L57:
        if (u(r20, r15, r14) == false) goto L16;
        r21.g(r15, F(r16, r20));
        goto L16
    L60:
        if (u(r20, r15, r14) == false) goto L16;
        r21.j(r15, E(r16, r20));
        goto L16
    L63:
        if (u(r20, r15, r14) == false) goto L16;
        r21.r(r15, F(r16, r20));
        goto L16
    L66:
        if (u(r20, r15, r14) == false) goto L16;
        r21.k(r15, F(r16, r20));
        goto L16
    L69:
        if (u(r20, r15, r14) == false) goto L16;
        r21.h(r15, ((Float) L0.f10729c.k(r16, r20)).floatValue());
        goto L16
    L72:
        if (u(r20, r15, r14) == false) goto L16;
        r21.d(((Double) L0.f10729c.k(r16, r20)).doubleValue(), r15);
        goto L16
    L13:
        r133 = r02;
        r17 = r13;
        r18 = 0;
        goto L14
    L170:
        this.f10809l.getClass();
        ((D) r20).unknownFields.e(r21);
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void a(Object r7, Object r8) {
        l(r7);
        r8.getClass();
        int r02 = 0;
    L3:
        int[] r12 = this.f10800a;
        if (r02 >= r12.length) goto L69;
        int r22 = V(r02);
        long r32 = 1048575 & r22;
        int r13 = r12[r02];
        switch(U(r22)) {
            case 0: goto L66;
            case 1: goto L63;
            case 2: goto L60;
            case 3: goto L57;
            case 4: goto L54;
            case 5: goto L51;
            case 6: goto L48;
            case 7: goto L45;
            case 8: goto L42;
            case 9: goto L40;
            case 10: goto L38;
            case 11: goto L35;
            case 12: goto L32;
            case 13: goto L29;
            case 14: goto L26;
            case 15: goto L23;
            case 16: goto L20;
            case 17: goto L18;
            case 18: goto L17;
            case 19: goto L17;
            case 20: goto L17;
            case 21: goto L17;
            case 22: goto L17;
            case 23: goto L17;
            case 24: goto L17;
            case 25: goto L17;
            case 26: goto L17;
            case 27: goto L17;
            case 28: goto L17;
            case 29: goto L17;
            case 30: goto L17;
            case 31: goto L17;
            case 32: goto L17;
            case 33: goto L17;
            case 34: goto L17;
            case 35: goto L17;
            case 36: goto L17;
            case 37: goto L17;
            case 38: goto L17;
            case 39: goto L17;
            case 40: goto L17;
            case 41: goto L17;
            case 42: goto L17;
            case 43: goto L17;
            case 44: goto L17;
            case 45: goto L17;
            case 46: goto L17;
            case 47: goto L17;
            case 48: goto L17;
            case 49: goto L17;
            case 50: goto L16;
            case 51: goto L14;
            case 52: goto L14;
            case 53: goto L14;
            case 54: goto L14;
            case 55: goto L14;
            case 56: goto L14;
            case 57: goto L14;
            case 58: goto L14;
            case 59: goto L14;
            case 60: goto L12;
            case 61: goto L10;
            case 62: goto L10;
            case 63: goto L10;
            case 64: goto L10;
            case 65: goto L10;
            case 66: goto L10;
            case 67: goto L10;
            case 68: goto L8;
            default: goto L68;
        };
    L8:
        y(r02, r7, r8);
        goto L68
    L12:
        y(r02, r7, r8);
        goto L68
    L16:
        Class r14 = AbstractC0929t0.f10879a;
        K0 r15 = L0.f10729c;
        Object r23 = r15.k(r32, r7);
        Object r16 = r15.k(r32, r8);
        this.f10810m.getClass();
        L0.s(r7, r32, C0894b0.e(r23, r16));
        goto L68
    L17:
        this.f10808k.b(r7, r32, r8);
        goto L68
    L18:
        x(r02, r7, r8);
        goto L68
    L40:
        x(r02, r7, r8);
        goto L68
    L10:
        if (u(r8, r13, r02) == false) goto L68;
        L0.s(r7, r32, L0.f10729c.k(r32, r8));
        Q(r7, r13, r02);
        goto L68
    L14:
        if (u(r8, r13, r02) == false) goto L68;
        L0.s(r7, r32, L0.f10729c.k(r32, r8));
        Q(r7, r13, r02);
        goto L68
    L20:
        if (r(r02, r8) == false) goto L68;
        L0.r(r7, r32, L0.f10729c.j(r32, r8));
        P(r02, r7);
        goto L68
    L23:
        if (r(r02, r8) == false) goto L68;
        L0.q(r7, L0.f10729c.i(r32, r8), r32);
        P(r02, r7);
        goto L68
    L26:
        if (r(r02, r8) == false) goto L68;
        L0.r(r7, r32, L0.f10729c.j(r32, r8));
        P(r02, r7);
        goto L68
    L29:
        if (r(r02, r8) == false) goto L68;
        L0.q(r7, L0.f10729c.i(r32, r8), r32);
        P(r02, r7);
        goto L68
    L32:
        if (r(r02, r8) == false) goto L68;
        L0.q(r7, L0.f10729c.i(r32, r8), r32);
        P(r02, r7);
        goto L68
    L35:
        if (r(r02, r8) == false) goto L68;
        L0.q(r7, L0.f10729c.i(r32, r8), r32);
        P(r02, r7);
        goto L68
    L38:
        if (r(r02, r8) == false) goto L68;
        L0.s(r7, r32, L0.f10729c.k(r32, r8));
        P(r02, r7);
        goto L68
    L42:
        if (r(r02, r8) == false) goto L68;
        L0.s(r7, r32, L0.f10729c.k(r32, r8));
        P(r02, r7);
        goto L68
    L45:
        if (r(r02, r8) == false) goto L68;
        L0.k(r7, r32, L0.f10729c.d(r32, r8));
        P(r02, r7);
        goto L68
    L48:
        if (r(r02, r8) == false) goto L68;
        L0.q(r7, L0.f10729c.i(r32, r8), r32);
        P(r02, r7);
        goto L68
    L51:
        if (r(r02, r8) == false) goto L68;
        L0.r(r7, r32, L0.f10729c.j(r32, r8));
        P(r02, r7);
        goto L68
    L54:
        if (r(r02, r8) == false) goto L68;
        L0.q(r7, L0.f10729c.i(r32, r8), r32);
        P(r02, r7);
        goto L68
    L57:
        if (r(r02, r8) == false) goto L68;
        L0.r(r7, r32, L0.f10729c.j(r32, r8));
        P(r02, r7);
        goto L68
    L60:
        if (r(r02, r8) == false) goto L68;
        L0.r(r7, r32, L0.f10729c.j(r32, r8));
        P(r02, r7);
        goto L68
    L63:
        if (r(r02, r8) == false) goto L68;
        L0.p(r7, r32, L0.f10729c.h(r32, r8));
        P(r02, r7);
        goto L68
    L66:
        if (r(r02, r8) == false) goto L68;
        L0.o(r7, r32, L0.f10729c.g(r32, r8));
        P(r02, r7);
    L68:
        r02 = r02 + 3;
        goto L3
    L69:
        AbstractC0929t0.A(this.f10809l, r7, r8);
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void b(Object r9) {
        if (t(r9) == true) goto L6;
        return;
    L6:
        if ((r9 instanceof D) == false) goto L8;
        D r02 = (D) r9;
        r02.h();
        r02.g();
        r02.o();
    L8:
        int[] r03 = this.f10800a;
        int r12 = r03.length;
        int r22 = 0;
    L9:
        if (r22 >= r12) goto L29;
        int r32 = V(r22);
        long r42 = 1048575 & r32;
        int r33 = U(r32);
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
        Unsafe r34 = f10799o;
        Object r6 = r34.getObject(r9, r42);
        if (r6 == null) goto L28;
        this.f10810m.getClass();
        C0894b0.g(r6);
        r34.putObject(r9, r42, r6);
        goto L28
    L21:
        this.f10808k.a(r42, r9);
    L28:
        r22 = r22 + 3;
    L23:
        if (u(r9, r03[r22], r22) == false) goto L28;
        q(r22).b(f10799o.getObject(r9, r42));
    L26:
        if (r(r22, r9) == false) goto L28;
        q(r22).b(f10799o.getObject(r9, r42));
        goto L28
    L29:
        this.f10809l.getClass();
        D0.b(r9);
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final boolean c(Object r18) {
        int r02 = 1048575;
        int r12 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.f10806h) goto L67;
        int r11 = this.g[r10];
        int[] r22 = this.f10800a;
        int r122 = r22[r11];
        int r13 = V(r11);
        int r23 = r22[r11 + 2];
        int r42 = r23 & 1048575;
        int r14 = 1 << (r23 >>> 20);
        if (r42 == r02) goto L10;
        if (r42 == 1048575) goto L9;
        r12 = f10799o.getInt(r18, r42);
    L9:
        int r16 = r12;
        int r15 = r42;
    L12:
        if ((268435456 & r13) != 0) goto L14;
    L16:
        int r03 = U(r13);
        if (r03 == 9) goto L62;
        if (r03 == 17) goto L62;
        if (r03 != 27) goto L23;
    L51:
        List r04 = (List) L0.f10729c.k(r13 & 1048575, r18);
        if (r04.isEmpty() == true) goto L66;
        InterfaceC0927s0 r17 = q(r11);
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
        Object r05 = L0.f10729c.k(r13 & 1048575, r18);
        this.f10810m.getClass();
        C0892a0 r06 = (C0892a0) r05;
        if (r06.isEmpty() == true) goto L66;
        if (((Z) p(r11)).f10785a.f10783b.f10764a != U0.f10776o) goto L66;
        Iterator r07 = r06.values().iterator();
        InterfaceC0927s0 r19 = null;
    L39:
        if (r07.hasNext() == false) goto L66;
        Object r25 = r07.next();
        if (r19 != null) goto L44;
        r19 = C0916m0.f10840c.a(r25.getClass());
    L44:
        if (r19.c(r25) == true) goto L39;
        return false;
    L47:
        if (u(r18, r122, r11) == false) goto L66;
        if (q(r11).c(L0.f10729c.k(r13 & 1048575, r18)) == true) goto L66;
        return false;
    L62:
        if (s(r18, r11, r15, r16, r14) == false) goto L66;
        if (q(r11).c(L0.f10729c.k(r13 & 1048575, r18)) == true) goto L66;
        return false;
    L14:
        if (s(r18, r11, r15, r16, r14) == true) goto L16;
        return false;
    L10:
        r15 = r02;
        r16 = r12;
        goto L12
    L67:
        return true;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final D d() {
        this.j.getClass();
        return ((D) this.f10804e).q();
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final int e(D r17) {
        Unsafe r8 = f10799o;
        int r10 = 1048575;
        int r02 = 1048575;
        int r12 = 0;
        int r11 = 0;
        int r122 = 0;
    L3:
        int[] r22 = this.f10800a;
        if (r11 >= r22.length) goto L198;
        int r32 = V(r11);
        int r42 = U(r32);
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
        if (r42 < EnumC0935y.f10898b.a()) goto L17;
        EnumC0935y.f10899c.a();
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
        Object r16 = p(r11);
        this.f10810m.getClass();
        int r04 = C0894b0.c(r13, r03, r16);
    L22:
        r122 = r122 + r04;
        goto L197
    L79:
        r04 = AbstractC0929t0.j(r13, (List) r8.getObject(r17, r24), q(r11));
        goto L22
    L80:
        int r05 = AbstractC0929t0.t((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        int r18 = r.p0(r13);
        int r25 = r.r0(r05);
    L83:
        r122 = r122 + ((r25 + r18) + r05);
        goto L197
    L84:
        r05 = AbstractC0929t0.r((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L87:
        r05 = AbstractC0929t0.i((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L90:
        r05 = AbstractC0929t0.g((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L93:
        r05 = AbstractC0929t0.e((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L96:
        r05 = AbstractC0929t0.w((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L99:
        r05 = AbstractC0929t0.b((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L102:
        r05 = AbstractC0929t0.g((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L105:
        r05 = AbstractC0929t0.i((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L108:
        r05 = AbstractC0929t0.l((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L111:
        r05 = AbstractC0929t0.y((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L114:
        r05 = AbstractC0929t0.n((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L117:
        r05 = AbstractC0929t0.g((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L120:
        r05 = AbstractC0929t0.i((List) r8.getObject(r17, r24));
        if (r05 <= 0) goto L197;
        r18 = r.p0(r13);
        r25 = r.r0(r05);
        goto L83
    L123:
        r04 = AbstractC0929t0.s(r13, (List) r8.getObject(r17, r24));
        goto L22
    L124:
        r04 = AbstractC0929t0.q(r13, (List) r8.getObject(r17, r24));
        goto L22
    L125:
        r04 = AbstractC0929t0.h(r13, (List) r8.getObject(r17, r24));
        goto L22
    L126:
        r04 = AbstractC0929t0.f(r13, (List) r8.getObject(r17, r24));
        goto L22
    L127:
        r04 = AbstractC0929t0.d(r13, (List) r8.getObject(r17, r24));
        goto L22
    L128:
        r04 = AbstractC0929t0.v(r13, (List) r8.getObject(r17, r24));
        goto L22
    L129:
        r04 = AbstractC0929t0.c(r13, (List) r8.getObject(r17, r24));
        goto L22
    L130:
        r04 = AbstractC0929t0.p(r13, (List) r8.getObject(r17, r24), q(r11));
        goto L22
    L131:
        r04 = AbstractC0929t0.u(r13, (List) r8.getObject(r17, r24));
        goto L22
    L132:
        r04 = AbstractC0929t0.a(r13, (List) r8.getObject(r17, r24));
        goto L22
    L133:
        r04 = AbstractC0929t0.f(r13, (List) r8.getObject(r17, r24));
        goto L22
    L134:
        r04 = AbstractC0929t0.h(r13, (List) r8.getObject(r17, r24));
        goto L22
    L135:
        r04 = AbstractC0929t0.k(r13, (List) r8.getObject(r17, r24));
        goto L22
    L136:
        r04 = AbstractC0929t0.x(r13, (List) r8.getObject(r17, r24));
        goto L22
    L137:
        r04 = AbstractC0929t0.m(r13, (List) r8.getObject(r17, r24));
        goto L22
    L138:
        r04 = AbstractC0929t0.f(r13, (List) r8.getObject(r17, r24));
        goto L22
    L139:
        r04 = AbstractC0929t0.h(r13, (List) r8.getObject(r17, r24));
        goto L22
    L20:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.f0(r13, (AbstractC0891a) r8.getObject(r17, r24), q(r11));
        goto L22
    L24:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.m0(r13, F(r24, r17));
        goto L22
    L27:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.l0(r13, E(r24, r17));
        goto L22
    L30:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.k0(r13);
        goto L22
    L33:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.j0(r13);
        goto L22
    L36:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.b0(r13, E(r24, r17));
        goto L22
    L39:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.q0(r13, E(r24, r17));
        goto L22
    L42:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.Y(r13, (AbstractC0911k) r8.getObject(r17, r24));
        goto L22
    L45:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = AbstractC0929t0.o(r13, r8.getObject(r17, r24), q(r11));
        goto L22
    L48:
        if (u(r17, r13, r11) == false) goto L197;
        Object r06 = r8.getObject(r17, r24);
        if ((r06 instanceof AbstractC0911k) == false) goto L53;
        int r07 = r.Y(r13, (AbstractC0911k) r06);
    L52:
        r122 = r07 + r122;
        goto L197
    L53:
        r07 = r.n0(r13, (String) r06);
        goto L52
    L55:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.X(r13);
        goto L22
    L58:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.c0(r13);
        goto L22
    L61:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.d0(r13);
        goto L22
    L64:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.g0(r13, E(r24, r17));
        goto L22
    L67:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.s0(r13, F(r24, r17));
        goto L22
    L70:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.i0(r13, F(r24, r17));
        goto L22
    L73:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.e0(r13);
        goto L22
    L76:
        if (u(r17, r13, r11) == false) goto L197;
        r04 = r.a0(r13);
        goto L22
    L141:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.f0(r13, (AbstractC0891a) r8.getObject(r17, r24), q(r11));
        goto L22
    L144:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.m0(r13, r8.getLong(r17, r24));
        goto L22
    L147:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.l0(r13, r8.getInt(r17, r24));
        goto L22
    L150:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.k0(r13);
        goto L22
    L153:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.j0(r13);
        goto L22
    L156:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.b0(r13, r8.getInt(r17, r24));
        goto L22
    L159:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.q0(r13, r8.getInt(r17, r24));
        goto L22
    L162:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.Y(r13, (AbstractC0911k) r8.getObject(r17, r24));
        goto L22
    L165:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = AbstractC0929t0.o(r13, r8.getObject(r17, r24), q(r11));
        goto L22
    L168:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        Object r08 = r8.getObject(r17, r24);
        if ((r08 instanceof AbstractC0911k) == false) goto L172;
        r07 = r.Y(r13, (AbstractC0911k) r08);
        goto L52
    L172:
        r07 = r.n0(r13, (String) r08);
        goto L52
    L174:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.X(r13);
        goto L22
    L177:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.c0(r13);
        goto L22
    L180:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.d0(r13);
        goto L22
    L183:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.g0(r13, r8.getInt(r17, r24));
        goto L22
    L186:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.s0(r13, r8.getLong(r17, r24));
        goto L22
    L189:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.i0(r13, r8.getLong(r17, r24));
        goto L22
    L192:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.e0(r13);
        goto L22
    L195:
        if (s(r17, r11, r14, r15, r53) == false) goto L197;
        r04 = r.a0(r13);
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
        this.f10809l.getClass();
        return r17.unknownFields.b() + r122;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void f(Object r8, byte[] r9, int r10, int r11, A.G r12) {
        H(r8, r9, r10, r11, 0, r12);
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void g(Object r12, X r22) {
        r22.getClass();
        W(r12, r22);
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final boolean h(D r12, D r13) {
        int[] r02 = this.f10800a;
        int r14 = r02.length;
        int r32 = 0;
    L3:
        boolean r42 = true;
        if (r32 >= r14) goto L108;
        int r52 = V(r32);
        long r7 = r52 & 1048575;
        switch(U(r52)) {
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
        K0 r9 = L0.f10729c;
        if (r9.i(r53, r12) == r9.i(r53, r13)) goto L11;
    L13:
        r42 = false;
        goto L105
    L11:
        if (AbstractC0929t0.B(r9.k(r7, r12), r9.k(r7, r13)) == false) goto L13;
    L14:
        K0 r43 = L0.f10729c;
        r42 = AbstractC0929t0.B(r43.k(r7, r12), r43.k(r7, r13));
        goto L105
    L15:
        K0 r44 = L0.f10729c;
        r42 = AbstractC0929t0.B(r44.k(r7, r12), r44.k(r7, r13));
    L105:
        if (r42 == false) goto L106;
        r32 = r32 + 3;
        goto L3
    L106:
        return false;
    L17:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r54 = L0.f10729c;
        if (AbstractC0929t0.B(r54.k(r7, r12), r54.k(r7, r13)) == false) goto L13;
    L22:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r55 = L0.f10729c;
        if (r55.j(r7, r12) != r55.j(r7, r13)) goto L13;
    L27:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r56 = L0.f10729c;
        if (r56.i(r7, r12) != r56.i(r7, r13)) goto L13;
    L32:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r57 = L0.f10729c;
        if (r57.j(r7, r12) != r57.j(r7, r13)) goto L13;
    L37:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r58 = L0.f10729c;
        if (r58.i(r7, r12) != r58.i(r7, r13)) goto L13;
    L42:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r59 = L0.f10729c;
        if (r59.i(r7, r12) != r59.i(r7, r13)) goto L13;
    L47:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r510 = L0.f10729c;
        if (r510.i(r7, r12) != r510.i(r7, r13)) goto L13;
    L52:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r511 = L0.f10729c;
        if (AbstractC0929t0.B(r511.k(r7, r12), r511.k(r7, r13)) == false) goto L13;
    L57:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r512 = L0.f10729c;
        if (AbstractC0929t0.B(r512.k(r7, r12), r512.k(r7, r13)) == false) goto L13;
    L62:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r513 = L0.f10729c;
        if (AbstractC0929t0.B(r513.k(r7, r12), r513.k(r7, r13)) == false) goto L13;
    L67:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r514 = L0.f10729c;
        if (r514.d(r7, r12) != r514.d(r7, r13)) goto L13;
    L72:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r515 = L0.f10729c;
        if (r515.i(r7, r12) != r515.i(r7, r13)) goto L13;
    L77:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r516 = L0.f10729c;
        if (r516.j(r7, r12) != r516.j(r7, r13)) goto L13;
    L82:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r517 = L0.f10729c;
        if (r517.i(r7, r12) != r517.i(r7, r13)) goto L13;
    L87:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r518 = L0.f10729c;
        if (r518.j(r7, r12) != r518.j(r7, r13)) goto L13;
    L92:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r519 = L0.f10729c;
        if (r519.j(r7, r12) != r519.j(r7, r13)) goto L13;
    L97:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r520 = L0.f10729c;
        if (Float.floatToIntBits(r520.h(r7, r12)) != Float.floatToIntBits(r520.h(r7, r13))) goto L13;
    L102:
        if (k(r12, r13, r32) == false) goto L13;
        K0 r521 = L0.f10729c;
        if (Double.doubleToLongBits(r521.g(r7, r12)) != Double.doubleToLongBits(r521.g(r7, r13))) goto L13;
    L108:
        this.f10809l.getClass();
        if (r12.unknownFields.equals(r13.unknownFields) == true) goto L111;
        return false;
    L111:
        return true;
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final void i(Object r22, C0272m r32, C0930u r42) {
        r42.getClass();
        l(r22);
        v(this.f10809l, r22, r32, r42);
    }

    @Override // com.google.protobuf.InterfaceC0927s0
    public final int j(D r12) {
        int[] r02 = this.f10800a;
        int r13 = r02.length;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r13) goto L93;
        int r42 = V(r22);
        int r52 = r02[r22];
        long r6 = 1048575 & r42;
        int r8 = 1237;
        int r10 = 37;
        switch(U(r42)) {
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
        int r43 = L0.f10729c.k(r6, r12).hashCode();
    L10:
        r32 = r43 + r33;
        goto L92
    L66:
        r33 = r32 * 53;
        r43 = L0.f10729c.k(r6, r12).hashCode();
        goto L10
    L67:
        Object r44 = L0.f10729c.k(r6, r12);
        if (r44 == null) goto L70;
        r10 = r44.hashCode();
    L70:
        r32 = (r32 * 53) + r10;
        goto L92
    L71:
        r33 = r32 * 53;
        r43 = K.b(L0.f10729c.j(r6, r12));
        goto L10
    L72:
        r33 = r32 * 53;
        r43 = L0.f10729c.i(r6, r12);
        goto L10
    L73:
        r33 = r32 * 53;
        r43 = K.b(L0.f10729c.j(r6, r12));
        goto L10
    L74:
        r33 = r32 * 53;
        r43 = L0.f10729c.i(r6, r12);
        goto L10
    L75:
        r33 = r32 * 53;
        r43 = L0.f10729c.i(r6, r12);
        goto L10
    L76:
        r33 = r32 * 53;
        r43 = L0.f10729c.i(r6, r12);
        goto L10
    L77:
        r33 = r32 * 53;
        r43 = L0.f10729c.k(r6, r12).hashCode();
        goto L10
    L78:
        Object r45 = L0.f10729c.k(r6, r12);
        if (r45 == null) goto L70;
        r10 = r45.hashCode();
        goto L70
    L81:
        r33 = r32 * 53;
        r43 = ((String) L0.f10729c.k(r6, r12)).hashCode();
        goto L10
    L82:
        int r34 = r32 * 53;
        boolean r46 = L0.f10729c.d(r6, r12);
        Charset r53 = K.f10723a;
        if (r46 == true) goto L42;
    L43:
        r32 = r8 + r34;
    L42:
        r8 = 1231;
        goto L43
    L85:
        r33 = r32 * 53;
        r43 = L0.f10729c.i(r6, r12);
        goto L10
    L86:
        r33 = r32 * 53;
        r43 = K.b(L0.f10729c.j(r6, r12));
        goto L10
    L87:
        r33 = r32 * 53;
        r43 = L0.f10729c.i(r6, r12);
        goto L10
    L88:
        r33 = r32 * 53;
        r43 = K.b(L0.f10729c.j(r6, r12));
        goto L10
    L89:
        r33 = r32 * 53;
        r43 = K.b(L0.f10729c.j(r6, r12));
        goto L10
    L90:
        r33 = r32 * 53;
        r43 = Float.floatToIntBits(L0.f10729c.h(r6, r12));
        goto L10
    L91:
        r33 = r32 * 53;
        r43 = K.b(Double.doubleToLongBits(L0.f10729c.g(r6, r12)));
        goto L10
    L8:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = L0.f10729c.k(r6, r12).hashCode();
        goto L10
    L12:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = K.b(F(r6, r12));
        goto L10
    L15:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = E(r6, r12);
        goto L10
    L18:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = K.b(F(r6, r12));
        goto L10
    L21:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = E(r6, r12);
        goto L10
    L24:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = E(r6, r12);
        goto L10
    L27:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = E(r6, r12);
        goto L10
    L30:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = L0.f10729c.k(r6, r12).hashCode();
        goto L10
    L33:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = L0.f10729c.k(r6, r12).hashCode();
        goto L10
    L36:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = ((String) L0.f10729c.k(r6, r12)).hashCode();
        goto L10
    L39:
        if (u(r12, r52, r22) == false) goto L92;
        r34 = r32 * 53;
        boolean r47 = ((Boolean) L0.f10729c.k(r6, r12)).booleanValue();
        Charset r54 = K.f10723a;
        if (r47 == false) goto L43;
    L45:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = E(r6, r12);
        goto L10
    L48:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = K.b(F(r6, r12));
        goto L10
    L51:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = E(r6, r12);
        goto L10
    L54:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = K.b(F(r6, r12));
        goto L10
    L57:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = K.b(F(r6, r12));
        goto L10
    L60:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = Float.floatToIntBits(((Float) L0.f10729c.k(r6, r12)).floatValue());
        goto L10
    L63:
        if (u(r12, r52, r22) == false) goto L92;
        r33 = r32 * 53;
        r43 = K.b(Double.doubleToLongBits(((Double) L0.f10729c.k(r6, r12)).doubleValue()));
    L92:
        r22 = r22 + 3;
        goto L3
    L93:
        this.f10809l.getClass();
        return r12.unknownFields.hashCode() + (r32 * 53);
    }

    public final boolean k(D r12, D r22, int r32) {
        if (r(r32, r12) != r(r32, r22)) goto L5;
        return true;
    L5:
        return false;
    }

    public final void n(int r32, Object r42, Object r52) {
        int r53 = this.f10800a[r32];
        if (L0.f10729c.k(V(r32) & 1048575, r42) != null) goto L5;
        return;
    L5:
        o(r32);
    }

    public final void o(int r22) {
        Object[] r02 = this.f10801b;
        if (r02[((r22 / 3) * 2) + 1] != null) goto L6;
        return;
    L6:
        throw new ClassCastException();
    }

    public final Object p(int r22) {
        Object[] r02 = this.f10801b;
        return r02[(r22 / 3) * 2];
    }

    public final InterfaceC0927s0 q(int r42) {
        int r43 = (r42 / 3) * 2;
        Object[] r02 = this.f10801b;
        InterfaceC0927s0 r12 = (InterfaceC0927s0) r02[r43];
        if (r12 == null) goto L5;
        return r12;
    L5:
        InterfaceC0927s0 r13 = C0916m0.f10840c.a((Class) r02[r43 + 1]);
        r02[r43] = r13;
        return r13;
    }

    public final boolean r(int r8, Object r9) {
        int r02 = this.f10800a[r8 + 2];
        long r22 = r02 & 1048575;
        if (r22 != 1048575) goto L83;
        int r82 = V(r8);
        long r03 = r82 & 1048575;
        switch(U(r82)) {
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
        Object r83 = L0.f10729c.k(r03, r9);
        if ((r83 instanceof String) == false) goto L47;
        return !((String) r83).isEmpty();
    L47:
        if ((r83 instanceof AbstractC0911k) == false) goto L51;
        return !AbstractC0911k.f10824b.equals(r83);
    L51:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (L0.f10729c.k(r03, r9) != null) goto L11;
        return false;
    L11:
        return true;
    L13:
        if (L0.f10729c.j(r03, r9) != 0) goto L15;
        return false;
    L15:
        return true;
    L17:
        if (L0.f10729c.i(r03, r9) != 0) goto L19;
        return false;
    L19:
        return true;
    L21:
        if (L0.f10729c.j(r03, r9) != 0) goto L23;
        return false;
    L23:
        return true;
    L25:
        if (L0.f10729c.i(r03, r9) != 0) goto L27;
        return false;
    L27:
        return true;
    L29:
        if (L0.f10729c.i(r03, r9) != 0) goto L31;
        return false;
    L31:
        return true;
    L33:
        if (L0.f10729c.i(r03, r9) != 0) goto L35;
        return false;
    L35:
        return true;
    L37:
        return !AbstractC0911k.f10824b.equals(L0.f10729c.k(r03, r9));
    L39:
        if (L0.f10729c.k(r03, r9) != null) goto L41;
        return false;
    L41:
        return true;
    L53:
        return L0.f10729c.d(r03, r9);
    L55:
        if (L0.f10729c.i(r03, r9) != 0) goto L57;
        return false;
    L57:
        return true;
    L59:
        if (L0.f10729c.j(r03, r9) != 0) goto L61;
        return false;
    L61:
        return true;
    L63:
        if (L0.f10729c.i(r03, r9) != 0) goto L65;
        return false;
    L65:
        return true;
    L67:
        if (L0.f10729c.j(r03, r9) != 0) goto L69;
        return false;
    L69:
        return true;
    L71:
        if (L0.f10729c.j(r03, r9) != 0) goto L73;
        return false;
    L73:
        return true;
    L75:
        if (Float.floatToRawIntBits(L0.f10729c.h(r03, r9)) != 0) goto L77;
        return false;
    L77:
        return true;
    L79:
        if (Double.doubleToRawLongBits(L0.f10729c.g(r03, r9)) != 0) goto L81;
        return false;
    L81:
        return true;
    L83:
        if (((1 << (r02 >>> 20)) & L0.f10729c.i(r22, r9)) != 0) goto L85;
        return false;
    L85:
        return true;
    }

    public final boolean s(Object r22, int r32, int r42, int r52, int r6) {
        if (r42 != 1048575) goto L7;
        return r(r32, r22);
    L7:
        if ((r52 & r6) == 0) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean u(Object r32, int r42, int r52) {
        if (L0.f10729c.i(this.f10800a[r52 + 2] & 1048575, r32) != r42) goto L5;
        return true;
    L5:
        return false;
    }

    public final void v(D0 r19, Object r20, C0272m r21, C0930u r22) {
        int[] r12 = this.g;
        int r13 = this.f10807i;
        int r14 = this.f10806h;
        C0 r15 = null;
    L149:
        int r16 = r21.c();     // Catch: Throwable -> L136
        if (r16 >= this.f10802c) goto L6;
    L10:
        int r23 = -1;
    L8:
        int r32 = r23;
        if (r32 < 0) goto L13;
        int r42 = V(r32);     // Catch: Throwable -> L136
        int r24 = U(r42);     // Catch: L -> L36 Throwable -> L120
        AbstractC0919o r52 = (AbstractC0919o) r21.f3279e;
        U r6 = this.f10808k;
        switch(r24) {
            case 0: goto L118;
            case 1: goto L117;
            case 2: goto L116;
            case 3: goto L115;
            case 4: goto L114;
            case 5: goto L113;
            case 6: goto L112;
            case 7: goto L111;
            case 8: goto L110;
            case 9: goto L109;
            case 10: goto L108;
            case 11: goto L107;
            case 12: goto L106;
            case 13: goto L105;
            case 14: goto L104;
            case 15: goto L103;
            case 16: goto L102;
            case 17: goto L101;
            case 18: goto L100;
            case 19: goto L99;
            case 20: goto L98;
            case 21: goto L97;
            case 22: goto L96;
            case 23: goto L95;
            case 24: goto L94;
            case 25: goto L93;
            case 26: goto L92;
            case 27: goto L91;
            case 28: goto L90;
            case 29: goto L89;
            case 30: goto L88;
            case 31: goto L87;
            case 32: goto L86;
            case 33: goto L85;
            case 34: goto L84;
            case 35: goto L83;
            case 36: goto L82;
            case 37: goto L81;
            case 38: goto L80;
            case 39: goto L79;
            case 40: goto L78;
            case 41: goto L77;
            case 42: goto L76;
            case 43: goto L75;
            case 44: goto L74;
            case 45: goto L73;
            case 46: goto L72;
            case 47: goto L71;
            case 48: goto L70;
            case 49: goto L67;
            case 50: goto L66;
            case 51: goto L65;
            case 52: goto L64;
            case 53: goto L63;
            case 54: goto L62;
            case 55: goto L61;
            case 56: goto L60;
            case 57: goto L59;
            case 58: goto L58;
            case 59: goto L57;
            case 60: goto L56;
            case 61: goto L55;
            case 62: goto L54;
            case 63: goto L53;
            case 64: goto L52;
            case 65: goto L51;
            case 66: goto L50;
            case 67: goto L48;
            case 68: goto L46;
            default: goto L34;
        };
    L34:
        if (r15 != null) goto L38;
        r19.getClass();     // Catch: L -> L36 Throwable -> L136
        r15 = D0.a(r20);     // Catch: L -> L36 Throwable -> L136
    L38:
        r19.getClass();     // Catch: L -> L36 Throwable -> L136
        if (D0.c(0, r21, r15) == false) goto L40;
    L45:
        int[] r162 = r12;
        int r17 = r13;
    L133:
        r13 = r17;
        r12 = r162;
    L40:
        if (r14 >= r13) goto L42;
        n(r12[r14], r20, r15);
        r14 = r14 + 1;
        goto L40
    L42:
        if (r15 == null) goto L170;
        ((D) r20).unknownFields = r15;
        return;
    L170:
        return;
    L46:
        Object r25 = (AbstractC0891a) A(r20, r16, r32);     // Catch: L -> L36 Throwable -> L136
        InterfaceC0927s0 r43 = q(r32);     // Catch: L -> L36 Throwable -> L136
        r21.U(3);     // Catch: L -> L36 Throwable -> L136
        r21.g(r25, r43, r22);     // Catch: L -> L36 Throwable -> L136
        T(r20, r16, r32, r25);     // Catch: L -> L36 Throwable -> L136
        goto L45
    L48:
        r162 = r12;
        r17 = r13;
        long r122 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(0);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r122, Long.valueOf(r52.u()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
    L134:
        th = th;
    L135:
        int r18 = r17;
    L138:
        if (r14 >= r18) goto L140;
        n(r162[r14], r20, r15);
        r14 = r14 + 1;
        goto L138
    L140:
        if (r15 == null) goto L142;
        r19.getClass();
        ((D) r20).unknownFields = r15;
    L142:
        throw th;
    L37:
        int r123 = 0;
    L122:
        r19.getClass();     // Catch: Throwable -> L134
        if (r15 != null) goto L126;
        r15 = D0.a(r20);     // Catch: Throwable -> L134
    L126:
        if (D0.c(r123, r21, r15) == true) goto L133;
        int r110 = r17;
    L128:
        if (r14 >= r110) goto L130;
        n(r162[r14], r20, r15);
        r14 = r14 + 1;
        goto L128
    L130:
        if (r15 == null) goto L171;
        ((D) r20).unknownFields = r15;
        return;
    L171:
        return;
    L50:
        r162 = r12;
        r17 = r13;
        long r124 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(0);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r124, Integer.valueOf(r52.t()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L51:
        r162 = r12;
        r17 = r13;
        long r125 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(1);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r125, Long.valueOf(r52.s()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L52:
        r162 = r12;
        r17 = r13;
        long r126 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(5);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r126, Integer.valueOf(r52.r()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L53:
        r162 = r12;
        r17 = r13;
        r21.U(0);     // Catch: L -> L143 Throwable -> L134
        int r26 = r52.l();     // Catch: L -> L143 Throwable -> L134
        o(r32);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, D(r42), Integer.valueOf(r26));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L54:
        r162 = r12;
        r17 = r13;
        long r127 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(0);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r127, Integer.valueOf(r52.y()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L55:
        r162 = r12;
        r17 = r13;
        L0.s(r20, D(r42), r21.m());     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L56:
        r162 = r12;
        r17 = r13;
        Object r27 = (AbstractC0891a) A(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        InterfaceC0927s0 r44 = q(r32);     // Catch: L -> L143 Throwable -> L134
        r21.U(2);     // Catch: L -> L143 Throwable -> L134
        r21.i(r27, r44, r22);     // Catch: L -> L143 Throwable -> L134
        T(r20, r16, r32, r27);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L57:
        r162 = r12;
        r17 = r13;
        M(r42, r21, r20);     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L58:
        r162 = r12;
        r17 = r13;
        long r128 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(0);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r128, Boolean.valueOf(r52.i()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L59:
        r162 = r12;
        r17 = r13;
        long r129 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(5);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r129, Integer.valueOf(r52.m()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L60:
        r162 = r12;
        r17 = r13;
        long r1210 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(1);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r1210, Long.valueOf(r52.n()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L61:
        r162 = r12;
        r17 = r13;
        long r1211 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(0);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r1211, Integer.valueOf(r52.p()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L62:
        r162 = r12;
        r17 = r13;
        long r1212 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(0);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r1212, Long.valueOf(r52.z()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L63:
        r162 = r12;
        r17 = r13;
        long r1213 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(0);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r1213, Long.valueOf(r52.q()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L64:
        r162 = r12;
        r17 = r13;
        long r1214 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(5);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r1214, Float.valueOf(r52.o()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L65:
        r162 = r12;
        r17 = r13;
        long r1215 = D(r42);     // Catch: L -> L143 Throwable -> L134
        r21.U(1);     // Catch: L -> L143 Throwable -> L134
        L0.s(r20, r1215, Double.valueOf(r52.k()));     // Catch: L -> L143 Throwable -> L134
        Q(r20, r16, r32);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L66:
        r162 = r12;
        r17 = r13;
        w(r20, r32, p(r32), r22, r21);     // Catch: L -> L143 Throwable -> L134
        goto L133
    L67:
        r162 = r12;
        r17 = r13;
        r123 = 0;
        K(r20, D(r42), r21, q(r32), r22);     // Catch: L -> L144 Throwable -> L134
    L70:
        r162 = r12;
        r17 = r13;
        r21.M(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L71:
        r162 = r12;
        r17 = r13;
        r21.K(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L72:
        r162 = r12;
        r17 = r13;
        r21.I(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L73:
        r162 = r12;
        r17 = r13;
        r21.G(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L74:
        r162 = r12;
        r17 = r13;
        List r28 = r6.c(D(r42), r20);     // Catch: L -> L144 Throwable -> L134
        r21.s(r28);     // Catch: L -> L144 Throwable -> L134
        o(r32);     // Catch: L -> L144 Throwable -> L134
        AbstractC0929t0.z(r20, r16, r28, r15, r19);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L75:
        r162 = r12;
        r17 = r13;
        r21.Q(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L76:
        r162 = r12;
        r17 = r13;
        r21.k(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L77:
        r162 = r12;
        r17 = r13;
        r21.w(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L78:
        r162 = r12;
        r17 = r13;
        r21.y(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L79:
        r162 = r12;
        r17 = r13;
        r21.C(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L80:
        r162 = r12;
        r17 = r13;
        r21.S(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L81:
        r162 = r12;
        r17 = r13;
        r21.E(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L82:
        r162 = r12;
        r17 = r13;
        r21.A(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L83:
        r162 = r12;
        r17 = r13;
        r21.q(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L84:
        r162 = r12;
        r17 = r13;
        r21.M(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L85:
        r162 = r12;
        r17 = r13;
        r21.K(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L86:
        r162 = r12;
        r17 = r13;
        r21.I(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L87:
        r162 = r12;
        r17 = r13;
        r21.G(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L88:
        r162 = r12;
        r17 = r13;
        List r29 = r6.c(D(r42), r20);     // Catch: L -> L144 Throwable -> L134
        r21.s(r29);     // Catch: L -> L144 Throwable -> L134
        o(r32);     // Catch: L -> L144 Throwable -> L134
        AbstractC0929t0.z(r20, r16, r29, r15, r19);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L89:
        r162 = r12;
        r17 = r13;
        r21.Q(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L90:
        r162 = r12;
        r17 = r13;
        r21.o(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L91:
        r162 = r12;
        r17 = r13;
        L(r20, r42, r21, q(r32), r22);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L92:
        r162 = r12;
        r17 = r13;
        N(r42, r21, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L93:
        r162 = r12;
        r17 = r13;
        r21.k(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L94:
        r162 = r12;
        r17 = r13;
        r21.w(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L95:
        r162 = r12;
        r17 = r13;
        r21.y(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L96:
        r162 = r12;
        r17 = r13;
        r21.C(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L97:
        r162 = r12;
        r17 = r13;
        r21.S(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L98:
        r162 = r12;
        r17 = r13;
        r21.E(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L99:
        r162 = r12;
        r17 = r13;
        r21.A(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L100:
        r162 = r12;
        r17 = r13;
        r21.q(r6.c(D(r42), r20));     // Catch: L -> L144 Throwable -> L134
        goto L133
    L101:
        r162 = r12;
        r17 = r13;
        Object r111 = (AbstractC0891a) z(r32, r20);     // Catch: L -> L144 Throwable -> L134
        InterfaceC0927s0 r210 = q(r32);     // Catch: L -> L144 Throwable -> L134
        r21.U(3);     // Catch: L -> L144 Throwable -> L134
        r21.g(r111, r210, r22);     // Catch: L -> L144 Throwable -> L134
        S(r32, r20, r111);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L102:
        r162 = r12;
        r17 = r13;
        long r112 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(0);     // Catch: L -> L144 Throwable -> L134
        L0.r(r20, r112, r52.u());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L103:
        r162 = r12;
        r17 = r13;
        long r113 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(0);     // Catch: L -> L144 Throwable -> L134
        L0.q(r20, r52.t(), r113);     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L104:
        r162 = r12;
        r17 = r13;
        long r114 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(1);     // Catch: L -> L144 Throwable -> L134
        L0.r(r20, r114, r52.s());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L105:
        r162 = r12;
        r17 = r13;
        long r115 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(5);     // Catch: L -> L144 Throwable -> L134
        L0.q(r20, r52.r(), r115);     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L106:
        r162 = r12;
        r17 = r13;
        r21.U(0);     // Catch: L -> L144 Throwable -> L134
        int r116 = r52.l();     // Catch: L -> L144 Throwable -> L134
        o(r32);     // Catch: L -> L144 Throwable -> L134
        L0.q(r20, r116, D(r42));     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L107:
        r162 = r12;
        r17 = r13;
        long r117 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(0);     // Catch: L -> L144 Throwable -> L134
        L0.q(r20, r52.y(), r117);     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L108:
        r162 = r12;
        r17 = r13;
        L0.s(r20, D(r42), r21.m());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L109:
        r162 = r12;
        r17 = r13;
        Object r118 = (AbstractC0891a) z(r32, r20);     // Catch: L -> L144 Throwable -> L134
        InterfaceC0927s0 r211 = q(r32);     // Catch: L -> L144 Throwable -> L134
        r21.U(2);     // Catch: L -> L144 Throwable -> L134
        r21.i(r118, r211, r22);     // Catch: L -> L144 Throwable -> L134
        S(r32, r20, r118);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L110:
        r162 = r12;
        r17 = r13;
        M(r42, r21, r20);     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L111:
        r162 = r12;
        r17 = r13;
        long r119 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(0);     // Catch: L -> L144 Throwable -> L134
        L0.k(r20, r119, r52.i());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L112:
        r162 = r12;
        r17 = r13;
        long r120 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(5);     // Catch: L -> L144 Throwable -> L134
        L0.q(r20, r52.m(), r120);     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L113:
        r162 = r12;
        r17 = r13;
        long r121 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(1);     // Catch: L -> L144 Throwable -> L134
        L0.r(r20, r121, r52.n());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L114:
        r162 = r12;
        r17 = r13;
        long r130 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(0);     // Catch: L -> L144 Throwable -> L134
        L0.q(r20, r52.p(), r130);     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L115:
        r162 = r12;
        r17 = r13;
        long r131 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(0);     // Catch: L -> L144 Throwable -> L134
        L0.r(r20, r131, r52.z());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L116:
        r162 = r12;
        r17 = r13;
        long r132 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(0);     // Catch: L -> L144 Throwable -> L134
        L0.r(r20, r132, r52.q());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L117:
        r162 = r12;
        r17 = r13;
        long r133 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(5);     // Catch: L -> L144 Throwable -> L134
        L0.p(r20, r133, r52.o());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L118:
        r162 = r12;
        r17 = r13;
        long r134 = D(r42);     // Catch: L -> L144 Throwable -> L134
        r21.U(1);     // Catch: L -> L144 Throwable -> L134
        L0.o(r20, r134, r52.k());     // Catch: L -> L144 Throwable -> L134
        P(r32, r20);     // Catch: L -> L144 Throwable -> L134
        goto L133
    L36:
        r162 = r12;
        r17 = r13;
    L120:
        th = th;
        r162 = r12;
        r17 = r13;
        goto L135
    L13:
        if (r16 == Integer.MAX_VALUE) goto L14;
        r19.getClass();     // Catch: Throwable -> L136
        if (r15 != null) goto L23;
        r15 = D0.a(r20);     // Catch: Throwable -> L136
    L23:
        if (D0.c(0, r21, r15) == true) goto L149;
    L25:
        if (r14 >= r13) goto L27;
        n(r12[r14], r20, r15);
        r14 = r14 + 1;
        goto L25
    L27:
        if (r15 == null) goto L169;
        ((D) r20).unknownFields = r15;
        return;
    L169:
        return;
    L14:
        if (r14 >= r13) goto L16;
        n(r12[r14], r20, r15);
        r14 = r14 + 1;
        goto L14
    L16:
        if (r15 == null) goto L168;
        r19.getClass();
        ((D) r20).unknownFields = r15;
        return;
    L168:
        return;
    L6:
        if (r16 > this.f10803d) goto L10;
        r23 = R(r16, 0);     // Catch: Throwable -> L136
    L136:
        th = th;
        r162 = r12;
        r18 = r13;
        goto L138
    }

    public final void w(Object r9, int r10, Object r11, C0930u r12, C0272m r13) {
        long r02 = V(r10) & 1048575;
        Object r102 = L0.f10729c.k(r02, r9);
        C0894b0 r22 = this.f10810m;
        if (r102 != null) goto L5;
        r22.getClass();
        r102 = C0892a0.f10787b.g();
        L0.s(r9, r02, r102);
    L8:
        r22.getClass();
        C0892a0 r103 = (C0892a0) r102;
        Y r92 = ((Z) r11).f10785a;
        r13.U(2);
        AbstractC0919o r03 = (AbstractC0919o) r13.f3279e;
        int r14 = r03.h(r03.y());
        Object r23 = "";
        Object r32 = r92.f10784c;
        Object r42 = r32;
    L37:
        int r52 = r13.c();     // Catch: Throwable -> L22
        if (r52 == Integer.MAX_VALUE) goto L32;
        if (r03.e() == true) goto L32;
        if (r52 != 1) goto L16;
        r23 = r13.u(r92.f10782a, null, null);     // Catch: Throwable -> L22 L -> L27
        goto L37
    L16:
        if (r52 == 2) goto L24;
        if (r13.V() == true) goto L37;
        throw new M("Unable to parse map entry.");     // Catch: Throwable -> L22 L -> L27
    L28:
        if (r13.V() == true) goto L37;
        throw new M("Unable to parse map entry.");     // Catch: Throwable -> L22
    L24:
        r42 = r13.u(r92.f10783b, r32.getClass(), r12);     // Catch: Throwable -> L22 L -> L27
    L32:
        r103.put(r23, r42);     // Catch: Throwable -> L22
        r03.g(r14);
        return;
    L22:
        th = move-exception;
        r03.g(r14);
        throw th;
    L5:
        r22.getClass();
        if (C0894b0.d(r102) == false) goto L8;
        C0892a0 r33 = C0892a0.f10787b.g();
        C0894b0.e(r33, r102);
        L0.s(r9, r02, r33);
        r102 = r33;
        goto L8
    }

    public final void x(int r6, Object r7, Object r8) {
        if (r(r6, r8) == true) goto L5;
        return;
    L5:
        long r02 = V(r6) & 1048575;
        Unsafe r22 = f10799o;
        Object r32 = r22.getObject(r8, r02);
        if (r32 == null) goto L21;
        InterfaceC0927s0 r82 = q(r6);
        if (r(r6, r7) == false) goto L10;
        Object r62 = r22.getObject(r7, r02);
        if (t(r62) == true) goto L18;
        D r42 = r82.d();
        r82.a(r42, r62);
        r22.putObject(r7, r02, r42);
        r62 = r42;
    L18:
        r82.a(r62, r32);
        return;
    L10:
        if (t(r32) == true) goto L12;
        r22.putObject(r7, r02, r32);
    L13:
        P(r6, r7);
        return;
    L12:
        D r43 = r82.d();
        r82.a(r43, r32);
        r22.putObject(r7, r02, r43);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.f10800a[r6] + " is present but null: " + r8);
    }

    public final void y(int r7, Object r8, Object r9) {
        int[] r02 = this.f10800a;
        int r12 = r02[r7];
        if (u(r9, r12, r7) == true) goto L5;
        return;
    L5:
        long r22 = V(r7) & 1048575;
        Unsafe r42 = f10799o;
        Object r52 = r42.getObject(r9, r22);
        if (r52 == null) goto L21;
        InterfaceC0927s0 r92 = q(r7);
        if (u(r8, r12, r7) == false) goto L10;
        Object r72 = r42.getObject(r8, r22);
        if (t(r72) == true) goto L18;
        D r03 = r92.d();
        r92.a(r03, r72);
        r42.putObject(r8, r22, r03);
        r72 = r03;
    L18:
        r92.a(r72, r52);
        return;
    L10:
        if (t(r52) == true) goto L12;
        r42.putObject(r8, r22, r52);
    L13:
        Q(r8, r12, r7);
        return;
    L12:
        D r04 = r92.d();
        r92.a(r04, r52);
        r42.putObject(r8, r22, r04);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + r02[r7] + " is present but null: " + r9);
    }

    public final Object z(int r42, Object r52) {
        InterfaceC0927s0 r02 = q(r42);
        long r12 = V(r42) & 1048575;
        if (r(r42, r52) == false) goto L5;
        Object r43 = f10799o.getObject(r52, r12);
        if (t(r43) == false) goto L9;
        return r43;
    L9:
        D r53 = r02.d();
        if (r43 == null) goto L12;
        r02.a(r53, r43);
    L12:
        return r53;
    L5:
        return r02.d();
    }
}
