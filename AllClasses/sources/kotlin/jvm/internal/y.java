package kotlin.jvm.internal;

/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final z f12982a = null;

    static {
        z r02 = null;
        r02 = (z) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();     // Catch: Throwable -> L10
    L5:
        if (r02 != null) goto L8;
        r02 = new z();
    L8:
        f12982a = r02;
    }

    public static e a(Class r12) {
        f12982a.getClass();
        return new e(r12);
    }
}
