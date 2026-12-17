package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class BatteryMonitorObserverNative implements BatteryMonitorObserver {
    protected long peer;

    public static class BatteryMonitorObserverPeerCleaner implements Runnable {
        private long peer;

        public BatteryMonitorObserverPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            BatteryMonitorObserverNative.cleanNativePeer(this.peer);
        }
    }

    public BatteryMonitorObserverNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new BatteryMonitorObserverPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.BatteryMonitorObserver
    public native void onBatteryChargingStatusChanged(boolean r12);

    @Override // com.mapbox.common.BatteryMonitorObserver
    public native void onBatteryStatusError(String r12);
}
