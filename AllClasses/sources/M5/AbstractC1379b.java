package m5;

/* renamed from: m5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1379b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1378a f13436a = null;

    static {
        Class<?> r6 = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");     // Catch: Throwable -> L5
        Object r7 = null;
    L7:
        if (r6 != null) goto L22;
    L12:
        C1378a r62 = null;
    L13:
        if (r62 == null) goto L15;
        f13436a = r62;
    L16:
        if (r7 == null) goto L28;
        if (Boolean.getBoolean("io.perfmark.PerfMark.debug") == false) goto L29;
        Class<?> r63 = Class.forName("java.util.logging.Logger");     // Catch: Throwable -> L21
        Object r8 = r63.getMethod("getLogger", new Class[]{String.class}).invoke(null, new Object[]{AbstractC1379b.class.getName()});     // Catch: Throwable -> L21
        Class<?> r9 = Class.forName("java.util.logging.Level");     // Catch: Throwable -> L21
        r63.getMethod("log", new Class[]{r9, String.class, Throwable.class}).invoke(r8, new Object[]{r9.getField("FINE").get(null), "Error during PerfMark.<clinit>", r7});     // Catch: Throwable -> L21
        return;
    L29:
        return;
    L30:
        return;
    L28:
        return;
    L15:
        f13436a = new C1378a();
        goto L16
    L22:
        r62 = (C1378a) r6.asSubclass(C1378a.class).getConstructor(new Class[]{C1380c.class}).newInstance(new Object[]{C1378a.f13434a});     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r7 = th;
    L5:
        th = move-exception;
        r7 = th;
        r6 = null;
        goto L7
    }

    public static void a() {
        f13436a.getClass();
    }

    public static void b() {
        f13436a.getClass();
    }

    public static void c() {
        f13436a.getClass();
    }
}
