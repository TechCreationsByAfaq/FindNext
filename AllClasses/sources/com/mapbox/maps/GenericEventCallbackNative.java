package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class GenericEventCallbackNative implements GenericEventCallback {
    private long peer;

    public static class GenericEventCallbackPeerCleaner implements Runnable {
        private long peer;

        public GenericEventCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            GenericEventCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private GenericEventCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new GenericEventCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.GenericEventCallback
    public native void run(GenericEvent r12);
}
