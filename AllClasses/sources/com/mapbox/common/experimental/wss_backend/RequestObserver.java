package com.mapbox.common.experimental.wss_backend;

import com.mapbox.common.HttpRequestError;

/* loaded from: classes.dex */
public interface RequestObserver {
    void onData(long r12, WsOpCode r32, boolean r42);

    void onFailed(long r12, HttpRequestError r32, Integer r42);

    void onResponse(long r12, ResponseData r32);

    void onSucceeded(long r12);

    void onSwitchingProtocols(long r12);
}
