package Q5;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final M5.d f5990a = null;

    static {
        int r02 = 1;
        int r22 = t.f5999a;
        Object r23 = null;
        String r12 = System.getProperty("kotlinx.coroutines.fast.service.loader");     // Catch: SecurityException -> L5
    L6:
        if (r12 == null) goto L31;
        Boolean.parseBoolean(r12);
    L31:
        Iterator r13 = Arrays.asList(new M5.a[]{new M5.a()}).iterator();     // Catch: Throwable -> L28
        kotlin.jvm.internal.l.g(r13, "<this>");
        Iterator r03 = J5.k.b0(new J5.a(new J5.l(r13, r02))).iterator();
        if (r03.hasNext() == false) goto L19;
        r23 = r03.next();
        if (r03.hasNext() == false) goto L19;
        ((M5.a) r23).getClass();
    L16:
        ((M5.a) r03.next()).getClass();
        if (r03.hasNext() == true) goto L16;
    L19:
        if (((M5.a) r23) == null) goto L27;
        Looper r04 = Looper.getMainLooper();
        if (r04 == null) goto L25;
        f5990a = new M5.d(M5.e.a(r04));
        return;
    L25:
        throw new IllegalStateException("The main looper is not available");
    L27:
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    L28:
        th = move-exception;
        throw new ServiceConfigurationError(th.getMessage(), th);
    L5:
        r12 = null;
        goto L6
    }
}
