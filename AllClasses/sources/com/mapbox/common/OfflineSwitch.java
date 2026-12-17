package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public class OfflineSwitch {
    protected long peer;

    public static class OfflineSwitchPeerCleaner implements Runnable {
        private long peer;

        public OfflineSwitchPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineSwitch.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public OfflineSwitch(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native OfflineSwitch getInstance();

    public static native void reset();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new OfflineSwitchPeerCleaner(r32));
    }

    public native boolean isMapboxStackConnected();

    public native void registerObserver(OfflineSwitchObserver r12);

    public native void setMapboxStackConnected(boolean r12);

    public native void unregisterObserver(OfflineSwitchObserver r12);
}
