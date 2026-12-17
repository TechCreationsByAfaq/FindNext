package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* loaded from: classes.dex */
final class MovementInfoCallbackNative implements MovementInfoCallback {
    private long peer;

    public static class MovementInfoCallbackPeerCleaner implements Runnable {
        private long peer;

        public MovementInfoCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MovementInfoCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private MovementInfoCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new MovementInfoCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.MovementInfoCallback
    public native void run(Expected<String, MovementInfo> r12);
}
