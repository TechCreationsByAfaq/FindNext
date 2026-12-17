package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class BatteryMonitorFactory {
    protected long peer;

    public static class BatteryMonitorFactoryPeerCleaner implements Runnable {
        private long peer;

        public BatteryMonitorFactoryPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            BatteryMonitorFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public BatteryMonitorFactory(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native BatteryMonitorInterface getOrCreate();

    public static native void reset();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new BatteryMonitorFactoryPeerCleaner(r32));
    }

    public static native void setUserDefined(BatteryMonitorInterface r02);
}
