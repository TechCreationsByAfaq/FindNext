package com.mapbox.common.module.cronet;

import B5.c;
import Y5.g;
import com.mapbox.common.HttpHeaders;
import com.mapbox.common.HttpMethod;
import com.mapbox.common.ReadStream;
import com.mapbox.common.Scheduler;
import com.mapbox.common.SchedulerExecutorDispatcherKt;
import com.mapbox.common.SchedulerFactory;
import com.mapbox.common.ThreadServiceType;
import com.mapbox.common.http_backend.Request;
import com.mapbox.common.http_backend.RequestObserver;
import com.mapbox.common.module.HttpClientDetail;
import com.mapbox.common.module.RequestDetail;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.l;
import org.chromium.net.CronetEngine;
import org.chromium.net.UrlRequest;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class CronetClientDetail implements HttpClientDetail {
    private final LazyEngine cronetEngine;
    private final Executor executor;
    private final HttpClientDetail fallback;

    public CronetClientDetail(HttpClientDetail r22) {
        l.g(r22, "fallback");
        this.fallback = r22;
        Scheduler r23 = SchedulerFactory.threadPool();
        l.f(r23, "threadPool()");
        this.executor = SchedulerExecutorDispatcherKt.asExecutor(r23);
        this.cronetEngine = new LazyEngine(executor());
    }

    private final CronetRequestDetail buildRequestWithEngine(CronetEngine r42, Request r52, long r6, RequestObserver r8, c r9) {
        Scheduler r02 = SchedulerFactory.createSequenced(ThreadServiceType.DEFAULT);
        l.f(r02, "createSequenced(ThreadServiceType.DEFAULT)");
        Executor r12 = SchedulerExecutorDispatcherKt.asExecutor(r02);
        UrlCallback r22 = new UrlCallback(r6, r8, r9);
        UrlRequest.Builder r43 = r42.newUrlRequestBuilder(r52.getUrl(), r22, r12);
        HashMap<String, String> r62 = r52.getHeaders();
        l.f(r62, "request.headers");
        Iterator<Map.Entry<String, String>> r7 = r62.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry<String, String> r82 = r7.next();
        r43.addHeader(r82.getKey(), r82.getValue());
        goto L4
    L6:
        String r72 = r52.getMethod().toString();
        l.f(r72, "request.method.toString()");
        String r73 = r72.toUpperCase(Locale.ROOT);
        l.f(r73, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        r43.setHttpMethod(r73);
        if (r52.getMethod() != HttpMethod.POST) goto L16;
        ReadStream r74 = r52.getBody();
        if (r74 == null) goto L16;
        if (r62.containsKey(HttpHeaders.CONTENT_TYPE) == false) goto L13;
    L15:
        g r63 = CronetClientDetailKt.access$toOkioBuffer(r74);
        byte[] r64 = r63.t(r63.f7555b);
        r43.setUploadDataProvider(AbstractC1693g.s(r64, 0, r64.length), r12);
        goto L16
    L13:
        if (r62.containsKey("Content-Type") == true) goto L15;
        r43.addHeader("Content-Type", "application/octet-stream");
    L16:
        UrlRequest r65 = r43.build();
        l.f(r65, "requestBuilder.build()");
        return new CronetRequestDetail(r65, r22, r52.getTimeout(), r02);
    }

    @Override // com.mapbox.common.module.HttpClientDetail
    public RequestDetail buildRequest(Request r9, long r10, RequestObserver r12, c r13) {
        l.g(r9, "request");
        l.g(r12, "requestObserver");
        l.g(r13, "onRequestFinished");
        CronetEngine r22 = this.cronetEngine.getEngine();
        if (r22 == null) goto L8;
        CronetRequestDetail r02 = buildRequestWithEngine(r22, r9, r10, r12, r13);
        if (r02 == null) goto L8;
        return r02;
    L8:
        return this.fallback.buildRequest(r9, r10, r12, r13);
    }

    @Override // com.mapbox.common.module.HttpClientDetail
    public Executor executor() {
        return this.executor;
    }

    @Override // com.mapbox.common.module.HttpClientDetail
    public void setMaxRequestsPerHost(byte r22) {
        this.fallback.setMaxRequestsPerHost(r22);
    }

    @Override // com.mapbox.common.module.HttpClientDetail
    public boolean supportsKeepCompression() {
        return false;
    }
}
