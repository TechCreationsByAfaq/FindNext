package s;

import kotlin.jvm.internal.l;

/* renamed from: s.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1670a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f15420a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f15421b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f15422c = null;

    static {
        f15420a = new int[0];
        f15421b = new long[0];
        f15422c = new Object[0];
    }

    public static final int a(int r32, int r42, int[] r52) {
        l.g(r52, "array");
        int r33 = r32 - 1;
        int r02 = 0;
    L3:
        if (r02 > r33) goto L11;
        int r12 = (r02 + r33) >>> 1;
        int r22 = r52[r12];
        if (r22 < r42) goto L6;
        if (r22 <= r42) goto L9;
        r33 = r12 - 1;
        goto L3
    L9:
        return r12;
    L6:
        r02 = r12 + 1;
        goto L3
    L11:
        return ~r02;
    }

    public static final int b(long[] r42, int r52, long r6) {
        l.g(r42, "array");
        int r53 = r52 - 1;
        int r02 = 0;
    L3:
        if (r02 > r53) goto L11;
        int r12 = (r02 + r53) >>> 1;
        long r22 = r42[r12];
        if (r22 < r6) goto L6;
        if (r22 <= r6) goto L9;
        r53 = r12 - 1;
        goto L3
    L9:
        return r12;
    L6:
        r02 = r12 + 1;
        goto L3
    L11:
        return ~r02;
    }

    public static final void c(String r12) {
        l.g(r12, "message");
        throw new IllegalArgumentException(r12);
    }
}
