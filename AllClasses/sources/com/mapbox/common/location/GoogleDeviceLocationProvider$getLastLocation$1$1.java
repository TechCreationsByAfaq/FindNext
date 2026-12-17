package com.mapbox.common.location;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.location.BaseDeviceLocationProvider;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class GoogleDeviceLocationProvider$getLastLocation$1$1 extends m implements B5.a {
    final /* synthetic */ GetLocationCallback $callback;
    final /* synthetic */ BaseDeviceLocationProvider.LocationCancelable $cancelable;
    final /* synthetic */ Task<android.location.Location> $it;

    public GoogleDeviceLocationProvider$getLastLocation$1$1(Task<android.location.Location> r12, BaseDeviceLocationProvider.LocationCancelable r22, GetLocationCallback r32) {
        this.$it = r12;
        this.$cancelable = r22;
        this.$callback = r32;
        super(0);
    }

    public static /* synthetic */ void b(BaseDeviceLocationProvider.LocationCancelable r02, GetLocationCallback r12) {
        invoke$lambda$1(r02, r12);
    }

    public static /* synthetic */ void c(BaseDeviceLocationProvider.LocationCancelable r02, GetLocationCallback r12, android.location.Location r22) {
        invoke$lambda$0(r02, r12, r22);
    }

    private static final void invoke$lambda$0(BaseDeviceLocationProvider.LocationCancelable r12, GetLocationCallback r22, android.location.Location r32) {
        l.g(r12, "$cancelable");
        l.g(r22, "$callback");
        r12.invokeIfNotCanceled(new GoogleDeviceLocationProvider$getLastLocation$1$1$1$1(r22, r32));
    }

    private static final void invoke$lambda$1(BaseDeviceLocationProvider.LocationCancelable r12, GetLocationCallback r22) {
        l.g(r12, "$cancelable");
        l.g(r22, "$callback");
        r12.invokeIfNotCanceled(new GoogleDeviceLocationProvider$getLastLocation$1$1$2$1(r22));
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m19invoke();
        return C1514n.f14137a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m19invoke() {
        if (this.$it.isCanceled() == false) goto L7;
        MapboxCommonLogger.INSTANCE.logW$common_release("GoogleDeviceLocationProvider", "The operation to get last location from GoogleFusedLocationProvider was cancelled.");
        return;
    L7:
        if (this.$it.isSuccessful() == false) goto L12;
        android.location.Location r02 = this.$it.getResult();
        if (r02 == null) goto L12;
        new Handler(Looper.getMainLooper()).post(new c(this.$cancelable, this.$callback, r02, 0));
        return;
    L12:
        int r42 = 0;
        new Handler(Looper.getMainLooper()).post(new d(r42, this.$cancelable, this.$callback));
    }
}
