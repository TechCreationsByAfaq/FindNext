package okhttp3.internal.connection;

import D5.b;
import K5.g;
import W3.a;
import Y5.AbstractC0551b;
import Y5.j;
import Y5.s;
import Y5.t;
import com.google.android.gms.common.api.f;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.l;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.Connection;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskQueue$execute$1;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Http2Writer;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class RealConnection extends Http2Connection.Listener implements Connection {

    /* renamed from: b, reason: collision with root package name */
    public final Route f14468b;

    /* renamed from: c, reason: collision with root package name */
    public Socket f14469c;

    /* renamed from: d, reason: collision with root package name */
    public Socket f14470d;

    /* renamed from: e, reason: collision with root package name */
    public Handshake f14471e;

    /* renamed from: f, reason: collision with root package name */
    public Protocol f14472f;
    public Http2Connection g;

    /* renamed from: h, reason: collision with root package name */
    public t f14473h;

    /* renamed from: i, reason: collision with root package name */
    public s f14474i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f14475k;

    /* renamed from: l, reason: collision with root package name */
    public int f14476l;

    /* renamed from: m, reason: collision with root package name */
    public int f14477m;

    /* renamed from: n, reason: collision with root package name */
    public int f14478n;

    /* renamed from: o, reason: collision with root package name */
    public int f14479o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f14480p;

    /* renamed from: q, reason: collision with root package name */
    public long f14481q;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14482a = null;

        static {
            int[] r02 = new int[Proxy.Type.values().length];
            r02[Proxy.Type.DIRECT.ordinal()] = 1;
            r02[Proxy.Type.HTTP.ordinal()] = 2;
            f14482a = r02;
        }
    }

    static {
        new Companion(0);
    }

    public RealConnection(RealConnectionPool r22, Route r32) {
        l.g(r22, "connectionPool");
        l.g(r32, "route");
        this.f14468b = r32;
        this.f14479o = 1;
        this.f14480p = new ArrayList();
        this.f14481q = Long.MAX_VALUE;
    }

    public static void d(OkHttpClient r32, Route r42, IOException r52) {
        l.g(r42, "failedRoute");
        l.g(r52, "failure");
        if (r42.f14369b.type() == Proxy.Type.DIRECT) goto L5;
        Address r02 = r42.f14368a;
        r02.g.connectFailed(r02.f14146h.g(), r42.f14369b.address(), r52);
    L5:
        RouteDatabase r33 = r32.f14266F;
        monitor-enter(r33);
        r33.f14493a.add(r42);     // Catch: Throwable -> L10
        monitor-exit(r33);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final synchronized void a(Http2Connection r22, Settings r32) {
        monitor-enter(this);
        l.g(r22, "connection");     // Catch: Throwable -> L10
        l.g(r32, "settings");     // Catch: Throwable -> L10
        if ((r32.f14710a & 16) == 0) goto L6;
        int r23 = r32.f14711b[4];     // Catch: Throwable -> L10
    L7:
        this.f14479o = r23;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r23 = f.API_PRIORITY_OTHER;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final void b(Http2Stream r32) {
        r32.c(ErrorCode.f14558l, null);
    }

    public final void c(int r17, int r18, int r19, int r20, boolean r21, Call r22, EventListener r23) {
        l.g(r22, "call");
        l.g(r23, "eventListener");
        if (this.f14472f != null) goto L85;
        List r02 = this.f14468b.f14368a.j;
        ConnectionSpecSelector r10 = new ConnectionSpecSelector(r02);
        Address r12 = this.f14468b.f14368a;
        if (r12.f14142c != null) goto L16;
        if (r02.contains(ConnectionSpec.f14193f) == false) goto L14;
        String r03 = this.f14468b.f14368a.f14146h.f14239d;
        Platform.f14741a.getClass();
        if (Platform.f14742b.h(r03) == false) goto L12;
    L17:
        RouteException r122 = null;
    L86:
        Route r04 = this.f14468b;     // Catch: IOException -> L31
        if (r04.f14368a.f14142c != null) goto L22;
    L24:
        boolean r05 = false;
    L25:
        if (r05 == false) goto L88;
        f(r17, r18, r19, r22, r23);     // Catch: IOException -> L31
        if (this.f14469c == null) goto L38;
    L90:
        g(r10, r20, r22, r23);     // Catch: IOException -> L49
        Route r06 = this.f14468b;     // Catch: IOException -> L49
        r23.connectEnd(r22, r06.f14370c, r06.f14369b, this.f14472f);     // Catch: IOException -> L49
    L49:
        e = e;
    L53:
        Socket r13 = this.f14470d;
        if (r13 == null) goto L57;
        Util.d(r13);
    L57:
        Socket r14 = this.f14469c;
        if (r14 == null) goto L61;
        Util.d(r14);
    L61:
        this.f14470d = null;
        this.f14469c = null;
        this.f14473h = null;
        this.f14474i = null;
        this.f14471e = null;
        this.f14472f = null;
        this.g = null;
        this.f14479o = 1;
        Route r15 = this.f14468b;
        r23.connectFailed(r22, r15.f14370c, r15.f14369b, null, e);
        if (r122 != null) goto L64;
        r122 = new RouteException(e);
    L65:
        if (r21 == false) goto L81;
        r10.f14419d = true;
        if (r10.f14418c == false) goto L102;
        if ((e instanceof ProtocolException) == true) goto L103;
        if ((e instanceof InterruptedIOException) == true) goto L104;
        if ((e instanceof SSLHandshakeException) == false) goto L77;
        if ((e.getCause() instanceof CertificateException) == false) goto L77;
        throw r122;
    L77:
        if ((e instanceof SSLPeerUnverifiedException) == true) goto L106;
        if ((e instanceof SSLException) == true) goto L86;
        throw r122;
    L106:
        throw r122;
    L104:
        throw r122;
    L103:
        throw r122;
    L102:
        throw r122;
    L81:
        throw r122;
    L64:
        b.i(r122.f14494a, e);
        r122.f14495b = e;
    L38:
        Route r07 = this.f14468b;
        if (r07.f14368a.f14142c != null) goto L41;
    L47:
        this.f14481q = System.nanoTime();
        return;
    L41:
        if (r07.f14369b.type() != Proxy.Type.HTTP) goto L47;
        if (this.f14469c != null) goto L47;
        throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
    L88:
        e(r17, r18, r22, r23);     // Catch: IOException -> L51
    L51:
        e = e;
        goto L53
    L22:
        if (r04.f14369b.type() != Proxy.Type.HTTP) goto L24;
        r05 = true;
    L31:
        e = e;
        goto L53
    L12:
        throw new RouteException(new UnknownServiceException(f5.f.s("CLEARTEXT communication to ", r03, " not permitted by network security policy")));
    L14:
        throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
    L16:
        if (r12.f14147i.contains(Protocol.f14318l) == false) goto L17;
        throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
    L85:
        throw new IllegalStateException("already connected");
    }

    public final void e(int r52, int r6, Call r7, EventListener r8) {
        Route r02 = this.f14468b;
        Proxy r12 = r02.f14369b;
        Address r03 = r02.f14368a;
        Proxy.Type r22 = r12.type();
        if (r22 != null) goto L5;
        int r23 = -1;
    L7:
        if (r23 != 1) goto L9;
    L11:
        Socket r04 = r03.f14141b.createSocket();
        l.d(r04);
    L12:
        this.f14469c = r04;
        r8.connectStart(r7, this.f14468b.f14370c, r12);
        r04.setSoTimeout(r6);
        Platform.f14741a.getClass();     // Catch: ConnectException -> L22
        Platform.f14742b.e(r04, this.f14468b.f14370c, r52);     // Catch: ConnectException -> L22
        this.f14473h = new t(AbstractC0551b.i(r04));     // Catch: NullPointerException -> L16
        this.f14474i = AbstractC0551b.c(AbstractC0551b.h(r04));     // Catch: NullPointerException -> L16
        return;
    L16:
        e = move-exception;
        if (l.c(e.getMessage(), "throw with null exception") == true) goto L21;
        return;
    L21:
        throw new IOException(e);
    L22:
        e = move-exception;
        ConnectException r62 = new ConnectException(l.k(this.f14468b.f14370c, "Failed to connect to "));
        r62.initCause(e);
        throw r62;
    L9:
        if (r23 == 2) goto L11;
        r04 = new Socket(r12);
        goto L12
    L5:
        r23 = WhenMappings.f14482a[r22.ordinal()];
        goto L7
    }

    public final void f(int r11, int r12, int r13, Call r14, EventListener r15) {
        Request.Builder r02 = new Request.Builder();
        Route r16 = this.f14468b;
        HttpUrl r22 = r16.f14368a.f14146h;
        l.g(r22, "url");
        r02.f14328a = r22;
        r02.c("CONNECT", null);
        Address r23 = r16.f14368a;
        r02.b("Host", Util.w(r23.f14146h, true));
        r02.b("Proxy-Connection", "Keep-Alive");
        r02.b("User-Agent", "okhttp/4.10.0");
        Request r03 = r02.a();
        Response.Builder r42 = new Response.Builder();
        r42.f14354a = r03;
        r42.f14355b = Protocol.f14315d;
        r42.f14356c = 407;
        r42.f14357d = "Preemptive Authenticate";
        r42.g = Util.f14381c;
        r42.f14362k = -1;
        r42.f14363l = -1;
        Headers.Builder r7 = r42.f14359f;
        r7.getClass();
        Headers.f14232b.getClass();
        Headers.Companion.a("Proxy-Authenticate");
        Headers.Companion.b("OkHttp-Preemptive", "Proxy-Authenticate");
        r7.d("Proxy-Authenticate");
        r7.b("Proxy-Authenticate", "OkHttp-Preemptive");
        Request r43 = r23.f14145f.a(r16, r42.a());
        if (r43 == null) goto L6;
        r03 = r43;
    L6:
        e(r11, r12, r14, r15);
        String r112 = "CONNECT " + Util.w(r03.f14322a, true) + " HTTP/1.1";
    L7:
        t r142 = this.f14473h;
        l.d(r142);
        s r152 = this.f14474i;
        l.d(r152);
        Http1ExchangeCodec r44 = new Http1ExchangeCodec(null, this, r142, r152);
        TimeUnit r9 = TimeUnit.MILLISECONDS;
        r142.f7580a.a().g(r12, r9);
        r152.f7577a.a().g(r13, r9);
        r44.k(r03.f14324c, r112);
        r44.a();
        Response.Builder r52 = r44.g(false);
        l.d(r52);
        r52.f14354a = r03;
        Response r04 = r52.a();
        r44.j(r04);
        int r53 = r04.f14344d;
        if (r53 == 200) goto L21;
        if (r53 != 407) goto L19;
        Request r143 = r23.f14145f.a(r16, r04);
        if (r143 == null) goto L17;
        if ("close".equalsIgnoreCase(Response.b("Connection", r04)) == true) goto L31;
        r03 = r143;
        goto L7
    L31:
        return;
    L17:
        throw new IOException("Failed to authenticate with proxy");
    L19:
        throw new IOException(l.k(Integer.valueOf(r53), "Unexpected response code for CONNECT: "));
    L21:
        if (r142.f7581b.m() == false) goto L26;
        if (r152.f7578b.m() == false) goto L26;
        return;
    L26:
        throw new IOException("TLS tunnel buffered too many bytes!");
    }

    public final void g(ConnectionSpecSelector r11, int r12, Call r13, EventListener r14) {
        Address r02 = this.f14468b.f14368a;
        if (r02.f14142c != null) goto L10;
        List r112 = r02.f14147i;
        Protocol r132 = Protocol.f14318l;
        if (r112.contains(r132) == false) goto L8;
        this.f14470d = this.f14469c;
        this.f14472f = r132;
        m(r12);
        return;
    L8:
        this.f14470d = this.f14469c;
        this.f14472f = Protocol.f14315d;
        return;
    L10:
        r14.secureConnectStart(r13);
        Address r22 = this.f14468b.f14368a;
        SSLSocketFactory r32 = r22.f14142c;
        SSLSocket r42 = null;
        String r43 = null;
        l.d(r32);     // Catch: Throwable -> L39
        Socket r52 = this.f14469c;     // Catch: Throwable -> L39
        HttpUrl r6 = r22.f14146h;     // Catch: Throwable -> L39
        Socket r33 = r32.createSocket(r52, r6.f14239d, r6.f14240e, true);     // Catch: Throwable -> L39
        if (r33 == null) goto L42;
        SSLSocket r34 = (SSLSocket) r33;     // Catch: Throwable -> L39
        ConnectionSpec r113 = r11.a(r34);     // Catch: Throwable -> L17
        if (r113.f14195b == false) goto L19;
        Platform.f14741a.getClass();     // Catch: Throwable -> L17
        Platform.f14742b.d(r34, r22.f14146h.f14239d, r22.f14147i);     // Catch: Throwable -> L17
    L19:
        r34.startHandshake();     // Catch: Throwable -> L17
        SSLSession r53 = r34.getSession();     // Catch: Throwable -> L17
        Handshake.Companion r62 = Handshake.f14225e;     // Catch: Throwable -> L17
        l.f(r53, "sslSocketSession");     // Catch: Throwable -> L17
        r62.getClass();     // Catch: Throwable -> L17
        Handshake r63 = Handshake.Companion.a(r53);     // Catch: Throwable -> L17
        HostnameVerifier r7 = r22.f14143d;     // Catch: Throwable -> L17
        l.d(r7);     // Catch: Throwable -> L17
        if (r7.verify(r22.f14146h.f14239d, r53) == true) goto L27;
        List r114 = r63.a();     // Catch: Throwable -> L17
        if (r114.isEmpty() == true) goto L26;
        X509Certificate r115 = (X509Certificate) r114.get(0);     // Catch: Throwable -> L17
        StringBuilder r133 = new StringBuilder("\n              |Hostname ");     // Catch: Throwable -> L17
        r133.append(r22.f14146h.f14239d);     // Catch: Throwable -> L17
        r133.append(" not verified:\n              |    certificate: ");     // Catch: Throwable -> L17
        CertificatePinner.f14163c.getClass();     // Catch: Throwable -> L17
        l.g(r115, "certificate");     // Catch: Throwable -> L17
        j r142 = j.f7556d;     // Catch: Throwable -> L17
        byte[] r143 = r115.getPublicKey().getEncoded();     // Catch: Throwable -> L17
        l.f(r143, "publicKey.encoded");     // Catch: Throwable -> L17
        r133.append(l.k(a.j(r143).b("SHA-256").a(), "sha256/"));     // Catch: Throwable -> L17
        r133.append("\n              |    DN: ");     // Catch: Throwable -> L17
        r133.append(r115.getSubjectDN().getName());     // Catch: Throwable -> L17
        r133.append("\n              |    subjectAltNames: ");     // Catch: Throwable -> L17
        OkHostnameVerifier.f14780a.getClass();     // Catch: Throwable -> L17
        r133.append(AbstractC1545k.C0(OkHostnameVerifier.a(r115, 7), OkHostnameVerifier.a(r115, 2)));     // Catch: Throwable -> L17
        r133.append("\n              ");     // Catch: Throwable -> L17
        throw new SSLPeerUnverifiedException(g.c0(r133.toString()));     // Catch: Throwable -> L17
    L26:
        throw new SSLPeerUnverifiedException("Hostname " + r22.f14146h.f14239d + " not verified (no certificates)");     // Catch: Throwable -> L17
    L27:
        CertificatePinner r03 = r22.f14144e;     // Catch: Throwable -> L17
        l.d(r03);     // Catch: Throwable -> L17
        this.f14471e = new Handshake(r63.f14226a, r63.f14227b, r63.f14228c, new RealConnection$connectTls$1(r03, r63, r22));     // Catch: Throwable -> L17
        r03.b(r22.f14146h.f14239d, new RealConnection$connectTls$2(this));     // Catch: Throwable -> L17
        if (r113.f14195b == false) goto L30;
        Platform.f14741a.getClass();     // Catch: Throwable -> L17
        r43 = Platform.f14742b.f(r34);     // Catch: Throwable -> L17
    L30:
        this.f14470d = r34;     // Catch: Throwable -> L17
        this.f14473h = new t(AbstractC0551b.i(r34));     // Catch: Throwable -> L17
        this.f14474i = AbstractC0551b.c(AbstractC0551b.h(r34));     // Catch: Throwable -> L17
        if (r43 == null) goto L33;
        Protocol.f14313b.getClass();     // Catch: Throwable -> L17
        Protocol r116 = Protocol.Companion.a(r43);     // Catch: Throwable -> L17
    L34:
        this.f14472f = r116;     // Catch: Throwable -> L17
        Platform.f14741a.getClass();
        Platform.f14742b.a(r34);
        r14.secureConnectEnd(r13, this.f14471e);
        if (this.f14472f != Protocol.f14317f) goto L51;
        m(r12);
        return;
    L51:
        return;
    L33:
        r116 = Protocol.f14315d;     // Catch: Throwable -> L17
    L17:
        th = th;
        r42 = r34;
    L43:
        if (r42 == null) goto L45;
        Platform.f14741a.getClass();
        Platform.f14742b.a(r42);
    L45:
        if (r42 == null) goto L48;
        Util.d(r42);
    L48:
        throw th;
    L42:
        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");     // Catch: Throwable -> L39
    L39:
        th = th;
        goto L43
    }

    public final synchronized void h() {
        monitor-enter(this);
        this.f14477m++;
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean i(Address r9, List r10) {
        byte[] r02 = Util.f14379a;
        if (this.f14480p.size() < this.f14479o) goto L5;
    L48:
        return false;
    L5:
        if (this.j == true) goto L48;
        Route r03 = this.f14468b;
        if (r03.f14368a.a(r9) == true) goto L10;
        return false;
    L10:
        HttpUrl r12 = r9.f14146h;
        String r32 = r12.f14239d;
        Address r42 = r03.f14368a;
        if (l.c(r32, r42.f14146h.f14239d) == false) goto L14;
        return true;
    L14:
        if (this.g != null) goto L16;
        return false;
    L16:
        if (r10 == null) goto L48;
        if (r10.isEmpty() == true) goto L48;
        Iterator r102 = r10.iterator();
    L22:
        if (r102.hasNext() == false) goto L48;
        Route r33 = (Route) r102.next();
        Proxy.Type r6 = r33.f14369b.type();
        Proxy.Type r7 = Proxy.Type.DIRECT;
        if (r6 != r7) goto L22;
        if (r03.f14369b.type() != r7) goto L22;
        InetSocketAddress r34 = r33.f14370c;
        if (l.c(r03.f14370c, r34) == false) goto L22;
        OkHostnameVerifier r103 = OkHostnameVerifier.f14780a;
        if (r9.f14143d == r103) goto L32;
        return false;
    L32:
        byte[] r04 = Util.f14379a;
        HttpUrl r05 = r42.f14146h;
        int r35 = r05.f14240e;
        if (r12.f14240e != r35) goto L48;
        String r06 = r05.f14239d;
        String r13 = r12.f14239d;
        if (l.c(r13, r06) == false) goto L39;
    L50:
        CertificatePinner r92 = r9.f14144e;     // Catch: SSLPeerUnverifiedException -> L49
        l.d(r92);     // Catch: SSLPeerUnverifiedException -> L49
        Handshake r104 = this.f14471e;     // Catch: SSLPeerUnverifiedException -> L49
        l.d(r104);     // Catch: SSLPeerUnverifiedException -> L49
        r92.a(r13, r104.a());     // Catch: SSLPeerUnverifiedException -> L49
        return true;
    L39:
        if (this.f14475k == true) goto L48;
        Handshake r07 = this.f14471e;
        if (r07 == null) goto L48;
        List r08 = r07.a();
        if (r08.isEmpty() == true) goto L48;
        X509Certificate r09 = (X509Certificate) r08.get(0);
        r103.getClass();
        if (OkHostnameVerifier.c(r13, r09) == false) goto L48;
        goto L48
    }

    public final boolean j(boolean r9) {
        byte[] r02 = Util.f14379a;
        long r03 = System.nanoTime();
        Socket r22 = this.f14469c;
        l.d(r22);
        Socket r32 = this.f14470d;
        l.d(r32);
        t r42 = this.f14473h;
        l.d(r42);
        if (r22.isClosed() == false) goto L5;
    L35:
        return false;
    L5:
        if (r32.isClosed() == true) goto L35;
        if (r32.isInputShutdown() == true) goto L35;
        if (r32.isOutputShutdown() == true) goto L35;
        Http2Connection r23 = this.g;
        if (r23 != null) goto L14;
        monitor-enter(this);
        long r04 = r03 - this.f14481q;
        monitor-exit(this);
        if (r04 < 10000000000L) goto L31;
        if (r9 == false) goto L31;
        int r92 = r32.getSoTimeout();     // Catch: SocketTimeoutException -> L29 IOException -> L36
        r32.setSoTimeout(1);     // Catch: Throwable -> L26
        boolean r05 = !r42.b();
        r32.setSoTimeout(r92);     // Catch: SocketTimeoutException -> L29 IOException -> L36
        return r05;
    L26:
        th = move-exception;
        r32.setSoTimeout(r92);     // Catch: SocketTimeoutException -> L29 IOException -> L36
        throw th;     // Catch: SocketTimeoutException -> L29 IOException -> L36
    L30:
        return true;
    L43:
        return false;
    L31:
        return true;
    L32:
        th = move-exception;
        throw th;
    L14:
        return r23.e(r03);
    }

    public final ExchangeCodec k(OkHttpClient r7, RealInterceptorChain r8) {
        Socket r02 = this.f14470d;
        l.d(r02);
        t r12 = this.f14473h;
        l.d(r12);
        s r22 = this.f14474i;
        l.d(r22);
        Http2Connection r32 = this.g;
        if (r32 != null) goto L7;
        int r33 = r8.g;
        r02.setSoTimeout(r33);
        TimeUnit r52 = TimeUnit.MILLISECONDS;
        r12.f7580a.a().g(r33, r52);
        r22.f7577a.a().g(r8.f14518h, r52);
        return new Http1ExchangeCodec(r7, this, r12, r22);
    L7:
        return new Http2ExchangeCodec(r7, this, r8, r32);
    }

    public final synchronized void l() {
        monitor-enter(this);
        this.j = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void m(int r9) {
        Socket r02 = this.f14470d;
        l.d(r02);
        t r12 = this.f14473h;
        l.d(r12);
        s r22 = this.f14474i;
        l.d(r22);
        r02.setSoTimeout(0);
        TaskRunner r52 = TaskRunner.f14406i;
        Http2Connection.Builder r42 = new Http2Connection.Builder(r52);
        String r6 = this.f14468b.f14368a.f14146h.f14239d;
        l.g(r6, "peerName");
        r42.f14644b = r02;
        String r03 = Util.f14384f + ' ' + r6;
        l.g(r03, "<set-?>");
        r42.f14645c = r03;
        r42.f14646d = r12;
        r42.f14647e = r22;
        r42.f14648f = this;
        r42.f14649h = r9;
        Http2Connection r92 = new Http2Connection(r42);
        this.g = r92;
        Http2Connection.f14591F.getClass();
        Settings r04 = Http2Connection.f14592G;
        if ((r04.f14710a & 16) == 0) goto L5;
        int r05 = r04.f14711b[4];
    L6:
        this.f14479o = r05;
        Http2Writer r06 = r92.f14595C;
        monitor-enter(r06);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (r06.f14699d == true) goto L23;
        Logger r13 = Http2Writer.f14695f;     // Catch: Throwable -> L13
        if (r13.isLoggable(Level.FINE) == false) goto L15;
        r13.fine(Util.i(l.k(Http2.f14587b.d(), ">> CONNECTION "), new Object[0]));     // Catch: Throwable -> L13
    L15:
        r06.f14696a.c(Http2.f14587b);     // Catch: Throwable -> L13
        r06.f14696a.flush();     // Catch: Throwable -> L13
        monitor-exit(r06);
        r92.f14595C.m(r92.f14614v);
        if (r92.f14614v.a() == 65535) goto L20;
        r92.f14595C.n(0, r0 - 65535);
    L20:
        TaskQueue r07 = r52.e();
        final String r14 = r92.f14600c;
        final Http2Connection.ReaderRunnable r93 = r92.f14596D;
        r07.c(new TaskQueue$execute$1(r14, r93), 0);
        return;
    L23:
        throw new IOException("closed");     // Catch: Throwable -> L13
    L5:
        r05 = f.API_PRIORITY_OTHER;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Connection{");
        Route r12 = this.f14468b;
        r02.append(r12.f14368a.f14146h.f14239d);
        r02.append(':');
        r02.append(r12.f14368a.f14146h.f14240e);
        r02.append(", proxy=");
        r02.append(r12.f14369b);
        r02.append(" hostAddress=");
        r02.append(r12.f14370c);
        r02.append(" cipherSuite=");
        Handshake r13 = this.f14471e;
        Object r22 = "none";
        if (r13 == null) goto L9;
        CipherSuite r14 = r13.f14227b;
        if (r14 == null) goto L9;
        r22 = r14;
    L9:
        r02.append(r22);
        r02.append(" protocol=");
        r02.append(this.f14472f);
        r02.append('}');
        return r02.toString();
    }
}
