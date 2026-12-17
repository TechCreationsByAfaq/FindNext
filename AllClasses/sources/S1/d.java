package S1;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class d extends FutureTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f6726a;

    public d(a r12, c r22) {
        this.f6726a = r12;
        super(r22);
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        a r12 = this.f6726a;
        Object r22 = get();     // Catch: Throwable -> L7 CancellationException -> L10 ExecutionException -> L13 InterruptedException -> L16
        if (r12.f6720e.get() == true) goto L21;
        r12.a(r22);     // Catch: Throwable -> L7 CancellationException -> L10 ExecutionException -> L13 InterruptedException -> L16
        goto L11
    L24:
        return;
    L21:
        return;
    L16:
        e = move-exception;
        Log.w("AsyncTask", e);
        return;
    L13:
        e = move-exception;
        throw new RuntimeException("An error occurred while executing doInBackground()", e.getCause());
    L7:
        th = move-exception;
        throw new RuntimeException("An error occurred while executing doInBackground()", th);
    L11:
        if (r12.f6720e.get() == true) goto L22;
        r12.a(null);
        return;
    }
}
