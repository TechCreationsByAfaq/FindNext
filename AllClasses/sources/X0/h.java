package X0;

/* loaded from: classes.dex */
public enum h extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final h f7269a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final h f7270b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ h[] f7271c = null;

    static {
        h r22 = new h("Ltr", 0);
        f7269a = r22;
        h r32 = new h("Rtl", 1);
        f7270b = r32;
        f7271c = new h[]{r22, r32};
    }

    public static h valueOf(String r12) {
        return (h) Enum.valueOf(h.class, r12);
    }

    public static h[] values() {
        return (h[]) f7271c.clone();
    }
}
