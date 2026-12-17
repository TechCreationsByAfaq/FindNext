package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class PerformanceStatisticsCallbackNative implements PerformanceStatisticsCallback {
    private long peer;

    public static class PerformanceStatisticsCallbackPeerCleaner implements Runnable {
        private long peer;

        public PerformanceStatisticsCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            PerformanceStatisticsCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private PerformanceStatisticsCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new PerformanceStatisticsCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.PerformanceStatisticsCallback
    public native void run(PerformanceStatistics r12);
}
