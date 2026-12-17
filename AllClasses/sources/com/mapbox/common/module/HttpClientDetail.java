package com.mapbox.common.module;

import com.mapbox.common.http_backend.Request;
import com.mapbox.common.http_backend.RequestObserver;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface HttpClientDetail {
    RequestDetail buildRequest(Request r12, long r22, RequestObserver r42, B5.c r52);

    Executor executor();

    void setMaxRequestsPerHost(byte r12);

    boolean supportsKeepCompression();
}
