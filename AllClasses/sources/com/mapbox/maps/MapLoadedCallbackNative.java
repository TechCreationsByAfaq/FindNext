package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class MapLoadedCallbackNative implements MapLoadedCallback {
    private long peer;

    public static class MapLoadedCallbackPeerCleaner implements Runnable {
        private long peer;

        public MapLoadedCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapLoadedCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private MapLoadedCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new MapLoadedCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.MapLoadedCallback
    public native void run(MapLoaded r12);
}
