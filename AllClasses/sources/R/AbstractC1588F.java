package r;

/* renamed from: r.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1588F {

    /* renamed from: a, reason: collision with root package name */
    public static final long[] f15003a = null;

    static {
        f15003a = new long[]{-9187201950435737345L, -1};
        new z(0);
    }

    public static final void a(long[] r7, int r8) {
        kotlin.jvm.internal.l.g(r7, "metadata");
        int r82 = (r8 + 7) >> 3;
        int r22 = 0;
    L3:
        if (r22 >= r82) goto L5;
        long r32 = r7[r22] & (-9187201950435737472L);
        r7[r22] = (-72340172838076674L) & ((~r32) + (r32 >>> 7));
        r22 = r22 + 1;
        goto L3
    L5:
        int r83 = r7.length;
        int r02 = r83 - 1;
        int r84 = r83 - 2;
        r7[r84] = (r7[r84] & 72057594037927935L) | (-72057594037927936L);
        r7[r02] = r7[0];
    }

    public static final int b(long[] r42, int r52, int r6) {
        kotlin.jvm.internal.l.g(r42, "metadata");
    L3:
        if (r52 >= r6) goto L8;
        if (((r42[r52 >> 3] >> ((r52 & 7) << 3)) & 255) == 128) goto L6;
        r52 = r52 + 1;
        goto L3
    L6:
        return r52;
    L8:
        return -1;
    }

    public static final int c(int r12) {
        if (r12 != 7) goto L7;
        return 6;
    L7:
        return r12 - (r12 / 8);
    }

    public static final int d(int r02) {
        if (r02 != 0) goto L5;
        return 6;
    L5:
        return (r02 * 2) + 1;
    }

    public static final int e(int r12) {
        if (r12 > 0) goto L6;
        return 0;
    L6:
        return (-1) >>> Integer.numberOfLeadingZeros(r12);
    }

    public static final int f(int r22) {
        if (r22 != 7) goto L7;
        return 8;
    L7:
        return ((r22 - 1) / 7) + r22;
    }
}
