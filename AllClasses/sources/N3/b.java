package N3;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4135a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f4136b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f4137c;

    public b(c r12, int r22, long r32) {
        this.f4137c = r12;
        this.f4135a = r22;
        this.f4136b = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final c r8 = this.f4137c;
        int r12 = this.f4135a;
        final long r52 = this.f4136b;
        monitor-enter(r8);
        final int r7 = r12 - 1;
        final Task r32 = r8.f4140c.c(3 - r7);     // Catch: Throwable -> L8
        final Task r42 = r8.f4141d.b();     // Catch: Throwable -> L8
        Tasks.whenAllComplete(new Task[]{r32, r42}).continueWithTask(r8.f4143f, new a(r8, r32, r42, r52, r7));     // Catch: Throwable -> L8
        monitor-exit(r8);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
