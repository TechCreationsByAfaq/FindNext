package okhttp3.internal.http;

import Y5.o;
import Y5.t;
import kotlin.jvm.internal.l;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class BridgeInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    public final CookieJar f14506a;

    public BridgeInterceptor(CookieJar r22) {
        l.g(r22, "cookieJar");
        this.f14506a = r22;
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain r13) {
        Request r02 = r13.f14516e;
        Request.Builder r12 = r02.a();
        RequestBody r6 = r02.f14325d;
        if (r6 == null) goto L11;
        MediaType r7 = r6.contentType();
        if (r7 == null) goto L7;
        r12.b("Content-Type", r7.f14255a);
    L7:
        long r62 = r6.contentLength();
        if (r62 == (-1)) goto L10;
        r12.b("Content-Length", String.valueOf(r62));
        r12.f14330c.d("Transfer-Encoding");
        goto L11
    L10:
        r12.b("Transfer-Encoding", "chunked");
        r12.f14330c.d("Content-Length");
    L11:
        Headers r63 = r02.f14324c;
        String r8 = r63.c("Host");
        boolean r9 = false;
        HttpUrl r10 = r02.f14322a;
        if (r8 != null) goto L15;
        r12.b("Host", Util.w(r10, false));
    L15:
        if (r63.c("Connection") != null) goto L18;
        r12.b("Connection", "Keep-Alive");
    L18:
        if (r63.c("Accept-Encoding") == null) goto L20;
    L22:
        CookieJar r72 = this.f14506a;
        r72.a(r10);
        if (r63.c("User-Agent") != null) goto L25;
        r12.b("User-Agent", "okhttp/4.10.0");
    L25:
        Response r132 = r13.b(r12.a());
        Headers r14 = r132.f14346f;
        HttpHeaders.d(r72, r10, r14);
        Response.Builder r64 = r132.c();
        r64.f14354a = r02;
        if (r9 == false) goto L35;
        if ("gzip".equalsIgnoreCase(Response.b("Content-Encoding", r132)) == false) goto L35;
        if (HttpHeaders.a(r132) == false) goto L35;
        ResponseBody r73 = r132.f14347l;
        if (r73 == null) goto L35;
        o r82 = new o(r73.c());
        Headers.Builder r15 = r14.k();
        r15.d("Content-Encoding");
        r15.d("Content-Length");
        r64.f14359f = r15.c().k();
        Response.b("Content-Type", r132);
        r64.g = new RealResponseBody(-1, new t(r82));
    L35:
        return r64.a();
    L20:
        if (r63.c("Range") != null) goto L22;
        r12.b("Accept-Encoding", "gzip");
        r9 = true;
        goto L22
    }
}
