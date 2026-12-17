package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class FeatureTelemetryCounter {
    protected long peer;

    public static class FeatureTelemetryCounterPeerCleaner implements Runnable {
        private long peer;

        public FeatureTelemetryCounterPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            FeatureTelemetryCounter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public FeatureTelemetryCounter(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native FeatureTelemetryCounter create(String r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new FeatureTelemetryCounterPeerCleaner(r32));
    }

    public native String getName();

    public native int getValue();

    public native void increment();

    public native void reset();
}
