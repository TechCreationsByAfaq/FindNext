package O5;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public static final C0381g f4661a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C0381g f4662b = null;

    static {
        f4661a = new C0381g(1);
        f4662b = new C0381g(2);
    }

    public static O a(int r22) {
        if ((r22 & 2) == 0) goto L5;
        long r02 = Long.MAX_VALUE;
    L7:
        return new O(r02);
    L5:
        r02 = 0;
        goto L7
    }
}
