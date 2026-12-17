package r;

import p5.AbstractC1544j;

/* renamed from: r.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1611t {

    /* renamed from: a, reason: collision with root package name */
    public long[] f15060a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f15061b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f15062c;

    /* renamed from: d, reason: collision with root package name */
    public int f15063d;

    /* renamed from: e, reason: collision with root package name */
    public int f15064e;

    /* renamed from: f, reason: collision with root package name */
    public int f15065f;

    public final int a(int r10) {
        int r02 = this.f15063d;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f15060a;
        int r32 = r102 >> 3;
        int r42 = (r102 & 7) << 3;
        long r23 = ((r22[r32 + 1] << (64 - r42)) & ((-r42) >> 63)) | (r22[r32] >>> r42);
        long r24 = (r23 & ((~r23) << 7)) & (-9187201950435737472L);
        if (r24 != 0) goto L6;
        r12 = r12 + 8;
        r102 = (r102 + r12) & r02;
        goto L3
    L6:
        return (r102 + (Long.numberOfTrailingZeros(r24) >> 3)) & r02;
    }

    public final Object b(long r16) {
        int r12 = ((int) (r16 ^ (r16 >>> 32))) * (-862048943);
        int r13 = r12 ^ (r12 << 16);
        int r22 = r13 & 127;
        int r32 = this.f15063d;
        int r14 = (r13 >>> 7) & r32;
        int r42 = 0;
    L3:
        long[] r52 = this.f15060a;
        int r6 = r14 >> 3;
        int r7 = (r14 & 7) << 3;
        long r53 = ((r52[r6 + 1] << (64 - r7)) & ((-r7) >> 63)) | (r52[r6] >>> r7);
        long r72 = (r22 * 72340172838076673L) ^ r53;
        long r73 = ((~r72) & (r72 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r73 == 0) goto L11;
        int r11 = ((Long.numberOfTrailingZeros(r73) >> 3) + r14) & r32;
        if (this.f15061b[r11] == r16) goto L13;
        r73 = r73 & (r73 - 1);
    L13:
        if (r11 >= 0) goto L21;
        return null;
    L21:
        return this.f15062c[r11];
    L11:
        if (((r53 & ((~r53) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r42 = r42 + 8;
        r14 = (r14 + r42) & r32;
        goto L3
    L12:
        r11 = -1;
        goto L13
    }

    public final void c(int r10) {
        if (r10 <= 0) goto L4;
        int r102 = Math.max(7, AbstractC1588F.e(r10));
    L5:
        this.f15063d = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f15060a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15065f = AbstractC1588F.c(this.f15063d) - this.f15064e;
        this.f15061b = new long[r102];
        this.f15062c = new Object[r102];
        return;
    L8:
        r02 = new long[((r102 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
        goto L9
    L4:
        r102 = 0;
        goto L5
    }

    public final void d(long r41, x r43) {
        char r12 = ' ';
        int r32 = -862048943;
        int r22 = ((int) (r41 ^ (r41 >>> 32))) * (-862048943);
        int r23 = r22 ^ (r22 << 16);
        int r42 = r23 >>> 7;
        int r24 = r23 & 127;
        int r52 = this.f15063d;
        int r6 = r42 & r52;
        int r8 = 0;
    L3:
        long[] r9 = this.f15060a;
        int r10 = r6 >> 3;
        int r11 = (r6 & 7) << 3;
        int r16 = r8;
        long r7 = (((-r11) >> 63) & (r9[r10 + 1] << (64 - r11))) | (r9[r10] >>> r11);
        long r92 = r24;
        long r14 = r7 ^ (r92 * 72340172838076673L);
        long r112 = ((r14 - 72340172838076673L) & (~r14)) & (-9187201950435737472L);
    L5:
        if (r112 == 0) goto L11;
        int r17 = (r6 + (Long.numberOfTrailingZeros(r112) >> 3)) & r52;
        if (this.f15061b[r17] == r41) goto L60;
        r112 = r112 & (r112 - 1);
    L60:
        this.f15061b[r17] = r41;
        this.f15062c[r17] = r43;
        return;
    L11:
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r8 = r16 + 8;
        r6 = (r6 + r8) & r52;
        r12 = ' ';
        r32 = -862048943;
        goto L3
    L12:
        int r25 = a(r42);
        long r62 = 128;
        long r113 = 255;
        if (this.f15065f == 0) goto L15;
    L16:
        long r232 = r92;
        int r19 = 0;
        r17 = r25;
    L55:
        int r26 = 1;
        this.f15064e++;
        int r13 = this.f15065f;
        long[] r33 = this.f15060a;
        int r44 = r17 >> 3;
        long r53 = r33[r44];
        int r72 = (r17 & 7) << 3;
        if (((r53 >> r72) & 255) == 128) goto L59;
        r26 = r19;
    L59:
        this.f15065f = r13 - r26;
        int r15 = this.f15063d;
        long r54 = (r53 & (~(255 << r72))) | (r232 << r72);
        r33[r44] = r54;
        r33[(((r17 - 7) & r15) + (r15 & 7)) >> 3] = r54;
        goto L60
    L15:
        if (((this.f15060a[r25 >> 3] >> ((r25 & 7) << 3)) & 255) == 254) goto L16;
        int r27 = this.f15063d;
        if (r27 <= 8) goto L46;
        r232 = r92;
        if (Long.compare((this.f15064e * 32) ^ Long.MIN_VALUE, (r27 * 25) ^ Long.MIN_VALUE) > 0) goto L44;
        long[] r28 = this.f15060a;
        int r55 = this.f15063d;
        long[] r82 = this.f15061b;
        Object[] r93 = this.f15062c;
        AbstractC1588F.a(r28, r55);
        int r132 = -1;
        int r152 = 0;
    L22:
        if (r152 == r55) goto L42;
        int r162 = r152 >> 3;
        int r29 = (r152 & 7) << 3;
        long r272 = (r28[r162] >> r29) & 255;
        if (r272 == r62) goto L25;
        if (r272 != 254) goto L28;
        long r273 = r82[r152];
        int r63 = ((int) (r273 ^ (r273 >>> r12))) * r32;
        int r64 = r63 ^ (r63 << 16);
        int r73 = r64 >>> 7;
        int r274 = a(r73);
        int r74 = r73 & r55;
        if ((((r274 - r74) & r55) / 8) != (((r152 - r74) & r55) / 8)) goto L33;
        r28[r162] = ((r64 & 127) << r29) | (r28[r162] & (~(255 << r29)));
        r28[r28.length - 1] = (r28[0] & 72057594037927935L) | Long.MIN_VALUE;
        r152 = r152 + 1;
        r132 = r132;
    L32:
        r32 = -862048943;
        r62 = 128;
        goto L22
    L33:
        int r142 = r132;
        int r75 = r152;
        int r192 = r274 >> 3;
        long r35 = r28[r192];
        int r20 = (r274 & 7) << 3;
        if (((r35 >> r20) & 255) != 128) goto L36;
        int r31 = r42;
        r28[r192] = (r35 & (~(255 << r20))) | ((r64 & 127) << r20);
        r28[r162] = (r28[r162] & (~(255 << r29))) | (128 << r29);
        r82[r274] = r82[r75];
        r82[r75] = 0;
        r93[r274] = r93[r75];
        r93[r75] = null;
        long[] r65 = r28;
        int r210 = r75;
    L41:
        r65[r65.length - 1] = (r65[0] & 72057594037927935L) | Long.MIN_VALUE;
        r152 = r210 + 1;
        r28 = r65;
        r132 = r75;
        r42 = r31;
        r12 = ' ';
        goto L32
    L36:
        r31 = r42;
        long r34 = r64 & 127;
        r65 = r28;
        r65[r192] = (r35 & (~(255 << r20))) | (r34 << r20);
        if (r142 != (-1)) goto L39;
        int r133 = AbstractC1588F.b(r65, r75 + 1, r55);
    L40:
        r82[r133] = r82[r274];
        r82[r274] = r82[r75];
        r82[r75] = r82[r133];
        r93[r133] = r93[r274];
        r93[r274] = r93[r75];
        r93[r75] = r93[r133];
        r210 = r75 - 1;
        r75 = r133;
        goto L41
    L39:
        r133 = r142;
        goto L40
    L28:
        r152 = r152 + 1;
        goto L22
    L25:
        int r39 = r152;
        r152 = r152 + 1;
        r132 = r39;
        goto L22
    L42:
        int r312 = r42;
        r19 = 0;
        this.f15065f = AbstractC1588F.c(this.f15063d) - this.f15064e;
    L53:
        r17 = a(r312);
        goto L55
    L44:
        r312 = r42;
    L45:
        r19 = 0;
        int r18 = AbstractC1588F.d(this.f15063d);
        long[] r211 = this.f15060a;
        long[] r36 = this.f15061b;
        Object[] r45 = this.f15062c;
        int r56 = this.f15063d;
        c(r18);
        long[] r110 = this.f15060a;
        long[] r66 = this.f15061b;
        Object[] r76 = this.f15062c;
        int r83 = this.f15063d;
        int r94 = 0;
    L48:
        if (r94 >= r56) goto L53;
        if (((r211[r94 >> 3] >> ((r94 & 7) << 3)) & r113) >= 128) goto L52;
        long r143 = r36[r94];
        int r102 = ((int) (r143 ^ (r143 >>> 32))) * (-862048943);
        int r103 = r102 ^ (r102 << 16);
        int r122 = a(r103 >>> 7);
        long r134 = r103 & 127;
        int r104 = r122 >> 3;
        int r153 = (r122 & 7) << 3;
        long r114 = (r110[r104] & (~(255 << r153))) | (r134 << r153);
        r110[r104] = r114;
        r110[(((r122 - 7) & r83) + (r83 & 7)) >> 3] = r114;
        r66[r122] = r143;
        r76[r122] = r45[r94];
    L52:
        r94 = r94 + 1;
        r113 = 255;
        goto L48
    L46:
        r312 = r42;
        r232 = r92;
        goto L45
    }

    public final boolean equals(Object r30) {
        if (r30 != this) goto L5;
        return true;
    L5:
        int r42 = 0;
        if ((r30 instanceof C1611t) == true) goto L8;
        return false;
    L8:
        C1611t r12 = (C1611t) r30;
        if (r12.f15064e == this.f15064e) goto L11;
        return false;
    L11:
        long[] r32 = this.f15061b;
        Object[] r52 = this.f15062c;
        long[] r6 = this.f15060a;
        int r7 = r6.length - 2;
        if (r7 < 0) goto L52;
        int r8 = 0;
    L14:
        long r9 = r6[r8];
        int r13 = 7;
        long r14 = -9187201950435737472L;
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L53;
        int r122 = 8;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
    L17:
        if (r42 >= r11) goto L49;
        if ((r9 & 255) >= 128) goto L47;
        int r16 = (r8 << 3) + r42;
        long r142 = r32[r16];
        Object r123 = r52[r16];
        if (r123 == null) goto L23;
        long[] r21 = r32;
        Object[] r132 = r52;
        long[] r22 = r6;
        int r02 = r7;
        int r23 = r8;
        long r72 = -9187201950435737472L;
        if (r123.equals(r12.b(r142)) == false) goto L45;
    L46:
        int r33 = 8;
    L48:
        r9 = r9 >> r33;
        r42 = r42 + 1;
        r122 = r33;
        r14 = r72;
        r52 = r132;
        r32 = r21;
        r6 = r22;
        r8 = r23;
        r13 = 7;
        r7 = r02;
        goto L17
    L45:
        return false;
    L23:
        if (r12.b(r142) != null) goto L39;
        r21 = r32;
        int r24 = ((int) (r142 ^ (r142 >>> 32))) * (-862048943);
        int r25 = r24 ^ (r24 << 16);
        int r34 = r25 & 127;
        int r124 = r12.f15063d;
        int r26 = (r25 >>> r13) & r124;
        int r19 = 0;
    L25:
        long[] r133 = r12.f15060a;
        int r222 = r26 >> 3;
        int r03 = (r26 & 7) << 3;
        long r232 = r133[r222] >>> r03;
        long r252 = r133[r222 + 1] << (64 - r03);
        r132 = r52;
        r22 = r6;
        long r53 = r232 | (r252 & ((-r03) >> 63));
        r02 = r7;
        r23 = r8;
        long r73 = (r34 * 72340172838076673L) ^ r53;
        long r74 = ((r73 - 72340172838076673L) & (~r73)) & (-9187201950435737472L);
    L27:
        if (r74 == 0) goto L32;
        int r242 = (r26 + (Long.numberOfTrailingZeros(r74) >> 3)) & r124;
        int r262 = r34;
        if (r12.f15061b[r242] == r142) goto L30;
        r74 = r74 & (r74 - 1);
        r34 = r262;
        goto L27
    L30:
        r72 = -9187201950435737472L;
    L35:
        if (r242 < 0) goto L37;
        boolean r27 = true;
    L38:
        if (r27 == true) goto L46;
        return false;
    L37:
        r27 = false;
        goto L38
    L32:
        int r263 = r34;
        r72 = -9187201950435737472L;
        if (((r53 & ((~r53) << 6)) & (-9187201950435737472L)) != 0) goto L34;
        r19 = r19 + 8;
        r26 = (r26 + r19) & r124;
        r7 = r02;
        r52 = r132;
        r6 = r22;
        r8 = r23;
        r34 = r263;
        goto L25
    L34:
        r242 = -1;
        goto L35
    L39:
        return false;
    L47:
        r21 = r32;
        r132 = r52;
        r22 = r6;
        r02 = r7;
        r23 = r8;
        r72 = r14;
        r33 = r122;
        goto L48
    L49:
        long[] r212 = r32;
        Object[] r134 = r52;
        long[] r223 = r6;
        int r04 = r7;
        int r233 = r8;
        int r28 = 0;
        if (r11 != r122) goto L69;
        int r43 = r233;
    L54:
        if (r43 == r04) goto L70;
        r8 = r43 + 1;
        r7 = r04;
        r42 = r28;
        r52 = r134;
        r32 = r212;
        r6 = r223;
        goto L14
    L70:
        return true;
    L69:
        return true;
    L53:
        r212 = r32;
        r28 = r42;
        r134 = r52;
        r223 = r6;
        r04 = r7;
        r43 = r8;
        goto L54
    L52:
        return true;
    }

    public final int hashCode() {
        long[] r12 = this.f15061b;
        Object[] r22 = this.f15062c;
        long[] r32 = this.f15060a;
        int r42 = r32.length - 2;
        int r52 = 0;
        if (r42 < 0) goto L22;
        int r6 = 0;
        int r7 = 0;
    L5:
        long r8 = r32[r6];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L18;
        int r10 = 8 - ((~(r6 - r42)) >>> 31);
        int r122 = 0;
    L8:
        if (r122 >= r10) goto L17;
        if ((255 & r8) >= 128) goto L16;
        int r13 = (r6 << 3) + r122;
        long r14 = r12[r13];
        Object r132 = r22[r13];
        int r142 = (int) (r14 ^ (r14 >>> 32));
        if (r132 == null) goto L14;
        int r133 = r132.hashCode();
    L15:
        r7 = r7 + (r133 ^ r142);
        goto L16
    L14:
        r133 = 0;
    L16:
        r8 = r8 >> 8;
        r122 = r122 + 1;
        goto L8
    L17:
        if (r10 == 8) goto L18;
        return r7;
    L18:
        if (r6 == r42) goto L20;
        r6 = r6 + 1;
        goto L5
    L20:
        r52 = r7;
    L22:
        return r52;
    }

    public final String toString() {
        if (this.f15064e != 0) goto L6;
        return "{}";
    L6:
        StringBuilder r12 = new StringBuilder("{");
        long[] r22 = this.f15061b;
        Object[] r32 = this.f15062c;
        long[] r42 = this.f15060a;
        int r52 = r42.length - 2;
        if (r52 < 0) goto L29;
        int r7 = 0;
        int r8 = 0;
    L9:
        long r9 = r42[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r11 = 8 - ((~(r7 - r52)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L23;
        if ((255 & r9) >= 128) goto L21;
        int r14 = (r7 << 3) + r13;
        int r16 = r7;
        long r6 = r22[r14];
        Object r142 = r32[r14];
        r12.append(r6);
        r12.append("=");
        if (r142 != this) goto L18;
        r142 = "(this)";
    L18:
        r12.append(r142);
        r8 = r8 + 1;
        if (r8 >= this.f15064e) goto L22;
        r12.append(", ");
    L22:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        r7 = r16;
        goto L12
    L21:
        r16 = r7;
        goto L22
    L23:
        int r162 = r7;
        if (r11 != 8) goto L29;
        int r62 = r162;
    L27:
        if (r62 == r52) goto L29;
        r7 = r62 + 1;
        goto L9
    L26:
        r62 = r7;
    L29:
        r12.append('}');
        String r15 = r12.toString();
        kotlin.jvm.internal.l.f(r15, "s.append('}').toString()");
        return r15;
    }
}
