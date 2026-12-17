package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

@Deprecated
/* loaded from: classes.dex */
final class Tracing {
    protected long peer;

    public static class TracingPeerCleaner implements Runnable {
        private long peer;

        public TracingPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            Tracing.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Tracing(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native TracingBackendType getTracingBackendType();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new TracingPeerCleaner(r32));
    }

    public static native void setTracingBackendType(TracingBackendType r02);
}
