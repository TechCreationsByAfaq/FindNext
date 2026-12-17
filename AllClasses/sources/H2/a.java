package H2;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.common.zzg;
import e2.RunnableC1016g;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class a implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2777a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2778b;

    public /* synthetic */ a(Object r12, int r22) {
        this.f2777a = r22;
        this.f2778b = r12;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r32) {
        switch(this.f2777a) {
            case 0: goto L13;
            case 1: goto L11;
            case 2: goto L9;
            default: goto L4;
        };
    L4:
        r32.getClass();
        Handler r02 = (Handler) this.f2778b;
        if (r02.post(r32) == false) goto L8;
        return;
    L8:
        throw new RejectedExecutionException(r02 + " is shutting down");
    L9:
        ((ExecutorService) this.f2778b).execute(new RunnableC1016g(r32, 0));
        return;
    L11:
        ((zau) this.f2778b).post(r32);
        return;
    L13:
        ((zzg) this.f2778b).post(r32);
    }

    public a(Looper r22) {
        this.f2777a = 0;
        this.f2778b = new zzg(r22);
    }
}
