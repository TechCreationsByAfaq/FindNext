package v3;

/* loaded from: classes.dex */
public enum r extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final r f16232a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final r f16233b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ r[] f16234c = null;

    static {
        r r22 = new r("ADDED", 0);
        f16232a = r22;
        r r32 = new r("REMOVED", 1);
        f16233b = r32;
        f16234c = new r[]{r22, r32};
    }

    public static r valueOf(String r12) {
        return (r) Enum.valueOf(r.class, r12);
    }

    public static r[] values() {
        return (r[]) f16234c.clone();
    }
}
