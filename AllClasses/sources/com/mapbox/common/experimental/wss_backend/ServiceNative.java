package com.mapbox.common.experimental.wss_backend;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.ResultCallback;

/* loaded from: classes.dex */
final class ServiceNative implements Service {
    protected long peer;

    public static class ServicePeerCleaner implements Runnable {
        private long peer;

        public ServicePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            ServiceNative.cleanNativePeer(this.peer);
        }
    }

    public ServiceNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new ServicePeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public native void cancelConnection(long r12, ResultCallback r32);

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public native long connect(Request r12, RequestObserver r22);

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public native void setPingTimeout(long r12);

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public native void write(long r12, Data r32);
}
