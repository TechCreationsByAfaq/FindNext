package Y3;

import L5.C0;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.mlkit_common.zza;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f7497b = null;

    /* renamed from: c, reason: collision with root package name */
    public static f f7498c;

    /* renamed from: a, reason: collision with root package name */
    public final zza f7499a;

    static {
        f7497b = new Object();
    }

    public f(Looper r22) {
        this.f7499a = new zza(r22);
    }

    public static f a() {
        Object r02 = f7497b;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f7498c != null) goto L9;
        HandlerThread r12 = new HandlerThread("MLHandler", 9);     // Catch: Throwable -> L7
        r12.start();     // Catch: Throwable -> L7
        f7498c = new f(r12.getLooper());     // Catch: Throwable -> L7
    L9:
        f r13 = f7498c;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r13;
    }

    public static Task b(Callable r32) {
        TaskCompletionSource r02 = new TaskCompletionSource();
        C0 r12 = new C0(4, r32, r02);
        n.f7515a.execute(r12);
        return r02.getTask();
    }
}
