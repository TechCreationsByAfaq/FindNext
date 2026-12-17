package m1;

import B3.RunnableC0079d;
import I.r;
import a2.C0620q1;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Looper;
import android.os.SystemClock;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: m1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1363k {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13407a = 0;

    static {
        new WeakHashMap();
    }

    public static void a(LocationManager r8, String r9, CancellationSignal r10, Executor r11, C0620q1 r12) {
        if (Build.VERSION.SDK_INT < 30) goto L6;
        AbstractC1359g.a(r8, r9, r10, r11, r12);
        return;
    L6:
        r10.throwIfCanceled();
        Location r02 = r8.getLastKnownLocation(r9);
        if (r02 != null) goto L9;
    L12:
        C1360h r03 = new C1360h(r8, r11, r12);
        r8.requestLocationUpdates(r9, 0, 0.0f, r03, Looper.getMainLooper());
        r10.setOnCancelListener(new r(r03, 2));
        monitor-enter(r03);
    L18:
        th = move-exception;
        throw th;
    L15:
        if (r03.f13404e == false) goto L20;
        monitor-exit(r03);     // Catch: Throwable -> L18
        return;
    L20:
        RunnableC0079d r82 = new RunnableC0079d(r03, 26);     // Catch: Throwable -> L18
        r03.f13405f = r82;     // Catch: Throwable -> L18
        r03.f13402c.postDelayed(r82, 30000);     // Catch: Throwable -> L18
        monitor-exit(r03);     // Catch: Throwable -> L18
        return;
    L9:
        if ((SystemClock.elapsedRealtime() - TimeUnit.NANOSECONDS.toMillis(r02.getElapsedRealtimeNanos())) >= 10000) goto L12;
        r11.execute(new RunnableC1356d(r12, r02, 0));
    }
}
