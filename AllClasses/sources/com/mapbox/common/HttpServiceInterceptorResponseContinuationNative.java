package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class HttpServiceInterceptorResponseContinuationNative implements HttpServiceInterceptorResponseContinuation {
    private long peer;

    public static class HttpServiceInterceptorResponseContinuationPeerCleaner implements Runnable {
        private long peer;

        public HttpServiceInterceptorResponseContinuationPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpServiceInterceptorResponseContinuationNative.cleanNativePeer(this.peer);
        }
    }

    private HttpServiceInterceptorResponseContinuationNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new HttpServiceInterceptorResponseContinuationPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.HttpServiceInterceptorResponseContinuation
    public native void run(HttpResponse r12);
}
