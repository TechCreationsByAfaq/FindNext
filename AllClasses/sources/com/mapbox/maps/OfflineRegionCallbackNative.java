package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
final class OfflineRegionCallbackNative implements OfflineRegionCallback {
    private long peer;

    public static class OfflineRegionCallbackPeerCleaner implements Runnable {
        private long peer;

        public OfflineRegionCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineRegionCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private OfflineRegionCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new OfflineRegionCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.OfflineRegionCallback
    public native void run(Expected<String, List<OfflineRegion>> r12);
}
