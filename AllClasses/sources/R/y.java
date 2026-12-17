package r;

import java.util.NoSuchElementException;
import p5.AbstractC1544j;
import s.AbstractC1670a;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f15085a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f15086b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f15087c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15088d;

    public y(int r10) {
        long[] r02 = AbstractC1588F.f15003a;
        this.f15085a = r02;
        this.f15086b = AbstractC1670a.f15422c;
        this.f15087c = AbstractC1603l.f15033a;
        if (r10 < 0) goto L14;
        int r102 = AbstractC1588F.f(r10);
        if (r102 <= 0) goto L7;
        int r103 = Math.max(7, AbstractC1588F.e(r102));
    L8:
        this.f15088d = r103;
        if (r103 == 0) goto L12;
        r02 = new long[((r103 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
    L12:
        this.f15085a = r02;
        int r12 = r103 >> 3;
        long r52 = 255 << ((r103 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        AbstractC1588F.c(this.f15088d);
        this.f15086b = new Object[r103];
        this.f15087c = new long[r103];
        return;
    L7:
        r103 = 0;
        goto L8
    L14:
        AbstractC1670a.c("Capacity must be a positive value.");
        throw null;
    }

    public final boolean equals(Object r29) {
        if (r29 != this) goto L5;
        return true;
    L5:
        int r42 = 0;
        if ((r29 instanceof y) == true) goto L8;
        return false;
    L8:
        y r12 = (y) r29;
        r12.getClass();
        Object[] r32 = this.f15086b;
        long[] r52 = this.f15087c;
        long[] r6 = this.f15085a;
        int r7 = r6.length - 2;
        if (r7 < 0) goto L47;
        int r8 = 0;
    L11:
        long r9 = r6[r8];
        long r14 = -9187201950435737472L;
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L48;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
        int r122 = r42;
    L14:
        if (r122 >= r11) goto L44;
        if ((r9 & 255) >= 128) goto L42;
        int r16 = (r8 << 3) + r122;
        Object r43 = r32[r16];
        long r18 = r52[r16];
        if (r43 == null) goto L20;
        int r162 = r43.hashCode();
    L21:
        int r163 = r162 * (-862048943);
        int r164 = r163 ^ (r163 << 16);
        int r142 = r164 & 127;
        int r15 = r12.f15088d;
        int r165 = (r164 >>> 7) & r15;
        int r22 = 0;
    L22:
        long[] r13 = r12.f15085a;
        int r23 = r165 >> 3;
        int r24 = (r165 & 7) << 3;
        long r25 = r13[r23] >>> r24;
        long r232 = r13[r23 + 1] << (64 - r24);
        Object[] r132 = r32;
        long r26 = r25 | (r232 & ((-r24) >> 63));
        long[] r233 = r52;
        long[] r242 = r6;
        long r53 = (r142 * 72340172838076673L) ^ r26;
        long r54 = ((r53 - 72340172838076673L) & (~r53)) & (-9187201950435737472L);
    L24:
        if (r54 == 0) goto L29;
        int r252 = (r165 + (Long.numberOfTrailingZeros(r54) >> 3)) & r15;
        if (kotlin.jvm.internal.l.c(r12.f15086b[r252], r43) == true) goto L27;
        r54 = r54 & (r54 - 1);
        goto L24
    L27:
        long r55 = -9187201950435737472L;
    L32:
        if (r252 < 0) goto L40;
        if (r18 != r12.f15087c[r252]) goto L35;
        int r02 = 0;
    L43:
        r9 = r9 >> 8;
        r122 = r122 + 1;
        r42 = r02;
        r14 = r55;
        r32 = r132;
        r52 = r233;
        r6 = r242;
        goto L14
    L35:
        return false;
    L40:
        throw new NoSuchElementException("There is no key " + r43 + " in the map");
    L29:
        r55 = -9187201950435737472L;
        if (((r26 & ((~r26) << 6)) & (-9187201950435737472L)) != 0) goto L31;
        r22 = r22 + 8;
        r165 = (r165 + r22) & r15;
        r32 = r132;
        r52 = r233;
        r6 = r242;
        goto L22
    L31:
        r252 = -1;
        goto L32
    L20:
        r162 = 0;
        goto L21
    L42:
        r132 = r32;
        r02 = r42;
        r233 = r52;
        r242 = r6;
        r55 = r14;
        goto L43
    L44:
        Object[] r133 = r32;
        int r03 = r42;
        long[] r234 = r52;
        long[] r243 = r6;
        if (r11 != 8) goto L60;
    L49:
        if (r8 == r7) goto L61;
        r8 = r8 + 1;
        r42 = r03;
        r32 = r133;
        r52 = r234;
        r6 = r243;
        goto L11
    L61:
        return true;
    L60:
        return true;
    L48:
        r133 = r32;
        r03 = r42;
        r234 = r52;
        r243 = r6;
        goto L49
    L47:
        return true;
    }

    public final int hashCode() {
        Object[] r12 = this.f15086b;
        long[] r22 = this.f15087c;
        long[] r32 = this.f15085a;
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
        long r15 = r22[r13];
        if (r14 == null) goto L14;
        int r132 = r14.hashCode();
    L15:
        r7 = r7 + (r132 ^ ((int) (r15 ^ (r15 >>> 32))));
        goto L16
    L14:
        r132 = 0;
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
        return "{}";
    }
}
