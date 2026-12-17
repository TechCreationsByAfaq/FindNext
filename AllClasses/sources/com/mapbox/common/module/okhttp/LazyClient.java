package com.mapbox.common.module.okhttp;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.l;
import okhttp3.ConnectionPool;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
class LazyClient {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long DEFAULT_CONNECT_TIMEOUT_SEC = 30;
    private static final long DEFAULT_READ_TIMEOUT_SEC = 60;
    private static final ConnectionPool connectionPool = null;
    private volatile OkHttpClient client;
    private final boolean disableHttp2;
    private byte maxRequestsPerHost;
    private final SocketFactory socketFactory;

    static {
        connectionPool = new ConnectionPool();
    }

    public LazyClient(SocketFactory r22, boolean r32) {
        this.maxRequestsPerHost = 0;
        this.socketFactory = r22;
        this.disableHttp2 = r32;
    }

    private static OkHttpClient buildOkHttpClient(SocketFactory r52, boolean r6) {
        OkHttpClient.Builder r02 = new OkHttpClient.Builder();
        EventListener.Factory r12 = NetworkUsageListener.FACTORY;
        l.g(r12, "eventListenerFactory");
        r02.f14293e = r12;
        TimeUnit r13 = TimeUnit.SECONDS;
        r02.a(DEFAULT_CONNECT_TIMEOUT_SEC, r13);
        r02.f14309w = Util.b("timeout", 60, r13);
        ConnectionPool r14 = connectionPool;
        l.g(r14, "connectionPool");
        r02.f14290b = r14;
        if (r52 != null) goto L5;
    L12:
        if (r6 == false) goto L15;
        r02.b(Arrays.asList(new Protocol[]{Protocol.f14315d}));
    L15:
        return new OkHttpClient(r02);
    L5:
        if ((r52 instanceof SSLSocketFactory) == true) goto L11;
        if (r52.equals(r02.f14300n) == true) goto L9;
        r02.f14288A = null;
    L9:
        r02.f14300n = r52;
        goto L12
    L11:
        throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
    }

    public OkHttpClient get() {
        if (this.client != null) goto L17;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.client != null) goto L12;
        this.client = buildOkHttpClient(this.socketFactory, this.disableHttp2);     // Catch: Throwable -> L10
        if (this.maxRequestsPerHost == 0) goto L12;
        this.client.f14267a.h(this.maxRequestsPerHost);     // Catch: Throwable -> L10
    L12:
        monitor-exit(this);     // Catch: Throwable -> L10
    L17:
        return this.client;
    }

    public synchronized void setMaxRequestsPerHost(byte r22) {
        monitor-enter(this);
        this.maxRequestsPerHost = r22;     // Catch: Throwable -> L15
        if (r22 == 0) goto L17;
        monitor-enter(this);     // Catch: Throwable -> L15
        OkHttpClient r02 = this.client;     // Catch: Throwable -> L9
        if (r02 == null) goto L11;
        r02.f14267a.h(r22);     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L17:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }
}
