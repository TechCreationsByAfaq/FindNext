package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class MemoryMonitorInterfaceNative implements MemoryMonitorInterface {
    protected long peer;

    public static class MemoryMonitorInterfacePeerCleaner implements Runnable {
        private long peer;

        public MemoryMonitorInterfacePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MemoryMonitorInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public MemoryMonitorInterfaceNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new MemoryMonitorInterfacePeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.MemoryMonitorInterface
    public native void getMemoryMonitorStatus(MemoryMonitorObserverConfig r12, MemoryMonitorStatusCallback r22);

    @Override // com.mapbox.common.MemoryMonitorInterface
    public native void notifySystemMemoryWarningReceived();

    @Override // com.mapbox.common.MemoryMonitorInterface
    public native void registerObserver(MemoryMonitorObserver r12);

    @Override // com.mapbox.common.MemoryMonitorInterface
    public native void registerObserverWithConfig(MemoryMonitorObserverConfig r12, MemoryMonitorObserver r22);

    @Override // com.mapbox.common.MemoryMonitorInterface
    public native void unregisterObserver(MemoryMonitorObserver r12);
}
