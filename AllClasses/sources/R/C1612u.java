package r;

import p5.AbstractC1544j;
import s.AbstractC1670a;

/* renamed from: r.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1612u {

    /* renamed from: a, reason: collision with root package name */
    public long[] f15066a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f15067b;

    /* renamed from: c, reason: collision with root package name */
    public int f15068c;

    /* renamed from: d, reason: collision with root package name */
    public int f15069d;

    /* renamed from: e, reason: collision with root package name */
    public int f15070e;

    public C1612u(int r22) {
        this.f15066a = AbstractC1588F.f15003a;
        this.f15067b = AbstractC1603l.f15033a;
        if (r22 < 0) goto L6;
        c(AbstractC1588F.f(r22));
        return;
    L6:
        AbstractC1670a.c("Capacity must be a positive value.");
        throw null;
    }

    public final boolean a(long r18) {
        int r12 = ((int) (r18 ^ (r18 >>> 32))) * (-862048943);
        int r13 = r12 ^ (r12 << 16);
        int r22 = r13 & 127;
        int r32 = this.f15068c;
        int r14 = (r13 >>> 7) & r32;
        int r52 = 0;
    L3:
        long[] r6 = this.f15066a;
        int r7 = r14 >> 3;
        int r8 = (r14 & 7) << 3;
        long r62 = ((r6[r7 + 1] << (64 - r8)) & ((-r8) >> 63)) | (r6[r7] >>> r8);
        long r82 = (r22 * 72340172838076673L) ^ r62;
        long r83 = ((~r82) & (r82 - 72340172838076673L)) & (-9187201950435737472L);
    L5:
        if (r83 == 0) goto L11;
        int r10 = ((Long.numberOfTrailingZeros(r83) >> 3) + r14) & r32;
        if (this.f15067b[r10] == r18) goto L13;
        r83 = r83 & (r83 - 1);
    L13:
        if (r10 >= 0) goto L15;
        return false;
    L15:
        return true;
    L11:
        if (((r62 & ((~r62) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r52 = r52 + 8;
        r14 = (r14 + r52) & r32;
        goto L3
    L12:
        r10 = -1;
        goto L13
    }

    public final int b(int r10) {
        int r02 = this.f15068c;
        int r102 = r10 & r02;
        int r12 = 0;
    L3:
        long[] r22 = this.f15066a;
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

    public final void c(int r10) {
        if (r10 <= 0) goto L4;
        int r102 = Math.max(7, AbstractC1588F.e(r10));
    L5:
        this.f15068c = r102;
        if (r102 != 0) goto L8;
        long[] r02 = AbstractC1588F.f15003a;
    L9:
        this.f15066a = r02;
        int r12 = r102 >> 3;
        long r52 = 255 << ((r102 & 7) << 3);
        r02[r12] = (r02[r12] & (~r52)) | r52;
        this.f15070e = AbstractC1588F.c(this.f15068c) - this.f15069d;
        this.f15067b = new long[r102];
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
        if ((r18 instanceof C1612u) == true) goto L8;
        return false;
    L8:
        C1612u r12 = (C1612u) r18;
        if (r12.f15069d == this.f15069d) goto L11;
        return false;
    L11:
        long[] r32 = this.f15067b;
        long[] r52 = this.f15066a;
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
        if (r12.a(r32[(r7 << 3) + r122]) == true) goto L23;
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

    public final int hashCode() {
        long[] r02 = this.f15067b;
        long[] r12 = this.f15066a;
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
        long r11 = r02[(r42 << 3) + r10];
        r52 = r52 + ((int) (r11 ^ (r11 >>> 32)));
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
        long[] r22 = this.f15067b;
        long[] r32 = this.f15066a;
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
        long r13 = r22[(r6 << 3) + r122];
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
}
