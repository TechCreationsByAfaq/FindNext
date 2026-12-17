package Q5;

import L5.B;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final List f5964a = null;

    static {
        Iterator r12 = Arrays.asList(new B[]{new M5.b()}).iterator();     // Catch: Throwable -> L6
        kotlin.jvm.internal.l.g(r12, "<this>");
        f5964a = J5.k.b0(new J5.a(new J5.l(r12, 1)));
        return;
    L6:
        th = move-exception;
        throw new ServiceConfigurationError(th.getMessage(), th);
    }
}
