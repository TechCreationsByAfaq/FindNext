package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;

/* loaded from: classes.dex */
final class TileStoreImportCompleteCallbackNative implements TileStoreImportCompleteCallback {
    private long peer;

    public static class TileStoreImportCompleteCallbackPeerCleaner implements Runnable {
        private long peer;

        public TileStoreImportCompleteCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreImportCompleteCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private TileStoreImportCompleteCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new TileStoreImportCompleteCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.TileStoreImportCompleteCallback
    public native void run(Expected<TileStoreImportError, None> r12);
}
