package r;

import java.util.NoSuchElementException;
import p5.AbstractC1544j;
import s.AbstractC1670a;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public long[] f15071a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f15072b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f15073c;

    /* renamed from: d, reason: collision with root package name */
    public int f15074d;

    /* renamed from: e, reason: collision with root package name */
    public int f15075e;

    /* renamed from: f, reason: collision with root package name */
    public int f15076f;

    public v() {
        this.f15071a = AbstractC1588F.f15003a;
        this.f15072b = AbstractC1670a.f15422c;
        this.f15073c = AbstractC1598g.f15028a;
        d(AbstractC1588F.f(6));
    }

    public final void a() {
        this.f15075e = 0;
        long[] r12 = this.f15071a;
        if (r12 == AbstractC1588F.f15003a) goto L5;
        AbstractC1544j.d0(r12);
        long[] r13 = this.f15071a;
        int r22 = this.f15074d;
        int r32 = r22 >> 3;
        long r6 = 255 << ((r22 & 7) << 3);
        r13[r32] = (r13[r32] & (~r6)) | r6;
    L5:
        AbstractC1544j.c0(this.f15072b, 0, this.f15074d);
        this.f15076f = AbstractC1588F.c(this.f15074d) - this.f15075e;
    }

    public final int b(int r10) {
        int r02 = this.f15074d;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f15071a;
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

    public final int c(Object r14) {
        int r02 = 0;
        if (r14 == null) goto L5;
        int r12 = r14.hashCode();
    L6:
        int r13 = r12 * (-862048943);
        int r15 = r13 ^ (r13 << 16);
        int r22 = r15 & 127;
        int r32 = this.f15074d;
        int r16 = r15 >>> 7;
    L7:
        int r17 = r16 & r32;
        long[] r42 = this.f15071a;
        int r52 = r17 >> 3;
        int r6 = (r17 & 7) << 3;
        long r43 = ((r42[r52 + 1] << (64 - r6)) & ((-r6) >> 63)) | (r42[r52] >>> r6);
        long r62 = (r22 * 72340172838076673L) ^ r43;
        long r63 = ((~r62) & (r62 - 72340172838076673L)) & (-9187201950435737472L);
    L9:
        if (r63 == 0) goto L15;
        int r10 = ((Long.numberOfTrailingZeros(r63) >> 3) + r17) & r32;
        if (kotlin.jvm.internal.l.c(this.f15072b[r10], r14) == true) goto L12;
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
        this.f15074d = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f15071a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15076f = AbstractC1588F.c(this.f15074d) - this.f15075e;
        this.f15072b = new Object[r102];
        this.f15073c = new float[r102];
        return;
    L8:
        r02 = new long[((r102 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
        goto L9
    L4:
        r102 = 0;
        goto L5
    }

    public final boolean equals(Object r19) {
        if (r19 != this) goto L6;
        return true;
    L6:
        if ((r19 instanceof v) == true) goto L8;
        return false;
    L8:
        v r12 = (v) r19;
        if (r12.f15075e == this.f15075e) goto L11;
        return false;
    L11:
        Object[] r32 = this.f15072b;
        float[] r52 = this.f15073c;
        long[] r6 = this.f15071a;
        int r7 = r6.length - 2;
        if (r7 < 0) goto L32;
        int r8 = 0;
    L14:
        long r9 = r6[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L30;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
        int r13 = 0;
    L17:
        if (r13 >= r11) goto L29;
        if ((255 & r9) >= 128) goto L28;
        int r14 = (r8 << 3) + r13;
        Object r15 = r32[r14];
        float r142 = r52[r14];
        int r16 = r12.c(r15);
        if (r16 < 0) goto L27;
        if (r142 == r12.f15073c[r16]) goto L28;
        return false;
    L27:
        throw new NoSuchElementException("There is no key " + r15 + " in the map");
    L28:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L17
    L29:
        if (r11 != 8) goto L32;
    L30:
        if (r8 == r7) goto L32;
        r8 = r8 + 1;
    L32:
        return true;
    }

    public final int hashCode() {
        Object[] r12 = this.f15072b;
        float[] r22 = this.f15073c;
        long[] r32 = this.f15071a;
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
        float r132 = r22[r13];
        if (r14 == null) goto L14;
        int r142 = r14.hashCode();
    L15:
        r7 = r7 + (Float.floatToIntBits(r132) ^ r142);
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
        if (this.f15075e != 0) goto L6;
        return "{}";
    L6:
        StringBuilder r12 = new StringBuilder("{");
        Object[] r22 = this.f15072b;
        float[] r32 = this.f15073c;
        long[] r42 = this.f15071a;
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
        float r142 = r32[r14];
        if (r15 != this) goto L18;
        r15 = "(this)";
    L18:
        r12.append(r15);
        r12.append("=");
        r12.append(r142);
        r8 = r8 + 1;
        if (r8 >= this.f15075e) goto L21;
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
}
