package r;

import java.util.NoSuchElementException;
import p5.AbstractC1544j;

/* renamed from: r.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1607p {

    /* renamed from: a, reason: collision with root package name */
    public long[] f15041a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f15042b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f15043c;

    /* renamed from: d, reason: collision with root package name */
    public int f15044d;

    /* renamed from: e, reason: collision with root package name */
    public int f15045e;

    /* renamed from: f, reason: collision with root package name */
    public int f15046f;

    public C1607p() {
        this.f15041a = AbstractC1588F.f15003a;
        int[] r02 = AbstractC1602k.f15032a;
        this.f15042b = r02;
        this.f15043c = r02;
        f(AbstractC1588F.f(6));
    }

    public final void a() {
        this.f15045e = 0;
        long[] r02 = this.f15041a;
        if (r02 == AbstractC1588F.f15003a) goto L5;
        AbstractC1544j.d0(r02);
        long[] r03 = this.f15041a;
        int r12 = this.f15044d;
        int r22 = r12 >> 3;
        long r52 = 255 << ((r12 & 7) << 3);
        r03[r22] = (r03[r22] & (~r52)) | r52;
    L5:
        this.f15046f = AbstractC1588F.c(this.f15044d) - this.f15045e;
    }

    public final int b(int r10) {
        int r02 = this.f15044d;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f15041a;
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

    public final int c(int r14) {
        int r02 = (-862048943) * r14;
        int r03 = r02 ^ (r02 << 16);
        int r12 = r03 & 127;
        int r22 = this.f15044d;
        int r04 = (r03 >>> 7) & r22;
        int r32 = 0;
    L3:
        long[] r42 = this.f15041a;
        int r52 = r04 >> 3;
        int r6 = (r04 & 7) << 3;
        long r43 = ((r42[r52 + 1] << (64 - r6)) & ((-r6) >> 63)) | (r42[r52] >>> r6);
        long r62 = (r12 * 72340172838076673L) ^ r43;
        long r63 = ((~r62) & (r62 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r63 == 0) goto L11;
        int r10 = ((Long.numberOfTrailingZeros(r63) >> 3) + r04) & r22;
        if (this.f15042b[r10] == r14) goto L8;
        r63 = r63 & (r63 - 1);
        goto L5
    L8:
        return r10;
    L11:
        if (((r43 & ((~r43) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r32 = r32 + 8;
        r04 = (r04 + r32) & r22;
        goto L3
    L12:
        return -1;
    }

    public final int d(int r32) {
        int r02 = c(r32);
        if (r02 < 0) goto L7;
        return this.f15043c[r02];
    L7:
        throw new NoSuchElementException(f5.f.q(r32, "Cannot find value for key "));
    }

    public final int e(int r22) {
        int r23 = c(r22);
        if (r23 >= 0) goto L5;
        return -1;
    L5:
        return this.f15043c[r23];
    }

    public final boolean equals(Object r19) {
        if (r19 != this) goto L6;
        return true;
    L6:
        if ((r19 instanceof C1607p) == true) goto L8;
        return false;
    L8:
        C1607p r12 = (C1607p) r19;
        if (r12.f15045e == this.f15045e) goto L11;
        return false;
    L11:
        int[] r32 = this.f15042b;
        int[] r52 = this.f15043c;
        long[] r6 = this.f15041a;
        int r7 = r6.length - 2;
        if (r7 < 0) goto L27;
        int r8 = 0;
    L14:
        long r9 = r6[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L25;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
        int r13 = 0;
    L17:
        if (r13 >= r11) goto L24;
        if ((255 & r9) >= 128) goto L23;
        int r14 = (r8 << 3) + r13;
        if (r52[r14] == r12.d(r32[r14])) goto L23;
        return false;
    L23:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L17
    L24:
        if (r11 != 8) goto L27;
    L25:
        if (r8 == r7) goto L27;
        r8 = r8 + 1;
    L27:
        return true;
    }

    public final void f(int r10) {
        if (r10 <= 0) goto L4;
        int r102 = Math.max(7, AbstractC1588F.e(r10));
    L5:
        this.f15044d = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f15041a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15046f = AbstractC1588F.c(this.f15044d) - this.f15045e;
        this.f15042b = new int[r102];
        this.f15043c = new int[r102];
        return;
    L8:
        r02 = new long[((r102 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
        goto L9
    L4:
        r102 = 0;
        goto L5
    }

    public final void g(int r38, int r39) {
        C1607p r02 = this;
        int r12 = r38;
        int r22 = -862048943;
        int r32 = r12 * (-862048943);
        int r33 = r32 ^ (r32 << 16);
        int r42 = r33 >>> 7;
        int r34 = r33 & 127;
        int r52 = r02.f15044d;
        int r6 = r42 & r52;
        int r8 = 0;
    L3:
        long[] r9 = r02.f15041a;
        int r10 = r6 >> 3;
        int r11 = (r6 & 7) << 3;
        int r16 = r8;
        long r7 = (((-r11) >> 63) & (r9[r10 + 1] << (64 - r11))) | (r9[r10] >>> r11);
        long r92 = r34;
        long r14 = r7 ^ (r92 * 72340172838076673L);
        long r112 = ((r14 - 72340172838076673L) & (~r14)) & (-9187201950435737472L);
    L5:
        if (r112 == 0) goto L11;
        int r17 = (r6 + (Long.numberOfTrailingZeros(r112) >> 3)) & r52;
        if (r02.f15042b[r17] == r12) goto L8;
        r112 = r112 & (r112 - 1);
        goto L5
    L8:
        C1607p r13 = r02;
        int r03 = r17;
    L59:
        if (r03 >= 0) goto L61;
        r03 = ~r03;
    L61:
        r13.f15042b[r03] = r38;
        r13.f15043c[r03] = r39;
        return;
    L11:
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r8 = r16 + 8;
        r6 = (r6 + r8) & r52;
        r02 = r02;
        r22 = -862048943;
        r12 = r38;
        goto L3
    L12:
        int r35 = r02.b(r42);
        long r62 = 128;
        long r113 = 255;
        if (r02.f15046f == 0) goto L15;
    L16:
        r13 = r02;
        long r21 = r92;
        int r19 = 0;
    L54:
        int r23 = 1;
        r13.f15045e++;
        int r04 = r13.f15046f;
        long[] r43 = r13.f15041a;
        int r53 = r35 >> 3;
        long r63 = r43[r53];
        int r82 = (r35 & 7) << 3;
        if (((r63 >> r82) & 255) == 128) goto L58;
        r23 = r19;
    L58:
        r13.f15046f = r04 - r23;
        int r05 = r13.f15044d;
        long r64 = (r63 & (~(255 << r82))) | (r21 << r82);
        r43[r53] = r64;
        r43[(((r35 - 7) & r05) + (r05 & 7)) >> 3] = r64;
        r03 = ~r35;
        goto L59
    L15:
        if (((r02.f15041a[r35 >> 3] >> ((r35 & 7) << 3)) & 255) == 254) goto L16;
        int r36 = r02.f15044d;
        if (r36 <= 8) goto L45;
        r21 = r92;
        if (Long.compare((r02.f15045e * 32) ^ Long.MIN_VALUE, (r36 * 25) ^ Long.MIN_VALUE) > 0) goto L43;
        long[] r37 = r02.f15041a;
        int r54 = r02.f15044d;
        int[] r83 = r02.f15042b;
        int[] r93 = r02.f15043c;
        AbstractC1588F.a(r37, r54);
        int r132 = -1;
        int r15 = 0;
    L22:
        if (r15 == r54) goto L42;
        int r18 = r15 >> 3;
        int r27 = (r15 & 7) << 3;
        long r25 = (r37[r18] >> r27) & 255;
        if (r25 == r62) goto L25;
        if (r25 != 254) goto L28;
        int r252 = r83[r15] * r22;
        int r102 = (r252 ^ (r252 << 16)) >>> 7;
        int r28 = r02.b(r102);
        int r103 = r102 & r54;
        if ((((r28 - r103) & r54) / 8) != (((r15 - r103) & r54) / 8)) goto L33;
        r37[r18] = (r37[r18] & (~(255 << r27))) | ((r25 & 127) << r27);
        r37[r37.length - 1] = (r37[0] & 72057594037927935L) | Long.MIN_VALUE;
        r15 = r15 + 1;
        r132 = r132;
        r22 = -862048943;
    L32:
        r62 = 128;
        goto L22
    L33:
        int r142 = r132;
        int r65 = r15;
        int r24 = r28 >> 3;
        long r192 = r37[r24];
        int r72 = (r28 & 7) << 3;
        if (((r192 >> r72) & 255) != 128) goto L36;
        r37[r24] = (r192 & (~(255 << r72))) | ((r25 & 127) << r72);
        r37[r18] = (r37[r18] & (~(255 << r27))) | (128 << r27);
        r83[r28] = r83[r65];
        r83[r65] = 0;
        r93[r28] = r93[r65];
        r93[r65] = 0;
        int r110 = r65;
        int[] r182 = r93;
    L41:
        r37[r37.length - 1] = (r37[0] & 72057594037927935L) | Long.MIN_VALUE;
        r15 = r110 + 1;
        r22 = -862048943;
        r02 = this;
        r132 = r65;
        r93 = r182;
        goto L32
    L36:
        r182 = r93;
        r37[r24] = ((r25 & 127) << r72) | (r192 & (~(255 << r72)));
        if (r142 != (-1)) goto L39;
        int r133 = AbstractC1588F.b(r37, r65 + 1, r54);
    L40:
        r83[r133] = r83[r28];
        r83[r28] = r83[r65];
        r83[r65] = r83[r133];
        r182[r133] = r182[r28];
        r182[r28] = r182[r65];
        r182[r65] = r182[r133];
        r110 = r65 - 1;
        r65 = r133;
        goto L41
    L39:
        r133 = r142;
        goto L40
    L28:
        r15 = r15 + 1;
        goto L22
    L25:
        int r362 = r15;
        r15 = r15 + 1;
        r132 = r362;
        goto L22
    L42:
        r13 = r02;
        r19 = 0;
        r13.f15046f = AbstractC1588F.c(r13.f15044d) - r13.f15045e;
    L53:
        r35 = r13.b(r42);
        goto L54
    L43:
        r13 = r02;
    L44:
        r19 = 0;
        int r06 = AbstractC1588F.d(r13.f15044d);
        long[] r26 = r13.f15041a;
        int[] r310 = r13.f15042b;
        int[] r55 = r13.f15043c;
        int r66 = r13.f15044d;
        r13.f(r06);
        long[] r07 = r13.f15041a;
        int[] r73 = r13.f15042b;
        int[] r84 = r13.f15043c;
        int r94 = r13.f15044d;
        int r104 = 0;
    L47:
        if (r104 >= r66) goto L53;
        if (((r26[r104 >> 3] >> ((r104 & 7) << 3)) & r113) >= 128) goto L51;
        int r143 = r310[r104];
        int r162 = r143 * (-862048943);
        int r163 = r162 ^ (r162 << 16);
        int r134 = r13.b(r163 >>> 7);
        int r152 = r134 >> 3;
        int r183 = (r134 & 7) << 3;
        long[] r253 = r26;
        int[] r262 = r310;
        long r29 = (r07[r152] & (~(255 << r183))) | ((r163 & 127) << r183);
        r07[r152] = r29;
        r07[(((r134 - 7) & r94) + (r94 & 7)) >> 3] = r29;
        r73[r134] = r143;
        r84[r134] = r55[r104];
    L52:
        r104 = r104 + 1;
        r26 = r253;
        r310 = r262;
        r113 = 255;
        goto L47
    L51:
        r253 = r26;
        r262 = r310;
        goto L52
    L45:
        r13 = r02;
        r21 = r92;
        goto L44
    }

    public final int hashCode() {
        int[] r12 = this.f15042b;
        int[] r22 = this.f15043c;
        long[] r32 = this.f15041a;
        int r42 = r32.length - 2;
        int r52 = 0;
        if (r42 < 0) goto L18;
        int r6 = 0;
        int r7 = 0;
    L5:
        long r8 = r32[r6];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r10 = 8 - ((~(r6 - r42)) >>> 31);
        int r122 = 0;
    L8:
        if (r122 >= r10) goto L13;
        if ((255 & r8) >= 128) goto L12;
        int r13 = (r6 << 3) + r122;
        r7 = r7 + (r22[r13] ^ r12[r13]);
    L12:
        r8 = r8 >> 8;
        r122 = r122 + 1;
        goto L8
    L13:
        if (r10 == 8) goto L14;
        return r7;
    L14:
        if (r6 == r42) goto L16;
        r6 = r6 + 1;
        goto L5
    L16:
        r52 = r7;
    L18:
        return r52;
    }

    public final String toString() {
        if (this.f15045e != 0) goto L6;
        return "{}";
    L6:
        StringBuilder r12 = new StringBuilder("{");
        int[] r22 = this.f15042b;
        int[] r32 = this.f15043c;
        long[] r42 = this.f15041a;
        int r52 = r42.length - 2;
        if (r52 < 0) goto L22;
        int r7 = 0;
        int r8 = 0;
    L9:
        long r9 = r42[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L20;
        int r11 = 8 - ((~(r7 - r52)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L19;
        if ((255 & r9) >= 128) goto L18;
        int r14 = (r7 << 3) + r13;
        int r15 = r22[r14];
        int r142 = r32[r14];
        r12.append(r15);
        r12.append("=");
        r12.append(r142);
        r8 = r8 + 1;
        if (r8 >= this.f15045e) goto L18;
        r12.append(", ");
    L18:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L12
    L19:
        if (r11 != 8) goto L22;
    L20:
        if (r7 == r52) goto L22;
        r7 = r7 + 1;
    L22:
        r12.append('}');
        String r16 = r12.toString();
        kotlin.jvm.internal.l.f(r16, "s.append('}').toString()");
        return r16;
    }
}
