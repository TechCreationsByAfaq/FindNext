package com.mapbox.common.module.okhttp;

import com.mapbox.common.HttpRequestError;
import com.mapbox.common.module.RequestDetail;
import kotlin.jvm.internal.l;
import okhttp3.Call;

/* loaded from: classes.dex */
public final class OkHttpRequestDetail implements RequestDetail {
    private final Call call;
    private final CallbackWrapper callback;

    public OkHttpRequestDetail(Call r22, CallbackWrapper r32) {
        l.g(r22, "call");
        l.g(r32, "callback");
        this.call = r22;
        this.callback = r32;
    }

    @Override // com.mapbox.common.module.RequestDetail
    public void cancel(HttpRequestError r22) {
        if (r22 != null) goto L4;
        this.callback.cancel();
        return;
    L4:
        this.callback.cancel(r22);
    }

    public final Call getCall() {
        return this.call;
    }

    public final CallbackWrapper getCallback() {
        return this.callback;
    }

    @Override // com.mapbox.common.module.RequestDetail
    public void start() {
        this.call.c(this.callback);
    }
}
