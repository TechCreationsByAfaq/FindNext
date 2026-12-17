package N3;

import B3.B;
import C.y;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f4149d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final U1.c f4150e = null;

    /* renamed from: a, reason: collision with root package name */
    public final Executor f4151a;

    /* renamed from: b, reason: collision with root package name */
    public final q f4152b;

    /* renamed from: c, reason: collision with root package name */
    public Task f4153c;

    static {
        f4149d = new HashMap();
        f4150e = new U1.c();
    }

    public e(Executor r12, q r22) {
        this.f4151a = r12;
        this.f4152b = r22;
        this.f4153c = null;
    }

    public static Object a(Task r32, TimeUnit r42) {
        y r02 = new y(6);
        Executor r12 = f4150e;
        r32.addOnSuccessListener(r12, r02);
        r32.addOnFailureListener(r12, r02);
        r32.addOnCanceledListener(r12, r02);
        if (((CountDownLatch) r02.f877b).await(5, r42) == false) goto L11;
        if (r32.isSuccessful() == false) goto L9;
        return r32.getResult();
    L9:
        throw new ExecutionException(r32.getException());
    L11:
        throw new TimeoutException("Task await timed out.");
    }

    public static synchronized e d(Executor r42, q r52) {
        monitor-enter(e.class);
        String r12 = r52.f4219b;     // Catch: Throwable -> L7
        HashMap r22 = f4149d;     // Catch: Throwable -> L7
        if (r22.containsKey(r12) == true) goto L9;
        r22.put(r12, new e(r42, r52));     // Catch: Throwable -> L7
    L9:
        e r43 = (e) r22.get(r12);     // Catch: Throwable -> L7
        monitor-exit(e.class);
        return r43;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized Task b() {
        monitor-enter(this);
        Task r02 = this.f4153c;     // Catch: Throwable -> L10
        if (r02 != null) goto L6;
    L12:
        Executor r03 = this.f4151a;     // Catch: Throwable -> L10
        q r12 = this.f4152b;     // Catch: Throwable -> L10
        Objects.requireNonNull(r12);     // Catch: Throwable -> L10
        this.f4153c = Tasks.call(r03, new B(r12, 3));     // Catch: Throwable -> L10
    L13:
        Task r04 = this.f4153c;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r04;
    L6:
        if (r02.isComplete() == false) goto L13;
        if (this.f4153c.isSuccessful() == true) goto L13;
    L10:
        th = move-exception;
        throw th;
    }

    public final g c() {
        monitor-enter(this);
        Task r02 = this.f4153c;     // Catch: Throwable -> L10
        if (r02 != null) goto L6;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L10
        return (g) a(b(), TimeUnit.SECONDS);
    L19:
        e = move-exception;
        Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e);
        return null;
    L6:
        if (r02.isSuccessful() == false) goto L12;
        g r03 = (g) this.f4153c.getResult();     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return r03;
    L10:
        th = move-exception;
        throw th;
    }
}
