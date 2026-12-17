package S5;

import Q5.t;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6800a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final long f6801b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final int f6802c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f6803d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final long f6804e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static final g f6805f = null;

    static {
        int r12 = t.f5999a;
        String r02 = System.getProperty("kotlinx.coroutines.scheduler.default.name");     // Catch: SecurityException -> L5
    L6:
        if (r02 != null) goto L8;
        r02 = "DefaultDispatcher";
    L8:
        f6800a = r02;
        f6801b = Q5.a.k("kotlinx.coroutines.scheduler.resolution.ns", 100000, 1, Long.MAX_VALUE);
        int r03 = t.f5999a;
        if (r03 >= 2) goto L11;
        r03 = 2;
    L11:
        f6802c = Q5.a.l(r03, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f6803d = Q5.a.l(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f6804e = TimeUnit.SECONDS.toNanos(Q5.a.k("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 1, Long.MAX_VALUE));
        f6805f = g.f6795a;
        return;
    L5:
        r02 = null;
        goto L6
    }
}
