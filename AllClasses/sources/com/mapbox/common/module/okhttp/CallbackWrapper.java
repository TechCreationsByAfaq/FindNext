package com.mapbox.common.module.okhttp;

import B5.c;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import javax.net.ssl.SSLException;
import kotlin.jvm.internal.l;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class CallbackWrapper implements Callback {
    private final Call call;
    private final RequestCallback callback;
    private final long id;
    private final c onRequestFinished;
    private HttpRequestError requestError;
    private final OkHttpClientDetail service;

    public interface RequestCallback {
        void onFailure(HttpRequestError r12);

        void onResponse(Call r12, Response r22);
    }

    public CallbackWrapper(OkHttpClientDetail r22, long r32, Call r52, RequestCallback r6, c r7) {
        l.g(r22, "service");
        l.g(r52, "call");
        l.g(r6, "callback");
        l.g(r7, "onRequestFinished");
        this.service = r22;
        this.id = r32;
        this.call = r52;
        this.callback = r6;
        this.onRequestFinished = r7;
    }

    public final void cancel() {
        this.requestError = new HttpRequestError(HttpRequestErrorType.REQUEST_CANCELLED, "Request cancelled");
        this.call.cancel();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call r32, IOException r42) {
        l.g(r32, "call");
        l.g(r42, "e");
        if (r32.k() == false) goto L7;
        HttpRequestError r33 = this.requestError;
        if (r33 == null) goto L7;
        this.callback.onFailure(r33);
    L26:
        this.onRequestFinished.invoke(Long.valueOf(this.id));
        return;
    L7:
        HttpRequestErrorType r34 = HttpRequestErrorType.OTHER_ERROR;
        boolean r12 = true;
        if ((r42 instanceof UnknownHostException) == false) goto L10;
        boolean r02 = true;
    L11:
        if (r02 == false) goto L13;
        boolean r03 = true;
    L14:
        if (r03 == false) goto L16;
        boolean r04 = true;
    L17:
        if (r04 == true) goto L20;
        r12 = r42 instanceof ProtocolException;
    L20:
        if (r12 == false) goto L23;
        r34 = HttpRequestErrorType.CONNECTION_ERROR;
    L25:
        this.callback.onFailure(new HttpRequestError(r34, String.valueOf(r42.getMessage())));
        goto L26
    L23:
        if ((r42 instanceof InterruptedIOException) == false) goto L25;
        r34 = HttpRequestErrorType.REQUEST_TIMED_OUT;
        goto L25
    L16:
        r04 = r42 instanceof SocketException;
        goto L17
    L13:
        r03 = r42 instanceof UnknownServiceException;
        goto L14
    L10:
        r02 = r42 instanceof SSLException;
        goto L11
    }

    @Override // okhttp3.Callback
    public void onResponse(Call r32, Response r42) {
        l.g(r32, "call");
        l.g(r42, "response");
        this.callback.onResponse(r32, r42);     // Catch: Exception -> L5 IOException -> L7
    L15:
        return;
    L7:
        e = move-exception;
        onFailure(r32, e);
        return;
    L5:
        e = move-exception;
        this.callback.onFailure(new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, String.valueOf(e.getMessage())));
    }

    public final void cancel(HttpRequestError r12) {
        this.requestError = r12;
        this.call.cancel();
    }
}
