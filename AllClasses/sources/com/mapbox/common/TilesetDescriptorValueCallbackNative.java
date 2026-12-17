package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;

/* loaded from: classes.dex */
final class TilesetDescriptorValueCallbackNative implements TilesetDescriptorValueCallback {
    private long peer;

    public static class TilesetDescriptorValueCallbackPeerCleaner implements Runnable {
        private long peer;

        public TilesetDescriptorValueCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TilesetDescriptorValueCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private TilesetDescriptorValueCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new TilesetDescriptorValueCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.TilesetDescriptorValueCallback
    public native void run(Expected<String, Value> r12);
}
