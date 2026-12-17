package C3;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class d implements Runnable, ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final CountDownLatch f909a;

    /* renamed from: b, reason: collision with root package name */
    public Runnable f910b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f911c;

    public d(e r22) {
        this.f911c = r22;
        this.f909a = new CountDownLatch(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r42) {
        if (this.f910b != null) goto L5;
        boolean r02 = true;
    L6:
        D5.b.B(r02, "Only one thread may be created in an AsyncQueue.", new Object[0]);
        this.f910b = r42;
        this.f909a.countDown();
        return this.f911c.f913b;
    L5:
        r02 = false;
        goto L6
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f909a.await();     // Catch: InterruptedException -> L4
    L5:
        this.f910b.run();
        return;
    L4:
        Thread.currentThread().interrupt();
        goto L5
    }
}
