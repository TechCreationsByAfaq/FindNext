package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class NetworkUsageMetricsMeter {
    protected long peer;

    public static class NetworkUsageMetricsMeterPeerCleaner implements Runnable {
        private long peer;

        public NetworkUsageMetricsMeterPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkUsageMetricsMeter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public NetworkUsageMetricsMeter(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native void onBytesTransferred(String r02, int r12, int r22);

    public static native void onHttpCodeReceived(int r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new NetworkUsageMetricsMeterPeerCleaner(r32));
    }
}
