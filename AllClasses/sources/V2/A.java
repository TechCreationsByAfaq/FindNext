package V2;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public abstract class A implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f7093a;

    public A() {
        this.f7093a = null;
    }

    public void a(Exception r22) {
        TaskCompletionSource r02 = this.f7093a;
        if (r02 == null) goto L6;
        r02.trySetException(r22);
        return;
    }

    public abstract void b();

    public final TaskCompletionSource c() {
        return this.f7093a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        a(e);
    }

    public A(TaskCompletionSource r12) {
        this.f7093a = r12;
    }
}
