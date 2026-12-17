package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class TileRegionEstimateProgressCallbackNative implements TileRegionEstimateProgressCallback {
    private long peer;

    public static class TileRegionEstimateProgressCallbackPeerCleaner implements Runnable {
        private long peer;

        public TileRegionEstimateProgressCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileRegionEstimateProgressCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private TileRegionEstimateProgressCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new TileRegionEstimateProgressCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.TileRegionEstimateProgressCallback
    public native void run(TileRegionEstimateProgress r12);
}
