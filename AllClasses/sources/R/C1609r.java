package r;

import p5.AbstractC1544j;
import s.AbstractC1670a;

/* renamed from: r.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1609r {

    /* renamed from: a, reason: collision with root package name */
    public long[] f15049a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f15050b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f15051c;

    /* renamed from: d, reason: collision with root package name */
    public int f15052d;

    /* renamed from: e, reason: collision with root package name */
    public int f15053e;

    /* renamed from: f, reason: collision with root package name */
    public int f15054f;

    public C1609r(int r22) {
        this.f15049a = AbstractC1588F.f15003a;
        this.f15050b = AbstractC1602k.f15032a;
        this.f15051c = AbstractC1670a.f15422c;
        if (r22 < 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L9;
        g(AbstractC1588F.f(r22));
        return;
    L9:
        AbstractC1670a.c("Capacity must be a positive value.");
        throw null;
    L5:
        r02 = false;
        goto L6
    }

    public final void a() {
        this.f15053e = 0;
        long[] r12 = this.f15049a;
        if (r12 == AbstractC1588F.f15003a) goto L5;
        AbstractC1544j.d0(r12);
        long[] r13 = this.f15049a;
        int r22 = this.f15052d;
        int r32 = r22 >> 3;
        long r6 = 255 << ((r22 & 7) << 3);
        r13[r32] = (r13[r32] & (~r6)) | r6;
    L5:
        AbstractC1544j.c0(this.f15051c, 0, this.f15052d);
        this.f15054f = AbstractC1588F.c(this.f15052d) - this.f15053e;
    }

    public final boolean b(int r18) {
        int r22 = (-862048943) * r18;
        int r23 = r22 ^ (r22 << 16);
        int r32 = r23 & 127;
        int r42 = this.f15052d;
        int r24 = (r23 >>> 7) & r42;
        int r6 = 0;
    L3:
        long[] r7 = this.f15049a;
        int r8 = r24 >> 3;
        int r9 = (r24 & 7) << 3;
        long r72 = ((r7[r8 + 1] << (64 - r9)) & ((-r9) >> 63)) | (r7[r8] >>> r9);
        long r92 = (r32 * 72340172838076673L) ^ r72;
        long r93 = ((~r92) & (r92 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r93 == 0) goto L11;
        int r11 = ((Long.numberOfTrailingZeros(r93) >> 3) + r24) & r42;
        if (this.f15050b[r11] == r18) goto L13;
        r93 = r93 & (r93 - 1);
    L13:
        if (r11 >= 0) goto L15;
        return false;
    L15:
        return true;
    L11:
        if (((r72 & ((~r72) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r6 = r6 + 8;
        r24 = (r24 + r6) & r42;
        goto L3
    L12:
        r11 = -1;
        goto L13
    }

    public final boolean c(int r18) {
        int r22 = (-862048943) * r18;
        int r23 = r22 ^ (r22 << 16);
        int r32 = r23 & 127;
        int r42 = this.f15052d;
        int r24 = (r23 >>> 7) & r42;
        int r6 = 0;
    L3:
        long[] r7 = this.f15049a;
        int r8 = r24 >> 3;
        int r9 = (r24 & 7) << 3;
        long r72 = ((r7[r8 + 1] << (64 - r9)) & ((-r9) >> 63)) | (r7[r8] >>> r9);
        long r92 = (r32 * 72340172838076673L) ^ r72;
        long r93 = ((~r92) & (r92 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r93 == 0) goto L11;
        int r11 = ((Long.numberOfTrailingZeros(r93) >> 3) + r24) & r42;
        if (this.f15050b[r11] == r18) goto L13;
        r93 = r93 & (r93 - 1);
    L13:
        if (r11 >= 0) goto L15;
        return false;
    L15:
        return true;
    L11:
        if (((r72 & ((~r72) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r6 = r6 + 8;
        r24 = (r24 + r6) & r42;
        goto L3
    L12:
        r11 = -1;
        goto L13
    }

    public final int d(int r36) {
        int r22 = -862048943;
        int r32 = r36 * (-862048943);
        int r33 = r32 ^ (r32 << 16);
        int r42 = r33 >>> 7;
        int r34 = r33 & 127;
        int r52 = this.f15052d;
        int r6 = r42 & r52;
        int r8 = 0;
    L3:
        long[] r9 = this.f15049a;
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
        if (this.f15050b[r17] == r36) goto L8;
        r112 = r112 & (r112 - 1);
        goto L5
    L8:
        return r17;
    L11:
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r8 = r16 + 8;
        r6 = (r6 + r8) & r52;
        r42 = r42;
        r22 = r22;
        goto L3
    L12:
        int r12 = e(r42);
        long r53 = 128;
        long r113 = 255;
        if (this.f15054f == 0) goto L15;
    L16:
        long r21 = r92;
    L55:
        int r35 = 1;
        this.f15053e++;
        int r23 = this.f15054f;
        long[] r43 = this.f15049a;
        int r54 = r12 >> 3;
        long r62 = r43[r54];
        int r82 = (r12 & 7) << 3;
        if (((r62 >> r82) & 255) == 128) goto L59;
        r35 = 0;
    L59:
        this.f15054f = r23 - r35;
        int r24 = this.f15052d;
        long r63 = (r62 & (~(255 << r82))) | (r21 << r82);
        r43[r54] = r63;
        r43[(((r12 - 7) & r24) + (r24 & 7)) >> 3] = r63;
        return r12;
    L15:
        if (((this.f15049a[r12 >> 3] >> ((r12 & 7) << 3)) & 255) == 254) goto L16;
        int r13 = this.f15052d;
        if (r13 <= 8) goto L46;
        r21 = r92;
        if (Long.compare((this.f15053e * 32) ^ Long.MIN_VALUE, (r13 * 25) ^ Long.MIN_VALUE) > 0) goto L44;
        long[] r15 = this.f15049a;
        int r37 = this.f15052d;
        int[] r83 = this.f15050b;
        Object[] r93 = this.f15051c;
        AbstractC1588F.a(r15, r37);
        int r152 = -1;
        int r142 = 0;
    L22:
        if (r142 == r37) goto L42;
        int r18 = r142 >> 3;
        int r27 = (r142 & 7) << 3;
        long r25 = (r15[r18] >> r27) & 255;
        if (r25 == r53) goto L25;
        if (r25 != 254) goto L28;
        int r132 = r83[r142] * r22;
        int r252 = r132 ^ (r132 << 16);
        int r133 = r252 >>> 7;
        int r26 = e(r133);
        int r134 = r133 & r37;
        if ((((r26 - r134) & r37) / 8) != (((r142 - r134) & r37) / 8)) goto L33;
        r15[r18] = (r15[r18] & (~(255 << r27))) | ((r252 & 127) << r27);
        r15[r15.length - 1] = (r15[0] & 72057594037927935L) | Long.MIN_VALUE;
        r142 = r142 + 1;
        r83 = r83;
    L32:
        r22 = -862048943;
        r53 = 128;
        goto L22
    L33:
        int[] r28 = r83;
        int r55 = r152;
        int r29 = r26 >> 3;
        long r64 = r15[r29];
        int r84 = (r26 & 7) << 3;
        if (((r64 >> r84) & 255) != 128) goto L36;
        int r19 = r142;
        int r332 = r42;
        r15[r29] = ((~(255 << r84)) & r64) | ((r252 & 127) << r84);
        r15[r18] = (r15[r18] & (~(255 << r27))) | (128 << r27);
        r28[r26] = r28[r19];
        r28[r19] = 0;
        r93[r26] = r93[r19];
        r93[r19] = null;
        int r210 = r37;
        int r143 = r19;
    L41:
        r15[r15.length - 1] = (r15[0] & 72057594037927935L) | Long.MIN_VALUE;
        r142 = r143 + 1;
        r37 = r210;
        r152 = r19;
        r83 = r28;
        r42 = r332;
        goto L32
    L36:
        r332 = r42;
        int r192 = r142;
        int r182 = r37;
        r15[r29] = ((~(255 << r84)) & r64) | ((r252 & 127) << r84);
        if (r55 != (-1)) goto L39;
        r210 = r182;
        int r38 = AbstractC1588F.b(r15, r192 + 1, r210);
    L40:
        r28[r38] = r28[r26];
        r28[r26] = r28[r192];
        r28[r192] = r28[r38];
        r93[r38] = r93[r26];
        r93[r26] = r93[r192];
        r93[r192] = r93[r38];
        r143 = r192 - 1;
        r19 = r38;
        goto L41
    L39:
        r210 = r182;
        r38 = r55;
        goto L40
    L28:
        r142 = r142 + 1;
        goto L22
    L25:
        r152 = r142;
        r142 = r142 + 1;
        goto L22
    L42:
        int r333 = r42;
        this.f15054f = AbstractC1588F.c(this.f15052d) - this.f15053e;
    L54:
        r12 = e(r333);
        goto L55
    L44:
        r333 = r42;
    L47:
        int r110 = AbstractC1588F.d(this.f15052d);
        long[] r211 = this.f15049a;
        int[] r39 = this.f15050b;
        Object[] r44 = this.f15051c;
        int r56 = this.f15052d;
        g(r110);
        long[] r111 = this.f15049a;
        int[] r65 = this.f15050b;
        Object[] r85 = this.f15051c;
        int r94 = this.f15052d;
        int r102 = 0;
    L48:
        if (r102 >= r56) goto L54;
        if (((r211[r102 >> 3] >> ((r102 & 7) << 3)) & r113) >= 128) goto L52;
        int r144 = r39[r102];
        int r162 = r144 * (-862048943);
        int r163 = r162 ^ (r162 << 16);
        int r72 = e(r163 >>> 7);
        int r135 = r72 >> 3;
        int r183 = (r72 & 7) << 3;
        long[] r253 = r211;
        int[] r262 = r39;
        long r212 = (r111[r135] & (~(255 << r183))) | ((r163 & 127) << r183);
        r111[r135] = r212;
        r111[(((r72 - 7) & r94) + (r94 & 7)) >> 3] = r212;
        r65[r72] = r144;
        r85[r72] = r44[r102];
    L53:
        r102 = r102 + 1;
        r211 = r253;
        r39 = r262;
        r113 = 255;
        goto L48
    L52:
        r253 = r211;
        r262 = r39;
        goto L53
    L46:
        r333 = r42;
        r21 = r92;
        goto L47
    }

    public final int e(int r10) {
        int r02 = this.f15052d;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f15049a;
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

    public final boolean equals(Object r19) {
        if (r19 != this) goto L6;
        return true;
    L6:
        if ((r19 instanceof C1609r) == true) goto L8;
        return false;
    L8:
        C1609r r12 = (C1609r) r19;
        if (r12.f15053e == this.f15053e) goto L11;
        return false;
    L11:
        int[] r32 = this.f15050b;
        Object[] r52 = this.f15051c;
        long[] r6 = this.f15049a;
        int r7 = r6.length - 2;
        if (r7 < 0) goto L34;
        int r8 = 0;
    L14:
        long r9 = r6[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L32;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
        int r13 = 0;
    L17:
        if (r13 >= r11) goto L31;
        if ((255 & r9) >= 128) goto L30;
        int r14 = (r8 << 3) + r13;
        int r15 = r32[r14];
        Object r142 = r52[r14];
        if (r142 != null) goto L28;
        if (r12.f(r15) != null) goto L26;
        if (r12.c(r15) == true) goto L30;
    L26:
        return false;
    L28:
        if (r142.equals(r12.f(r15)) == true) goto L30;
        return false;
    L30:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L17
    L31:
        if (r11 != 8) goto L34;
    L32:
        if (r8 == r7) goto L34;
        r8 = r8 + 1;
    L34:
        return true;
    }

    public final Object f(int r14) {
        int r02 = (-862048943) * r14;
        int r03 = r02 ^ (r02 << 16);
        int r12 = r03 & 127;
        int r22 = this.f15052d;
        int r04 = (r03 >>> 7) & r22;
        int r32 = 0;
    L3:
        long[] r42 = this.f15049a;
        int r52 = r04 >> 3;
        int r6 = (r04 & 7) << 3;
        long r43 = ((r42[r52 + 1] << (64 - r6)) & ((-r6) >> 63)) | (r42[r52] >>> r6);
        long r62 = (r12 * 72340172838076673L) ^ r43;
        long r63 = ((~r62) & (r62 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r63 == 0) goto L11;
        int r10 = ((Long.numberOfTrailingZeros(r63) >> 3) + r04) & r22;
        if (this.f15050b[r10] == r14) goto L13;
        r63 = r63 & (r63 - 1);
    L13:
        if (r10 >= 0) goto L21;
        return null;
    L21:
        return this.f15051c[r10];
    L11:
        if (((r43 & ((~r43) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r32 = r32 + 8;
        r04 = (r04 + r32) & r22;
        goto L3
    L12:
        r10 = -1;
        goto L13
    }

    public final void g(int r10) {
        if (r10 <= 0) goto L4;
        int r102 = Math.max(7, AbstractC1588F.e(r10));
    L5:
        this.f15052d = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f15049a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15054f = AbstractC1588F.c(this.f15052d) - this.f15053e;
        this.f15050b = new int[r102];
        this.f15051c = new Object[r102];
        return;
    L8:
        r02 = new long[((r102 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
        goto L9
    L4:
        r102 = 0;
        goto L5
    }

    public final Object h(int r14) {
        int r02 = (-862048943) * r14;
        int r03 = r02 ^ (r02 << 16);
        int r12 = r03 & 127;
        int r22 = this.f15052d;
        int r04 = (r03 >>> 7) & r22;
        int r32 = 0;
    L3:
        long[] r42 = this.f15049a;
        int r52 = r04 >> 3;
        int r6 = (r04 & 7) << 3;
        long r43 = ((r42[r52 + 1] << (64 - r6)) & ((-r6) >> 63)) | (r42[r52] >>> r6);
        long r62 = (r12 * 72340172838076673L) ^ r43;
        long r63 = ((~r62) & (r62 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r63 == 0) goto L11;
        int r10 = ((Long.numberOfTrailingZeros(r63) >> 3) + r04) & r22;
        if (this.f15050b[r10] == r14) goto L14;
        r63 = r63 & (r63 - 1);
    L14:
        if (r10 < 0) goto L17;
        this.f15053e--;
        long[] r05 = this.f15049a;
        int r13 = this.f15052d;
        int r23 = r10 >> 3;
        int r33 = (r10 & 7) << 3;
        long r34 = (r05[r23] & (~(255 << r33))) | (254 << r33);
        r05[r23] = r34;
        r05[(((r10 - 7) & r13) + (r13 & 7)) >> 3] = r34;
        Object[] r06 = this.f15051c;
        Object r15 = r06[r10];
        r06[r10] = null;
        return r15;
    L17:
        return null;
    L11:
        if (((r43 & ((~r43) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r32 = r32 + 8;
        r04 = (r04 + r32) & r22;
        goto L3
    L12:
        r10 = -1;
        goto L14
    }

    public final int hashCode() {
        int[] r12 = this.f15050b;
        Object[] r22 = this.f15051c;
        long[] r32 = this.f15049a;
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
        int r14 = r12[r13];
        Object r132 = r22[r13];
        if (r132 == null) goto L14;
        int r133 = r132.hashCode();
    L15:
        r7 = r7 + (r133 ^ r14);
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

    public final void i(int r32, Object r42) {
        int r02 = d(r32);
        this.f15050b[r02] = r32;
        this.f15051c[r02] = r42;
    }

    public final String toString() {
        if (this.f15053e != 0) goto L6;
        return "{}";
    L6:
        StringBuilder r12 = new StringBuilder("{");
        int[] r22 = this.f15050b;
        Object[] r32 = this.f15051c;
        long[] r42 = this.f15049a;
        int r52 = r42.length - 2;
        if (r52 < 0) goto L25;
        int r7 = 0;
        int r8 = 0;
    L9:
        long r9 = r42[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
        int r11 = 8 - ((~(r7 - r52)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L22;
        if ((255 & r9) >= 128) goto L21;
        int r14 = (r7 << 3) + r13;
        int r15 = r22[r14];
        Object r142 = r32[r14];
        r12.append(r15);
        r12.append("=");
        if (r142 != this) goto L18;
        r142 = "(this)";
    L18:
        r12.append(r142);
        r8 = r8 + 1;
        if (r8 >= this.f15053e) goto L21;
        r12.append(", ");
    L21:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L12
    L22:
        if (r11 != 8) goto L25;
    L23:
        if (r7 == r52) goto L25;
        r7 = r7 + 1;
    L25:
        r12.append('}');
        String r16 = r12.toString();
        kotlin.jvm.internal.l.f(r16, "s.append('}').toString()");
        return r16;
    }

    public /* synthetic */ C1609r() {
        this(6);
    }
}
