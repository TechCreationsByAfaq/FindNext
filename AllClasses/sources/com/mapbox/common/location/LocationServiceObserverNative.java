package com.mapbox.common.location;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class LocationServiceObserverNative implements LocationServiceObserver {
    protected long peer;

    public static class LocationServiceObserverPeerCleaner implements Runnable {
        private long peer;

        public LocationServiceObserverPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationServiceObserverNative.cleanNativePeer(this.peer);
        }
    }

    public LocationServiceObserverNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new LocationServiceObserverPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.location.LocationServiceObserver
    public native void onAccuracyAuthorizationChanged(AccuracyAuthorization r12);

    @Override // com.mapbox.common.location.LocationServiceObserver
    public native void onAvailabilityChanged(boolean r12);

    @Override // com.mapbox.common.location.LocationServiceObserver
    public native void onPermissionStatusChanged(PermissionStatus r12);
}
