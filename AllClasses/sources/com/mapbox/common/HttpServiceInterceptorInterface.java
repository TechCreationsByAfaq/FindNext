package com.mapbox.common;

/* loaded from: classes.dex */
public interface HttpServiceInterceptorInterface {
    void onRequest(HttpRequest r12, HttpServiceInterceptorRequestContinuation r22);

    void onResponse(HttpResponse r12, HttpServiceInterceptorResponseContinuation r22);
}
