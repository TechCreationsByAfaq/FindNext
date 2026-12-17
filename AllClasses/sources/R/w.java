package r;

import java.util.NoSuchElementException;
import p5.AbstractC1544j;
import s.AbstractC1670a;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public long[] f15077a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f15078b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f15079c;

    /* renamed from: d, reason: collision with root package name */
    public int f15080d;

    /* renamed from: e, reason: collision with root package name */
    public int f15081e;

    /* renamed from: f, reason: collision with root package name */
    public int f15082f;

    public w(int r22) {
        this.f15077a = AbstractC1588F.f15003a;
        this.f15078b = AbstractC1670a.f15422c;
        this.f15079c = AbstractC1602k.f15032a;
        if (r22 < 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L9;
        d(AbstractC1588F.f(r22));
        return;
    L9:
        AbstractC1670a.c("Capacity must be a positive value.");
        throw null;
    L5:
        r02 = false;
        goto L6
    }

    public final int a(int r10) {
        int r02 = this.f15080d;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f15077a;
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

    public final int b(Object r38) {
        if (r38 == null) goto L5;
        int r32 = r38.hashCode();
    L6:
        int r42 = -862048943;
        int r33 = r32 * (-862048943);
        int r34 = r33 ^ (r33 << 16);
        int r52 = r34 >>> 7;
        int r35 = r34 & 127;
        int r6 = this.f15080d;
        int r7 = r52 & r6;
        int r8 = 0;
    L7:
        long[] r9 = this.f15077a;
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
        if (kotlin.jvm.internal.l.c(this.f15078b[r17], r38) == true) goto L12;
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
        int r12 = a(r52);
        long r62 = 128;
        long r82 = 255;
        if (this.f15082f == 0) goto L19;
    L20:
        long r352 = r112;
        int r20 = 0;
    L63:
        int r37 = 1;
        this.f15081e++;
        int r24 = this.f15082f;
        long[] r43 = this.f15077a;
        int r53 = r12 >> 3;
        long r63 = r43[r53];
        int r83 = (r12 & 7) << 3;
        if (((r63 >> r83) & 255) == 128) goto L67;
        r37 = r20;
    L67:
        this.f15082f = r24 - r37;
        int r25 = this.f15080d;
        long r64 = (r63 & (~(255 << r83))) | (r352 << r83);
        r43[r53] = r64;
        r43[(((r12 - 7) & r25) + (r25 & 7)) >> 3] = r64;
        return ~r12;
    L19:
        if (((this.f15077a[r12 >> 3] >> ((r12 & 7) << 3)) & 255) == 254) goto L20;
        int r13 = this.f15080d;
        if (r13 > 8) goto L24;
    L50:
        r352 = r112;
        r20 = 0;
        int r14 = AbstractC1588F.d(this.f15080d);
        long[] r26 = this.f15077a;
        Object[] r39 = this.f15078b;
        int[] r44 = this.f15079c;
        int r65 = this.f15080d;
        d(r14);
        long[] r15 = this.f15077a;
        Object[] r72 = this.f15078b;
        int[] r102 = this.f15079c;
        int r113 = this.f15080d;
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
        int r152 = a(r144 >>> 7);
        long r84 = r144 & 127;
        int r145 = r152 >> 3;
        int r192 = (r152 & 7) << 3;
        long[] r232 = r26;
        Object[] r242 = r39;
        long r27 = (r15[r145] & (~(255 << r192))) | (r84 << r192);
        r15[r145] = r27;
        r15[(((r152 - 7) & r113) + (r113 & 7)) >> 3] = r27;
        r72[r152] = r132;
        r102[r152] = r44[r122];
    L61:
        r122 = r122 + 1;
        r26 = r232;
        r39 = r242;
        r82 = 255;
        goto L51
    L58:
        r142 = 0;
        goto L59
    L60:
        r232 = r26;
        r242 = r39;
    L62:
        r12 = a(r52);
        goto L63
    L24:
        if (Long.compare((this.f15081e * 32) ^ Long.MIN_VALUE, (r13 * 25) ^ Long.MIN_VALUE) > 0) goto L50;
        long[] r16 = this.f15077a;
        int r28 = this.f15080d;
        Object[] r103 = this.f15078b;
        int[] r133 = this.f15079c;
        AbstractC1588F.a(r16, r28);
        int r153 = 0;
        int r233 = -1;
    L26:
        if (r153 == r28) goto L49;
        int r193 = r153 >> 3;
        int r262 = (r153 & 7) << 3;
        long r243 = (r16[r193] >> r262) & 255;
        if (r243 == r62) goto L29;
        if (r243 != 254) goto L32;
        Object r244 = r103[r153];
        if (r244 == null) goto L36;
        int r245 = r244.hashCode();
    L37:
        int r246 = r245 * r42;
        int r45 = (r246 ^ (r246 << 16)) >>> 7;
        int r272 = a(r45);
        int r46 = r45 & r28;
        if ((((r272 - r46) & r28) / 8) == (((r153 - r46) & r28) / r36)) goto L39;
        int r47 = r153;
        int r310 = r272 >> 3;
        long r30 = r16[r310];
        int r146 = (r272 & 7) << 3;
        if (((r30 >> r146) & 255) != r62) goto L43;
        long r353 = r112;
        r16[r310] = ((r24 & 127) << r146) | (r30 & (~(255 << r146)));
        r16[r193] = (r16[r193] & (~(255 << r262))) | (128 << r262);
        r103[r272] = r103[r47];
        r103[r47] = null;
        r133[r272] = r133[r47];
        r133[r47] = 0;
        r233 = r47;
    L48:
        r16[r16.length - 1] = (r16[0] & 72057594037927935L) | Long.MIN_VALUE;
        r153 = r47 + 1;
        r112 = r353;
        r36 = 8;
        r42 = -862048943;
        r62 = 128;
        goto L26
    L43:
        r353 = r112;
        r16[r310] = ((r24 & 127) << r146) | (r30 & (~(255 << r146)));
        int r147 = r233;
        if (r147 != (-1)) goto L46;
        r233 = AbstractC1588F.b(r16, r47 + 1, r28);
    L47:
        r103[r233] = r103[r272];
        r103[r272] = r103[r47];
        r103[r47] = r103[r233];
        r133[r233] = r133[r272];
        r133[r272] = r133[r47];
        r133[r47] = r133[r233];
        r47 = r47 - 1;
        goto L48
    L46:
        r233 = r147;
        goto L47
    L39:
        r16[r193] = ((r24 & 127) << r262) | (r16[r193] & (~(255 << r262)));
        r16[r16.length - 1] = (r16[0] & 72057594037927935L) | Long.MIN_VALUE;
        r153 = r153 + 1;
        r36 = 8;
        r42 = -862048943;
        goto L26
    L36:
        r245 = 0;
        goto L37
    L32:
        r153 = r153 + 1;
        goto L26
    L29:
        r233 = r153;
        r153 = r153 + 1;
        goto L26
    L49:
        r352 = r112;
        r20 = 0;
        this.f15082f = AbstractC1588F.c(this.f15080d) - this.f15081e;
        goto L62
    L5:
        r32 = 0;
        goto L6
    }

    public final int c(Object r14) {
        int r02 = 0;
        if (r14 == null) goto L5;
        int r12 = r14.hashCode();
    L6:
        int r13 = r12 * (-862048943);
        int r15 = r13 ^ (r13 << 16);
        int r22 = r15 & 127;
        int r32 = this.f15080d;
        int r16 = r15 >>> 7;
    L7:
        int r17 = r16 & r32;
        long[] r42 = this.f15077a;
        int r52 = r17 >> 3;
        int r6 = (r17 & 7) << 3;
        long r43 = ((r42[r52 + 1] << (64 - r6)) & ((-r6) >> 63)) | (r42[r52] >>> r6);
        long r62 = (r22 * 72340172838076673L) ^ r43;
        long r63 = ((~r62) & (r62 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r63 == 0) goto L15;
        int r10 = ((Long.numberOfTrailingZeros(r63) >> 3) + r17) & r32;
        if (kotlin.jvm.internal.l.c(this.f15078b[r10], r14) == true) goto L12;
        r63 = r63 & (r63 - 1);
        goto L9
    L12:
        return r10;
    L15:
        if (((r43 & ((~r43) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r02 = r02 + 8;
        r16 = r17 + r02;
        goto L7
    L16:
        return -1;
    L5:
        r12 = 0;
        goto L6
    }

    public final void d(int r10) {
        if (r10 <= 0) goto L4;
        int r102 = Math.max(7, AbstractC1588F.e(r10));
    L5:
        this.f15080d = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f15077a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15082f = AbstractC1588F.c(this.f15080d) - this.f15081e;
        this.f15078b = new Object[r102];
        this.f15079c = new int[r102];
        return;
    L8:
        r02 = new long[((r102 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
        goto L9
    L4:
        r102 = 0;
        goto L5
    }

    public final void e(int r9) {
        this.f15081e--;
        long[] r02 = this.f15077a;
        int r12 = this.f15080d;
        int r22 = r9 >> 3;
        int r32 = (r9 & 7) << 3;
        long r33 = (r02[r22] & (~(255 << r32))) | (254 << r32);
        r02[r22] = r33;
        r02[(((r9 - 7) & r12) + (r12 & 7)) >> 3] = r33;
        this.f15078b[r9] = null;
    }

    public final boolean equals(Object r19) {
        if (r19 != this) goto L6;
        return true;
    L6:
        if ((r19 instanceof w) == true) goto L8;
        return false;
    L8:
        w r12 = (w) r19;
        if (r12.f15081e == this.f15081e) goto L11;
        return false;
    L11:
        Object[] r32 = this.f15078b;
        int[] r52 = this.f15079c;
        long[] r6 = this.f15077a;
        int r7 = r6.length - 2;
        if (r7 < 0) goto L31;
        int r8 = 0;
    L14:
        long r9 = r6[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L29;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
        int r13 = 0;
    L17:
        if (r13 >= r11) goto L28;
        if ((255 & r9) >= 128) goto L27;
        int r14 = (r8 << 3) + r13;
        Object r15 = r32[r14];
        int r142 = r52[r14];
        int r16 = r12.c(r15);
        if (r16 < 0) goto L26;
        if (r142 == r12.f15079c[r16]) goto L27;
        return false;
    L26:
        throw new NoSuchElementException("There is no key " + r15 + " in the map");
    L27:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L17
    L28:
        if (r11 != 8) goto L31;
    L29:
        if (r8 == r7) goto L31;
        r8 = r8 + 1;
    L31:
        return true;
    }

    public final void f(int r32, Object r42) {
        int r02 = b(r42);
        if (r02 >= 0) goto L5;
        r02 = ~r02;
    L5:
        this.f15078b[r02] = r42;
        this.f15079c[r02] = r32;
    }

    public final int hashCode() {
        Object[] r12 = this.f15078b;
        int[] r22 = this.f15079c;
        long[] r32 = this.f15077a;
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
        Object r14 = r12[r13];
        int r132 = r22[r13];
        if (r14 == null) goto L14;
        int r142 = r14.hashCode();
    L15:
        r7 = r7 + (r132 ^ r142);
        goto L16
    L14:
        r142 = 0;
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
        if (this.f15081e != 0) goto L6;
        return "{}";
    L6:
        StringBuilder r12 = new StringBuilder("{");
        Object[] r22 = this.f15078b;
        int[] r32 = this.f15079c;
        long[] r42 = this.f15077a;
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
        Object r15 = r22[r14];
        int r142 = r32[r14];
        if (r15 != this) goto L18;
        r15 = "(this)";
    L18:
        r12.append(r15);
        r12.append("=");
        r12.append(r142);
        r8 = r8 + 1;
        if (r8 >= this.f15081e) goto L21;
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

    public /* synthetic */ w() {
        this(6);
    }
}
