package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* loaded from: classes.dex */
final class TileRegionTilesetsCallbackNative implements TileRegionTilesetsCallback {
    private long peer;

    public static class TileRegionTilesetsCallbackPeerCleaner implements Runnable {
        private long peer;

        public TileRegionTilesetsCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileRegionTilesetsCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private TileRegionTilesetsCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new TileRegionTilesetsCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.TileRegionTilesetsCallback
    public native void run(Expected<TileRegionError, TilesetDescriptor> r12);
}
