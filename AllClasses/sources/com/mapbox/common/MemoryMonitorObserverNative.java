package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class MemoryMonitorObserverNative implements MemoryMonitorObserver {
    protected long peer;

    public static class MemoryMonitorObserverPeerCleaner implements Runnable {
        private long peer;

        public MemoryMonitorObserverPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MemoryMonitorObserverNative.cleanNativePeer(this.peer);
        }
    }

    public MemoryMonitorObserverNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new MemoryMonitorObserverPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.MemoryMonitorObserver
    public native void onMemoryMonitorAlert(MemoryMonitorStatus r12);
}
