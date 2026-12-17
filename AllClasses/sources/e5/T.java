package e5;

import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0830s;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class T extends AbstractC0816d {

    /* renamed from: A, reason: collision with root package name */
    public static String f11492A;

    /* renamed from: v, reason: collision with root package name */
    public static final Logger f11493v = null;

    /* renamed from: w, reason: collision with root package name */
    public static final Set f11494w = null;

    /* renamed from: x, reason: collision with root package name */
    public static final boolean f11495x = false;

    /* renamed from: y, reason: collision with root package name */
    public static final boolean f11496y = false;

    /* renamed from: z, reason: collision with root package name */
    public static final boolean f11497z = false;

    /* renamed from: d, reason: collision with root package name */
    public final C1075r1 f11498d;

    /* renamed from: e, reason: collision with root package name */
    public final Random f11499e;

    /* renamed from: f, reason: collision with root package name */
    public volatile P f11500f;
    public final AtomicReference g;

    /* renamed from: h, reason: collision with root package name */
    public final String f11501h;

    /* renamed from: i, reason: collision with root package name */
    public final String f11502i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public final e2 f11503k;

    /* renamed from: l, reason: collision with root package name */
    public final long f11504l;

    /* renamed from: m, reason: collision with root package name */
    public final c5.q0 f11505m;

    /* renamed from: n, reason: collision with root package name */
    public final X2.f f11506n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11507o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11508p;

    /* renamed from: q, reason: collision with root package name */
    public Executor f11509q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f11510r;

    /* renamed from: s, reason: collision with root package name */
    public final R1 f11511s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11512t;

    /* renamed from: u, reason: collision with root package name */
    public AbstractC0834w f11513u;

    static {
        Logger r12 = Logger.getLogger(T.class.getName());
        f11493v = r12;
        f11494w = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"clientLanguage", "percentage", "clientHostname", "serviceConfig"})));
        String r22 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String r32 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String r42 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        f11495x = Boolean.parseBoolean(r22);
        f11496y = Boolean.parseBoolean(r32);
        f11497z = Boolean.parseBoolean(r42);
    L23:
    L12:
        e = move-exception;
        r12.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", e);
        return;
    L7:
        if (Class.forName("e5.t0", true, T.class.getClassLoader()).asSubclass(S.class).getConstructor(new Class[0]).newInstance(new Object[0]) != null) goto L11;
        throw null;
    L11:
        throw new ClassCastException();     // Catch: Exception -> L12
    L14:
        e = move-exception;
        r12.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", e);
        return;
    L16:
        e = move-exception;
        r12.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", e);
        return;
    L18:
        e = move-exception;
        r12.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", e);
    }

    public T(String r9, c5.b0 r10, e2 r11, X2.f r12, boolean r13) {
        boolean r02 = true;
        this.f11499e = new Random();
        this.f11500f = P.f11380a;
        this.g = new AtomicReference();
        v0.c.t(r10, "args");
        this.f11503k = r11;
        v0.c.t(r9, "name");
        URI r112 = URI.create("//".concat(r9));
        if (r112.getHost() == null) goto L5;
        boolean r22 = true;
    L6:
        v0.c.n(r9, "Invalid DNS name: %s", r22);
        String r92 = r112.getAuthority();
        if (r92 == null) goto L31;
        this.f11501h = r92;
        this.f11502i = r112.getHost();
        if (r112.getPort() != (-1)) goto L11;
        this.j = r10.f9928a;
    L12:
        C1075r1 r93 = r10.f9929b;
        v0.c.t(r93, "proxyDetector");
        this.f11498d = r93;
        long r23 = 0;
        if (r13 == true) goto L24;
        String r113 = System.getProperty("networkaddress.cache.ttl");
        long r42 = 30;
        if (r113 == null) goto L21;
        r42 = Long.parseLong(r113);     // Catch: NumberFormatException -> L19
    L19:
        f11493v.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", r113, 30L});
    L21:
        if (r42 <= 0) goto L23;
        r23 = TimeUnit.SECONDS.toNanos(r42);
        goto L24
    L23:
        r23 = r42;
    L24:
        this.f11504l = r23;
        this.f11506n = r12;
        c5.q0 r94 = r10.f9930c;
        v0.c.t(r94, "syncContext");
        this.f11505m = r94;
        I0 r95 = r10.g;
        this.f11509q = r95;
        if (r95 == null) goto L28;
        r02 = false;
    L28:
        this.f11510r = r02;
        R1 r96 = r10.f9931d;
        v0.c.t(r96, "serviceConfigParser");
        this.f11511s = r96;
        return;
    L11:
        this.j = r112.getPort();
        goto L12
    L31:
        throw new NullPointerException(D5.b.F("nameUri (%s) doesn't have an authority", new Object[]{r112}));
    L5:
        r22 = false;
        goto L6
    }

    public static Map v(Map r8, Random r9, String r10) {
        Iterator r22 = r8.entrySet().iterator();
    L4:
        if (r22.hasNext() == false) goto L6;
        Map.Entry r32 = (Map.Entry) r22.next();
        I2.b.W(r32, "Bad key: %s", f11494w.contains(r32.getKey()));
        goto L4
    L6:
        List r23 = AbstractC1089w0.d(r8, "clientLanguage");
        if (r23 != null) goto L9;
    L17:
        Double r24 = AbstractC1089w0.e(r8, "percentage");
        if (r24 == null) goto L27;
        int r42 = r24.intValue();
        if (r42 < 0) goto L23;
        if (r42 > 100) goto L23;
        boolean r6 = true;
    L24:
        I2.b.W(r24, "Bad percentage: %s", r6);
        if (r9.nextInt(100) < r42) goto L27;
        return null;
    L23:
        r6 = false;
    L27:
        List r92 = AbstractC1089w0.d(r8, "clientHostname");
        if (r92 != null) goto L30;
    L38:
        Map r102 = AbstractC1089w0.g(r8, "serviceConfig");
        if (r102 == null) goto L42;
        return r102;
    L42:
        throw new I0.f(String.format("key '%s' missing in '%s'", new Object[]{r8, "serviceConfig"}));
    L30:
        if (r92.isEmpty() == true) goto L38;
        Iterator r93 = r92.iterator();
    L33:
        if (r93.hasNext() == false) goto L37;
        if (((String) r93.next()).equals(r10) == false) goto L33;
    L37:
        return null;
    L9:
        if (r23.isEmpty() == true) goto L17;
        Iterator r25 = r23.iterator();
    L12:
        if (r25.hasNext() == false) goto L16;
        if ("java".equalsIgnoreCase((String) r25.next()) == false) goto L12;
    L16:
        return null;
    }

    public static ArrayList w(List r6) {
        ArrayList r02 = new ArrayList();
        Iterator r62 = r6.iterator();
    L4:
        if (r62.hasNext() == false) goto L25;
        String r12 = (String) r62.next();
        if (r12.startsWith("grpc_config=") == false) goto L7;
        String r13 = r12.substring(12);
        Logger r32 = AbstractC1086v0.f11823a;
        JsonReader r42 = new JsonReader(new StringReader(r13));
        Object r14 = AbstractC1086v0.a(r42);     // Catch: Throwable -> L19
        r42.close();     // Catch: IOException -> L12
    L15:
        if ((r14 instanceof List) == false) goto L18;
        List r15 = (List) r14;
        AbstractC1089w0.a(r15);
        r02.addAll(r15);
        goto L4
    L18:
        throw new ClassCastException("wrong type " + r14);
    L12:
        e = move-exception;
        r32.log(Level.WARNING, "Failed to close", e);
    L19:
        th = move-exception;
        r42.close();     // Catch: IOException -> L22
    L24:
        throw th;
    L22:
        e = move-exception;
        r32.log(Level.WARNING, "Failed to close", e);
        goto L24
    L7:
        f11493v.log(Level.FINE, "Ignoring non service config {0}", new Object[]{r12});
        goto L4
    L25:
        return r02;
    }

    @Override // c5.AbstractC0816d
    public final String k() {
        return this.f11501h;
    }

    @Override // c5.AbstractC0816d
    public final void p() {
        if (this.f11513u == null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("not started", r02);
        x();
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // c5.AbstractC0816d
    public final void r() {
        if (this.f11508p == false) goto L5;
        return;
    L5:
        this.f11508p = true;
        Executor r02 = this.f11509q;
        if (r02 != null) goto L8;
        return;
    L8:
        if (this.f11510r == false) goto L12;
        b2.b(this.f11503k, r02);
        this.f11509q = null;
        return;
    }

    @Override // c5.AbstractC0816d
    public final void s(AbstractC0834w r32) {
        if (this.f11513u != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("already started", r02);
        if (this.f11510r == false) goto L9;
        this.f11509q = (Executor) b2.a(this.f11503k);
    L9:
        this.f11513u = r32;
        x();
        return;
    L5:
        r02 = false;
        goto L6
    }

    public final B.O u() {
        String r22 = this.f11502i;
        B.O r32 = new B.O(22, false);
        r32.f319c = y();     // Catch: Exception -> L93
        if (f11497z == false) goto L92;
        List r42 = Collections.emptyList();
        if (f11495x == true) goto L10;
    L8:
        boolean r52 = false;
    L29:
        if (r52 == true) goto L32;
    L33:
        Object r6 = null;
        if (r42.isEmpty() == true) goto L88;
        Random r02 = this.f11499e;
        if (f11492A == null) goto L100;
    L42:
        String r12 = f11492A;
        Iterator r23 = w(r42).iterator();
        Map r43 = null;
    L46:
        if (r23.hasNext() == false) goto L53;
        r43 = v((Map) r23.next(), r02, r12);     // Catch: RuntimeException -> L51
        if (r43 == null) goto L46;
    L51:
        e = move-exception;
        c5.c0 r13 = new c5.c0(c5.j0.g.g("failed to pick service config choice").f(e));
    L60:
        if (r13 == null) goto L89;
        c5.j0 r03 = r13.f9942a;
        if (r03 == null) goto L64;
        r6 = new c5.c0(r03);
        goto L89
    L64:
        Map r04 = (Map) r13.f9943b;
        R1 r14 = this.f11511s;
        r14.getClass();
        g2 r24 = r14.f11459d;     // Catch: RuntimeException -> L86
        r24.getClass();     // Catch: RuntimeException -> L86
        if (r04 != null) goto L96;
        List r44 = null;
    L71:
        if (r44 != null) goto L73;
    L77:
        c5.c0 r25 = null;
    L78:
        if (r25 == null) goto L84;
        c5.j0 r45 = r25.f9942a;     // Catch: RuntimeException -> L86
        if (r45 == null) goto L83;
        r6 = new c5.c0(r45);     // Catch: RuntimeException -> L86
        goto L89
    L83:
        r6 = r25.f9943b;     // Catch: RuntimeException -> L86
    L84:
        c5.c0 r15 = new c5.c0(X0.a(r04, r14.f11456a, r14.f11457b, r14.f11458c, r6));     // Catch: RuntimeException -> L86
    L85:
        r6 = r15;
        goto L89
    L73:
        if (r44.isEmpty() == true) goto L77;
        r25 = Y1.t(r44, (c5.O) r24.f11680b);     // Catch: RuntimeException -> L68
    L68:
        e = move-exception;
        r25 = new c5.c0(c5.j0.g.g("can't parse load balancer configuration").f(e));     // Catch: RuntimeException -> L86
        goto L78
    L96:
        r44 = Y1.u(Y1.p(r04));     // Catch: RuntimeException -> L68
    L86:
        e = move-exception;
        r15 = new c5.c0(c5.j0.g.g("failed to parse service config").f(e));
    L89:
        r32.f320d = r6;
    L53:
        if (r43 != null) goto L55;
        r13 = null;
        goto L60
    L55:
        r13 = new c5.c0(r43);
    L58:
        e = move-exception;
        r13 = new c5.c0(c5.j0.g.g("failed to parse TXT records").f(e));
        goto L60
    L100:
        f11492A = InetAddress.getLocalHost().getHostName();     // Catch: UnknownHostException -> L39
    L39:
        e = move-exception;
        throw new RuntimeException(e);
    L88:
        f11493v.log(Level.FINE, "No TXT records found for {0}", new Object[]{r22});
        goto L89
    L32:
        if (this.g.get() == null) goto L33;
        throw new ClassCastException();
    L10:
        if ("localhost".equalsIgnoreCase(r22) == false) goto L13;
        r52 = f11496y;
        goto L29
    L13:
        if (r22.contains(":") == true) goto L8;
        boolean r62 = true;
        int r53 = 0;
    L17:
        if (r53 >= r22.length()) goto L28;
        char r7 = r22.charAt(r53);
        if (r7 == '.') goto L27;
        if (r7 >= '0') goto L23;
    L25:
        boolean r72 = false;
    L26:
        r62 = r62 & r72;
        goto L27
    L23:
        if (r7 > '9') goto L25;
        r72 = true;
    L27:
        r53 = r53 + 1;
        goto L17
    L28:
        r52 = !r62;
    L92:
        return r32;
    L93:
        e = move-exception;
        r32.f318b = c5.j0.f9992n.g("Unable to resolve host " + r22).f(e);
        return r32;
    }

    public final void x() {
        if (this.f11512t == false) goto L5;
        return;
    L5:
        if (this.f11508p == false) goto L7;
        return;
    L7:
        if (this.f11507o == false) goto L13;
        long r02 = this.f11504l;
        if (r02 == 0) goto L13;
        if (r02 > 0) goto L12;
        return;
    L12:
        if (this.f11506n.a(TimeUnit.NANOSECONDS) > r02) goto L13;
        return;
    L13:
        this.f11512t = true;
        this.f11509q.execute(new D(this, this.f11513u));
    }

    public final List y() {
        P r12 = this.f11500f;     // Catch: Throwable -> L10 Exception -> L12
        String r22 = this.f11502i;     // Catch: Throwable -> L10 Exception -> L12
        r12.getClass();     // Catch: Throwable -> L10 Exception -> L12
        List r02 = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(r22)));     // Catch: Throwable -> L10 Exception -> L12
        ArrayList r13 = new ArrayList(r02.size());
        Iterator r03 = r02.iterator();
    L6:
        if (r03.hasNext() == false) goto L9;
        r13.add(new C0830s(new InetSocketAddress((InetAddress) r03.next(), this.j)));
        goto L6
    L9:
        return Collections.unmodifiableList(r13);
    L10:
        th = move-exception;
        if (0 == 0) goto L21;
        f11493v.log(Level.FINE, "Address resolution failure", null);
    L21:
        throw th;
    L12:
        e = move-exception;
        Object r14 = X2.g.f7299a;     // Catch: Throwable -> L10
        if ((e instanceof RuntimeException) == true) goto L18;
        throw new RuntimeException(e);     // Catch: Throwable -> L10
    L18:
        throw ((RuntimeException) e);     // Catch: Throwable -> L10
    }
}
