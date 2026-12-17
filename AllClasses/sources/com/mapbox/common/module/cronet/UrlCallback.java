package com.mapbox.common.module.cronet;

import B5.c;
import Y5.g;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.NetworkUsageMetricsMeter;
import com.mapbox.common.ResponseReadStream;
import com.mapbox.common.http_backend.RequestObserver;
import com.mapbox.common.http_backend.ResponseData;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class UrlCallback extends UrlRequest.Callback {
    private AtomicReference<HttpRequestError> cancelReason;
    private final int chunkSize;
    private boolean failed;
    private final long id;
    private final g intermediateBuffer;
    private final B5.a notifyObserverOnData;
    private final RequestObserver observer;
    private final c onRequestFinished;
    private StatusCallback statusCallback;

    public interface StatusCallback {
        void onDone();

        void onRead();
    }

    /* renamed from: com.mapbox.common.module.cronet.UrlCallback$onCanceled$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements B5.a {
        final /* synthetic */ HttpRequestError $reason;
        final /* synthetic */ UrlCallback this$0;

        public AnonymousClass1(UrlCallback r12, HttpRequestError r22) {
            this.this$0 = r12;
            this.$reason = r22;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m28invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m28invoke() {
            UrlCallback.access$setFailed$p(this.this$0, true);
            UrlCallback.access$getObserver$p(this.this$0).onFailed(UrlCallback.access$getId$p(this.this$0), this.$reason);
        }
    }

    /* renamed from: com.mapbox.common.module.cronet.UrlCallback$onFailed$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09461 extends m implements B5.a {
        final /* synthetic */ HttpRequestError $error;
        final /* synthetic */ UrlCallback this$0;

        public C09461(UrlCallback r12, HttpRequestError r22) {
            this.this$0 = r12;
            this.$error = r22;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m29invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m29invoke() {
            UrlCallback.access$setFailed$p(this.this$0, true);
            UrlCallback.access$getObserver$p(this.this$0).onFailed(UrlCallback.access$getId$p(this.this$0), this.$error);
        }
    }

    /* renamed from: com.mapbox.common.module.cronet.UrlCallback$onResponseStarted$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09471 extends m implements B5.a {
        final /* synthetic */ HashMap<String, String> $headers;
        final /* synthetic */ UrlResponseInfo $info;
        final /* synthetic */ UrlCallback this$0;

        public C09471(UrlCallback r12, HashMap<String, String> r22, UrlResponseInfo r32) {
            this.this$0 = r12;
            this.$headers = r22;
            this.$info = r32;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m30invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m30invoke() {
            UrlCallback.access$getObserver$p(this.this$0).onResponse(UrlCallback.access$getId$p(this.this$0), new ResponseData(this.$headers, this.$info.getHttpStatusCode(), new ResponseReadStream(UrlCallback.access$getIntermediateBuffer$p(this.this$0))));
        }
    }

    /* renamed from: com.mapbox.common.module.cronet.UrlCallback$onSucceeded$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09481 extends m implements B5.a {
        final /* synthetic */ UrlCallback this$0;

        public C09481(UrlCallback r12) {
            this.this$0 = r12;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m31invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m31invoke() {
            UrlCallback.access$getObserver$p(this.this$0).onSucceeded(UrlCallback.access$getId$p(this.this$0));
        }
    }

    public UrlCallback(long r22, RequestObserver r42, c r52) {
        l.g(r42, "observer");
        l.g(r52, "onRequestFinished");
        this.id = r22;
        this.observer = r42;
        this.onRequestFinished = r52;
        this.chunkSize = 65536;
        this.intermediateBuffer = new g();
        this.cancelReason = new AtomicReference(null);
        this.notifyObserverOnData = new UrlCallback$notifyObserverOnData$1(this);
    }

    public static final /* synthetic */ long access$getId$p(UrlCallback r22) {
        return r22.id;
    }

    public static final /* synthetic */ g access$getIntermediateBuffer$p(UrlCallback r02) {
        return r02.intermediateBuffer;
    }

    public static final /* synthetic */ RequestObserver access$getObserver$p(UrlCallback r02) {
        return r02.observer;
    }

    public static final /* synthetic */ void access$setFailed$p(UrlCallback r02, boolean r12) {
        r02.failed = r12;
    }

    private final void runCallback(UrlRequest r52, B5.a r6) {
    L6:
        e = move-exception;
        if (r52 == null) goto L9;
        boolean r02 = r52.isDone();
    L10:
        if (r02 == true) goto L18;
        setCancelReason(new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, "Exception during callback: " + e));
        if (r52 == null) goto L19;
        r52.cancel();
        return;
    L19:
        return;
    L18:
        return;
    L9:
        r02 = false;
        goto L10
    L3:
        if (this.failed == true) goto L17;
        r6.invoke();     // Catch: Exception -> L6
        return;
    }

    public final void getStatus(StatusCallback r22) {
        l.g(r22, "callback");
        this.statusCallback = r22;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onCanceled(UrlRequest r32, UrlResponseInfo r42) {
        HttpRequestError r43 = this.cancelReason.get();
        if (r43 != null) goto L5;
        r43 = new HttpRequestError(HttpRequestErrorType.REQUEST_CANCELLED, "Request cancelled");
    L5:
        runCallback(r32, new AnonymousClass1(this, r43));
        StatusCallback r33 = this.statusCallback;
        if (r33 == null) goto L8;
        r33.onDone();
    L8:
        this.onRequestFinished.invoke(Long.valueOf(this.id));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onFailed(UrlRequest r42, UrlResponseInfo r52, CronetException r6) {
        HttpRequestErrorType r53 = HttpRequestErrorType.OTHER_ERROR;
        if ((r6 instanceof NetworkException) == false) goto L12;
        HttpRequestErrorType r02 = HttpRequestErrorType.CONNECTION_ERROR;
        int r12 = ((NetworkException) r6).getErrorCode();
        if (r12 != 4) goto L7;
    L11:
        r53 = HttpRequestErrorType.REQUEST_TIMED_OUT;
        goto L12
    L7:
        if (r12 == 6) goto L11;
        if (r12 == 11) goto L12;
        r53 = r02;
    L12:
        if (r6 == null) goto L17;
        String r03 = r6.getMessage();
        if (r03 != null) goto L16;
        r03 = "Exception of type ".concat(r6.getClass().getSimpleName());
    L16:
        if (r03 == null) goto L17;
    L18:
        runCallback(r42, new C09461(this, new HttpRequestError(r53, "Couldn't connect to server: ".concat(r03))));
        StatusCallback r43 = this.statusCallback;
        if (r43 == null) goto L21;
        r43.onDone();
    L21:
        this.onRequestFinished.invoke(Long.valueOf(this.id));
        return;
    L17:
        r03 = "No info";
        goto L18
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onReadCompleted(UrlRequest r42, UrlResponseInfo r52, ByteBuffer r6) {
        l.d(r6);
        r6.flip();
        monitor-enter(this);     // Catch: IOException -> L16
        int r53 = 0;
    L26:
        int r02 = this.intermediateBuffer.write(r6);     // Catch: Throwable -> L18
        r53 = r53 + r02;
        if (r02 > 0) goto L26;
        monitor-exit(this);     // Catch: IOException -> L16
        r6.clear();
        l.d(r42);
        r42.read(r6);
        if (r53 <= 0) goto L30;
        StatusCallback r54 = this.statusCallback;
        if (r54 == null) goto L14;
        r54.onRead();
    L14:
        runCallback(r42, this.notifyObserverOnData);
        return;
    L30:
        return;
    L18:
        th = move-exception;
        throw th;     // Catch: IOException -> L16
    L16:
        e = move-exception;
        setCancelReason(new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, "Error reading network buffer: " + e));
        if (r42 == null) goto L31;
        r42.cancel();
        return;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onRedirectReceived(UrlRequest r12, UrlResponseInfo r22, String r32) {
        if (r12 == null) goto L5;
        r12.followRedirect();
        return;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onResponseStarted(UrlRequest r6, UrlResponseInfo r7) {
        if (r6 == null) goto L21;
        if (r7 == null) goto L21;
        Map<String, List<String>> r02 = r7.getAllHeaders();
        l.f(r02, "info.allHeaders");
        LinkedHashMap r12 = new LinkedHashMap();
        Iterator<Map.Entry<String, List<String>>> r03 = r02.entrySet().iterator();
    L7:
        if (r03.hasNext() == false) goto L11;
        Map.Entry<String, List<String>> r22 = r03.next();
        if (r22.getValue().size() <= 0) goto L7;
        r12.put(r22.getKey(), r22.getValue());
        goto L7
    L11:
        LinkedHashMap r04 = new LinkedHashMap(AbstractC1557w.X(r12.size()));
        Iterator r13 = r12.entrySet().iterator();
    L13:
        if (r13.hasNext() == false) goto L15;
        Map.Entry r23 = (Map.Entry) r13.next();
        Object r32 = r23.getKey();
        l.f(r32, "it.key");
        String r33 = ((String) r32).toLowerCase(Locale.ROOT);
        l.f(r33, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r04.put(r33, r23.getValue());
        goto L13
    L15:
        LinkedHashMap r14 = new LinkedHashMap(AbstractC1557w.X(r04.size()));
        Iterator r05 = r04.entrySet().iterator();
    L17:
        if (r05.hasNext() == false) goto L19;
        Map.Entry r24 = (Map.Entry) r05.next();
        r14.put(r24.getKey(), (String) ((List) r24.getValue()).get(0));
        goto L17
    L19:
        HashMap r06 = new HashMap(r14);
        NetworkUsageMetricsMeter.onHttpCodeReceived(r7.getHttpStatusCode());
        runCallback(r6, new C09471(this, r06, r7));
        r6.read(ByteBuffer.allocateDirect(this.chunkSize));
        return;
    L21:
        if (r6 == null) goto L31;
        r6.cancel();
        return;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onSucceeded(UrlRequest r32, UrlResponseInfo r42) {
        runCallback(r32, new C09481(this));
        StatusCallback r33 = this.statusCallback;
        if (r33 == null) goto L5;
        r33.onDone();
    L5:
        this.onRequestFinished.invoke(Long.valueOf(this.id));
    }

    public final void setCancelReason(HttpRequestError r22) {
        l.g(r22, "reason");
        this.cancelReason.set(r22);
    }
}
