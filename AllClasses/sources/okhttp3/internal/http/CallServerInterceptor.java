package okhttp3.internal.http;

import Y5.AbstractC0551b;
import Y5.s;
import Y5.t;
import f5.f;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.l;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;

/* loaded from: classes.dex */
public final class CallServerInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14507a;

    public CallServerInterceptor(boolean r12) {
        this.f14507a = r12;
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain r15) {
        Exchange r02 = r15.f14515d;
        l.d(r02);
        EventListener r12 = r02.f14421b;
        RealCall r22 = r02.f14420a;
        ExchangeCodec r32 = r02.f14423d;
        Request r152 = r15.f14516e;
        long r42 = System.currentTimeMillis();
        r12.requestHeadersStart(r22);     // Catch: IOException -> L80
        r32.b(r152);     // Catch: IOException -> L80
        r12.requestHeadersEnd(r22, r152);     // Catch: IOException -> L80
        boolean r6 = HttpMethod.a(r152.f14323b);
        Long r7 = null;
        boolean r9 = true;
        RequestBody r10 = r152.f14325d;
        RealConnection r11 = r02.f14425f;
        if (r6 == false) goto L29;
        if (r10 == null) goto L29;
        if ("100-continue".equalsIgnoreCase(r152.f14324c.c("Expect")) == true) goto L85;
        Response.Builder r62 = null;
        boolean r122 = true;
    L15:
        if (r62 == null) goto L17;
        r22.h(r02, true, false, null);
        if (r11.g != null) goto L28;
        r32.h().l();
    L28:
        r9 = r122;
    L30:
        if (r10 != null) goto L32;
    L83:
        r32.a();     // Catch: IOException -> L77
    L34:
        if (r62 != null) goto L38;
        r62 = r02.d(false);
        l.d(r62);
        if (r9 == false) goto L38;
        r12.responseHeadersStart(r22);
        r9 = false;
    L38:
        r62.f14354a = r152;
        r62.f14358e = r11.f14471e;
        r62.f14362k = r42;
        r62.f14363l = System.currentTimeMillis();
        Response r63 = r62.a();
        int r123 = r63.f14344d;
        if (r123 != 100) goto L44;
        Response.Builder r64 = r02.d(false);
        l.d(r64);
        if (r9 == false) goto L43;
        r12.responseHeadersStart(r22);
    L43:
        r64.f14354a = r152;
        r64.f14358e = r11.f14471e;
        r64.f14362k = r42;
        r64.f14363l = System.currentTimeMillis();
        r63 = r64.a();
        r123 = r63.f14344d;
    L44:
        r12.responseHeadersEnd(r22, r63);
        if (this.f14507a == true) goto L47;
    L49:
        Response.Builder r153 = r63.c();
        Response.b("Content-Type", r63);     // Catch: IOException -> L74
        long r43 = r32.d(r63);     // Catch: IOException -> L74
        r153.g = new RealResponseBody(r43, new t(new Exchange.ResponseBodySource(r02, r32.e(r63), r43)));
        Response r154 = r153.a();
    L53:
        if ("close".equalsIgnoreCase(r154.f14341a.f14324c.c("Connection")) == false) goto L55;
    L56:
        r32.h().l();
    L58:
        if (r123 != 204) goto L60;
    L61:
        ResponseBody r03 = r154.f14347l;
        if (r03 != null) goto L64;
        long r13 = -1;
    L66:
        if (r13 <= 0) goto L73;
        StringBuilder r14 = f.u("HTTP ", r123, " had non-zero Content-Length: ");
        if (r03 == null) goto L71;
        r7 = Long.valueOf(r03.b());
    L71:
        r14.append(r7);
        throw new ProtocolException(r14.toString());
    L73:
        return r154;
    L64:
        r13 = r03.b();
        goto L66
    L60:
        if (r123 != 205) goto L73;
    L55:
        if ("close".equalsIgnoreCase(Response.b("Connection", r154)) == false) goto L58;
    L74:
        e = move-exception;
        r12.responseFailed(r22, e);
        r02.e(e);
        throw e;
    L47:
        if (r123 != 101) goto L49;
        Response.Builder r155 = r63.c();
        r155.g = Util.f14381c;
        r154 = r155.a();
    L77:
        e = move-exception;
        r12.requestFailed(r22, e);
        r02.e(e);
        throw e;
    L32:
        if (r10.isDuplex() == true) goto L34;
    L17:
        if (r10.isDuplex() == true) goto L87;
        s r92 = AbstractC0551b.c(r02.b(r152, false));
        r10.writeTo(r92);
        r92.close();
        goto L28
    L87:
        r32.c();     // Catch: IOException -> L20
        r10.writeTo(AbstractC0551b.c(r02.b(r152, true)));
    L20:
        e = move-exception;
        r12.requestFailed(r22, e);
        r02.e(e);
        throw e;
    L85:
        r32.c();     // Catch: IOException -> L11
        r62 = r02.d(true);
        r12.responseHeadersStart(r22);
        r122 = false;
    L11:
        e = move-exception;
        r12.requestFailed(r22, e);
        r02.e(e);
        throw e;
    L29:
        r22.h(r02, true, false, null);
        r62 = null;
    L80:
        e = move-exception;
        r12.requestFailed(r22, e);
        r02.e(e);
        throw e;
    }
}
