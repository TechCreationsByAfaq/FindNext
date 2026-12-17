package O1;

import K2.h;
import S.AbstractC0477j0;
import S.R0;
import androidx.lifecycle.InterfaceC0703t;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import o5.C1509i;
import o5.InterfaceC1501a;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0477j0 f4471a = null;

    static {
        Object r02 = null;
        ClassLoader r12 = InterfaceC0703t.class.getClassLoader();     // Catch: Throwable -> L9
        l.d(r12);     // Catch: Throwable -> L9
        Method r13 = r12.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", new Class[0]);     // Catch: Throwable -> L9
        Annotation[] r32 = r13.getAnnotations();     // Catch: Throwable -> L9
        int r42 = r32.length;     // Catch: Throwable -> L9
        int r52 = 0;
    L4:
        if (r52 >= r42) goto L11;
        if ((r32[r52] instanceof InterfaceC1501a) == true) goto L7;
        r52 = r52 + 1;     // Catch: Throwable -> L9
    L7:
        Object r14 = null;
    L17:
        if ((r14 instanceof C1509i) == true) goto L20;
        r02 = r14;
    L20:
        AbstractC0477j0 r03 = (AbstractC0477j0) r02;
        if (r03 != null) goto L23;
        r03 = new R0(e.f4470a);
    L23:
        f4471a = r03;
        return;
    L11:
        Object r15 = r13.invoke(null, new Object[0]);     // Catch: Throwable -> L9
        if ((r15 instanceof AbstractC0477j0) == false) goto L7;
        r14 = (AbstractC0477j0) r15;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        r14 = h.s(th);
        goto L17
    }
}
