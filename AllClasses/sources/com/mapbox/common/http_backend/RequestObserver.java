package com.mapbox.common.http_backend;

import com.mapbox.common.HttpRequestError;

/* loaded from: classes.dex */
public interface RequestObserver {
    void onData(long r12);

    void onFailed(long r12, HttpRequestError r32);

    void onResponse(long r12, ResponseData r32);

    void onSucceeded(long r12);
}
