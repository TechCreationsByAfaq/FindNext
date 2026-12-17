package k4;

import Q2.C0457l;
import f5.f;
import h4.C1142a;
import j4.C1232b;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final int[][] f12962a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final int[][] f12963b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final int[][] f12964c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f12965d = null;

    static {
        f12962a = new int[][]{new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
        f12963b = new int[][]{new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
        f12964c = new int[][]{new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
        f12965d = new int[][]{new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    }

    public static int a(C0457l r10, boolean r11) {
        int r02 = r10.f5799b;
        int r12 = r10.f5800c;
        if (r11 == false) goto L5;
        int r22 = r12;
    L6:
        if (r11 == true) goto L9;
        r02 = r12;
    L9:
        int r32 = 0;
        int r42 = 0;
    L10:
        if (r32 >= r22) goto L27;
        byte r52 = -1;
        int r6 = 0;
        int r7 = 0;
    L13:
        if (r6 >= r02) goto L24;
        byte[][] r9 = (byte[][]) r10.f5801d;
        if (r11 == false) goto L17;
        byte r92 = r9[r32][r6];
    L18:
        if (r92 != r52) goto L20;
        r7 = r7 + 1;
    L23:
        r6 = r6 + 1;
        goto L13
    L20:
        if (r7 < 5) goto L22;
        r42 = r42 + (r7 - 2);
    L22:
        r7 = 1;
        r52 = r92;
        goto L23
    L17:
        r92 = r9[r6][r32];
        goto L18
    L24:
        if (r7 < 5) goto L26;
        r42 = (r7 - 2) + r42;
    L26:
        r32 = r32 + 1;
        goto L10
    L27:
        return r42;
    L5:
        r22 = r02;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(C1142a r27, int r28, C1232b r29, int r30, C0457l r31) {
        byte[][] r42 = (byte[][]) r31.f5801d;
        int r52 = r42.length;
        int r7 = 0;
    L4:
        if (r7 >= r52) goto L6;
        Arrays.fill(r42[r7], (byte) -1);
        r7 = r7 + 1;
        goto L4
    L6:
        int r53 = f12962a[0].length;
        e(0, 0, r31);
        int r72 = r31.f5799b;
        int r54 = r72 - r53;
        e(r54, 0, r31);
        e(0, r54, r31);
        d(0, 7, r31);
        int r9 = r72 - 8;
        d(r9, 7, r31);
        d(0, r9, r31);
        f(7, 0, r31);
        int r10 = r31.f5800c;
        int r11 = r10 - 8;
        f(r11, 0, r31);
        int r12 = r10 - 7;
        f(7, r12, r31);
        if (r31.a(8, r11) == 0) goto L139;
        r31.c(8, r11, 1);
        int r15 = r29.f12797a;
        if (r15 < 2) goto L31;
        int[] r112 = f12964c[r15 - 1];
        int r55 = r112.length;
        int r14 = 0;
    L12:
        if (r14 >= r55) goto L31;
        int r6 = r112[r14];
        if (r6 < 0) goto L30;
        int r13 = r112.length;
        int r8 = 0;
    L16:
        if (r8 >= r13) goto L30;
        int r20 = r55;
        int r56 = r112[r8];
        if (r56 >= 0) goto L20;
    L28:
        int r22 = r6;
        int[] r23 = r112;
    L29:
        r8 = r8 + 1;
        r55 = r20;
        r6 = r22;
        r112 = r23;
        r13 = r13;
        goto L16
    L20:
        if (g(r31.a(r56, r6)) == false) goto L28;
        int r57 = r56 - 2;
        int r21 = r6 - 2;
        r22 = r6;
        r23 = r112;
        int r62 = 5;
        int r113 = 0;
    L22:
        if (r113 >= r62) goto L29;
        int[] r24 = f12963b[r113];
        int r25 = r13;
        int r132 = 0;
    L24:
        if (r132 >= r62) goto L26;
        r31.c(r57 + r132, r21 + r113, r24[r132]);
        r132 = r132 + 1;
        r62 = 5;
        r57 = r57;
        goto L24
    L26:
        r113 = r113 + 1;
        r62 = 5;
        r13 = r25;
    L30:
        r14 = r14 + 1;
        r55 = r55;
        r112 = r112;
    L31:
        int r02 = 8;
    L32:
        int r58 = 6;
        if (r02 >= r9) goto L41;
        int r63 = r02 + 1;
        int r82 = r63 % 2;
        if (g(r31.a(r02, 6)) == false) goto L38;
        r31.c(r02, 6, r82);
    L38:
        if (g(r31.a(6, r02)) == false) goto L40;
        r31.c(6, r02, r82);
    L40:
        r02 = r63;
        goto L32
    L41:
        C1142a r03 = new C1142a();
        if (r30 < 0) goto L137;
        if (r30 >= 8) goto L137;
        int r64 = 1;
        if (r28 == 1) goto L58;
        r64 = 2;
        if (r28 != 2) goto L50;
        r64 = 0;
        goto L58
    L50:
        if (r28 != 3) goto L52;
        r64 = 3;
        goto L58
    L52:
        if (r28 == 4) goto L58;
        throw null;
    L58:
        int r65 = (r64 << 3) | r30;
        r03.b(r65, 5);
        r03.b(c(r65, 1335), 10);
        C1142a r66 = new C1142a();
        r66.b(21522, 15);
        if (r03.f12238b != r66.f12238b) goto L135;
        int r83 = 0;
    L61:
        int[] r114 = r03.f12237a;
        if (r83 >= r114.length) goto L65;
        r114[r83] = r114[r83] ^ r66.f12237a[r83];
        r83 = r83 + 1;
        goto L61
    L65:
        if (r03.f12238b != 15) goto L133;
        int r67 = 0;
    L67:
        int r92 = r03.f12238b;
        if (r67 >= r92) goto L75;
        boolean r93 = r03.f((r92 - 1) - r67);
        int[] r115 = f12965d[r67];
        int r142 = r115[0];
        byte[] r116 = r42[r115[1]];
        byte r94 = r93 ? 1 : 0;
        r116[r142] = r94;
        if (r67 >= 8) goto L72;
        int r143 = (r72 - r67) - 1;
        int r19 = 8;
    L73:
        r42[r19][r143] = r94;
        r67 = r67 + 1;
        goto L67
    L72:
        r19 = (r67 - 8) + r12;
        r143 = 8;
        goto L73
    L75:
        if (r15 < 7) goto L85;
        C1142a r04 = new C1142a();
        r04.b(r15, 6);
        r04.b(c(r15, 7973), 12);
        if (r04.f12238b != 18) goto L131;
        int r68 = 17;
        int r84 = 0;
    L80:
        if (r84 >= 6) goto L85;
        int r95 = 0;
    L82:
        if (r95 >= 3) goto L84;
        boolean r117 = r04.f(r68);
        r68 = r68 - 1;
        int r122 = (r10 - 11) + r95;
        byte[] r144 = r42[r122];
        byte r118 = r117 ? 1 : 0;
        r144[r84] = r118;
        r42[r84][r122] = r118;
        r95 = r95 + 1;
        goto L82
    L84:
        r84 = r84 + 1;
        goto L80
    L131:
        throw new C4.b("should not happen but we got: " + r04.f12238b);
    L85:
        int r73 = r72 - 1;
        int r05 = r10 - 1;
        int r69 = 0;
        int r85 = -1;
    L86:
        if (r73 <= 0) goto L126;
        if (r73 != r58) goto L89;
        r73 = r73 - 1;
    L89:
        if (r05 < 0) goto L124;
        if (r05 >= r10) goto L124;
        int r119 = 0;
    L92:
        if (r119 >= 2) goto L123;
        int r123 = r73 - r119;
        if (g(r31.a(r123, r05)) == true) goto L97;
    L122:
        r119 = r119 + 1;
        goto L92
    L97:
        if (r69 >= r27.f12238b) goto L100;
        boolean r152 = r27.f(r69);
        r69 = r69 + 1;
        int r153 = r152;
    L101:
        if (r30 == (-1)) goto L121;
        switch(r30) {
            case 0: goto L114;
            case 1: goto L113;
            case 2: goto L112;
            case 3: goto L111;
            case 4: goto L110;
            case 5: goto L109;
            case 6: goto L107;
            case 7: goto L105;
            default: goto L104;
        };
    L105:
        boolean r18 = true;
        int r16 = ((r05 * r123) % 3) + ((r05 + r123) & 1);
    L106:
        int r162 = r16 & 1;
    L115:
        if (r162 != 0) goto L117;
        boolean r163 = r18;
    L118:
        if (r163 == false) goto L121;
        r153 = ~r153;
        goto L121
    L117:
        r163 = false;
        goto L118
    L107:
        int r164 = r05 * r123;
        r162 = ((r164 % 3) + (r164 & 1)) & 1;
    L108:
        r18 = true;
        goto L115
    L109:
        int r165 = r05 * r123;
        r162 = (r165 % 3) + (r165 & 1);
        goto L108
    L110:
        r18 = true;
        r162 = ((r123 / 3) + (r05 / 2)) & 1;
        goto L115
    L111:
        r162 = (r05 + r123) % 3;
        goto L108
    L112:
        r162 = r123 % 3;
        goto L108
    L113:
        r162 = r05 & 1;
        goto L108
    L114:
        r16 = r05 + r123;
        r18 = true;
        goto L106
    L104:
        throw new IllegalArgumentException(f.q(r30, "Invalid mask pattern: "));
    L121:
        r42[r05][r123] = (byte) r153;
        goto L122
    L100:
        r153 = 0;
        goto L101
    L123:
        r05 = r05 + r85;
    L124:
        r85 = -r85;
        r05 = r05 + r85;
        r73 = r73 - 2;
        r58 = 6;
        goto L86
    L126:
        if (r69 != r27.f12238b) goto L129;
        return;
    L129:
        throw new C4.b("Not all bits consumed: " + r69 + '/' + r27.f12238b);
    L133:
        throw new C4.b("should not happen but we got: " + r03.f12238b);
    L135:
        throw new IllegalArgumentException("Sizes don't match");
    L137:
        throw new C4.b("Invalid mask pattern");
    L139:
        throw new C4.b();
    }

    public static int c(int r22, int r32) {
        if (r32 == 0) goto L9;
        int r02 = Integer.numberOfLeadingZeros(r32);
        int r12 = 32 - r02;
        int r23 = r22 << (31 - r02);
    L5:
        if ((32 - Integer.numberOfLeadingZeros(r23)) < r12) goto L7;
        r23 = r23 ^ (r32 << ((32 - Integer.numberOfLeadingZeros(r23)) - r12));
        goto L5
    L7:
        return r23;
    L9:
        throw new IllegalArgumentException("0 polynomial");
    }

    public static void d(int r42, int r52, C0457l r6) {
        int r12 = 0;
    L4:
        if (r12 >= 8) goto L10;
        int r22 = r42 + r12;
        if (g(r6.a(r22, r52)) == false) goto L9;
        r6.c(r22, r52, 0);
        r12 = r12 + 1;
        goto L4
    L9:
        throw new C4.b();
    }

    public static void e(int r8, int r9, C0457l r10) {
        int r12 = 0;
    L4:
        if (r12 >= 7) goto L9;
        int[] r32 = f12962a[r12];
        int r42 = 0;
    L6:
        if (r42 >= 7) goto L8;
        r10.c(r8 + r42, r9 + r12, r32[r42]);
        r42 = r42 + 1;
        goto L6
    L8:
        r12 = r12 + 1;
        goto L4
    }

    public static void f(int r42, int r52, C0457l r6) {
        int r12 = 0;
    L4:
        if (r12 >= 7) goto L10;
        int r22 = r52 + r12;
        if (g(r6.a(r42, r22)) == false) goto L9;
        r6.c(r42, r22, 0);
        r12 = r12 + 1;
        goto L4
    L9:
        throw new C4.b();
    }

    public static boolean g(int r12) {
        if (r12 != (-1)) goto L5;
        return true;
    L5:
        return false;
    }
}
