package com.mapbox.common.location;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class LocationServiceFactory {
    protected long peer;

    public static class LocationServiceFactoryPeerCleaner implements Runnable {
        private long peer;

        public LocationServiceFactoryPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationServiceFactory.cleanNativePeer(this.peer);
        }
    }

    public LocationServiceFactory(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static LocationService getOrCreate() {
        return LocationServiceImpl.createPlatformLocationService();
    }

    public static native void reset();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new LocationServiceFactoryPeerCleaner(r32));
    }
}
