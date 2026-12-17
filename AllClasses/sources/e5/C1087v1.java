package e5;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: e5.v1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1087v1 implements B0 {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f11824b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Constructor f11825c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f11826d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final RuntimeException f11827e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Object[] f11828f = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object f11829a;

    static {
        f11824b = Logger.getLogger(C1087v1.class.getName());
        Class<?> r32 = Class.forName("java.util.concurrent.atomic.LongAdder");     // Catch: Throwable -> L14
        Method r42 = r32.getMethod("add", new Class[]{Long.TYPE});     // Catch: Throwable -> L14
        r32.getMethod("sum", new Class[0]);     // Catch: Throwable -> L10
        Constructor<?>[] r33 = r32.getConstructors();     // Catch: Throwable -> L10
        int r52 = r33.length;     // Catch: Throwable -> L10
        int r6 = 0;
    L5:
        if (r6 >= r52) goto L12;
        Constructor<?> r7 = r33[r6];     // Catch: Throwable -> L10
        if (r7.getParameterTypes().length == 0) goto L13;
        r6 = r6 + 1;
    L13:
        th = null;
    L17:
        if (th != null) goto L20;
        if (r7 == null) goto L20;
        f11825c = r7;
        f11826d = r42;
        f11827e = null;
    L21:
        f11828f = new Object[]{1L};
        return;
    L20:
        f11825c = null;
        f11826d = null;
        f11827e = new RuntimeException(th);
        goto L21
    L12:
        r7 = null;
    L10:
        th = th;
    L16:
        f11824b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
        r7 = null;
    L14:
        th = th;
        r42 = null;
        goto L16
    }

    public C1087v1() {
        RuntimeException r02 = f11827e;
        if (r02 == null) goto L19;
        throw r02;
    L19:
        this.f11829a = f11825c.newInstance(new Object[0]);     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L8 InstantiationException -> L10
        return;
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    L10:
        e = move-exception;
        throw new RuntimeException(e);
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // e5.B0
    public final void m() {
        f11826d.invoke(this.f11829a, f11828f);     // Catch: InvocationTargetException -> L4 IllegalAccessException -> L6
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
