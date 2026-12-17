package r;

import p5.AbstractC1544j;
import s.AbstractC1670a;

/* renamed from: r.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1610s {

    /* renamed from: a, reason: collision with root package name */
    public long[] f15055a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f15056b;

    /* renamed from: c, reason: collision with root package name */
    public int f15057c;

    /* renamed from: d, reason: collision with root package name */
    public int f15058d;

    /* renamed from: e, reason: collision with root package name */
    public int f15059e;

    public C1610s(int r22) {
        this.f15055a = AbstractC1588F.f15003a;
        this.f15056b = AbstractC1602k.f15032a;
        if (r22 < 0) goto L6;
        e(AbstractC1588F.f(r22));
        return;
    L6:
        AbstractC1670a.c("Capacity must be a positive value.");
        throw null;
    }

    public final boolean a(int r38) {
        int r12 = r38;
        int r22 = this.f15058d;
        int r42 = r12 * (-862048943);
        int r43 = r42 ^ (r42 << 16);
        int r52 = r43 >>> 7;
        int r44 = r43 & 127;
        int r6 = this.f15057c;
        int r7 = r52 & r6;
        int r9 = 0;
    L3:
        long[] r10 = this.f15055a;
        int r11 = r7 >> 3;
        int r122 = (r7 & 7) << 3;
        int r15 = 1;
        int r17 = r9;
        long r8 = (((-r122) >> 63) & (r10[r11 + 1] << (64 - r122))) | (r10[r11] >>> r122);
        long r102 = r44;
        int r20 = r44;
        long r32 = r8 ^ (r102 * 72340172838076673L);
        long r33 = ((~r32) & (r32 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r33 == 0) goto L11;
        int r18 = (r7 + (Long.numberOfTrailingZeros(r33) >> 3)) & r6;
        if (this.f15056b[r18] == r12) goto L8;
        r33 = r33 & (r33 - 1);
        goto L5
    L8:
        int r172 = r22;
        boolean r23 = true;
    L60:
        this.f15056b[r18] = r38;
        if (this.f15058d != r172) goto L81;
        return false;
    L81:
        return r23;
    L11:
        if (((((~r8) << 6) & r8) & (-9187201950435737472L)) != 0) goto L12;
        r9 = r17 + 8;
        r7 = (r7 + r9) & r6;
        r22 = r22;
        r44 = r20;
        r12 = r38;
        goto L3
    L12:
        int r34 = d(r52);
        if (this.f15059e == 0) goto L15;
    L16:
        r172 = r22;
        long r342 = r102;
        r18 = r34;
    L55:
        r23 = true;
        this.f15058d++;
        int r13 = this.f15059e;
        long[] r35 = this.f15055a;
        int r45 = r18 >> 3;
        long r53 = r35[r45];
        int r72 = (r18 & 7) << 3;
        if (((r53 >> r72) & 255) != 128) goto L58;
        int r82 = 1;
    L59:
        this.f15059e = r13 - r82;
        int r14 = this.f15057c;
        long r54 = (r53 & (~(255 << r72))) | (r342 << r72);
        r35[r45] = r54;
        r35[(((r18 - 7) & r14) + (r14 & 7)) >> 3] = r54;
        goto L60
    L58:
        r82 = 0;
        goto L59
    L15:
        if (((this.f15055a[r34 >> 3] >> ((r34 & 7) << 3)) & 255) == 254) goto L16;
        int r36 = this.f15057c;
        if (r36 <= 8) goto L45;
        int r92 = r52;
        if (Long.compare((this.f15058d * 32) ^ Long.MIN_VALUE, (r36 * 25) ^ Long.MIN_VALUE) > 0) goto L43;
        long[] r37 = this.f15055a;
        int r46 = this.f15057c;
        int[] r55 = this.f15056b;
        AbstractC1588F.a(r37, r46);
        int r73 = 0;
        int r83 = -1;
    L22:
        if (r73 == r46) goto L41;
        int r173 = r73 >> 3;
        int r28 = (r73 & 7) << 3;
        long r26 = (r37[r173] >> r28) & 255;
        if (r26 == 128) goto L25;
        if (r26 != 254) goto L28;
        int r262 = r55[r73] * (-862048943);
        int r21 = r262 ^ (r262 << 16);
        int r142 = r21 >>> 7;
        int r27 = d(r142);
        int r143 = r142 & r46;
        if ((((r27 - r143) & r46) / 8) != (((r73 - r143) & r46) / 8)) goto L33;
        long r343 = r102;
        r37[r173] = ((r21 & 127) << r28) | (r37[r173] & (~(255 << r28)));
        r37[r37.length - r15] = (r37[0] & 72057594037927935L) | Long.MIN_VALUE;
        r73 = r73 + 1;
        r22 = r22;
    L32:
        r102 = r343;
        goto L22
    L33:
        int r144 = r22;
        r343 = r102;
        int r16 = r27 >> 3;
        long r103 = r37[r16];
        int r24 = (r27 & 7) << 3;
        if (((r103 >> r24) & 255) != 128) goto L36;
        int r29 = r92;
        r37[r16] = ((r21 & 127) << r24) | (r103 & (~(255 << r24)));
        r37[r173] = (r37[r173] & (~(255 << r28))) | (128 << r28);
        r55[r27] = r55[r73];
        r55[r73] = 0;
        int[] r93 = r55;
        int r174 = r144;
        r83 = r73;
    L40:
        r37[r37.length - 1] = (r37[0] & 72057594037927935L) | Long.MIN_VALUE;
        r73 = r73 + 1;
        r15 = 1;
        r55 = r93;
        r22 = r174;
        r92 = r29;
        goto L32
    L36:
        r29 = r92;
        r93 = r55;
        r174 = r144;
        r37[r16] = ((~(255 << r24)) & r103) | ((r21 & 127) << r24);
        if (r83 != (-1)) goto L39;
        r83 = AbstractC1588F.b(r37, r73 + 1, r46);
    L39:
        r93[r83] = r93[r27];
        r93[r27] = r93[r73];
        r93[r73] = r93[r83];
        r73 = r73 - 1;
        goto L40
    L28:
        r73 = r73 + 1;
        goto L22
    L25:
        r83 = r73;
        r73 = r73 + 1;
        goto L22
    L41:
        r172 = r22;
        int r292 = r92;
        r342 = r102;
        this.f15059e = AbstractC1588F.c(this.f15057c) - this.f15058d;
    L53:
        r18 = d(r292);
        goto L55
    L43:
        r172 = r22;
        r292 = r92;
    L44:
        r342 = r102;
        int r19 = AbstractC1588F.d(this.f15057c);
        long[] r25 = this.f15055a;
        int[] r39 = this.f15056b;
        int r47 = this.f15057c;
        e(r19);
        long[] r110 = this.f15055a;
        int[] r56 = this.f15056b;
        int r62 = this.f15057c;
        int r74 = 0;
    L47:
        if (r74 >= r47) goto L53;
        if (((r25[r74 >> 3] >> ((r74 & 7) << 3)) & 255) >= 128) goto L51;
        int r84 = r39[r74];
        int r112 = r84 * (-862048943);
        int r113 = r112 ^ (r112 << 16);
        int r145 = d(r113 >>> 7);
        long r94 = r113 & 127;
        int r114 = r145 >> 3;
        int r152 = (r145 & 7) << 3;
        long[] r202 = r25;
        int[] r242 = r39;
        long r210 = (r110[r114] & (~(255 << r152))) | (r94 << r152);
        r110[r114] = r210;
        r110[(((r145 - 7) & r62) + (r62 & 7)) >> 3] = r210;
        r56[r145] = r84;
    L52:
        r74 = r74 + 1;
        r25 = r202;
        r39 = r242;
        goto L47
    L51:
        r202 = r25;
        r242 = r39;
        goto L52
    L45:
        r172 = r22;
        r292 = r52;
        goto L44
    }

    public final void b() {
        this.f15058d = 0;
        long[] r02 = this.f15055a;
        if (r02 == AbstractC1588F.f15003a) goto L5;
        AbstractC1544j.d0(r02);
        long[] r03 = this.f15055a;
        int r12 = this.f15057c;
        int r22 = r12 >> 3;
        long r52 = 255 << ((r12 & 7) << 3);
        r03[r22] = (r03[r22] & (~r52)) | r52;
    L5:
        this.f15059e = AbstractC1588F.c(this.f15057c) - this.f15058d;
    }

    public final boolean c(int r18) {
        int r22 = (-862048943) * r18;
        int r23 = r22 ^ (r22 << 16);
        int r32 = r23 & 127;
        int r42 = this.f15057c;
        int r24 = (r23 >>> 7) & r42;
        int r6 = 0;
    L3:
        long[] r7 = this.f15055a;
        int r8 = r24 >> 3;
        int r9 = (r24 & 7) << 3;
        long r72 = ((r7[r8 + 1] << (64 - r9)) & ((-r9) >> 63)) | (r7[r8] >>> r9);
        long r92 = (r32 * 72340172838076673L) ^ r72;
        long r93 = ((~r92) & (r92 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r93 == 0) goto L11;
        int r11 = ((Long.numberOfTrailingZeros(r93) >> 3) + r24) & r42;
        if (this.f15056b[r11] == r18) goto L13;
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

    public final int d(int r10) {
        int r02 = this.f15057c;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f15055a;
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

    public final void e(int r10) {
        if (r10 <= 0) goto L4;
        int r102 = Math.max(7, AbstractC1588F.e(r10));
    L5:
        this.f15057c = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f15055a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15059e = AbstractC1588F.c(this.f15057c) - this.f15058d;
        this.f15056b = new int[r102];
        return;
    L8:
        r02 = new long[((r102 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
        goto L9
    L4:
        r102 = 0;
        goto L5
    }

    public final boolean equals(Object r18) {
        if (r18 != this) goto L6;
        return true;
    L6:
        if ((r18 instanceof C1610s) == true) goto L8;
        return false;
    L8:
        C1610s r12 = (C1610s) r18;
        if (r12.f15058d == this.f15058d) goto L11;
        return false;
    L11:
        int[] r32 = this.f15056b;
        long[] r52 = this.f15055a;
        int r6 = r52.length - 2;
        if (r6 < 0) goto L27;
        int r7 = 0;
    L14:
        long r8 = r52[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L25;
        int r10 = 8 - ((~(r7 - r6)) >>> 31);
        int r122 = 0;
    L17:
        if (r122 >= r10) goto L24;
        if ((255 & r8) >= 128) goto L23;
        if (r12.c(r32[(r7 << 3) + r122]) == true) goto L23;
        return false;
    L23:
        r8 = r8 >> 8;
        r122 = r122 + 1;
        goto L17
    L24:
        if (r10 != 8) goto L27;
    L25:
        if (r7 == r6) goto L27;
        r7 = r7 + 1;
    L27:
        return true;
    }

    public final void f(int r9) {
        this.f15058d--;
        long[] r02 = this.f15055a;
        int r12 = this.f15057c;
        int r22 = r9 >> 3;
        int r32 = (r9 & 7) << 3;
        long r33 = (r02[r22] & (~(255 << r32))) | (254 << r32);
        r02[r22] = r33;
        r02[(((r9 - 7) & r12) + (r12 & 7)) >> 3] = r33;
    }

    public final int hashCode() {
        int[] r02 = this.f15056b;
        long[] r12 = this.f15055a;
        int r22 = r12.length - 2;
        int r32 = 0;
        if (r22 < 0) goto L18;
        int r42 = 0;
        int r52 = 0;
    L5:
        long r6 = r12[r42];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r8 = 8 - ((~(r42 - r22)) >>> 31);
        int r10 = 0;
    L8:
        if (r10 >= r8) goto L13;
        if ((255 & r6) >= 128) goto L12;
        r52 = r52 + r02[(r42 << 3) + r10];
    L12:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L8
    L13:
        if (r8 == 8) goto L14;
        return r52;
    L14:
        if (r42 == r22) goto L16;
        r42 = r42 + 1;
        goto L5
    L16:
        r32 = r52;
    L18:
        return r32;
    }

    public final String toString() {
        StringBuilder r12 = new StringBuilder();
        r12.append("[");
        int[] r22 = this.f15056b;
        long[] r32 = this.f15055a;
        int r42 = r32.length - 2;
        if (r42 < 0) goto L21;
        int r6 = 0;
        int r7 = 0;
    L5:
        long r8 = r32[r6];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L19;
        int r10 = 8 - ((~(r6 - r42)) >>> 31);
        int r122 = 0;
    L8:
        if (r122 >= r10) goto L18;
        if ((255 & r8) >= 128) goto L17;
        int r13 = r22[(r6 << 3) + r122];
        if (r7 == (-1)) goto L13;
        if (r7 == 0) goto L16;
        r12.append(", ");
    L16:
        r12.append(r13);
        r7 = r7 + 1;
        goto L17
    L13:
        r12.append("...");
    L22:
        String r14 = r12.toString();
        kotlin.jvm.internal.l.f(r14, "StringBuilder().apply(builderAction).toString()");
        return r14;
    L17:
        r8 = r8 >> 8;
        r122 = r122 + 1;
        goto L8
    L18:
        if (r10 != 8) goto L21;
    L19:
        if (r6 == r42) goto L21;
        r6 = r6 + 1;
    L21:
        r12.append("]");
        goto L22
    }

    public /* synthetic */ C1610s() {
        this(6);
    }
}
