package o1;

import android.os.Process;

/* loaded from: classes.dex */
public final class g extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final int f14102a;

    public g(Runnable r22) {
        super(r22, "fonts-androidx");
        this.f14102a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f14102a);
        super.run();
    }
}
