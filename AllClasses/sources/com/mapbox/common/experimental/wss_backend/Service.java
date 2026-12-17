package com.mapbox.common.experimental.wss_backend;

import com.mapbox.common.ResultCallback;

/* loaded from: classes.dex */
public interface Service {
    void cancelConnection(long r12, ResultCallback r32);

    long connect(Request r12, RequestObserver r22);

    void setPingTimeout(long r12);

    void write(long r12, Data r32);
}
