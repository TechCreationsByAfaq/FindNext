package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class StyleImageMissingCallbackNative implements StyleImageMissingCallback {
    private long peer;

    public static class StyleImageMissingCallbackPeerCleaner implements Runnable {
        private long peer;

        public StyleImageMissingCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            StyleImageMissingCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private StyleImageMissingCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new StyleImageMissingCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.StyleImageMissingCallback
    public native void run(StyleImageMissing r12);
}
