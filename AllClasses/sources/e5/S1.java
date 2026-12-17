package e5;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class S1 implements Executor {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f11489c = null;

    /* renamed from: a, reason: collision with root package name */
    public boolean f11490a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayDeque f11491b;

    static {
        f11489c = Logger.getLogger(S1.class.getName());
    }

    public final void a() {
    L2:
        Runnable r02 = (Runnable) this.f11491b.poll();
        if (r02 == null) goto L8;
        r02.run();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        f11489c.log(Level.SEVERE, "Exception while executing runnable " + r02, th);
        goto L2
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r7) {
        v0.c.t(r7, "'task' must not be null.");
        if (this.f11490a == true) goto L22;
        this.f11490a = true;
        r7.run();     // Catch: Throwable -> L10
        if (this.f11491b == null) goto L9;
    L8:
        a();
    L9:
        this.f11490a = false;
        return;
    L10:
        th = move-exception;
        f11489c.log(Level.SEVERE, "Exception while executing runnable " + r7, th);     // Catch: Throwable -> L15
        if (this.f11491b == null) goto L9;
    L15:
        th = move-exception;
        if (this.f11491b == null) goto L19;
        a();
    L19:
        this.f11490a = false;
        throw th;
    L22:
        if (this.f11491b != null) goto L24;
        this.f11491b = new ArrayDeque(4);
    L24:
        this.f11491b.add(r7);
    }
}
