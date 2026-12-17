package com.mapbox.common.http_backend;

import com.mapbox.common.ResultCallback;

/* loaded from: classes.dex */
public interface Service {
    void cancelRequest(long r12, ResultCallback r32);

    long request(Request r12, RequestObserver r22);

    void setMaxRequestsPerHost(byte r12);

    boolean supportsKeepCompression();
}
