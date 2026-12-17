package com.mapbox.common.location;

import android.os.Looper;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.Cancelable;

/* loaded from: classes.dex */
final class LocationProviderNative implements LocationProvider {
    protected long peer;

    public static class LocationProviderPeerCleaner implements Runnable {
        private long peer;

        public LocationProviderPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationProviderNative.cleanNativePeer(this.peer);
        }
    }

    public LocationProviderNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new LocationProviderPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.location.LocationProvider
    public native void addLocationObserver(LocationObserver r12);

    @Override // com.mapbox.common.location.LocationProvider
    public void addLocationObserver(LocationObserver r12, Looper r22) {
    }

    @Override // com.mapbox.common.location.LocationProvider
    public Cancelable getLastLocation(GetLocationCallback r12) {
        return null;
    }

    @Override // com.mapbox.common.location.LocationProvider
    public native void removeLocationObserver(LocationObserver r12);
}
