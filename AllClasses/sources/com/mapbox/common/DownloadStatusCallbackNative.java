package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class DownloadStatusCallbackNative implements DownloadStatusCallback {
    private long peer;

    public static class DownloadStatusCallbackPeerCleaner implements Runnable {
        private long peer;

        public DownloadStatusCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            DownloadStatusCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private DownloadStatusCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new DownloadStatusCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.DownloadStatusCallback
    public native void run(DownloadStatus r12);
}
