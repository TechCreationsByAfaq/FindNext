package Q;

/* loaded from: classes.dex */
public enum u extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final u f5735a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ u[] f5736b = null;

    static {
        u r22 = new u("Filled", 0);
        u r32 = new u("Outlined", 1);
        f5735a = r32;
        f5736b = new u[]{r22, r32};
    }

    public static u valueOf(String r12) {
        return (u) Enum.valueOf(u.class, r12);
    }

    public static u[] values() {
        return (u[]) f5736b.clone();
    }
}
