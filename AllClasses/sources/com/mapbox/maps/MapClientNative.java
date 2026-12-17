package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class MapClientNative implements MapClient {
    protected long peer;

    public static class MapClientPeerCleaner implements Runnable {
        private long peer;

        public MapClientPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapClientNative.cleanNativePeer(this.peer);
        }
    }

    public MapClientNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new MapClientPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.MapClient
    public native void scheduleRepaint();
}
