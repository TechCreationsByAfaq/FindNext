package com.mapbox.common.module.okhttp;

import K5.a;
import Y5.g;
import Y5.j;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.ResponseReadStream;
import com.mapbox.common.ResultCallback;
import com.mapbox.common.experimental.wss_backend.RequestObserver;
import com.mapbox.common.experimental.wss_backend.ResponseData;
import com.mapbox.common.experimental.wss_backend.WsOpCode;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

/* loaded from: classes.dex */
final class WebsocketObserverWrapper extends WebSocketListener {
    public static final Companion Companion = null;
    private static final int websocketClosedNormalCode = 0;
    private final g buffer;
    private final long id;
    public ResultCallback onClosedCallback;
    private final RequestObserver requestObserver;
    private final boolean verbose;
    public WebSocket webSocket;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final int getWebsocketClosedNormalCode() {
            return WebsocketObserverWrapper.access$getWebsocketClosedNormalCode$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        websocketClosedNormalCode = 1000;
    }

    public /* synthetic */ WebsocketObserverWrapper(RequestObserver r12, long r22, boolean r42, int r52, f r6) {
        if ((r52 & 4) == 0) goto L5;
        r42 = false;
    L5:
        this(r12, r22, r42);
    }

    public static final /* synthetic */ int access$getWebsocketClosedNormalCode$cp() {
        return websocketClosedNormalCode;
    }

    private final HashMap<String, String> generateOutputHeaders(Response r6) {
        HashMap<String, String> r02 = new HashMap();
        Headers r62 = r6.f14346f;
        int r12 = r62.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        String r32 = r62.e(r22).toLowerCase(Locale.ROOT);
        l.f(r32, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r02.put(r32, r62.l(r22));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public final g getBuffer() {
        return this.buffer;
    }

    public final ResultCallback getOnClosedCallback() {
        ResultCallback r02 = this.onClosedCallback;
        if (r02 == null) goto L5;
        return r02;
    L5:
        l.l("onClosedCallback");
        throw null;
    }

    public final RequestObserver getRequestObserver() {
        return this.requestObserver;
    }

    public final WebSocket getWebSocket() {
        WebSocket r02 = this.webSocket;
        if (r02 == null) goto L5;
        return r02;
    L5:
        l.l("webSocket");
        throw null;
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket r52, int r6, String r7) {
        l.g(r52, "webSocket");
        l.g(r7, "reason");
        if (this.verbose == false) goto L7;
        MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onClosed code: " + r6 + ", reason: " + r7);     // Catch: Throwable -> L14
    L7:
        if (this.onClosedCallback != null) goto L9;
        this.requestObserver.onFailed(this.id, new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, "Unexpected socket closure: " + r6 + ' ' + r7), null);     // Catch: Throwable -> L14
        return;
    L9:
        if (r6 != websocketClosedNormalCode) goto L11;
        getOnClosedCallback().run(true);     // Catch: Throwable -> L14
        return;
    L11:
        getOnClosedCallback().run(false);     // Catch: Throwable -> L14
        return;
    L15:
        if (this.verbose == false) goto L21;
        MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onClosed exception, probably callback is null or crashed");
        return;
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket r32, Throwable r42, Response r52) {
        l.g(r32, "webSocket");
        l.g(r42, "t");
        if (this.verbose == false) goto L5;
        MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onFailure: " + r52 + ", " + r42);
    L5:
        HttpRequestErrorType r02 = HttpRequestErrorType.OTHER_ERROR;
        if (r52 == null) goto L9;
        String r12 = r52.f14343c;
        if (r12 == null) goto L9;
    L12:
        HttpRequestError r33 = new HttpRequestError(r02, r12);
        RequestObserver r43 = this.requestObserver;
        long r03 = this.id;
        if (r52 == null) goto L15;
        Integer r53 = Integer.valueOf(r52.f14344d);
    L16:
        r43.onFailed(r03, r33, r53);
        return;
    L15:
        r53 = null;
    L9:
        r12 = r42.getMessage();
        if (r12 != null) goto L12;
        r12 = "Unknown error";
        goto L12
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket r42, j r52) {
        l.g(r42, "webSocket");
        l.g(r52, "bytes");
        if (this.verbose == false) goto L5;
        MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onMessage (binary): " + r52);
    L5:
        this.buffer.E(r52);
        this.requestObserver.onData(this.id, WsOpCode.BINARY, true);
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket r52, Response r6) {
        l.g(r52, "webSocket");
        l.g(r6, "response");
        int r12 = r6.f14344d;
        if (r12 == 101) goto L5;
    L8:
        ResponseData r53 = new ResponseData(generateOutputHeaders(r6), r12, new ResponseReadStream(this.buffer));
        if (this.verbose == false) goto L11;
        MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Calling onResponse with code " + r12 + '}');
    L11:
        this.requestObserver.onResponse(this.id, r53);
        return;
    L5:
        if (this.verbose == false) goto L7;
        MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket opened with code 101, switching protocols");
    L7:
        this.requestObserver.onSwitchingProtocols(this.id);
        goto L8
    }

    public final void setOnClosedCallback(ResultCallback r22) {
        l.g(r22, "<set-?>");
        this.onClosedCallback = r22;
    }

    public final void setWebSocket(WebSocket r22) {
        l.g(r22, "<set-?>");
        this.webSocket = r22;
    }

    public WebsocketObserverWrapper(RequestObserver r22, long r32, boolean r52) {
        l.g(r22, "requestObserver");
        this.requestObserver = r22;
        this.id = r32;
        this.verbose = r52;
        this.buffer = new g();
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket r42, String r52) {
        l.g(r42, "webSocket");
        l.g(r52, "text");
        if (this.verbose == false) goto L5;
        MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onMessage (text): ".concat(r52));
    L5:
        g r43 = this.buffer;
        byte[] r53 = r52.getBytes(a.f3495a);
        l.f(r53, "this as java.lang.String).getBytes(charset)");
        r43.F(r53);
        this.requestObserver.onData(this.id, WsOpCode.TEXT, true);
    }
}
