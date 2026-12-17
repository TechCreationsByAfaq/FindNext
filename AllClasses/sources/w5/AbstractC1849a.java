package w5;

import java.lang.reflect.Method;
import kotlin.jvm.internal.l;

/* renamed from: w5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1849a {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f16370a = null;

    static {
        Method[] r12 = Throwable.class.getMethods();
        l.d(r12);
        int r22 = r12.length;
        int r32 = 0;
        int r42 = 0;
    L3:
        Method r52 = null;
        Class<?> r53 = null;
        if (r42 >= r22) goto L14;
        Method r6 = r12[r42];
        if (l.c(r6.getName(), "addSuppressed") == false) goto L13;
        Class<?>[] r7 = r6.getParameterTypes();
        l.f(r7, "getParameterTypes(...)");
        if (r7.length != 1) goto L11;
        r53 = r7[0];
    L11:
        if (l.c(r53, Throwable.class) == false) goto L13;
        r52 = r6;
    L13:
        r42 = r42 + 1;
    L14:
        f16370a = r52;
        int r02 = r12.length;
    L15:
        if (r32 >= r02) goto L27;
        if (l.c(r12[r32].getName(), "getSuppressed") == true) goto L20;
        r32 = r32 + 1;
        goto L15
    L20:
        return;
    }
}
