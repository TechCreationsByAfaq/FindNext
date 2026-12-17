package r;

import p5.AbstractC1544j;

/* renamed from: r.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1598g {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f15028a = null;

    static {
        long[] r02 = AbstractC1588F.f15003a;
        int r22 = AbstractC1588F.f(0);
        if (r22 <= 0) goto L5;
        int r23 = Math.max(7, AbstractC1588F.e(r22));
    L6:
        if (r23 == 0) goto L9;
        r02 = new long[((r23 + 15) & (-8)) >> 3];
        AbstractC1544j.d0(r02);
    L9:
        int r32 = r23 >> 3;
        long r7 = 255 << ((r23 & 7) << 3);
        r02[r32] = (r02[r32] & (~r7)) | r7;
        float[] r03 = new float[r23];
        f15028a = new float[0];
        return;
    L5:
        r23 = 0;
        goto L6
    }
}
