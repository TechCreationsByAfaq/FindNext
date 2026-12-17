package K2;

import Y5.AbstractC0551b;
import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class g extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3464a;

    public /* synthetic */ g(String r22) {
        this.f3464a = 1;
        super(r22);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch(this.f3464a) {
            case 0: goto L16;
            default: goto L29;
        };
    L16:
        Process.setThreadPriority(19);
        monitor-enter(this);
    L27:
        wait();     // Catch: Throwable -> L20 InterruptedException -> L22
    L20:
        th = move-exception;
        throw th;
    L22:
        return;
    L29:
        ReentrantLock r02 = Y5.e.f7541h;     // Catch: InterruptedException -> L26
        r02.lock();     // Catch: InterruptedException -> L26
        Y5.e r12 = AbstractC0551b.b();     // Catch: Throwable -> L13
        if (r12 != Y5.e.f7544l) goto L10;
        Y5.e.f7544l = null;     // Catch: Throwable -> L13
        goto L29
    L8:
        r02.unlock();     // Catch: InterruptedException -> L26
        return;
    L10:
        r02.unlock();     // Catch: InterruptedException -> L26
        if (r12 == null) goto L29;
        r12.k();     // Catch: InterruptedException -> L26
    L13:
        th = move-exception;
        r02.unlock();     // Catch: InterruptedException -> L26
        throw th;     // Catch: InterruptedException -> L26
    }

    public /* synthetic */ g(ThreadGroup r22, String r32) {
        this.f3464a = 0;
        super(r22, r32);
    }
}
