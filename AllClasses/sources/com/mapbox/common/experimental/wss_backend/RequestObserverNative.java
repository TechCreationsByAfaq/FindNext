package com.mapbox.common.experimental.wss_backend;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.HttpRequestError;

/* loaded from: classes.dex */
final class RequestObserverNative implements RequestObserver {
    protected long peer;

    public static class RequestObserverPeerCleaner implements Runnable {
        private long peer;

        public RequestObserverPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestObserverNative.cleanNativePeer(this.peer);
        }
    }

    public RequestObserverNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new RequestObserverPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onData(long r12, WsOpCode r32, boolean r42);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onFailed(long r12, HttpRequestError r32, Integer r42);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onResponse(long r12, ResponseData r32);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onSucceeded(long r12);

    @Override // com.mapbox.common.experimental.wss_backend.RequestObserver
    public native void onSwitchingProtocols(long r12);
}
