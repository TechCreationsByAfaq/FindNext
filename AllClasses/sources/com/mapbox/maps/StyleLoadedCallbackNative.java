package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class StyleLoadedCallbackNative implements StyleLoadedCallback {
    private long peer;

    public static class StyleLoadedCallbackPeerCleaner implements Runnable {
        private long peer;

        public StyleLoadedCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            StyleLoadedCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private StyleLoadedCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new StyleLoadedCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.StyleLoadedCallback
    public native void run(StyleLoaded r12);
}
