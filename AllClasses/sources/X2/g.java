package X2;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f7299a = null;

    static {
        Method r22 = null;
        Object r32 = Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", new Class[0]).invoke(null, new Object[0]);     // Catch: ThreadDeath -> L5 Throwable -> L7
    L8:
        f7299a = r32;
        if (r32 != null) goto L36;
    L16:
        if (r32 == null) goto L40;
        r22 = Class.forName("sun.misc.JavaLangAccess", false, null).getMethod("getStackTraceDepth", new Class[]{Throwable.class});     // Catch: ThreadDeath -> L21 Throwable -> L31
    L21:
        e = move-exception;
        throw e;     // Catch: Throwable -> L32 Throwable -> L32 Throwable -> L32
    L23:
        if (r22 == null) goto L41;
        r22.invoke(r32, new Object[]{new Throwable()});     // Catch: Throwable -> L32 Throwable -> L32 Throwable -> L32
        return;
    L41:
        return;
    L42:
        return;
    L40:
        return;
    L36:
        Class.forName("sun.misc.JavaLangAccess", false, null).getMethod("getStackTraceElement", new Class[]{Throwable.class, Integer.TYPE});     // Catch: ThreadDeath -> L14 Throwable -> L30
    L14:
        e = move-exception;
        throw e;
    L5:
        e = move-exception;
        throw e;
    L7:
        r32 = null;
        goto L8
    }
}
