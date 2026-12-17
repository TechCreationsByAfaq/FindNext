package e5;

/* renamed from: e5.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1082u extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1082u f11816a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1082u f11817b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1082u f11818c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1082u f11819d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC1082u[] f11820e = null;

    static {
        EnumC1082u r42 = new EnumC1082u("PROCESSED", 0);
        f11816a = r42;
        EnumC1082u r52 = new EnumC1082u("REFUSED", 1);
        f11817b = r52;
        EnumC1082u r6 = new EnumC1082u("DROPPED", 2);
        f11818c = r6;
        EnumC1082u r7 = new EnumC1082u("MISCARRIED", 3);
        f11819d = r7;
        f11820e = new EnumC1082u[]{r42, r52, r6, r7};
    }

    public static EnumC1082u valueOf(String r12) {
        return (EnumC1082u) Enum.valueOf(EnumC1082u.class, r12);
    }

    public static EnumC1082u[] values() {
        return (EnumC1082u[]) f11820e.clone();
    }
}
