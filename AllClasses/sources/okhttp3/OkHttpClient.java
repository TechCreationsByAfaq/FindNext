package okhttp3;

import B3.C0091p;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.l;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.WebSocket;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {

    /* renamed from: G, reason: collision with root package name */
    public static final Companion f14258G = null;

    /* renamed from: H, reason: collision with root package name */
    public static final List f14259H = null;

    /* renamed from: I, reason: collision with root package name */
    public static final List f14260I = null;

    /* renamed from: A, reason: collision with root package name */
    public final int f14261A;

    /* renamed from: B, reason: collision with root package name */
    public final int f14262B;

    /* renamed from: C, reason: collision with root package name */
    public final int f14263C;

    /* renamed from: D, reason: collision with root package name */
    public final int f14264D;

    /* renamed from: E, reason: collision with root package name */
    public final long f14265E;

    /* renamed from: F, reason: collision with root package name */
    public final RouteDatabase f14266F;

    /* renamed from: a, reason: collision with root package name */
    public final Dispatcher f14267a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectionPool f14268b;

    /* renamed from: c, reason: collision with root package name */
    public final List f14269c;

    /* renamed from: d, reason: collision with root package name */
    public final List f14270d;

    /* renamed from: e, reason: collision with root package name */
    public final EventListener.Factory f14271e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14272f;

    /* renamed from: l, reason: collision with root package name */
    public final Authenticator f14273l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f14274m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f14275n;

    /* renamed from: o, reason: collision with root package name */
    public final CookieJar f14276o;

    /* renamed from: p, reason: collision with root package name */
    public final Dns f14277p;

    /* renamed from: q, reason: collision with root package name */
    public final ProxySelector f14278q;

    /* renamed from: r, reason: collision with root package name */
    public final Authenticator f14279r;

    /* renamed from: s, reason: collision with root package name */
    public final SocketFactory f14280s;

    /* renamed from: t, reason: collision with root package name */
    public final SSLSocketFactory f14281t;

    /* renamed from: u, reason: collision with root package name */
    public final X509TrustManager f14282u;

    /* renamed from: v, reason: collision with root package name */
    public final List f14283v;

    /* renamed from: w, reason: collision with root package name */
    public final List f14284w;

    /* renamed from: x, reason: collision with root package name */
    public final OkHostnameVerifier f14285x;

    /* renamed from: y, reason: collision with root package name */
    public final CertificatePinner f14286y;

    /* renamed from: z, reason: collision with root package name */
    public final CertificateChainCleaner f14287z;

    public static final class Builder {

        /* renamed from: A, reason: collision with root package name */
        public RouteDatabase f14288A;

        /* renamed from: a, reason: collision with root package name */
        public Dispatcher f14289a;

        /* renamed from: b, reason: collision with root package name */
        public ConnectionPool f14290b;

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList f14291c;

        /* renamed from: d, reason: collision with root package name */
        public final ArrayList f14292d;

        /* renamed from: e, reason: collision with root package name */
        public EventListener.Factory f14293e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f14294f;
        public Authenticator g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f14295h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f14296i;
        public CookieJar j;

        /* renamed from: k, reason: collision with root package name */
        public Dns f14297k;

        /* renamed from: l, reason: collision with root package name */
        public ProxySelector f14298l;

        /* renamed from: m, reason: collision with root package name */
        public Authenticator f14299m;

        /* renamed from: n, reason: collision with root package name */
        public SocketFactory f14300n;

        /* renamed from: o, reason: collision with root package name */
        public SSLSocketFactory f14301o;

        /* renamed from: p, reason: collision with root package name */
        public X509TrustManager f14302p;

        /* renamed from: q, reason: collision with root package name */
        public List f14303q;

        /* renamed from: r, reason: collision with root package name */
        public List f14304r;

        /* renamed from: s, reason: collision with root package name */
        public OkHostnameVerifier f14305s;

        /* renamed from: t, reason: collision with root package name */
        public CertificatePinner f14306t;

        /* renamed from: u, reason: collision with root package name */
        public CertificateChainCleaner f14307u;

        /* renamed from: v, reason: collision with root package name */
        public int f14308v;

        /* renamed from: w, reason: collision with root package name */
        public int f14309w;

        /* renamed from: x, reason: collision with root package name */
        public int f14310x;

        /* renamed from: y, reason: collision with root package name */
        public int f14311y;

        /* renamed from: z, reason: collision with root package name */
        public long f14312z;

        public Builder() {
            this.f14289a = new Dispatcher();
            this.f14290b = new ConnectionPool();
            this.f14291c = new ArrayList();
            this.f14292d = new ArrayList();
            EventListener r02 = EventListener.NONE;
            byte[] r12 = Util.f14379a;
            l.g(r02, "<this>");
            this.f14293e = new C0091p(r02, 6);
            this.f14294f = true;
            Authenticator r13 = Authenticator.f14148a;
            this.g = r13;
            this.f14295h = true;
            this.f14296i = true;
            this.j = CookieJar.f14214a;
            this.f14297k = Dns.f14222a;
            this.f14299m = r13;
            SocketFactory r03 = SocketFactory.getDefault();
            l.f(r03, "getDefault()");
            this.f14300n = r03;
            OkHttpClient.f14258G.getClass();
            this.f14303q = OkHttpClient.f14260I;
            this.f14304r = OkHttpClient.f14259H;
            this.f14305s = OkHostnameVerifier.f14780a;
            this.f14306t = CertificatePinner.f14164d;
            this.f14308v = 10000;
            this.f14309w = 10000;
            this.f14310x = 10000;
            this.f14312z = 1024;
        }

        public final void a(long r22, TimeUnit r42) {
            l.g(r42, "unit");
            this.f14308v = Util.b("timeout", r22, r42);
        }

        public final void b(List r32) {
            l.g(r32, "protocols");
            ArrayList r33 = AbstractC1545k.L0(r32);
            Protocol r02 = Protocol.f14318l;
            if (r33.contains(r02) == true) goto L10;
            if (r33.contains(Protocol.f14315d) == true) goto L10;
            throw new IllegalArgumentException(l.k(r33, "protocols must contain h2_prior_knowledge or http/1.1: ").toString());
        L10:
            if (r33.contains(r02) == false) goto L17;
            if (r33.size() <= 1) goto L17;
            throw new IllegalArgumentException(l.k(r33, "protocols containing h2_prior_knowledge cannot use other protocols: ").toString());
        L17:
            if (r33.contains(Protocol.f14314c) == true) goto L28;
            if (r33.contains(null) == true) goto L26;
            r33.remove(Protocol.f14316e);
            if (r33.equals(this.f14304r) == true) goto L23;
            this.f14288A = null;
        L23:
            List r34 = Collections.unmodifiableList(r33);
            l.f(r34, "unmodifiableList(protocolsCopy)");
            this.f14304r = r34;
            return;
        L26:
            throw new IllegalArgumentException("protocols must not contain null");
        L28:
            throw new IllegalArgumentException(l.k(r33, "protocols must not contain http/1.0: ").toString());
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14258G = new Companion(0);
        f14259H = Util.l(new Protocol[]{Protocol.f14317f, Protocol.f14315d});
        f14260I = Util.l(new ConnectionSpec[]{ConnectionSpec.f14192e, ConnectionSpec.f14193f});
    }

    public OkHttpClient(Builder r52) {
        this.f14267a = r52.f14289a;
        this.f14268b = r52.f14290b;
        this.f14269c = Util.x(r52.f14291c);
        this.f14270d = Util.x(r52.f14292d);
        this.f14271e = r52.f14293e;
        this.f14272f = r52.f14294f;
        this.f14273l = r52.g;
        this.f14274m = r52.f14295h;
        this.f14275n = r52.f14296i;
        this.f14276o = r52.j;
        this.f14277p = r52.f14297k;
        ProxySelector r02 = r52.f14298l;
        if (r02 != null) goto L5;
        r02 = ProxySelector.getDefault();
    L5:
        if (r02 != null) goto L7;
        r02 = NullProxySelector.f14769a;
    L7:
        this.f14278q = r02;
        this.f14279r = r52.f14299m;
        this.f14280s = r52.f14300n;
        List r03 = r52.f14303q;
        this.f14283v = r03;
        this.f14284w = r52.f14304r;
        this.f14285x = r52.f14305s;
        this.f14261A = r52.f14308v;
        this.f14262B = r52.f14309w;
        this.f14263C = r52.f14310x;
        this.f14264D = r52.f14311y;
        this.f14265E = r52.f14312z;
        RouteDatabase r12 = r52.f14288A;
        if (r12 != null) goto L10;
        r12 = new RouteDatabase();
    L10:
        this.f14266F = r12;
        if ((r03 instanceof Collection) == true) goto L13;
    L15:
        Iterator r04 = r03.iterator();
    L17:
        if (r04.hasNext() == false) goto L32;
        if (((ConnectionSpec) r04.next()).f14194a == false) goto L17;
        SSLSocketFactory r05 = r52.f14301o;
        if (r05 == null) goto L27;
        this.f14281t = r05;
        CertificateChainCleaner r06 = r52.f14307u;
        l.d(r06);
        this.f14287z = r06;
        X509TrustManager r13 = r52.f14302p;
        l.d(r13);
        this.f14282u = r13;
        CertificatePinner r53 = r52.f14306t;
        r53.getClass();
        if (l.c(r53.f14166b, r06) == true) goto L26;
        r53 = new CertificatePinner(r53.f14165a, r06);
    L26:
        this.f14286y = r53;
    L33:
        List r54 = this.f14269c;
        if (r54.contains(null) == true) goto L75;
        List r55 = this.f14270d;
        if (r55.contains(null) == true) goto L73;
        List r56 = this.f14283v;
        boolean r07 = r56 instanceof Collection;
        X509TrustManager r14 = this.f14282u;
        CertificateChainCleaner r22 = this.f14287z;
        SSLSocketFactory r32 = this.f14281t;
        if (r07 == true) goto L40;
    L42:
        Iterator r57 = r56.iterator();
    L44:
        if (r57.hasNext() == false) goto L58;
        if (((ConnectionSpec) r57.next()).f14194a == false) goto L44;
        if (r32 == null) goto L56;
        if (r22 == null) goto L54;
        if (r14 == null) goto L52;
        return;
    L52:
        throw new IllegalStateException("x509TrustManager == null");
    L54:
        throw new IllegalStateException("certificateChainCleaner == null");
    L56:
        throw new IllegalStateException("sslSocketFactory == null");
    L58:
        if (r32 != null) goto L71;
        if (r22 != null) goto L69;
        if (r14 != null) goto L67;
        if (l.c(this.f14286y, CertificatePinner.f14164d) == false) goto L65;
        return;
    L65:
        throw new IllegalStateException("Check failed.");
    L67:
        throw new IllegalStateException("Check failed.");
    L69:
        throw new IllegalStateException("Check failed.");
    L71:
        throw new IllegalStateException("Check failed.");
    L40:
        if (r56.isEmpty() == false) goto L42;
    L73:
        throw new IllegalStateException(l.k(r55, "Null network interceptor: ").toString());
    L75:
        throw new IllegalStateException(l.k(r54, "Null interceptor: ").toString());
    L27:
        Platform.f14741a.getClass();
        X509TrustManager r08 = Platform.f14742b.m();
        this.f14282u = r08;
        this.f14281t = Platform.f14742b.l(r08);
        CertificateChainCleaner.f14779a.getClass();
        CertificateChainCleaner r09 = Platform.f14742b.b(r08);
        this.f14287z = r09;
        CertificatePinner r58 = r52.f14306t;
        r58.getClass();
        if (l.c(r58.f14166b, r09) == true) goto L31;
        r58 = new CertificatePinner(r58.f14165a, r09);
    L31:
        this.f14286y = r58;
    L32:
        this.f14281t = null;
        this.f14287z = null;
        this.f14282u = null;
        this.f14286y = CertificatePinner.f14164d;
        goto L33
    L13:
        if (r03.isEmpty() == false) goto L15;
        goto L15
    }

    public final Object clone() {
        return super.clone();
    }

    public OkHttpClient() {
        this(new Builder());
    }
}
