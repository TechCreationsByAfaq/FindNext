package S1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6723a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f6724b;

    public b(int r22) {
        this.f6723a = r22;
        switch(r22) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f6724b = new AtomicInteger(1);
        return;
    L6:
        this.f6724b = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r42) {
        switch(this.f6723a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        Thread r02 = new Thread(r42);
        r02.setName("arch_disk_io_" + this.f6724b.getAndIncrement());
        return r02;
    L7:
        return new Thread(r42, "ModernAsyncTask #" + this.f6724b.getAndIncrement());
    }
}
