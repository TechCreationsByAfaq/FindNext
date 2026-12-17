package com.mapbox.common.location;

import com.mapbox.common.location.BaseDeviceLocationProvider;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10933a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10934b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10935c;

    public /* synthetic */ d(int r12, Object r22, Object r32) {
        this.f10933a = r12;
        this.f10934b = r22;
        this.f10935c = r32;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10933a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        List r02 = (List) this.f10935c;
        BaseLocationProvider.a((LocationObserver) this.f10934b, r02);
        return;
    L6:
        AndroidDeviceLocationProvider.b((BaseDeviceLocationProvider.LocationCancelable) this.f10934b, (GetLocationCallback) this.f10935c);
        return;
    L8:
        AndroidDeviceLocationProvider.c((BaseDeviceLocationProvider.LocationCancelable) this.f10934b, (GetLocationCallback) this.f10935c);
        return;
    L10:
        GoogleDeviceLocationProvider$getLastLocation$1$1.b((BaseDeviceLocationProvider.LocationCancelable) this.f10934b, (GetLocationCallback) this.f10935c);
    }
}
