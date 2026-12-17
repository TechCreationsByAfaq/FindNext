package e5;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class A0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f11223b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f11224a;

    static {
        f11223b = Logger.getLogger(A0.class.getName());
    }

    public A0(Runnable r12) {
        this.f11224a = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable r02 = this.f11224a;
        r02.run();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        f11223b.log(Level.SEVERE, "Exception while executing runnable " + r02, th);
        Object r03 = X2.g.f7299a;
        if ((th instanceof RuntimeException) == true) goto L15;
        if ((th instanceof Error) == true) goto L13;
        throw new AssertionError(th);
    L13:
        throw ((Error) th);
    L15:
        throw ((RuntimeException) th);
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.f11224a + ")";
    }
}
