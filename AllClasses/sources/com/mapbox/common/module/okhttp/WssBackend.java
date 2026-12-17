package com.mapbox.common.module.okhttp;

import B3.C0091p;
import Y5.j;
import com.mapbox.bindgen.Value;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.ResultCallback;
import com.mapbox.common.SettingsService;
import com.mapbox.common.SettingsServiceFactory;
import com.mapbox.common.SettingsServiceStorageType;
import com.mapbox.common.experimental.wss_backend.Data;
import com.mapbox.common.experimental.wss_backend.Request;
import com.mapbox.common.experimental.wss_backend.RequestObserver;
import com.mapbox.common.experimental.wss_backend.Service;
import com.mapbox.common.module.NetworkIdGenerator;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.RealWebSocket$connect$1;
import p5.AbstractC1551q;

/* loaded from: classes.dex */
public final class WssBackend implements Service {
    public static final Companion Companion = null;
    public static final String TAG = "WssBackend";
    public static final String verboseSettingName = "com.mapbox.common.network.wss.enable_android_verbose_logging";
    private long connectTimeoutMs;
    private long pingTimeoutMs;
    private final SettingsService settings;
    private Map<Long, WebsocketObserverWrapper> socketMap;
    private OkHttpClient wssClient;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public WssBackend() {
        this.pingTimeoutMs = 20000;
        this.connectTimeoutMs = 10000;
        OkHttpClient.Builder r02 = new OkHttpClient.Builder();
        TimeUnit r12 = TimeUnit.SECONDS;
        r02.a(10, r12);
        r02.f14311y = Util.b("interval", 20, r12);
        this.wssClient = new OkHttpClient(r02);
        this.socketMap = new LinkedHashMap();
        this.settings = SettingsServiceFactory.getInstance(SettingsServiceStorageType.NON_PERSISTENT);
    }

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public void cancelConnection(long r8, ResultCallback r10) {
        l.g(r10, "callback");
        boolean r02 = l.c(this.settings.get(verboseSettingName, new Value(false)).getValue(), new Value(true));
        if (r02 == false) goto L6;
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Cancel for id " + r8);
    L6:
        if (this.socketMap.containsKey(Long.valueOf(r8)) == false) goto L10;
        if (r02 == false) goto L9;
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Cancel for id " + r8 + ": connection exists, closing and removing from socket map");
    L9:
        WebsocketObserverWrapper r03 = this.socketMap.get(Long.valueOf(r8));
        l.d(r03);
        r03.setOnClosedCallback(r10);
        WebsocketObserverWrapper r102 = this.socketMap.get(Long.valueOf(r8));
        l.d(r102);
        r102.getWebSocket().a(WebsocketObserverWrapper.Companion.getWebsocketClosedNormalCode(), "Closed by client");
        this.socketMap.remove(Long.valueOf(r8));
        return;
    L10:
        if (r02 == false) goto L17;
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Cancel for id " + r8 + ": connection does not exist");
    L17:
        r10.run(false);     // Catch: Throwable -> L14
        return;
    L14:
        if (r02 == false) goto L20;
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Cancel for id " + r8 + ": connection does not exist, callback crashed or null");
        return;
    }

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public long connect(Request r20, RequestObserver r21) {
        l.g(r20, "request");
        l.g(r21, "observer");
        long r42 = NetworkIdGenerator.INSTANCE.newId();
        Request.Builder r22 = new Request.Builder();
        r22.c("GET", null);
        String r6 = r20.getUrl();
        l.f(r6, "request.url");
        r22.d(r6);
        HashMap<String, String> r32 = r20.getHeaders();
        l.f(r32, "request.headers");
        Iterator<Map.Entry<String, String>> r33 = r32.entrySet().iterator();
    L4:
        if (r33.hasNext() == false) goto L6;
        Map.Entry<String, String> r62 = r33.next();
        String r8 = r62.getKey();
        String r63 = r62.getValue();
        l.d(r8);
        l.d(r63);
        r22.f14330c.a(r8, r63);
        goto L4
    L6:
        boolean r34 = l.c(this.settings.get(verboseSettingName, new Value(false)).getValue(), new Value(true));
        WebsocketObserverWrapper r64 = new WebsocketObserverWrapper(r21, r42, r34);
        okhttp3.Request r12 = r22.a();
        OkHttpClient r23 = this.wssClient;
        r23.getClass();
        TaskRunner r10 = TaskRunner.f14406i;
        Random r13 = new Random();
        int r15 = r23.f14264D;
        final RealWebSocket r14 = new RealWebSocket(r10, r12, r64, r13, r15, r23.f14265E);
        if (r12.f14324c.c("Sec-WebSocket-Extensions") == null) goto L9;
        r14.e(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
    L10:
        r64.setWebSocket(r14);
        this.socketMap.put(Long.valueOf(r42), r64);
        if (r34 == false) goto L13;
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Connecting, id " + r42 + ", request " + r12);
    L13:
        return r42;
    L9:
        OkHttpClient.Builder r7 = new OkHttpClient.Builder();
        r7.f14289a = r23.f14267a;
        r7.f14290b = r23.f14268b;
        AbstractC1551q.k0(r23.f14269c, r7.f14291c);
        AbstractC1551q.k0(r23.f14270d, r7.f14292d);
        r7.f14293e = r23.f14271e;
        r7.f14294f = r23.f14272f;
        r7.g = r23.f14273l;
        r7.f14295h = r23.f14274m;
        r7.f14296i = r23.f14275n;
        r7.j = r23.f14276o;
        r7.f14297k = r23.f14277p;
        r7.f14298l = r23.f14278q;
        r7.f14299m = r23.f14279r;
        r7.f14300n = r23.f14280s;
        r7.f14301o = r23.f14281t;
        r7.f14302p = r23.f14282u;
        r7.f14303q = r23.f14283v;
        r7.f14304r = r23.f14284w;
        r7.f14305s = r23.f14285x;
        r7.f14306t = r23.f14286y;
        r7.f14307u = r23.f14287z;
        r7.f14308v = r23.f14261A;
        r7.f14309w = r23.f14262B;
        r7.f14310x = r23.f14263C;
        r7.f14311y = r15;
        r7.f14312z = r23.f14265E;
        r7.f14288A = r23.f14266F;
        EventListener r02 = EventListener.NONE;
        l.g(r02, "eventListener");
        r7.f14293e = new C0091p(r02, 6);
        r7.b(RealWebSocket.f14790w);
        OkHttpClient r03 = new OkHttpClient(r7);
        Request.Builder r24 = r12.a();
        r24.b("Upgrade", "websocket");
        r24.b("Connection", "Upgrade");
        r24.b("Sec-WebSocket-Key", r14.f14796f);
        r24.b("Sec-WebSocket-Version", "13");
        r24.b("Sec-WebSocket-Extensions", "permessage-deflate");
        final okhttp3.Request r25 = r24.a();
        RealCall r72 = new RealCall(r03, r25, true);
        r14.g = r72;
        r72.c(new RealWebSocket$connect$1(r14, r25));
        goto L10
    }

    public final void setConnectionTimeout(long r42) {
        this.connectTimeoutMs = r42;
        OkHttpClient.Builder r43 = new OkHttpClient.Builder();
        long r02 = this.connectTimeoutMs;
        TimeUnit r52 = TimeUnit.MILLISECONDS;
        r43.a(r02, r52);
        r43.f14311y = Util.b("interval", this.pingTimeoutMs, r52);
        this.wssClient = new OkHttpClient(r43);
    }

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public void setPingTimeout(long r42) {
        this.pingTimeoutMs = r42;
        OkHttpClient.Builder r43 = new OkHttpClient.Builder();
        long r02 = this.connectTimeoutMs;
        TimeUnit r52 = TimeUnit.MILLISECONDS;
        r43.a(r02, r52);
        r43.f14311y = Util.b("interval", this.pingTimeoutMs, r52);
        this.wssClient = new OkHttpClient(r43);
    }

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public void write(long r7, Data r9) {
        l.g(r9, "data");
        boolean r22 = false;
        boolean r02 = l.c(this.settings.get(verboseSettingName, new Value(false)).getValue(), new Value(true));
        if (r02 == false) goto L6;
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Write for id " + r7);
    L6:
        if (r9.isByteArray() == false) goto L12;
        WebsocketObserverWrapper r42 = this.socketMap.get(Long.valueOf(r7));
        if (r42 == null) goto L17;
        WebSocket r43 = r42.getWebSocket();
        if (r43 == null) goto L17;
        j r23 = j.f7556d;
        ByteBuffer r92 = ByteBuffer.wrap(r9.getByteArray());
        l.f(r92, "wrap(data.byteArray)");
        byte[] r24 = new byte[r92.remaining()];
        r92.get(r24);
        r22 = r43.c(new j(r24));
    L17:
        if (r22 == true) goto L26;
        if (r02 == false) goto L20;
        MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Write for id " + r7 + " failed");
    L20:
        HttpRequestError r93 = new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, "Message would overflow buffer or shutdown in progress");
        WebsocketObserverWrapper r03 = this.socketMap.get(Long.valueOf(r7));
        if (r03 == null) goto L27;
        RequestObserver r04 = r03.getRequestObserver();
        if (r04 == null) goto L28;
        r04.onFailed(r7, r93, null);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L12:
        WebsocketObserverWrapper r44 = this.socketMap.get(Long.valueOf(r7));
        if (r44 == null) goto L17;
        WebSocket r45 = r44.getWebSocket();
        if (r45 == null) goto L17;
        String r94 = r9.getString();
        l.f(r94, "data.string");
        r22 = r45.b(r94);
        goto L17
    }
}
