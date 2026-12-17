package com.mapbox.common.http_backend;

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

    @Override // com.mapbox.common.http_backend.Service
    public native void cancelRequest(long r12, ResultCallback r32);

    @Override // com.mapbox.common.http_backend.Service
    public native long request(Request r12, RequestObserver r22);

    @Override // com.mapbox.common.http_backend.Service
    public native void setMaxRequestsPerHost(byte r12);

    @Override // com.mapbox.common.http_backend.Service
    public native boolean supportsKeepCompression();
}
