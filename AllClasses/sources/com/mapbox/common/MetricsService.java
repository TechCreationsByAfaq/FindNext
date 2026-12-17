package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public class MetricsService {
    protected long peer;

    public static class MetricsServicePeerCleaner implements Runnable {
        private long peer;

        public MetricsServicePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MetricsService.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public MetricsService(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new MetricsServicePeerCleaner(r32));
    }

    public native void addMetricsSource(MetricsSource r12);

    public native void flush(FlushOperationResultCallback r12);

    public native void removeMetricsSource(MetricsSource r12);

    public native void serialize(MetricsServiceSerializeCallback r12);

    public native void serializePretty(MetricsServiceSerializeCallback r12);

    public native void setTag(String r12);

    public native void start(Long r12);

    public native void stop();

    public native void subscribeToConfigUpdates();
}
