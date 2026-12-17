package a0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f7651a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f7652b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f7653c;

    public e(int r12, long[] r22, Object[] r32) {
        this.f7651a = r12;
        this.f7652b = r22;
        this.f7653c = r32;
    }

    public final int a(long r9) {
        int r02 = this.f7651a - 1;
        if (r02 == (-1)) goto L29;
        long[] r22 = this.f7652b;
        int r32 = 0;
        if (r02 == 0) goto L15;
    L6:
        if (r32 > r02) goto L14;
        int r12 = (r32 + r02) >>> 1;
        long r42 = r22[r12] - r9;
        if (r42 < 0) goto L9;
        if (r42 <= 0) goto L12;
        r02 = r12 - 1;
        goto L6
    L12:
        return r12;
    L9:
        r32 = r12 + 1;
        goto L6
    L14:
        return -(r32 + 1);
    L15:
        long r43 = r22[0];
        if (r43 != r9) goto L19;
        return 0;
    L19:
        if (r43 <= r9) goto L31;
        return -2;
    L31:
        return -1;
    L29:
        return -1;
    }

    public final e b(long r15, Object r17) {
        Object[] r12 = this.f7653c;
        int r22 = r12.length;
        int r32 = 0;
        int r42 = 0;
        int r52 = 0;
    L3:
        if (r42 >= r22) goto L8;
        if (r12[r42] == null) goto L7;
        r52 = r52 + 1;
    L7:
        r42 = r42 + 1;
        goto L3
    L8:
        int r23 = r52 + 1;
        long[] r43 = new long[r23];
        Object[] r6 = new Object[r23];
        if (r23 <= 1) goto L27;
        int r7 = 0;
    L11:
        long[] r8 = this.f7652b;
        int r9 = this.f7651a;
        if (r32 >= r23) goto L20;
        if (r7 >= r9) goto L20;
        long r10 = r8[r7];
        Object r122 = r12[r7];
        if (r10 > r15) goto L16;
        if (r122 == null) goto L19;
        r43[r32] = r10;
        r6[r32] = r122;
        r32 = r32 + 1;
    L19:
        r7 = r7 + 1;
        goto L11
    L16:
        r43[r32] = r15;
        r6[r32] = r17;
        r32 = r32 + 1;
    L20:
        if (r7 != r9) goto L22;
        r43[r52] = r15;
        r6[r52] = r17;
    L29:
        return new e(r23, r43, r6);
    L22:
        if (r32 >= r23) goto L29;
        long r92 = r8[r7];
        Object r53 = r12[r7];
        if (r53 == null) goto L26;
        r43[r32] = r92;
        r6[r32] = r53;
        r32 = r32 + 1;
    L26:
        r7 = r7 + 1;
        goto L22
    L27:
        r43[0] = r15;
        r6[0] = r17;
        goto L29
    }
}
