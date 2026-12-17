package B3;

/* loaded from: classes.dex */
public enum V extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final V f586a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final V f587b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final V f588c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final V f589d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final V f590e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ V[] f591f = null;

    static {
        V r52 = new V("NoChange", 0);
        f586a = r52;
        V r6 = new V("Added", 1);
        f587b = r6;
        V r7 = new V("Removed", 2);
        f588c = r7;
        V r8 = new V("Current", 3);
        f589d = r8;
        V r9 = new V("Reset", 4);
        f590e = r9;
        f591f = new V[]{r52, r6, r7, r8, r9};
    }

    public static V valueOf(String r12) {
        return (V) Enum.valueOf(V.class, r12);
    }

    public static V[] values() {
        return (V[]) f591f.clone();
    }
}
