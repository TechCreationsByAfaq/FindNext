package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class HttpResponseCallbackNative implements HttpResponseCallback {
    private long peer;

    public static class HttpResponseCallbackPeerCleaner implements Runnable {
        private long peer;

        public HttpResponseCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpResponseCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private HttpResponseCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new HttpResponseCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.HttpResponseCallback
    public native void run(HttpResponse r12);
}
