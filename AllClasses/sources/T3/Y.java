package T3;

/* loaded from: classes.dex */
public enum Y extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final Y f6907a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Y f6908b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Y f6909c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Y f6910d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ Y[] f6911e = null;

    static {
        Y r42 = new Y("COMPOSITE_FILTER", 0);
        f6907a = r42;
        Y r52 = new Y("FIELD_FILTER", 1);
        f6908b = r52;
        Y r6 = new Y("UNARY_FILTER", 2);
        f6909c = r6;
        Y r7 = new Y("FILTERTYPE_NOT_SET", 3);
        f6910d = r7;
        f6911e = new Y[]{r42, r52, r6, r7};
    }

    public static Y valueOf(String r12) {
        return (Y) Enum.valueOf(Y.class, r12);
    }

    public static Y[] values() {
        return (Y[]) f6911e.clone();
    }
}
