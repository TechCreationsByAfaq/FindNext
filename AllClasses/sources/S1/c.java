package S1;

import android.os.Binder;
import android.os.Process;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class c implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f6725a;

    public c(a r12) {
        this.f6725a = r12;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        a r02 = this.f6725a;
        r02.f6720e.set(true);
        Process.setThreadPriority(10);     // Catch: Throwable -> L6
        r02.f6722l.d();     // Catch: Throwable -> L6
        Binder.flushPendingCommands();     // Catch: Throwable -> L6
        r02.a(null);
        return null;
    L6:
        th = move-exception;
        r02.f6719d.set(true);     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        r02.a(null);
        throw th;
    }
}
