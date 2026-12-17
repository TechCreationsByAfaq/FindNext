package e5;

import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0807A;
import c5.C0820h;
import c5.C0822j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class S0 extends AbstractC0816d {

    /* renamed from: B, reason: collision with root package name */
    public static final Logger f11460B = null;

    /* renamed from: C, reason: collision with root package name */
    public static final long f11461C = 0;

    /* renamed from: D, reason: collision with root package name */
    public static final long f11462D = 0;

    /* renamed from: E, reason: collision with root package name */
    public static final C2.f f11463E = null;

    /* renamed from: F, reason: collision with root package name */
    public static final c5.r f11464F = null;

    /* renamed from: G, reason: collision with root package name */
    public static final C0822j f11465G = null;

    /* renamed from: H, reason: collision with root package name */
    public static final Method f11466H = null;

    /* renamed from: A, reason: collision with root package name */
    public final L3.c f11467A;

    /* renamed from: d, reason: collision with root package name */
    public final C2.f f11468d;

    /* renamed from: e, reason: collision with root package name */
    public final C2.f f11469e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f11470f;
    public final c5.f0 g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f11471h;

    /* renamed from: i, reason: collision with root package name */
    public final String f11472i;
    public final String j;

    /* renamed from: k, reason: collision with root package name */
    public final c5.r f11473k;

    /* renamed from: l, reason: collision with root package name */
    public final C0822j f11474l;

    /* renamed from: m, reason: collision with root package name */
    public final long f11475m;

    /* renamed from: n, reason: collision with root package name */
    public final int f11476n;

    /* renamed from: o, reason: collision with root package name */
    public final int f11477o;

    /* renamed from: p, reason: collision with root package name */
    public final long f11478p;

    /* renamed from: q, reason: collision with root package name */
    public final long f11479q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f11480r;

    /* renamed from: s, reason: collision with root package name */
    public final C0807A f11481s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f11482t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f11483u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f11484v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f11485w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f11486x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f11487y;

    /* renamed from: z, reason: collision with root package name */
    public final C.y f11488z;

    static {
        f11460B = Logger.getLogger(S0.class.getName());
        f11461C = TimeUnit.MINUTES.toMillis(30);
        f11462D = TimeUnit.SECONDS.toMillis(1);
        f11463E = new C2.f(AbstractC1033d0.f11640p, 12);
        f11464F = c5.r.f10040d;
        f11465G = C0822j.f9982b;
        Class<?> r12 = Class.forName("io.grpc.census.InternalCensusStatsAccessor");     // Catch: NoSuchMethodException -> L5 ClassNotFoundException -> L7
        Class<?> r42 = Boolean.TYPE;     // Catch: NoSuchMethodException -> L5 ClassNotFoundException -> L7
        Method r02 = r12.getDeclaredMethod("getClientInterceptor", new Class[]{r42, r42, r42, r42});     // Catch: NoSuchMethodException -> L5 ClassNotFoundException -> L7
    L12:
        f11466H = r02;
        return;
    L7:
        e = move-exception;
        f11460B.log(Level.FINE, "Unable to apply census stats", e);
    L11:
        r02 = null;
    L5:
        e = move-exception;
        f11460B.log(Level.FINE, "Unable to apply census stats", e);
        goto L11
    }

    public S0(C.y r9, L3.c r10) {
        C2.f r12 = f11463E;
        this.f11468d = r12;
        this.f11469e = r12;
        this.f11470f = new ArrayList();
        Logger r13 = c5.f0.f9950d;
        monitor-enter(c5.f0.class);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (c5.f0.f9951e != null) goto L21;
        ArrayList r32 = new ArrayList();     // Catch: Throwable -> L14
        boolean r52 = U.f11521a;     // Catch: ClassNotFoundException -> L9 Throwable -> L14
        r32.add(U.class);     // Catch: ClassNotFoundException -> L9 Throwable -> L14
    L11:
        List r22 = AbstractC0834w.f(c5.e0.class, Collections.unmodifiableList(r32), c5.e0.class.getClassLoader(), new C0820h(9));     // Catch: Throwable -> L14
        if (r22.isEmpty() == false) goto L16;
        c5.f0.f9950d.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");     // Catch: Throwable -> L14
    L16:
        c5.f0.f9951e = new c5.f0();     // Catch: Throwable -> L14
        Iterator r23 = r22.iterator();     // Catch: Throwable -> L14
    L18:
        if (r23.hasNext() == false) goto L20;
        c5.e0 r33 = (c5.e0) r23.next();     // Catch: Throwable -> L14
        c5.f0.f9950d.fine("Service loader found " + r33);     // Catch: Throwable -> L14
        c5.f0.f9951e.a(r33);     // Catch: Throwable -> L14
        goto L18
    L20:
        c5.f0.f9951e.c();     // Catch: Throwable -> L14
        goto L21
    L9:
        e = move-exception;
        c5.f0.f9950d.log(Level.FINE, "Unable to find DNS NameResolver", e);     // Catch: Throwable -> L14
    L21:
        c5.f0 r24 = c5.f0.f9951e;     // Catch: Throwable -> L14
        monitor-exit(c5.f0.class);
        this.g = r24;
        this.f11471h = new ArrayList();
        this.j = "pick_first";
        this.f11473k = f11464F;
        this.f11474l = f11465G;
        this.f11475m = f11461C;
        this.f11476n = 5;
        this.f11477o = 5;
        this.f11478p = 16777216;
        this.f11479q = 1048576;
        this.f11480r = true;
        this.f11481s = C0807A.f9871e;
        this.f11482t = true;
        this.f11483u = true;
        this.f11484v = true;
        this.f11485w = true;
        this.f11486x = true;
        this.f11487y = true;
        this.f11472i = "firestore.googleapis.com";
        this.f11488z = r9;
        this.f11467A = r10;
    }

    @Override // c5.AbstractC0816d
    public final c5.P g() {
        f5.h r22 = (f5.h) this.f11488z.f877b;
        if (r22.f12012k == Long.MAX_VALUE) goto L5;
        boolean r17 = true;
    L6:
        int r42 = AbstractC1756i.e(r22.j);
        if (r42 == 0) goto L60;
        if (r42 != 1) goto L11;
        SSLSocketFactory r14 = null;
    L19:
        f5.g r32 = new f5.g(r22.f12009f, r22.g, r14, r22.f12011i, r22.f12015n, r17, r22.f12012k, r22.f12013l, r22.f12014m, r22.f12016o, r22.f12008e);
        e2 r43 = new e2(7);
        C2.f r52 = new C2.f(AbstractC1033d0.f11640p, 12);
        e2 r6 = AbstractC1033d0.f11642r;
        ArrayList r7 = new ArrayList(this.f11470f);
        monitor-enter(AbstractC0834w.class);
        monitor-exit(AbstractC0834w.class);
        if (this.f11483u == false) goto L38;
        Method r02 = f11466H;
        if (r02 == null) goto L38;
    L33:
        e = move-exception;
        f11460B.log(Level.FINE, "Unable to apply census stats", e);
    L31:
        e = move-exception;
        f11460B.log(Level.FINE, "Unable to apply census stats", e);
        goto L38
    L27:
        if (r02.invoke(null, new Object[]{Boolean.valueOf(this.f11484v), Boolean.valueOf(this.f11485w), Boolean.FALSE, Boolean.valueOf(this.f11486x)}) == null) goto L38;
        throw new ClassCastException();     // Catch: InvocationTargetException -> L31 IllegalAccessException -> L33
    L38:
        if (this.f11487y == false) goto L57;
    L50:
        e = move-exception;
        f11460B.log(Level.FINE, "Unable to apply census stats", e);
    L46:
        e = move-exception;
        f11460B.log(Level.FINE, "Unable to apply census stats", e);
    L48:
        e = move-exception;
        f11460B.log(Level.FINE, "Unable to apply census stats", e);
    L44:
        e = move-exception;
        f11460B.log(Level.FINE, "Unable to apply census stats", e);
        goto L57
    L40:
        if (Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", new Class[0]).invoke(null, new Object[0]) == null) goto L57;
        throw new ClassCastException();     // Catch: InvocationTargetException -> L44 IllegalAccessException -> L46 NoSuchMethodException -> L48 ClassNotFoundException -> L50
    L57:
        return new U0(new R0(this, r32, r43, r52, r6, r7));
    L11:
        throw new RuntimeException("Unknown negotiation type: ".concat(f5.f.A(r22.j)));
    L60:
    L15:
        e = move-exception;
        throw new RuntimeException("TLS Provider failure", e);
    L13:
        if (r22.f12010h != null) goto L17;
        r22.f12010h = SSLContext.getInstance("Default", g5.k.f12187d.f12188a).getSocketFactory();     // Catch: GeneralSecurityException -> L15
    L17:
        r14 = r22.f12010h;     // Catch: GeneralSecurityException -> L15
        goto L19
    L5:
        r17 = false;
        goto L6
    }
}
