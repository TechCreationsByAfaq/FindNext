package Q0;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f5740a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Object[] f5741b = null;

    static {
        f5740a = new int[0];
        f5741b = new Object[0];
    }

    public static final int a(int r32, int r42, int[] r52) {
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
}
