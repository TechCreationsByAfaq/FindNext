package com.mapbox.common.location;

import com.mapbox.common.location.BaseDeviceLocationProvider;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10929a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseDeviceLocationProvider.LocationCancelable f10930b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GetLocationCallback f10931c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.location.Location f10932d;

    public /* synthetic */ c(BaseDeviceLocationProvider.LocationCancelable r12, GetLocationCallback r22, android.location.Location r32, int r42) {
        this.f10929a = r42;
        this.f10930b = r12;
        this.f10931c = r22;
        this.f10932d = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10929a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        GetLocationCallback r02 = this.f10931c;
        android.location.Location r12 = this.f10932d;
        AndroidDeviceLocationProvider.d(this.f10930b, r02, r12);
        return;
    L6:
        android.location.Location r03 = this.f10932d;
        GoogleDeviceLocationProvider$getLastLocation$1$1.c(this.f10930b, this.f10931c, r03);
    }
}
