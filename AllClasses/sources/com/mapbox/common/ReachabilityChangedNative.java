package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class ReachabilityChangedNative implements ReachabilityChanged {
    private long peer;

    public static class ReachabilityChangedPeerCleaner implements Runnable {
        private long peer;

        public ReachabilityChangedPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            ReachabilityChangedNative.cleanNativePeer(this.peer);
        }
    }

    private ReachabilityChangedNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new ReachabilityChangedPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.ReachabilityChanged
    public native void run(NetworkStatus r12);
}
