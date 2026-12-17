package c5;

import com.google.protobuf.AbstractC0891a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/* renamed from: c5.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0834w {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    public static List f(Class r52, List r6, ClassLoader r7, h0 r8) {
        int r02 = 2;
        Class.forName("android.app.Application", false, r7);     // Catch: Exception -> L17
        ?? r72 = new ArrayList();
        Iterator r62 = r6.iterator();
    L6:
        if (r62.hasNext() == false) goto L21;
        Class r22 = (Class) r62.next();
        Object r23 = r22.asSubclass(r52).getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L10 ClassCastException -> L13
    L14:
        if (r23 == null) goto L6;
        r72.add(r23);
        goto L6
    L13:
        r23 = null;
    L10:
        th = move-exception;
        throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", new Object[]{r22.getName(), th}), th);
    L21:
        ArrayList r53 = new ArrayList();
        Iterator r63 = r72.iterator();
    L23:
        if (r63.hasNext() == false) goto L28;
        Object r73 = r63.next();
        if (r8.c(r73) == false) goto L23;
        r53.add(r73);
        goto L23
    L28:
        Collections.sort(r53, Collections.reverseOrder(new E0.M(r8, r02)));
        return Collections.unmodifiableList(r53);
    L17:
        ServiceLoader r64 = ServiceLoader.load(r52, r7);
        if (r64.iterator().hasNext() == true) goto L20;
        r72 = ServiceLoader.load(r52);
        goto L21
    L20:
        r72 = r64;
        goto L21
    }

    public C0830s a() {
        List r02 = b();
        if (r02 == null) goto L7;
        boolean r32 = true;
        if (r02.size() != 1) goto L7;
    L8:
        v0.c.y(r02, "%s does not have exactly one group", r32);
        return (C0830s) r02.get(0);
    L7:
        r32 = false;
        goto L8
    }

    public abstract List b();

    public abstract C0814b c();

    public abstract AbstractC0816d d();

    public abstract Object e();

    public abstract void g(j0 r12, Z r22);

    public abstract void h(j0 r12);

    public abstract void j(AbstractC0891a r12);

    public abstract void l(d0 r12);

    public abstract void m();

    public abstract void n();

    public abstract void o(L r12);

    public abstract void p(List r12);

    public void k() {
    }

    public void i(Z r12) {
    }
}
