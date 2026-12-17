package Y3;

import com.google.android.gms.internal.mlkit_common.zzbh;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class h extends zzbh {

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f7503b = null;

    /* renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f7504a;

    static {
        f7503b = new ThreadLocal();
    }

    public h() {
        final ThreadFactory r02 = Executors.defaultThreadFactory();
        int r42 = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor r12 = new ThreadPoolExecutor(r42, r42, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new p(r02));
        this.f7504a = r12;
        r12.allowCoreThreadTimeOut(true);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbh, java.util.concurrent.Executor
    public final void execute(Runnable r42) {
        Deque r02 = (Deque) f7503b.get();
        if (r02 != null) goto L5;
    L11:
        this.f7504a.execute(new o(r42, 1));
        return;
    L5:
        if (r02.size() > 1) goto L11;
        r02.add(r42);
        if (r02.size() > 1) goto L10;
    L8:
        r42.run();
        r02.removeFirst();
        r42 = (Runnable) r02.peekFirst();
        if (r42 != null) goto L8;
        return;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbh, com.google.android.gms.internal.mlkit_common.zzaj
    public final /* synthetic */ Object zza() {
        return this.f7504a;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbh
    public final ExecutorService zzb() {
        return this.f7504a;
    }
}
