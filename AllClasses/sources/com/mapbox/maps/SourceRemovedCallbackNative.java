package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class SourceRemovedCallbackNative implements SourceRemovedCallback {
    private long peer;

    public static class SourceRemovedCallbackPeerCleaner implements Runnable {
        private long peer;

        public SourceRemovedCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            SourceRemovedCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private SourceRemovedCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new SourceRemovedCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.SourceRemovedCallback
    public native void run(SourceRemoved r12);
}
