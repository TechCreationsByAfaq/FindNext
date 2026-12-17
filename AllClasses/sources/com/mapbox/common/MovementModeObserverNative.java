package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class MovementModeObserverNative implements MovementModeObserver {
    protected long peer;

    public static class MovementModeObserverPeerCleaner implements Runnable {
        private long peer;

        public MovementModeObserverPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MovementModeObserverNative.cleanNativePeer(this.peer);
        }
    }

    public MovementModeObserverNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new MovementModeObserverPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.MovementModeObserver
    public native void onMovementModeChanged(MovementInfo r12);

    @Override // com.mapbox.common.MovementModeObserver
    public native void onMovementModeError(String r12);
}
