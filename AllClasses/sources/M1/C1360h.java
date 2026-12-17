package m1;

import B3.RunnableC0079d;
import a2.C0620q1;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: m1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1360h implements LocationListener {

    /* renamed from: a, reason: collision with root package name */
    public final LocationManager f13400a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f13401b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f13402c;

    /* renamed from: d, reason: collision with root package name */
    public C0620q1 f13403d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13404e;

    /* renamed from: f, reason: collision with root package name */
    public RunnableC0079d f13405f;

    public C1360h(LocationManager r12, Executor r22, C0620q1 r32) {
        this.f13400a = r12;
        this.f13401b = r22;
        this.f13402c = new Handler(Looper.getMainLooper());
        this.f13403d = r32;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location r52) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f13404e == false) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L9:
        this.f13404e = true;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        C0620q1 r02 = this.f13403d;
        this.f13401b.execute(new RunnableC1356d(r02, r52, 1));
        this.f13403d = null;
        this.f13400a.removeUpdates(this);
        RunnableC0079d r03 = this.f13405f;
        if (r03 == null) goto L18;
        this.f13402c.removeCallbacks(r03);
        this.f13405f = null;
        return;
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String r12) {
        onLocationChanged(null);
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String r12) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String r12, int r22, Bundle r32) {
    }
}
