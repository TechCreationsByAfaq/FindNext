package S1;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;
import x2.C1932d;

/* loaded from: classes.dex */
public final class f extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message r42) {
        e r02 = (e) r42.obj;
        int r43 = r42.what;
        if (r43 != 1) goto L5;
        a r44 = r02.f6727a;
        Object r03 = r02.f6728b[0];
        if (r44.f6719d.get() == false) goto L18;
        CountDownLatch r04 = r44.f6721f;
        C1932d r12 = r44.f6722l;     // Catch: Throwable -> L15
        if (r12.f16842h != r44) goto L14;
        SystemClock.uptimeMillis();     // Catch: Throwable -> L15
        r12.f16842h = null;     // Catch: Throwable -> L15
        r12.c();     // Catch: Throwable -> L15
    L14:
        r04.countDown();
    L21:
        r44.f6718c = 3;
        return;
    L15:
        th = move-exception;
        r04.countDown();
        throw th;
    L18:
        CountDownLatch r13 = r44.f6721f;
        r44.f6722l.b(r44, r03);     // Catch: Throwable -> L23
        r13.countDown();
    L23:
        th = move-exception;
        r13.countDown();
        throw th;
    L5:
        if (r43 != 2) goto L31;
        r02.f6727a.getClass();
        return;
    }
}
