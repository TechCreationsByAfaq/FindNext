package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class TileStoreImportProgressCallbackNative implements TileStoreImportProgressCallback {
    private long peer;

    public static class TileStoreImportProgressCallbackPeerCleaner implements Runnable {
        private long peer;

        public TileStoreImportProgressCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreImportProgressCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private TileStoreImportProgressCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new TileStoreImportProgressCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.TileStoreImportProgressCallback
    public native void run(TileStoreImportProgress r12);
}
