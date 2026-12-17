package e5;

import b3.ThreadFactoryC0733b;
import c5.AbstractC0811E;
import c5.AbstractC0818f;
import c5.AbstractC0819g;
import c5.AbstractC0834w;
import c5.C0815c;
import c5.C0820h;
import com.mapbox.common.HttpHeaders;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import l5.C1326r;

/* renamed from: e5.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1033d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f11627a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Set f11628b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final c5.U f11629c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final c5.U f11630d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final c5.X f11631e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final c5.U f11632f = null;
    public static final c5.X g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final c5.U f11633h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final c5.U f11634i = null;
    public static final c5.U j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final c5.U f11635k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final long f11636l = 0;

    /* renamed from: m, reason: collision with root package name */
    public static final C1075r1 f11637m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final L3.c f11638n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final C1027b0 f11639o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final e2 f11640p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final e2 f11641q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final e2 f11642r = null;

    static {
        f11627a = Logger.getLogger(AbstractC1033d0.class.getName());
        f11628b = Collections.unmodifiableSet(EnumSet.of(c5.i0.f9962c, new c5.i0[]{c5.i0.f9965f, c5.i0.f9967m, c5.i0.f9968n, c5.i0.f9971q, c5.i0.f9972r, c5.i0.f9973s, c5.i0.f9977w}));
        Charset.forName("US-ASCII");
        f11629c = new c5.U("grpc-timeout", new e2(12));
        C0820h r12 = c5.Z.f9917d;
        f11630d = new c5.U("grpc-encoding", r12);
        f11631e = AbstractC0811E.a("grpc-accept-encoding", new e2(11));
        f11632f = new c5.U(HttpHeaders.CONTENT_ENCODING, r12);
        g = AbstractC0811E.a("accept-encoding", new e2(11));
        f11633h = new c5.U(HttpHeaders.CONTENT_LENGTH, r12);
        f11634i = new c5.U(HttpHeaders.CONTENT_TYPE, r12);
        j = new c5.U("te", r12);
        f11635k = new c5.U(HttpHeaders.USER_AGENT, r12);
        X2.a.f7291c.getClass();
        TimeUnit r02 = TimeUnit.SECONDS;
        f11636l = r02.toNanos(20);
        TimeUnit.HOURS.toNanos(2);
        r02.toNanos(20);
        f11637m = new C1075r1();
        f11638n = new L3.c("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER", 14);
        f11639o = new C1027b0();
        f11640p = new e2(8);
        f11641q = new e2(9);
        f11642r = new e2(10);
    }

    public static URI a(String r7) {
        v0.c.t(r7, "authority");
        return new URI(null, r7, null, null, null);
    L5:
        e = move-exception;
        throw new IllegalArgumentException("Invalid authority: ".concat(r7), e);
    }

    public static void b(Closeable r32) {
        r32.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        Level r02 = Level.WARNING;
        f11627a.log(r02, "exception caught in closeQuietly", e);
    }

    public static AbstractC0819g[] c(C0815c r42, c5.Z r52, int r6, boolean r7) {
        List r02 = r42.f9939e;
        int r12 = r02.size();
        AbstractC0819g[] r22 = new AbstractC0819g[r12 + 1];
        C0815c r32 = C0815c.f9934i;
        Y2.b r33 = new Y2.b(r42, r6, r7);
        int r43 = 0;
    L4:
        if (r43 >= r02.size()) goto L6;
        r22[r43] = ((AbstractC0818f) r02.get(r43)).a(r33, r52);
        r43 = r43 + 1;
        goto L4
    L6:
        r22[r12] = f11639o;
        return r22;
    }

    public static String d(InetSocketAddress r42) {
        return (String) InetSocketAddress.class.getMethod("getHostString", new Class[0]).invoke(r42, new Object[0]);
    L5:
        return r42.getHostName();
    }

    public static ThreadFactoryC0733b e(String r52) {
        Boolean r12 = Boolean.TRUE;
        String.format(Locale.ROOT, r52, new Object[]{0});
        return new ThreadFactoryC0733b(Executors.defaultThreadFactory(), r52, new AtomicLong(0), r12);
    }

    public static InterfaceC1088w f(c5.I r52, boolean r6) {
        AbstractC0834w r02 = r52.f9889a;
        if (r02 == null) goto L8;
        C1077s0 r03 = (C1077s0) r02.e();
        C1066o0 r22 = r03.f11808v;
        if (r22 != null) goto L9;
        r03.f11797k.execute(new RunnableC1054k0(r03, 1));
    L9:
        if (r22 == null) goto L15;
        C1326r r53 = r52.f9890b;
        if (r53 != null) goto L14;
        return r22;
    L14:
        return new X(r53, r22);
    L15:
        c5.j0 r04 = r52.f9891c;
        if (r04.e() == false) goto L18;
    L24:
        return null;
    L18:
        if (r52.f9892d == true) goto L20;
        if (r6 == true) goto L24;
        return new X(h(r04), EnumC1082u.f11816a);
    L20:
        return new X(h(r04), EnumC1082u.f11818c);
    L8:
        r22 = null;
        goto L9
    }

    public static c5.j0 g(int r32) {
        if (r32 < 100) goto L8;
        if (r32 >= 200) goto L8;
        c5.i0 r02 = c5.i0.f9975u;
    L27:
        return r02.a().g("HTTP status code " + r32);
    L8:
        if (r32 != 400) goto L10;
    L25:
        r02 = c5.i0.f9975u;
        goto L27
    L10:
        if (r32 != 401) goto L12;
        r02 = c5.i0.f9978x;
        goto L27
    L12:
        if (r32 != 403) goto L14;
        r02 = c5.i0.f9969o;
        goto L27
    L14:
        if (r32 != 404) goto L16;
        r02 = c5.i0.f9974t;
        goto L27
    L16:
        if (r32 != 429) goto L18;
    L21:
        r02 = c5.i0.f9976v;
        goto L27
    L18:
        if (r32 == 431) goto L25;
        switch(r32) {
            case 502: goto L21;
            case 503: goto L21;
            case 504: goto L21;
            default: goto L20;
        };
    L20:
        r02 = c5.i0.f9964e;
        goto L27
    }

    public static c5.j0 h(c5.j0 r32) {
        if (r32 == null) goto L4;
        boolean r02 = true;
    L5:
        v0.c.q(r02);
        if (f11628b.contains(r32.f9995a) == true) goto L8;
        return r32;
    L8:
        return c5.j0.f9991m.g("Inappropriate status code from control plane: " + r32.f9995a + " " + r32.f9996b).f(r32.f9997c);
    L4:
        r02 = false;
        goto L5
    }
}
