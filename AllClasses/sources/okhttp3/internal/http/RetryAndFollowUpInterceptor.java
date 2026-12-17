package okhttp3.internal.http;

import com.google.android.gms.common.api.f;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.l;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.tls.OkHostnameVerifier;
import p5.AbstractC1545k;
import p5.C1553s;

/* loaded from: classes.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    public final OkHttpClient f14523a;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public RetryAndFollowUpInterceptor(OkHttpClient r12) {
        this.f14523a = r12;
    }

    public static int d(Response r12, int r22) {
        String r13 = Response.b("Retry-After", r12);
        if (r13 != null) goto L5;
        return r22;
    L5:
        Pattern r23 = Pattern.compile("\\d+");
        l.f(r23, "compile(...)");
        if (r23.matcher(r13).matches() == false) goto L9;
        Integer r14 = Integer.valueOf(r13);
        l.f(r14, "valueOf(header)");
        return r14.intValue();
    L9:
        return f.API_PRIORITY_OTHER;
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain r31) {
        Request r02 = r31.f14516e;
        RealCall r32 = r31.f14512a;
        List r8 = C1553s.f14914a;
        Response r9 = null;
        int r10 = 0;
        Request r42 = r02;
    L3:
        boolean r03 = true;
    L4:
        r32.getClass();
        if (r32.f14456q != null) goto L93;
        monitor-enter(r32);
    L86:
        th = move-exception;
        throw th;
    L8:
        if (r32.f14458s == true) goto L89;
        if (r32.f14457r == true) goto L85;
        monitor-exit(r32);
        if (r03 == false) goto L22;
        RealConnectionPool r11 = r32.f14448d;
        HttpUrl r12 = r42.f14322a;
        boolean r13 = r12.f14243i;
        OkHttpClient r14 = r32.f14445a;
        if (r13 == false) goto L20;
        SSLSocketFactory r132 = r14.f14281t;
        if (r132 == null) goto L19;
        OkHostnameVerifier r15 = r14.f14285x;
        CertificatePinner r23 = r14.f14286y;
        SSLSocketFactory r21 = r132;
        OkHostnameVerifier r22 = r15;
    L21:
        List r28 = r8;
        int r29 = r10;
        r32.f14453n = new ExchangeFinder(r11, new Address(r12.f14239d, r12.f14240e, r14.f14277p, r14.f14280s, r21, r22, r23, r14.f14279r, r14.f14284w, r14.f14283v, r14.f14278q), r32, r32.f14449e);
    L94:
    L31:
        th = move-exception;
        r32.f(true);
        throw th;
    L24:
        if (r32.f14460u == true) goto L81;
        Response r04 = r31.b(r42);     // Catch: Throwable -> L31 IOException -> L65 RouteException -> L73
    L26:
        if (r9 == null) goto L30;
        Response.Builder r05 = r04.c();     // Catch: Throwable -> L31
        Response.Builder r43 = r9.c();     // Catch: Throwable -> L31
        r43.g = null;     // Catch: Throwable -> L31
        Response r44 = r43.a();     // Catch: Throwable -> L31
        if (r44.f14347l != null) goto L34;
        r05.j = r44;     // Catch: Throwable -> L31
        r04 = r05.a();     // Catch: Throwable -> L31
        goto L30
    L34:
        throw new IllegalArgumentException("priorResponse.body != null");     // Catch: Throwable -> L31
    L30:
        r9 = r04;
        Exchange r06 = r32.f14456q;     // Catch: Throwable -> L31
        r42 = b(r9, r06);     // Catch: Throwable -> L31
        if (r42 == null) goto L38;
        RequestBody r07 = r42.f14325d;     // Catch: Throwable -> L31
        if (r07 != null) goto L53;
    L56:
        ResponseBody r08 = r9.f14347l;     // Catch: Throwable -> L31
        if (r08 == null) goto L60;
        Util.c(r08);     // Catch: Throwable -> L31
    L60:
        r10 = r29 + 1;
        if (r10 > 20) goto L64;
        r32.f(true);
        r8 = r28;
        goto L3
    L64:
        throw new ProtocolException(l.k(Integer.valueOf(r10), "Too many follow-up requests: "));     // Catch: Throwable -> L31
    L53:
        if (r07.isOneShot() == false) goto L56;
        r32.f(false);
        return r9;
    L38:
        if (r06 == null) goto L47;
        if (r06.f14424e == false) goto L47;
        if (r32.f14455p == true) goto L46;
        r32.f14455p = true;     // Catch: Throwable -> L31
        r32.f14450f.j();     // Catch: Throwable -> L31
        goto L47
    L46:
        throw new IllegalStateException("Check failed.");     // Catch: Throwable -> L31
    L47:
        r32.f(false);
        return r9;
    L65:
        e = move-exception;
        if (c(e, r32, r42, !(e instanceof ConnectionShutdownException)) == false) goto L71;
        r8 = AbstractC1545k.D0(r28, e);     // Catch: Throwable -> L31
        r32.f(true);
        r10 = r29;
        r03 = false;
        goto L4
    L71:
        Util.A(e, r28);     // Catch: Throwable -> L31
        throw e;     // Catch: Throwable -> L31
    L73:
        e = move-exception;
        List r82 = r28;
        if (c(e.f14495b, r32, r42, false) == false) goto L78;
        r8 = AbstractC1545k.D0(r82, e.f14494a);     // Catch: Throwable -> L31
        r32.f(true);
        r03 = false;
        r10 = r29;
        goto L4
    L78:
        IOException r09 = e.f14494a;     // Catch: Throwable -> L31
        Util.A(r09, r82);     // Catch: Throwable -> L31
        throw r09;     // Catch: Throwable -> L31
    L81:
        throw new IOException("Canceled");     // Catch: Throwable -> L31
    L19:
        throw new IllegalStateException("CLEARTEXT-only client");
    L20:
        r21 = null;
        r22 = null;
        r23 = null;
        goto L21
    L22:
        r28 = r8;
        r29 = r10;
        goto L94
    L85:
        throw new IllegalStateException("Check failed.");     // Catch: Throwable -> L86
    L89:
        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");     // Catch: Throwable -> L86
    L93:
        throw new IllegalStateException("Check failed.");
    }

    public final Request b(Response r11, Exchange r12) {
        RequestBody r02 = null;
        if (r12 != null) goto L5;
    L4:
        Route r13 = null;
    L9:
        int r22 = r11.f14344d;
        Request r32 = r11.f14341a;
        String r42 = r32.f14323b;
        boolean r52 = false;
        if (r22 == 307) goto L79;
        if (r22 == 308) goto L79;
        if (r22 == 401) goto L78;
        if (r22 != 421) goto L17;
        RequestBody r14 = r32.f14325d;
        if (r14 != null) goto L61;
    L63:
        if (r12 != null) goto L65;
    L76:
        return null;
    L65:
        if (l.c(r12.f14422c.f14438b.f14146h.f14239d, r12.f14425f.f14468b.f14368a.f14146h.f14239d) == true) goto L76;
        RealConnection r122 = r12.f14425f;
        monitor-enter(r122);
        r122.f14475k = true;     // Catch: Throwable -> L73
        monitor-exit(r122);
        return r11.f14341a;
    L73:
        th = move-exception;
        throw th;
    L61:
        if (r14.isOneShot() == false) goto L63;
        return null;
    L17:
        if (r22 != 503) goto L19;
        Response r15 = r11.f14350o;
        if (r15 == null) goto L54;
        if (r15.f14344d != 503) goto L54;
        return null;
    L54:
        if (d(r11, f.API_PRIORITY_OTHER) == 0) goto L56;
        return null;
    L56:
        return r11.f14341a;
    L19:
        if (r22 != 407) goto L21;
        l.d(r13);
        if (r13.f14369b.type() != Proxy.Type.HTTP) goto L47;
        return this.f14523a.f14279r.a(r13, r11);
    L47:
        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
    L21:
        if (r22 == 408) goto L25;
        switch(r22) {
            case 300: goto L79;
            case 301: goto L79;
            case 302: goto L79;
            case 303: goto L79;
            default: goto L23;
        };
    L23:
        return null;
    L25:
        if (this.f14523a.f14272f == true) goto L27;
        return null;
    L27:
        RequestBody r16 = r32.f14325d;
        if (r16 != null) goto L30;
    L32:
        Response r17 = r11.f14350o;
        if (r17 == null) goto L38;
        if (r17.f14344d != 408) goto L38;
        return null;
    L38:
        if (d(r11, 0) <= 0) goto L41;
        return null;
    L41:
        return r11.f14341a;
    L30:
        if (r16.isOneShot() == false) goto L32;
        return null;
    L78:
        return this.f14523a.f14273l.a(r13, r11);
    L79:
        OkHttpClient r123 = this.f14523a;
        if (r123.f14274m == false) goto L125;
        String r18 = Response.b("Location", r11);
        if (r18 == null) goto L126;
        Request r23 = r11.f14341a;
        HttpUrl r33 = r23.f14322a;
        r33.getClass();
        HttpUrl.Builder r9 = new HttpUrl.Builder();     // Catch: IllegalArgumentException -> L88
        r9.b(r33, r18);     // Catch: IllegalArgumentException -> L88
    L89:
        if (r9 != null) goto L91;
        HttpUrl r19 = null;
    L92:
        if (r19 != null) goto L95;
        return null;
    L95:
        if (l.c(r19.f14236a, r23.f14322a.f14236a) == false) goto L97;
    L99:
        Request.Builder r124 = r23.a();
        if (HttpMethod.a(r42) == false) goto L117;
        HttpMethod.f14511a.getClass();
        boolean r92 = r42.equals("PROPFIND");
        int r112 = r11.f14344d;
        if (r92 == true) goto L105;
        if (r112 == 308) goto L105;
        if (r112 == 307) goto L105;
    L107:
        if (r42.equals("PROPFIND") == true) goto L111;
        if (r112 == 308) goto L111;
        if (r112 == 307) goto L111;
        r124.c("GET", null);
    L114:
        if (r52 == true) goto L117;
        r124.f14330c.d("Transfer-Encoding");
        r124.f14330c.d("Content-Length");
        r124.f14330c.d("Content-Type");
    L111:
        if (r52 == false) goto L113;
        r02 = r23.f14325d;
    L113:
        r124.c(r42, r02);
    L105:
        r52 = true;
    L117:
        if (Util.a(r23.f14322a, r19) == true) goto L119;
        r124.f14330c.d("Authorization");
    L119:
        r124.f14328a = r19;
        return r124.a();
    L97:
        if (r123.f14275n == true) goto L99;
        return null;
    L91:
        r19 = r9.a();
    L88:
        r9 = null;
        goto L89
    L126:
        return null;
    L125:
        return null;
    L5:
        RealConnection r110 = r12.f14425f;
        if (r110 == null) goto L4;
        r13 = r110.f14468b;
        goto L9
    }

    public final boolean c(IOException r42, RealCall r52, Request r6, boolean r7) {
        if (this.f14523a.f14272f == true) goto L5;
        return false;
    L5:
        if (r7 == false) goto L14;
        RequestBody r62 = r6.f14325d;
        if (r62 == null) goto L11;
        if (r62.isOneShot() == false) goto L11;
    L12:
        return false;
    L11:
        if ((r42 instanceof FileNotFoundException) == true) goto L12;
    L14:
        if ((r42 instanceof ProtocolException) == false) goto L17;
    L29:
        return false;
    L17:
        if ((r42 instanceof InterruptedIOException) == false) goto L23;
        if ((r42 instanceof SocketTimeoutException) == false) goto L29;
        if (r7 == true) goto L29;
    L30:
        ExchangeFinder r43 = r52.f14453n;
        l.d(r43);
        int r53 = r43.g;
        if (r53 != 0) goto L38;
        if (r43.f14443h != 0) goto L38;
        if (r43.f14444i != 0) goto L38;
        boolean r44 = false;
    L77:
        if (r44 == true) goto L79;
        return false;
    L79:
        return true;
    L38:
        if (r43.j == null) goto L40;
    L39:
        r44 = true;
        goto L77
    L40:
        Route r72 = null;
        if (r53 <= 1) goto L43;
    L65:
        if (r72 == null) goto L67;
        r43.j = r72;
        goto L39
    L67:
        RouteSelector.Selection r54 = r43.f14441e;
        if (r54 != null) goto L71;
    L73:
        RouteSelector r45 = r43.f14442f;
        if (r45 == null) goto L39;
        r44 = r45.a();
        goto L77
    L71:
        if (r54.a() != true) goto L73;
    L43:
        if (r43.f14443h > 1) goto L65;
        if (r43.f14444i > 0) goto L65;
        RealConnection r55 = r43.f14439c.f14454o;
        if (r55 == null) goto L65;
        monitor-enter(r55);
    L62:
        th = move-exception;
        throw th;
    L52:
        if (r55.f14476l == 0) goto L56;
        monitor-exit(r55);
        goto L65
    L56:
        if (Util.a(r55.f14468b.f14368a.f14146h, r43.f14438b.f14146h) == true) goto L59;
        monitor-exit(r55);
        goto L65
    L59:
        r72 = r55.f14468b;     // Catch: Throwable -> L62
        monitor-exit(r55);
        goto L65
    L23:
        if ((r42 instanceof SSLHandshakeException) == false) goto L28;
        if ((r42.getCause() instanceof CertificateException) == true) goto L29;
    L28:
        if ((r42 instanceof SSLPeerUnverifiedException) == false) goto L30;
        goto L29
    }
}
