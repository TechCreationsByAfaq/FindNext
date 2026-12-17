package i;

import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import r.C1592a;
import r.C1597f;

/* renamed from: i.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1158g {

    /* renamed from: a, reason: collision with root package name */
    public static final int f12373a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final C1597f f12374b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f12375c = null;

    static {
        new ArrayDeque();
        f12373a = -100;
        f12374b = new C1597f(0);
        f12375c = new Object();
    }

    public static void b(LayoutInflaterFactory2C1170s r32) {
        Object r02 = f12375c;
        monitor-enter(r02);
        C1597f r12 = f12374b;     // Catch: Throwable -> L11
        r12.getClass();     // Catch: Throwable -> L11
        C1592a r22 = new C1592a(r12);     // Catch: Throwable -> L11
    L6:
        if (r22.hasNext() == false) goto L13;
        AbstractC1158g r13 = (AbstractC1158g) ((WeakReference) r22.next()).get();     // Catch: Throwable -> L11
        if (r13 == r32) goto L10;
        if (r13 != null) goto L6;
    L10:
        r22.remove();     // Catch: Throwable -> L11
        goto L6
    L13:
        monitor-exit(r02);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public abstract void a();

    public abstract boolean c(int r12);
}
