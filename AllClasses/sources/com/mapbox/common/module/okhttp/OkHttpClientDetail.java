package com.mapbox.common.module.okhttp;

import B5.c;
import com.mapbox.common.HttpMethod;
import com.mapbox.common.ReadStream;
import com.mapbox.common.http_backend.Request;
import com.mapbox.common.http_backend.RequestObserver;
import com.mapbox.common.module.HttpClientDetail;
import com.mapbox.common.module.RequestDetail;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class OkHttpClientDetail implements HttpClientDetail {
    private final LazyClient httpClient;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[HttpMethod.values().length];
            r02[HttpMethod.HEAD.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r02[HttpMethod.GET.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r02[HttpMethod.POST.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r02;
        }
    }

    public OkHttpClientDetail() {
        this.httpClient = new LazyClient(null, false);
    }

    @Override // com.mapbox.common.module.HttpClientDetail
    public RequestDetail buildRequest(Request r11, long r12, RequestObserver r14, c r15) {
        l.g(r11, "request");
        l.g(r14, "requestObserver");
        l.g(r15, "onRequestFinished");
        Request.Builder r13 = new Request.Builder();
        String r32 = r11.getUrl();
        l.f(r32, "request.url");
        r13.d(r32);
        String r33 = r32.toLowerCase(Locale.ROOT);
        l.f(r33, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (r13.f14332e.isEmpty() == false) goto L5;
        r13.f14332e = new LinkedHashMap();
    L5:
        LinkedHashMap r42 = r13.f14332e;
        Object r34 = Object.class.cast(r33);
        l.d(r34);
        r42.put(Object.class, r34);
        HashMap<String, String> r35 = r11.getHeaders();
        l.f(r35, "request.headers");
        Iterator<Map.Entry<String, String>> r36 = r35.entrySet().iterator();
    L7:
        if (r36.hasNext() == false) goto L10;
        Map.Entry<String, String> r43 = r36.next();
        String r52 = r43.getKey();
        String r44 = r43.getValue();
        l.f(r52, "key");
        l.f(r44, "value");
        r13.f14330c.a(r52, r44);
        goto L7
    L10:
        if ((r11.getFlags() & 1) == 0) goto L12;
        r13.f14330c.a("Accept-Encoding", "gzip, deflate");
    L12:
        HttpMethod r37 = r11.getMethod();
        int r38 = WhenMappings.$EnumSwitchMapping$0[r37.ordinal()];
        if (r38 != 1) goto L15;
        r13.c("HEAD", null);
    L25:
        okhttp3.Request r16 = r13.a();
        OkHttpClient r39 = this.httpClient.get();
        r39.getClass();
        RealCall r8 = new RealCall(r39, r16, false);
        long r17 = r11.getTimeout();
        TimeUnit r310 = TimeUnit.SECONDS;
        r8.f14450f.g(r17, r310);
        return new OkHttpRequestDetail(r8, new CallbackWrapper(this, r12, r8, new HttpCallback(r12, r14, r15), r15));
    L15:
        if (r38 != 2) goto L17;
        r13.c("GET", null);
        goto L25
    L17:
        if (r38 != 3) goto L25;
        ReadStream r311 = r11.getBody();
        if (r311 != null) goto L22;
        r13.c("POST", RequestBody.Companion.c(RequestBody.Companion, new byte[0], null, 0, 7));
        goto L25
    L22:
        r13.c("POST", new StreamingRequestBody(r311, null));
        goto L25
    }

    @Override // com.mapbox.common.module.HttpClientDetail
    public Executor executor() {
        return this.httpClient.get().f14267a.a();
    }

    @Override // com.mapbox.common.module.HttpClientDetail
    public void setMaxRequestsPerHost(byte r22) {
        this.httpClient.setMaxRequestsPerHost(r22);
    }

    @Override // com.mapbox.common.module.HttpClientDetail
    public boolean supportsKeepCompression() {
        return true;
    }
}
