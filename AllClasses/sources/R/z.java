package r;

import p5.AbstractC1544j;
import s.AbstractC1670a;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public long[] f15089a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f15090b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f15091c;

    /* renamed from: d, reason: collision with root package name */
    public int f15092d;

    /* renamed from: e, reason: collision with root package name */
    public int f15093e;

    /* renamed from: f, reason: collision with root package name */
    public int f15094f;

    public z(int r22) {
        this.f15089a = AbstractC1588F.f15003a;
        Object[] r02 = AbstractC1670a.f15422c;
        this.f15090b = r02;
        this.f15091c = r02;
        if (r22 < 0) goto L5;
        boolean r03 = true;
    L6:
        if (r03 == false) goto L9;
        f(AbstractC1588F.f(r22));
        return;
    L9:
        AbstractC1670a.c("Capacity must be a positive value.");
        throw null;
    L5:
        r03 = false;
        goto L6
    }

    public final void a() {
        this.f15093e = 0;
        long[] r12 = this.f15089a;
        if (r12 == AbstractC1588F.f15003a) goto L5;
        AbstractC1544j.d0(r12);
        long[] r13 = this.f15089a;
        int r22 = this.f15092d;
        int r32 = r22 >> 3;
        long r6 = 255 << ((r22 & 7) << 3);
        r13[r32] = (r13[r32] & (~r6)) | r6;
    L5:
        AbstractC1544j.c0(this.f15091c, 0, this.f15092d);
        AbstractC1544j.c0(this.f15090b, 0, this.f15092d);
        this.f15094f = AbstractC1588F.c(this.f15092d) - this.f15093e;
    }

    public final boolean b(Object r18) {
        if (r18 == null) goto L5;
        int r32 = r18.hashCode();
    L6:
        int r33 = r32 * (-862048943);
        int r34 = r33 ^ (r33 << 16);
        int r42 = r34 & 127;
        int r52 = this.f15092d;
        int r35 = (r34 >>> 7) & r52;
        int r6 = 0;
    L7:
        long[] r7 = this.f15089a;
        int r8 = r35 >> 3;
        int r9 = (r35 & 7) << 3;
        long r72 = ((r7[r8 + 1] << (64 - r9)) & ((-r9) >> 63)) | (r7[r8] >>> r9);
        long r92 = (r42 * 72340172838076673L) ^ r72;
        long r93 = ((~r92) & (r92 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r93 == 0) goto L15;
        int r11 = ((Long.numberOfTrailingZeros(r93) >> 3) + r35) & r52;
        if (kotlin.jvm.internal.l.c(this.f15090b[r11], r18) == true) goto L17;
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

    public final int c(int r10) {
        int r02 = this.f15092d;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f15089a;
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

    public final int d(Object r33) {
        if (r33 == null) goto L5;
        int r32 = r33.hashCode();
    L6:
        int r42 = -862048943;
        int r34 = r32 * (-862048943);
        int r35 = r34 ^ (r34 << 16);
        int r52 = r35 >>> 7;
        int r36 = r35 & 127;
        int r6 = this.f15092d;
        int r7 = r52 & r6;
        int r8 = 0;
    L7:
        long[] r9 = this.f15089a;
        int r10 = r7 >> 3;
        int r11 = (r7 & 7) << 3;
        long r92 = ((r9[r10 + 1] << (64 - r11)) & ((-r11) >> 63)) | (r9[r10] >>> r11);
        long r112 = r36;
        int r19 = r36;
        long r22 = r92 ^ (r112 * 72340172838076673L);
        long r23 = ((~r22) & (r22 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r23 == 0) goto L14;
        int r17 = (r7 + (Long.numberOfTrailingZeros(r23) >> 3)) & r6;
        if (kotlin.jvm.internal.l.c(this.f15090b[r17], r33) == true) goto L12;
        r23 = r23 & (r23 - 1);
        goto L9
    L12:
        return r17;
    L14:
        int r37 = 8;
        if (((((~r92) << 6) & r92) & (-9187201950435737472L)) != 0) goto L16;
        r8 = r8 + 8;
        r7 = (r7 + r8) & r6;
        r36 = r19;
        r42 = -862048943;
        goto L7
    L16:
        int r12 = c(r52);
        long r62 = 128;
        long r82 = 255;
        if (this.f15094f == 0) goto L19;
    L20:
        long r30 = r112;
        int r20 = 0;
    L63:
        int r38 = 1;
        this.f15093e++;
        int r24 = this.f15094f;
        long[] r43 = this.f15089a;
        int r53 = r12 >> 3;
        long r63 = r43[r53];
        int r83 = (r12 & 7) << 3;
        if (((r63 >> r83) & 255) == 128) goto L67;
        r38 = r20;
    L67:
        this.f15094f = r24 - r38;
        int r25 = this.f15092d;
        long r64 = (r63 & (~(255 << r83))) | (r30 << r83);
        r43[r53] = r64;
        r43[(((r12 - 7) & r25) + (r25 & 7)) >> 3] = r64;
        return ~r12;
    L19:
        if (((this.f15089a[r12 >> 3] >> ((r12 & 7) << 3)) & 255) == 254) goto L20;
        int r13 = this.f15092d;
        if (r13 > 8) goto L24;
    L50:
        r30 = r112;
        r20 = 0;
        int r14 = AbstractC1588F.d(this.f15092d);
        long[] r26 = this.f15089a;
        Object[] r39 = this.f15090b;
        Object[] r44 = this.f15091c;
        int r65 = this.f15092d;
        f(r14);
        long[] r15 = this.f15089a;
        Object[] r72 = this.f15090b;
        Object[] r102 = this.f15091c;
        int r113 = this.f15092d;
        int r122 = 0;
    L51:
        if (r122 >= r65) goto L62;
        if (((r26[r122 >> 3] >> ((r122 & 7) << 3)) & r82) >= 128) goto L60;
        Object r132 = r39[r122];
        if (r132 == null) goto L58;
        int r142 = r132.hashCode();
    L59:
        int r143 = r142 * (-862048943);
        int r144 = r143 ^ (r143 << 16);
        int r152 = c(r144 >>> 7);
        long r84 = r144 & 127;
        int r145 = r152 >> 3;
        int r192 = (r152 & 7) << 3;
        long[] r21 = r26;
        Object[] r252 = r39;
        long r27 = (r15[r145] & (~(255 << r192))) | (r84 << r192);
        r15[r145] = r27;
        r15[(((r152 - 7) & r113) + (r113 & 7)) >> 3] = r27;
        r72[r152] = r132;
        r102[r152] = r44[r122];
    L61:
        r122 = r122 + 1;
        r26 = r21;
        r39 = r252;
        r82 = 255;
        goto L51
    L58:
        r142 = 0;
        goto L59
    L60:
        r21 = r26;
        r252 = r39;
    L62:
        r12 = c(r52);
        goto L63
    L24:
        if (Long.compare((this.f15093e * 32) ^ Long.MIN_VALUE, (r13 * 25) ^ Long.MIN_VALUE) > 0) goto L50;
        long[] r16 = this.f15089a;
        int r28 = this.f15092d;
        Object[] r103 = this.f15090b;
        Object[] r133 = this.f15091c;
        AbstractC1588F.a(r16, r28);
        int r153 = 0;
        int r232 = -1;
    L26:
        if (r153 == r28) goto L49;
        int r193 = r153 >> 3;
        int r242 = (r153 & 7) << 3;
        long r212 = (r16[r193] >> r242) & 255;
        if (r212 == r62) goto L29;
        if (r212 != 254) goto L32;
        Object r213 = r103[r153];
        if (r213 == null) goto L36;
        int r214 = r213.hashCode();
    L37:
        int r215 = r214 * r42;
        int r45 = (r215 ^ (r215 << 16)) >>> 7;
        int r253 = c(r45);
        int r46 = r45 & r28;
        if ((((r253 - r46) & r28) / 8) == (((r153 - r46) & r28) / r37)) goto L39;
        int r47 = r153;
        int r310 = r253 >> 3;
        long r262 = r16[r310];
        int r146 = (r253 & 7) << 3;
        if (((r262 >> r146) & 255) != r62) goto L43;
        long r302 = r112;
        r16[r310] = ((r21 & 127) << r146) | (r262 & (~(255 << r146)));
        r16[r193] = (r16[r193] & (~(255 << r242))) | (128 << r242);
        r103[r253] = r103[r47];
        r103[r47] = null;
        r133[r253] = r133[r47];
        r133[r47] = null;
        int r154 = r47;
        r232 = r154;
    L48:
        r16[r16.length - 1] = r16[0];
        r153 = r154 + 1;
        r112 = r302;
        r37 = 8;
        r42 = -862048943;
        r62 = 128;
        goto L26
    L43:
        r302 = r112;
        r16[r310] = ((r21 & 127) << r146) | (r262 & (~(255 << r146)));
        int r147 = r232;
        if (r147 != (-1)) goto L46;
        r232 = AbstractC1588F.b(r16, r47 + 1, r28);
    L47:
        r103[r232] = r103[r253];
        r103[r253] = r103[r47];
        r103[r47] = r103[r232];
        r133[r232] = r133[r253];
        r133[r253] = r133[r47];
        r133[r47] = r133[r232];
        r154 = r47 - 1;
        goto L48
    L46:
        r232 = r147;
        goto L47
    L39:
        r16[r193] = ((r21 & 127) << r242) | (r16[r193] & (~(255 << r242)));
        r16[r16.length - 1] = r16[0];
        r153 = r153 + 1;
        r37 = 8;
        r42 = -862048943;
        goto L26
    L36:
        r214 = 0;
        goto L37
    L32:
        r153 = r153 + 1;
        goto L26
    L29:
        r232 = r153;
        r153 = r153 + 1;
        goto L26
    L49:
        r30 = r112;
        r20 = 0;
        this.f15094f = AbstractC1588F.c(this.f15092d) - this.f15093e;
        goto L62
    L5:
        r32 = 0;
        goto L6
    }

    public final Object e(Object r14) {
        int r02 = 0;
        if (r14 == null) goto L5;
        int r12 = r14.hashCode();
    L6:
        int r13 = r12 * (-862048943);
        int r15 = r13 ^ (r13 << 16);
        int r22 = r15 & 127;
        int r32 = this.f15092d;
        int r16 = r15 >>> 7;
    L7:
        int r17 = r16 & r32;
        long[] r42 = this.f15089a;
        int r52 = r17 >> 3;
        int r6 = (r17 & 7) << 3;
        long r43 = ((r42[r52 + 1] << (64 - r6)) & ((-r6) >> 63)) | (r42[r52] >>> r6);
        long r62 = (r22 * 72340172838076673L) ^ r43;
        long r63 = ((~r62) & (r62 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r63 == 0) goto L15;
        int r10 = ((Long.numberOfTrailingZeros(r63) >> 3) + r17) & r32;
        if (kotlin.jvm.internal.l.c(this.f15090b[r10], r14) == true) goto L17;
        r63 = r63 & (r63 - 1);
    L17:
        if (r10 >= 0) goto L25;
        return null;
    L25:
        return this.f15091c[r10];
    L15:
        if (((r43 & ((~r43) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r02 = r02 + 8;
        r16 = r17 + r02;
        goto L7
    L16:
        r10 = -1;
        goto L17
    L5:
        r12 = 0;
        goto L6
    }

    public final boolean equals(Object r19) {
        if (r19 != this) goto L6;
        return true;
    L6:
        if ((r19 instanceof z) == true) goto L8;
        return false;
    L8:
        z r12 = (z) r19;
        if (r12.f15093e == this.f15093e) goto L11;
        return false;
    L11:
        Object[] r32 = this.f15090b;
        Object[] r52 = this.f15091c;
        long[] r6 = this.f15089a;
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
        Object r15 = r32[r14];
        Object r142 = r52[r14];
        if (r142 != null) goto L28;
        if (r12.e(r15) != null) goto L26;
        if (r12.b(r15) == true) goto L30;
    L26:
        return false;
    L28:
        if (r142.equals(r12.e(r15)) == true) goto L30;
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

    public final void f(int r10) {
        if (r10 <= 0) goto L4;
        int r102 = Math.max(7, AbstractC1588F.e(r10));
    L5:
        this.f15092d = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f15089a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15094f = AbstractC1588F.c(this.f15092d) - this.f15093e;
        this.f15090b = new Object[r102];
        this.f15091c = new Object[r102];
        return;
    L8:
        r02 = new long[((r102 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
        goto L9
    L4:
        r102 = 0;
        goto L5
    }

    public final Object g(Object r14) {
        int r02 = 0;
        if (r14 == null) goto L5;
        int r12 = r14.hashCode();
    L6:
        int r13 = r12 * (-862048943);
        int r15 = r13 ^ (r13 << 16);
        int r22 = r15 & 127;
        int r32 = this.f15092d;
        int r16 = r15 >>> 7;
    L7:
        int r17 = r16 & r32;
        long[] r42 = this.f15089a;
        int r52 = r17 >> 3;
        int r6 = (r17 & 7) << 3;
        long r43 = ((r42[r52 + 1] << (64 - r6)) & ((-r6) >> 63)) | (r42[r52] >>> r6);
        long r62 = (r22 * 72340172838076673L) ^ r43;
        long r63 = ((~r62) & (r62 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r63 == 0) goto L15;
        int r10 = ((Long.numberOfTrailingZeros(r63) >> 3) + r17) & r32;
        if (kotlin.jvm.internal.l.c(this.f15090b[r10], r14) == true) goto L17;
        r63 = r63 & (r63 - 1);
    L17:
        if (r10 >= 0) goto L19;
        return null;
    L19:
        return h(r10);
    L15:
        if (((r43 & ((~r43) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r02 = r02 + 8;
        r16 = r17 + r02;
        goto L7
    L16:
        r10 = -1;
        goto L17
    L5:
        r12 = 0;
        goto L6
    }

    public final Object h(int r9) {
        this.f15093e--;
        long[] r02 = this.f15089a;
        int r12 = this.f15092d;
        int r22 = r9 >> 3;
        int r32 = (r9 & 7) << 3;
        long r33 = (r02[r22] & (~(255 << r32))) | (254 << r32);
        r02[r22] = r33;
        r02[(((r9 - 7) & r12) + (r12 & 7)) >> 3] = r33;
        this.f15090b[r9] = null;
        Object[] r03 = this.f15091c;
        Object r23 = r03[r9];
        r03[r9] = null;
        return r23;
    }

    public final int hashCode() {
        Object[] r12 = this.f15090b;
        Object[] r22 = this.f15091c;
        long[] r32 = this.f15089a;
        int r42 = r32.length - 2;
        int r52 = 0;
        if (r42 < 0) goto L25;
        int r6 = 0;
        int r7 = 0;
    L5:
        long r8 = r32[r6];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L21;
        int r10 = 8 - ((~(r6 - r42)) >>> 31);
        int r122 = 0;
    L8:
        if (r122 >= r10) goto L20;
        if ((255 & r8) >= 128) goto L19;
        int r13 = (r6 << 3) + r122;
        Object r14 = r12[r13];
        Object r132 = r22[r13];
        if (r14 == null) goto L14;
        int r142 = r14.hashCode();
    L15:
        if (r132 == null) goto L17;
        int r133 = r132.hashCode();
    L18:
        r7 = r7 + (r133 ^ r142);
        goto L19
    L17:
        r133 = 0;
        goto L18
    L14:
        r142 = 0;
    L19:
        r8 = r8 >> 8;
        r122 = r122 + 1;
        goto L8
    L20:
        if (r10 == 8) goto L21;
        return r7;
    L21:
        if (r6 == r42) goto L23;
        r6 = r6 + 1;
        goto L5
    L23:
        r52 = r7;
    L25:
        return r52;
    }

    public final void i(Object r32, Object r42) {
        int r02 = d(r32);
        if (r02 >= 0) goto L5;
        r02 = ~r02;
    L5:
        this.f15090b[r02] = r32;
        this.f15091c[r02] = r42;
    }

    public final String toString() {
        if (this.f15093e != 0) goto L6;
        return "{}";
    L6:
        StringBuilder r12 = new StringBuilder("{");
        Object[] r22 = this.f15090b;
        Object[] r32 = this.f15091c;
        long[] r42 = this.f15089a;
        int r52 = r42.length - 2;
        if (r52 < 0) goto L28;
        int r7 = 0;
        int r8 = 0;
    L9:
        long r9 = r42[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r11 = 8 - ((~(r7 - r52)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L25;
        if ((255 & r9) >= 128) goto L24;
        int r14 = (r7 << 3) + r13;
        Object r15 = r22[r14];
        Object r142 = r32[r14];
        if (r15 != this) goto L18;
        r15 = "(this)";
    L18:
        r12.append(r15);
        r12.append("=");
        if (r142 != this) goto L21;
        r142 = "(this)";
    L21:
        r12.append(r142);
        r8 = r8 + 1;
        if (r8 >= this.f15093e) goto L24;
        r12.append(", ");
    L24:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L12
    L25:
        if (r11 != 8) goto L28;
    L26:
        if (r7 == r52) goto L28;
        r7 = r7 + 1;
    L28:
        r12.append('}');
        String r16 = r12.toString();
        kotlin.jvm.internal.l.f(r16, "s.append('}').toString()");
        return r16;
    }

    public /* synthetic */ z() {
        this(6);
    }
}
