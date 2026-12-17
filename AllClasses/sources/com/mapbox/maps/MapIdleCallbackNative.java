package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class MapIdleCallbackNative implements MapIdleCallback {
    private long peer;

    public static class MapIdleCallbackPeerCleaner implements Runnable {
        private long peer;

        public MapIdleCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapIdleCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private MapIdleCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new MapIdleCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.MapIdleCallback
    public native void run(MapIdle r12);
}
