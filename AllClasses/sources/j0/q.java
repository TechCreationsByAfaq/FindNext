package j0;

/* loaded from: classes.dex */
public enum q extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final q f12656a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final q f12657b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final q f12658c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ q[] f12659d = null;

    static {
        q r42 = new q("Active", 0);
        f12656a = r42;
        q r52 = new q("ActiveParent", 1);
        f12657b = r52;
        q r6 = new q("Captured", 2);
        q r7 = new q("Inactive", 3);
        f12658c = r7;
        f12659d = new q[]{r42, r52, r6, r7};
    }

    public static q valueOf(String r12) {
        return (q) Enum.valueOf(q.class, r12);
    }

    public static q[] values() {
        return (q[]) f12659d.clone();
    }

    public final boolean a() {
        int r02 = ordinal();
        if (r02 == 0) goto L14;
        if (r02 != 1) goto L6;
    L12:
        return false;
    L6:
        if (r02 != 2) goto L8;
        return true;
    L8:
        if (r02 == 3) goto L12;
        throw new I0.f();
    L14:
        return true;
    }
}
