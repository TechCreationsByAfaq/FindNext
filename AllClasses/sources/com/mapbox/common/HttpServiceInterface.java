package com.mapbox.common;

/* loaded from: classes.dex */
public interface HttpServiceInterface {
    void cancelRequest(long r12, ResultCallback r32);

    void cancelUpload(long r12, ResultCallback r32);

    long download(DownloadOptions r12, DownloadStatusCallback r22);

    long request(HttpRequest r12, HttpResponseCallback r22);

    void setInterceptor(HttpServiceInterceptorInterface r12);

    void setMaxRequestsPerHost(byte r12);

    @Deprecated
    boolean supportsKeepCompression();

    long upload(UploadOptions r12, UploadStatusCallback r22);
}
