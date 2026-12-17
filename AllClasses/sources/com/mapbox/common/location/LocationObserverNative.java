package com.mapbox.common.location;

import com.mapbox.bindgen.CleanerService;
import java.util.List;

/* loaded from: classes.dex */
final class LocationObserverNative implements LocationObserver {
    protected long peer;

    public static class LocationObserverPeerCleaner implements Runnable {
        private long peer;

        public LocationObserverPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationObserverNative.cleanNativePeer(this.peer);
        }
    }

    public LocationObserverNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new LocationObserverPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.location.LocationObserver
    public native void onLocationUpdateReceived(List<Location> r12);
}
