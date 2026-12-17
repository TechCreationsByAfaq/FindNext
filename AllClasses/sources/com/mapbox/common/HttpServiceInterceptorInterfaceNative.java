package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class HttpServiceInterceptorInterfaceNative implements HttpServiceInterceptorInterface {
    protected long peer;

    public static class HttpServiceInterceptorInterfacePeerCleaner implements Runnable {
        private long peer;

        public HttpServiceInterceptorInterfacePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpServiceInterceptorInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public HttpServiceInterceptorInterfaceNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new HttpServiceInterceptorInterfacePeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    public native void onRequest(HttpRequest r12, HttpServiceInterceptorRequestContinuation r22);

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    public native void onResponse(HttpResponse r12, HttpServiceInterceptorResponseContinuation r22);
}
