package com.mapbox.common.module.okhttp;

import B5.c;
import Y5.g;
import Y5.i;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.ResponseReadStream;
import com.mapbox.common.http_backend.RequestObserver;
import com.mapbox.common.http_backend.ResponseData;
import com.mapbox.common.module.okhttp.CallbackWrapper;
import kotlin.jvm.internal.l;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class HttpCallback implements CallbackWrapper.RequestCallback {
    private final long chunkSize;
    private final long id;
    private final RequestObserver observer;
    private final c onRequestFinished;

    public HttpCallback(long r22, RequestObserver r42, c r52) {
        l.g(r42, "observer");
        l.g(r52, "onRequestFinished");
        this.id = r22;
        this.observer = r42;
        this.onRequestFinished = r52;
        this.chunkSize = 65536;
    }

    @Override // com.mapbox.common.module.okhttp.CallbackWrapper.RequestCallback
    public void onFailure(HttpRequestError r42) {
        l.g(r42, "error");
        this.observer.onFailed(this.id, r42);
    }

    @Override // com.mapbox.common.module.okhttp.CallbackWrapper.RequestCallback
    public void onResponse(Call r11, Response r12) {
        l.g(r11, "call");
        l.g(r12, "response");
        g r112 = new g();     // Catch: Throwable -> L32
        this.observer.onResponse(this.id, new ResponseData(HttpCallbackKt.access$generateOutputHeaders(r12), r12.f14344d, new ResponseReadStream(r112)));     // Catch: Throwable -> L32
        ResponseBody r122 = r12.f14347l;     // Catch: Throwable -> L32
        if (r122 != null) goto L45;
    L38:
        this.observer.onSucceeded(this.id);     // Catch: Throwable -> L32
        this.onRequestFinished.invoke(Long.valueOf(this.id));
        return;
    L45:
        i r02 = r122.c();     // Catch: Throwable -> L27
        boolean r13 = false;
    L7:
        if (r13 == true) goto L29;
        long r42 = 0;
    L49:
        long r6 = r02.g(this.chunkSize - r42, r112);     // Catch: Throwable -> L16
        if (r6 == (-1)) goto L18;
        r42 = r42 + r6;     // Catch: Throwable -> L16
        if (r6 != 8192) goto L20;
        if (r42 < this.chunkSize) goto L49;
    L20:
        if (r42 <= 0) goto L7;
        this.observer.onData(this.id);     // Catch: Throwable -> L16
        goto L7
    L18:
        r13 = true;
        goto L20
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        u4.c.b(r02, th);     // Catch: Throwable -> L27
        throw th;     // Catch: Throwable -> L27
    L29:
        u4.c.b(r02, null);     // Catch: Throwable -> L27
        u4.c.b(r122, null);     // Catch: Throwable -> L32
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        u4.c.b(r122, th);     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        this.onRequestFinished.invoke(Long.valueOf(this.id));
        throw th;
    }
}
