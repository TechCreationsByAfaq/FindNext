package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class MetricsServiceFactory {
    protected long peer;

    public static class MetricsServiceFactoryPeerCleaner implements Runnable {
        private long peer;

        public MetricsServiceFactoryPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MetricsServiceFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public MetricsServiceFactory(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native MetricsService getInstance();

    public static native MetricsService getInstanceForLogging();

    public static native void reset();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new MetricsServiceFactoryPeerCleaner(r32));
    }
}
