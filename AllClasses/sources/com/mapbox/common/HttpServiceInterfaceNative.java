package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class HttpServiceInterfaceNative implements HttpServiceInterface {
    protected long peer;

    public static class HttpServiceInterfacePeerCleaner implements Runnable {
        private long peer;

        public HttpServiceInterfacePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpServiceInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public HttpServiceInterfaceNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new HttpServiceInterfacePeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.HttpServiceInterface
    public native void cancelRequest(long r12, ResultCallback r32);

    @Override // com.mapbox.common.HttpServiceInterface
    public native void cancelUpload(long r12, ResultCallback r32);

    @Override // com.mapbox.common.HttpServiceInterface
    public native long download(DownloadOptions r12, DownloadStatusCallback r22);

    @Override // com.mapbox.common.HttpServiceInterface
    public native long request(HttpRequest r12, HttpResponseCallback r22);

    @Override // com.mapbox.common.HttpServiceInterface
    public native void setInterceptor(HttpServiceInterceptorInterface r12);

    @Override // com.mapbox.common.HttpServiceInterface
    public native void setMaxRequestsPerHost(byte r12);

    @Override // com.mapbox.common.HttpServiceInterface
    @Deprecated
    public native boolean supportsKeepCompression();

    @Override // com.mapbox.common.HttpServiceInterface
    public native long upload(UploadOptions r12, UploadStatusCallback r22);
}
