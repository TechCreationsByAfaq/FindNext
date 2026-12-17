package r;

import S.M0;
import p5.AbstractC1544j;
import s.AbstractC1670a;

/* renamed from: r.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1585C {

    /* renamed from: a, reason: collision with root package name */
    public long[] f14996a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f14997b;

    /* renamed from: c, reason: collision with root package name */
    public int f14998c;

    /* renamed from: d, reason: collision with root package name */
    public int f14999d;

    /* renamed from: e, reason: collision with root package name */
    public int f15000e;

    public C1585C(int r22) {
        this.f14996a = AbstractC1588F.f15003a;
        this.f14997b = AbstractC1670a.f15422c;
        if (r22 < 0) goto L6;
        f(AbstractC1588F.f(r22));
        return;
    L6:
        AbstractC1670a.c("Capacity must be a positive value.");
        throw null;
    }

    public final boolean a(Object r42) {
        int r02 = this.f14999d;
        int r12 = d(r42);
        this.f14997b[r12] = r42;
        if (this.f14999d == r02) goto L5;
        return true;
    L5:
        return false;
    }

    public final void b() {
        this.f14999d = 0;
        long[] r12 = this.f14996a;
        if (r12 == AbstractC1588F.f15003a) goto L5;
        AbstractC1544j.d0(r12);
        long[] r13 = this.f14996a;
        int r22 = this.f14998c;
        int r32 = r22 >> 3;
        long r6 = 255 << ((r22 & 7) << 3);
        r13[r32] = (r13[r32] & (~r6)) | r6;
    L5:
        AbstractC1544j.c0(this.f14997b, 0, this.f14998c);
        this.f15000e = AbstractC1588F.c(this.f14998c) - this.f14999d;
    }

    public final boolean c(Object r18) {
        if (r18 == null) goto L5;
        int r32 = r18.hashCode();
    L6:
        int r33 = r32 * (-862048943);
        int r34 = r33 ^ (r33 << 16);
        int r42 = r34 & 127;
        int r52 = this.f14998c;
        int r35 = (r34 >>> 7) & r52;
        int r6 = 0;
    L7:
        long[] r7 = this.f14996a;
        int r8 = r35 >> 3;
        int r9 = (r35 & 7) << 3;
        long r72 = ((r7[r8 + 1] << (64 - r9)) & ((-r9) >> 63)) | (r7[r8] >>> r9);
        long r92 = (r42 * 72340172838076673L) ^ r72;
        long r93 = ((~r92) & (r92 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r93 == 0) goto L15;
        int r11 = ((Long.numberOfTrailingZeros(r93) >> 3) + r35) & r52;
        if (kotlin.jvm.internal.l.c(this.f14997b[r11], r18) == true) goto L17;
        r93 = r93 & (r93 - 1);
    L17:
        if (r11 >= 0) goto L19;
        return false;
    L19:
        return true;
    L15:
        if (((r72 & ((~r72) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r6 = r6 + 8;
        r35 = (r35 + r6) & r52;
        goto L7
    L16:
        r11 = -1;
        goto L17
    L5:
        r32 = 0;
        goto L6
    }

    public final int d(Object r37) {
        if (r37 == null) goto L5;
        int r32 = r37.hashCode();
    L6:
        int r42 = -862048943;
        int r33 = r32 * (-862048943);
        int r34 = r33 ^ (r33 << 16);
        int r52 = r34 >>> 7;
        int r35 = r34 & 127;
        int r6 = this.f14998c;
        int r7 = r52 & r6;
        int r8 = 0;
    L7:
        long[] r9 = this.f14996a;
        int r10 = r7 >> 3;
        int r11 = (r7 & 7) << 3;
        long r92 = ((r9[r10 + 1] << (64 - r11)) & ((-r11) >> 63)) | (r9[r10] >>> r11);
        long r112 = r35;
        int r19 = r35;
        long r22 = r92 ^ (r112 * 72340172838076673L);
        long r23 = ((~r22) & (r22 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r23 == 0) goto L14;
        int r17 = (r7 + (Long.numberOfTrailingZeros(r23) >> 3)) & r6;
        if (kotlin.jvm.internal.l.c(this.f14997b[r17], r37) == true) goto L12;
        r23 = r23 & (r23 - 1);
        goto L9
    L12:
        return r17;
    L14:
        int r36 = 8;
        if (((((~r92) << 6) & r92) & (-9187201950435737472L)) != 0) goto L16;
        r8 = r8 + 8;
        r7 = (r7 + r8) & r6;
        r35 = r19;
        r42 = -862048943;
        goto L7
    L16:
        int r12 = e(r52);
        long r62 = 128;
        long r82 = 255;
        if (this.f15000e == 0) goto L19;
    L20:
        long r332 = r112;
        int r20 = 0;
    L62:
        int r38 = 1;
        this.f14999d++;
        int r24 = this.f15000e;
        long[] r43 = this.f14996a;
        int r53 = r12 >> 3;
        long r63 = r43[r53];
        int r83 = (r12 & 7) << 3;
        if (((r63 >> r83) & 255) == 128) goto L66;
        r38 = r20;
    L66:
        this.f15000e = r24 - r38;
        int r25 = this.f14998c;
        long r64 = (r63 & (~(255 << r83))) | (r332 << r83);
        r43[r53] = r64;
        r43[(((r12 - 7) & r25) + (r25 & 7)) >> 3] = r64;
        return r12;
    L19:
        if (((this.f14996a[r12 >> 3] >> ((r12 & 7) << 3)) & 255) == 254) goto L20;
        int r13 = this.f14998c;
        if (r13 > 8) goto L24;
    L50:
        r332 = r112;
        r20 = 0;
        int r14 = AbstractC1588F.d(this.f14998c);
        long[] r26 = this.f14996a;
        Object[] r39 = this.f14997b;
        int r44 = this.f14998c;
        f(r14);
        long[] r15 = this.f14996a;
        Object[] r65 = this.f14997b;
        int r72 = this.f14998c;
        int r102 = 0;
    L51:
        if (r102 >= r44) goto L61;
        if (((r26[r102 >> 3] >> ((r102 & 7) << 3)) & r82) >= 128) goto L60;
        Object r113 = r39[r102];
        if (r113 == null) goto L58;
        int r122 = r113.hashCode();
    L59:
        int r123 = r122 * (-862048943);
        int r124 = r123 ^ (r123 << 16);
        int r142 = e(r124 >>> 7);
        long r84 = r124 & 127;
        int r125 = r142 >> 3;
        int r152 = (r142 & 7) << 3;
        long r85 = (r84 << r152) | (r15[r125] & (~(255 << r152)));
        r15[r125] = r85;
        r15[(((r142 - 7) & r72) + (r72 & 7)) >> 3] = r85;
        r65[r142] = r113;
        goto L60
    L58:
        r122 = 0;
    L60:
        r102 = r102 + 1;
        r82 = 255;
    L61:
        r12 = e(r52);
        goto L62
    L24:
        if (Long.compare((this.f14999d * 32) ^ Long.MIN_VALUE, (r13 * 25) ^ Long.MIN_VALUE) > 0) goto L50;
        long[] r16 = this.f14996a;
        int r27 = this.f14998c;
        Object[] r103 = this.f14997b;
        AbstractC1588F.a(r16, r27);
        int r143 = 0;
        int r153 = -1;
    L26:
        if (r143 == r27) goto L49;
        int r192 = r143 >> 3;
        int r252 = (r143 & 7) << 3;
        long r232 = (r16[r192] >> r252) & 255;
        if (r232 == r62) goto L29;
        if (r232 != 254) goto L32;
        Object r233 = r103[r143];
        if (r233 == null) goto L36;
        int r234 = r233.hashCode();
    L37:
        int r235 = r234 * r42;
        int r45 = (r235 ^ (r235 << 16)) >>> 7;
        int r262 = e(r45);
        int r46 = r45 & r27;
        if ((((r262 - r46) & r27) / 8) != (((r143 - r46) & r27) / r36)) goto L41;
        r16[r192] = ((r23 & 127) << r252) | (r16[r192] & (~(255 << r252)));
        r16[r16.length - 1] = (r16[0] & 72057594037927935L) | Long.MIN_VALUE;
        r143 = r143 + 1;
    L40:
        r36 = 8;
        r42 = -862048943;
        r62 = 128;
        goto L26
    L41:
        int r47 = r153;
        int r310 = r262 >> 3;
        long r66 = r16[r310];
        int r202 = (r262 & 7) << 3;
        if (((r66 >> r202) & 255) != 128) goto L44;
        int r30 = r143;
        long r333 = r112;
        r16[r310] = (r66 & (~(255 << r202))) | ((r23 & 127) << r202);
        r16[r192] = (r16[r192] & (~(255 << r252))) | (128 << r252);
        r103[r262] = r103[r30];
        r103[r30] = null;
        int r144 = r30;
    L48:
        r16[r16.length - 1] = (r16[0] & 72057594037927935L) | Long.MIN_VALUE;
        r143 = r144 + 1;
        r153 = r30;
        r112 = r333;
        goto L40
    L44:
        r333 = r112;
        int r302 = r143;
        r16[r310] = (r66 & (~(255 << r202))) | ((r23 & 127) << r202);
        if (r47 != (-1)) goto L47;
        r47 = AbstractC1588F.b(r16, r302 + 1, r27);
    L47:
        r103[r47] = r103[r262];
        r103[r262] = r103[r302];
        r103[r302] = r103[r47];
        r144 = r302 - 1;
        r30 = r47;
        goto L48
    L36:
        r234 = 0;
        goto L37
    L32:
        r143 = r143 + 1;
        goto L26
    L29:
        r153 = r143;
        r143 = r143 + 1;
        goto L26
    L49:
        r332 = r112;
        r20 = 0;
        this.f15000e = AbstractC1588F.c(this.f14998c) - this.f14999d;
        goto L61
    L5:
        r32 = 0;
        goto L6
    }

    public final int e(int r10) {
        int r02 = this.f14998c;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f14996a;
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

    public final boolean equals(Object r18) {
        if (r18 != this) goto L6;
        return true;
    L6:
        if ((r18 instanceof C1585C) == true) goto L8;
        return false;
    L8:
        C1585C r12 = (C1585C) r18;
        if (r12.f14999d == this.f14999d) goto L11;
        return false;
    L11:
        Object[] r32 = this.f14997b;
        long[] r52 = this.f14996a;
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

    public final void f(int r10) {
        if (r10 <= 0) goto L4;
        int r102 = Math.max(7, AbstractC1588F.e(r10));
    L5:
        this.f14998c = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f14996a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15000e = AbstractC1588F.c(this.f14998c) - this.f14999d;
        this.f14997b = new Object[r102];
        return;
    L8:
        r02 = new long[((r102 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
        goto L9
    L4:
        r102 = 0;
        goto L5
    }

    public final boolean g() {
        if (this.f14999d != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean h() {
        if (this.f14999d == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final int hashCode() {
        Object[] r02 = this.f14997b;
        long[] r12 = this.f14996a;
        int r22 = r12.length - 2;
        int r32 = 0;
        if (r22 < 0) goto L22;
        int r42 = 0;
        int r52 = 0;
    L5:
        long r6 = r12[r42];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L18;
        int r8 = 8 - ((~(r42 - r22)) >>> 31);
        int r10 = 0;
    L8:
        if (r10 >= r8) goto L17;
        if ((255 & r6) >= 128) goto L16;
        Object r11 = r02[(r42 << 3) + r10];
        if (r11 == null) goto L14;
        int r112 = r11.hashCode();
    L15:
        r52 = r52 + r112;
        goto L16
    L14:
        r112 = 0;
    L16:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L8
    L17:
        if (r8 == 8) goto L18;
        return r52;
    L18:
        if (r42 == r22) goto L20;
        r42 = r42 + 1;
        goto L5
    L20:
        r32 = r52;
    L22:
        return r32;
    }

    public final void i(C1585C r14) {
        kotlin.jvm.internal.l.g(r14, "elements");
        Object[] r02 = r14.f14997b;
        long[] r142 = r14.f14996a;
        int r12 = r142.length - 2;
        if (r12 < 0) goto L16;
        int r32 = 0;
    L5:
        long r42 = r142[r32];
        if (((((~r42) << 7) & r42) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r6 = 8 - ((~(r32 - r12)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r42) >= 128) goto L12;
        Object r9 = r02[(r32 << 3) + r8];
        this.f14997b[d(r9)] = r9;
    L12:
        r42 = r42 >> 8;
        r8 = r8 + 1;
        goto L8
    L13:
        if (r6 == 8) goto L14;
        return;
    L14:
        if (r32 == r12) goto L23;
        r32 = r32 + 1;
        goto L5
    L23:
        return;
    }

    public final boolean j(Object r18) {
        boolean r22 = false;
        if (r18 == null) goto L5;
        int r32 = r18.hashCode();
    L6:
        int r33 = r32 * (-862048943);
        int r34 = r33 ^ (r33 << 16);
        int r42 = r34 & 127;
        int r52 = this.f14998c;
        int r35 = (r34 >>> 7) & r52;
        int r6 = 0;
    L7:
        long[] r7 = this.f14996a;
        int r8 = r35 >> 3;
        int r9 = (r35 & 7) << 3;
        long r72 = ((r7[r8 + 1] << (64 - r9)) & ((-r9) >> 63)) | (r7[r8] >>> r9);
        long r92 = (r42 * 72340172838076673L) ^ r72;
        long r93 = ((~r92) & (r92 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r93 == 0) goto L15;
        int r11 = ((Long.numberOfTrailingZeros(r93) >> 3) + r35) & r52;
        if (kotlin.jvm.internal.l.c(this.f14997b[r11], r18) == true) goto L17;
        r93 = r93 & (r93 - 1);
    L17:
        if (r11 < 0) goto L19;
        r22 = true;
    L19:
        if (r22 == false) goto L21;
        k(r11);
    L21:
        return r22;
    L15:
        if (((r72 & ((~r72) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r6 = r6 + 8;
        r35 = (r35 + r6) & r52;
        goto L7
    L16:
        r11 = -1;
        goto L17
    L5:
        r32 = 0;
        goto L6
    }

    public final void k(int r9) {
        this.f14999d--;
        long[] r02 = this.f14996a;
        int r12 = this.f14998c;
        int r22 = r9 >> 3;
        int r32 = (r9 & 7) << 3;
        long r33 = (r02[r22] & (~(255 << r32))) | (254 << r32);
        r02[r22] = r33;
        r02[(((r9 - 7) & r12) + (r12 & 7)) >> 3] = r33;
        this.f14997b[r9] = null;
    }

    public final String toString() {
        M0 r12 = new M0(this, 1);
        StringBuilder r22 = new StringBuilder("[");
        Object[] r32 = this.f14997b;
        long[] r42 = this.f14996a;
        int r52 = r42.length - 2;
        if (r52 < 0) goto L21;
        int r7 = 0;
        int r8 = 0;
    L5:
        long r9 = r42[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L19;
        int r11 = 8 - ((~(r7 - r52)) >>> 31);
        int r13 = 0;
    L8:
        if (r13 >= r11) goto L18;
        if ((255 & r9) >= 128) goto L17;
        Object r14 = r32[(r7 << 3) + r13];
        if (r8 == (-1)) goto L13;
        if (r8 == 0) goto L16;
        r22.append(", ");
    L16:
        r22.append((CharSequence) r12.invoke(r14));
        r8 = r8 + 1;
        goto L17
    L13:
        r22.append("...");
    L22:
        String r15 = r22.toString();
        kotlin.jvm.internal.l.f(r15, "StringBuilder().apply(builderAction).toString()");
        return r15;
    L17:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L8
    L18:
        if (r11 != 8) goto L21;
    L19:
        if (r7 == r52) goto L21;
        r7 = r7 + 1;
    L21:
        r22.append("]");
        goto L22
    }

    public /* synthetic */ C1585C() {
        this(6);
    }
}
