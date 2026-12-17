package N5;

import v.AbstractC1816w;

/* loaded from: classes.dex */
public enum a extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4295a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final a f4296b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final a f4297c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f4298d = null;

    static {
        a r32 = new a("SUSPEND", 0);
        f4295a = r32;
        a r42 = new a("DROP_OLDEST", 1);
        f4296b = r42;
        a r52 = new a("DROP_LATEST", 2);
        f4297c = r52;
        a[] r6 = {r32, r42, r52};
        f4298d = r6;
        AbstractC1816w.e(r6);
    }

    public static a valueOf(String r12) {
        return (a) Enum.valueOf(a.class, r12);
    }

    public static a[] values() {
        return (a[]) f4298d.clone();
    }
}
