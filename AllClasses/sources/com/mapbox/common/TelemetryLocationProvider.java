package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.location.DeviceLocationProvider;

/* loaded from: classes.dex */
public final class TelemetryLocationProvider {
    protected long peer;

    public static class TelemetryLocationProviderPeerCleaner implements Runnable {
        private long peer;

        public TelemetryLocationProviderPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TelemetryLocationProvider.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TelemetryLocationProvider(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native DeviceLocationProvider getDeviceLocationProvider();

    public static native void setDeviceLocationProvider(DeviceLocationProvider r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new TelemetryLocationProviderPeerCleaner(r32));
    }
}
