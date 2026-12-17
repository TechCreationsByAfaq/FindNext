package U1;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7019a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7020b;

    public /* synthetic */ g(Context r12, int r22) {
        this.f7019a = r22;
        this.f7020b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f7019a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        c r02 = new c();
        W3.a r12 = e.f7009a;
        e.t(this.f7020b, r02, r12, false);
        return;
    L6:
        new ThreadPoolExecutor(0, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new g(this.f7020b, 1));
    }
}
