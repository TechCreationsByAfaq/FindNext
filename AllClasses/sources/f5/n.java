package f5;

import B3.RunnableC0078c;
import C.G;
import D0.C0139v;
import K.K;
import S.N;
import S.P0;
import Y5.AbstractC0551b;
import b3.EnumC0732a;
import c5.AbstractC0819g;
import c5.C0810D;
import c5.C0813a;
import c5.C0814b;
import c5.C0815c;
import c5.C0835x;
import c5.Z;
import c5.a0;
import c5.j0;
import c5.k0;
import c5.m0;
import c5.p0;
import d4.AbstractC0984a;
import e5.AbstractC1033d0;
import e5.C1048i0;
import e5.C1051j0;
import e5.C1095y0;
import e5.C1098z0;
import e5.EnumC1082u;
import e5.InterfaceC1020A;
import e5.InterfaceC1079t;
import e5.RunnableC1045h0;
import e5.V1;
import e5.Y0;
import e5.Y1;
import e5.c2;
import e5.e2;
import e5.g2;
import h5.EnumC1144a;
import i5.C1211a;
import java.io.EOFException;
import java.io.IOException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class n implements InterfaceC1020A {

    /* renamed from: P, reason: collision with root package name */
    public static final Map f12045P = null;

    /* renamed from: Q, reason: collision with root package name */
    public static final Logger f12046Q = null;

    /* renamed from: A, reason: collision with root package name */
    public final SocketFactory f12047A;

    /* renamed from: B, reason: collision with root package name */
    public final SSLSocketFactory f12048B;

    /* renamed from: C, reason: collision with root package name */
    public int f12049C;

    /* renamed from: D, reason: collision with root package name */
    public final LinkedList f12050D;

    /* renamed from: E, reason: collision with root package name */
    public final g5.c f12051E;

    /* renamed from: F, reason: collision with root package name */
    public C1098z0 f12052F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f12053G;

    /* renamed from: H, reason: collision with root package name */
    public long f12054H;

    /* renamed from: I, reason: collision with root package name */
    public long f12055I;

    /* renamed from: J, reason: collision with root package name */
    public final RunnableC0078c f12056J;

    /* renamed from: K, reason: collision with root package name */
    public final int f12057K;
    public final g2 L;
    public final C1051j0 M;
    public final C0835x N;

    /* renamed from: O, reason: collision with root package name */
    public final int f12058O;

    /* renamed from: a, reason: collision with root package name */
    public final InetSocketAddress f12059a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12060b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12061c;

    /* renamed from: d, reason: collision with root package name */
    public final Random f12062d;

    /* renamed from: e, reason: collision with root package name */
    public final e2 f12063e;

    /* renamed from: f, reason: collision with root package name */
    public final int f12064f;
    public final h5.j g;

    /* renamed from: h, reason: collision with root package name */
    public K f12065h;

    /* renamed from: i, reason: collision with root package name */
    public C1117d f12066i;
    public O5.K j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f12067k;

    /* renamed from: l, reason: collision with root package name */
    public final C0810D f12068l;

    /* renamed from: m, reason: collision with root package name */
    public int f12069m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f12070n;

    /* renamed from: o, reason: collision with root package name */
    public final Executor f12071o;

    /* renamed from: p, reason: collision with root package name */
    public final V1 f12072p;

    /* renamed from: q, reason: collision with root package name */
    public final ScheduledExecutorService f12073q;

    /* renamed from: r, reason: collision with root package name */
    public final int f12074r;

    /* renamed from: s, reason: collision with root package name */
    public int f12075s;

    /* renamed from: t, reason: collision with root package name */
    public m f12076t;

    /* renamed from: u, reason: collision with root package name */
    public C0814b f12077u;

    /* renamed from: v, reason: collision with root package name */
    public j0 f12078v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f12079w;

    /* renamed from: x, reason: collision with root package name */
    public C1048i0 f12080x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f12081y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f12082z;

    static {
        EnumMap r02 = new EnumMap(EnumC1144a.class);
        EnumC1144a r12 = EnumC1144a.f12241b;
        j0 r22 = j0.f9991m;
        r02.put(r12, r22.g("No error: A GRPC status of OK should have been sent"));
        r02.put(EnumC1144a.f12242c, r22.g("Protocol error"));
        r02.put(EnumC1144a.f12243d, r22.g("Internal error"));
        r02.put(EnumC1144a.f12244e, r22.g("Flow control error"));
        r02.put(EnumC1144a.f12245f, r22.g("Stream closed"));
        r02.put(EnumC1144a.f12246l, r22.g("Frame too large"));
        r02.put(EnumC1144a.f12247m, j0.f9992n.g("Refused stream"));
        r02.put(EnumC1144a.f12248n, j0.f9986f.g("Cancelled"));
        r02.put(EnumC1144a.f12249o, r22.g("Compression error"));
        r02.put(EnumC1144a.f12250p, r22.g("Connect error"));
        r02.put(EnumC1144a.f12251q, j0.f9989k.g("Enhance your calm"));
        r02.put(EnumC1144a.f12252r, j0.f9988i.g("Inadequate security"));
        f12045P = Collections.unmodifiableMap(r02);
        f12046Q = Logger.getLogger(n.class.getName());
    }

    public n(g r6, InetSocketAddress r7, String r8, C0814b r9, C0835x r10, RunnableC0078c r11) {
        e2 r02 = AbstractC1033d0.f11642r;
        h5.j r12 = new h5.j();
        this.f12062d = new Random();
        Object r22 = new Object();
        this.f12067k = r22;
        this.f12070n = new HashMap();
        this.f12049C = 0;
        this.f12050D = new LinkedList();
        this.M = new C1051j0(this, 2);
        this.f12058O = 30000;
        v0.c.t(r7, "address");
        this.f12059a = r7;
        this.f12060b = r8;
        this.f12074r = r6.f11997m;
        this.f12064f = r6.f12001q;
        Executor r82 = r6.f11991b;
        v0.c.t(r82, "executor");
        this.f12071o = r82;
        this.f12072p = new V1(r6.f11991b);
        ScheduledExecutorService r83 = r6.f11993d;
        v0.c.t(r83, "scheduledExecutorService");
        this.f12073q = r83;
        this.f12069m = 3;
        this.f12047A = SocketFactory.getDefault();
        this.f12048B = r6.f11995f;
        g5.c r84 = r6.f11996l;
        v0.c.t(r84, "connectionSpec");
        this.f12051E = r84;
        v0.c.t(r02, "stopwatchFactory");
        this.f12063e = r02;
        this.g = r12;
        this.f12061c = "grpc-java-okhttp/1.62.2";
        this.N = r10;
        this.f12056J = r11;
        this.f12057K = r6.f12002r;
        r6.f11994e.getClass();
        this.L = new g2();
        this.f12068l = C0810D.a(n.class, r7.toString());
        C0814b r62 = C0814b.f9926b;
        C0813a r72 = Y1.f11560b;
        IdentityHashMap r85 = new IdentityHashMap(1);
        r85.put(r72, r9);
        Iterator r63 = r62.f9927a.entrySet().iterator();
    L4:
        if (r63.hasNext() == false) goto L8;
        Map.Entry r73 = (Map.Entry) r63.next();
        if (r85.containsKey(r73.getKey()) == true) goto L4;
        r85.put((C0813a) r73.getKey(), r73.getValue());
        goto L4
    L8:
        this.f12077u = new C0814b(r85);
        monitor-enter(r22);
        monitor-exit(r22);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public static void g(n r22, String r32) {
        EnumC1144a r02 = EnumC1144a.f12242c;
        r22.getClass();
        r22.u(0, r02, y(r02).a(r32));
    }

    public static Socket h(n r7, InetSocketAddress r8, InetSocketAddress r9, String r10, String r11) {
        r7.getClass();
        Socket r22 = null;
        InetAddress r32 = r9.getAddress();     // Catch: IOException -> L7
        SocketFactory r42 = r7.f12047A;
        if (r32 == null) goto L9;
        Socket r92 = r42.createSocket(r9.getAddress(), r9.getPort());     // Catch: IOException -> L7
    L61:
        r92.setTcpNoDelay(true);     // Catch: IOException -> L32
        r92.setSoTimeout(r7.f12058O);     // Catch: IOException -> L32
        Y5.d r33 = AbstractC0551b.i(r92);     // Catch: IOException -> L32
        Y5.s r43 = AbstractC0551b.c(AbstractC0551b.h(r92));     // Catch: IOException -> L32
        p0 r72 = r7.i(r8, r10, r11);     // Catch: IOException -> L32
        C2.f r82 = (C2.f) r72.f10033c;
        C1211a r73 = (C1211a) r72.f10032b;     // Catch: IOException -> L32
        Locale r102 = Locale.US;     // Catch: IOException -> L32
        r43.l("CONNECT " + r73.f12620a + ":" + r73.f12621b + " HTTP/1.1");     // Catch: IOException -> L32
        r43.l("\r\n");     // Catch: IOException -> L32
        int r74 = ((String[]) r82.f898b).length / 2;     // Catch: IOException -> L32
        int r112 = 0;
    L15:
        if (r112 >= r74) goto L34;
        int r12 = r112 * 2;
        String[] r52 = (String[]) r82.f898b;
        if (r12 >= 0) goto L19;
    L23:
        String r6 = null;
    L24:
        r43.l(r6);     // Catch: IOException -> L32
        r43.l(": ");     // Catch: IOException -> L32
        int r13 = r12 + 1;     // Catch: IOException -> L32
        if (r13 >= 0) goto L27;
    L30:
        String r14 = null;
    L31:
        r43.l(r14);     // Catch: IOException -> L32
        r43.l("\r\n");     // Catch: IOException -> L32
        r112 = r112 + 1;     // Catch: IOException -> L32
        goto L15
    L27:
        if (r13 >= r52.length) goto L30;
        r14 = r52[r13];     // Catch: IOException -> L32
        goto L31
    L19:
        if (r12 >= r52.length) goto L23;
        r6 = r52[r12];     // Catch: IOException -> L32
        goto L24
    L34:
        r43.l("\r\n");     // Catch: IOException -> L32
        r43.flush();     // Catch: IOException -> L32
        B.K r75 = B.K.i(s(r33));     // Catch: IOException -> L32
    L36:
        if (s(r33).equals("") == false) goto L36;
        int r113 = r75.f294b;
        if (r113 >= 200) goto L41;
    L44:
        Y5.g r83 = new Y5.g();     // Catch: IOException -> L32
        r92.shutdownOutput();     // Catch: IOException -> L47
        r33.g(1024, r83);     // Catch: IOException -> L47
    L59:
        r92.close();     // Catch: IOException -> L56
    L50:
        Locale r103 = Locale.US;     // Catch: IOException -> L32
        throw new k0(j0.f9992n.g("Response returned from proxy was not successful (expected 2xx, got " + r113 + " " + ((String) r75.f296d) + "). Response body:\n" + r83.z()));     // Catch: IOException -> L32
    L47:
        e = move-exception;
        r83.M("Unable to read body: " + e.toString());     // Catch: IOException -> L32
        goto L59
    L41:
        if (r113 >= 300) goto L44;
        r92.setSoTimeout(0);     // Catch: IOException -> L32
        return r92;
    L32:
        e = e;
        r22 = r92;
    L52:
        if (r22 == null) goto L55;
        AbstractC1033d0.b(r22);
    L55:
        throw new k0(j0.f9992n.g("Failed trying to connect with proxy").f(e));
    L9:
        r92 = r42.createSocket(r9.getHostName(), r9.getPort());     // Catch: IOException -> L7
    L7:
        e = e;
        goto L52
    }

    public static String s(Y5.d r13) {
        Y5.g r6 = new Y5.g();
    L4:
        if (r13.g(1, r6) == (-1)) goto L29;
        if (r6.n(r6.f7555b - 1) != 10) goto L4;
        if (Long.MAX_VALUE < 0) goto L27;
        long r02 = Long.MAX_VALUE;
        if (Long.MAX_VALUE != Long.MAX_VALUE) goto L12;
    L11:
        long r11 = r02;
        long r03 = r6.o((byte) 10, 0, r11);
        if (r03 == (-1)) goto L17;
        return Z5.a.a(r03, r6);
    L17:
        if (r11 < r6.f7555b) goto L19;
    L24:
        Y5.g r132 = new Y5.g();
        r6.h(r132, 0, Math.min(32, r6.f7555b));
        throw new EOFException("\\n not found: limit=" + Math.min(r6.f7555b, Long.MAX_VALUE) + " content=" + r132.u(r132.f7555b).d() + 8230);
    L19:
        if (r6.n(r11 - 1) != 13) goto L24;
        if (r6.n(r11) != 10) goto L24;
        return Z5.a.a(r11, r6);
    L12:
        r02 = Long.MAX_VALUE + 1;
        goto L11
    L27:
        throw new IllegalArgumentException(S0.r.p("limit < 0: ", Long.MAX_VALUE).toString());
    L29:
        throw new EOFException("\\n not found: " + r6.u(r6.f7555b).d());
    }

    public static j0 y(EnumC1144a r32) {
        j0 r02 = (j0) f12045P.get(r32);
        if (r02 == null) goto L6;
        return r02;
    L6:
        return j0.g.g("Unknown http2 error code: " + r32.f12254a);
    }

    @Override // e5.Z0
    public final void a(j0 r8) {
        f(r8);
        Object r02 = this.f12067k;
        monitor-enter(r02);
        Iterator r12 = this.f12070n.entrySet().iterator();     // Catch: Throwable -> L8
    L6:
        if (r12.hasNext() == false) goto L10;
        Map.Entry r22 = (Map.Entry) r12.next();     // Catch: Throwable -> L8
        r12.remove();     // Catch: Throwable -> L8
        ((k) r22.getValue()).f12037n.h(r8, false, new Z());     // Catch: Throwable -> L8
        p((k) r22.getValue());     // Catch: Throwable -> L8
        goto L6
    L10:
        Iterator r13 = this.f12050D.iterator();     // Catch: Throwable -> L8
    L12:
        if (r13.hasNext() == false) goto L14;
        k r23 = (k) r13.next();     // Catch: Throwable -> L8
        r23.f12037n.g(r8, EnumC1082u.f11819d, true, new Z());     // Catch: Throwable -> L8
        p(r23);     // Catch: Throwable -> L8
        goto L12
    L14:
        this.f12050D.clear();     // Catch: Throwable -> L8
        x();     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // c5.InterfaceC0809C
    public final C0810D b() {
        return this.f12068l;
    }

    @Override // e5.InterfaceC1088w
    public final InterfaceC1079t c(G r19, Z r20, C0815c r21, AbstractC0819g[] r22) {
        v0.c.t(r19, "method");
        v0.c.t(r20, "headers");
        C0814b r23 = this.f12077u;
        c2 r12 = new c2(r22);
        int r42 = r22.length;
        int r52 = 0;
    L3:
        if (r52 >= r42) goto L5;
        r22[r52].n(r23, r20);
        r52 = r52 + 1;
        goto L3
    L5:
        Object r14 = this.f12067k;
        monitor-enter(r14);
        k r16 = new k(r19, r20, this.f12066i, this, this.j, this.f12067k, this.f12074r, this.f12064f, this.f12060b, this.f12061c, r12, this.L, r21);     // Catch: Throwable -> L12
        monitor-exit(r14);     // Catch: Throwable -> L12
        return r16;
    L12:
        th = th;
    L16:
        monitor-exit(r14);     // Catch: Throwable -> L12
        throw th;
    L14:
        th = th;
        goto L16
    }

    @Override // e5.Z0
    public final Runnable d(Y0 r8) {
        this.f12065h = (K) r8;
        if (this.f12053G == false) goto L5;
        C1098z0 r82 = new C1098z0(new C2.f(this, 11), this.f12073q, this.f12054H, this.f12055I);
        this.f12052F = r82;
        r82.c();
    L5:
        C1116c r02 = new C1116c(this.f12072p, this);
        h5.j r83 = this.g;
        Y5.s r12 = AbstractC0551b.c(r02);
        r83.getClass();
        C1115b r13 = new C1115b(r02, new h5.i(r12));
        Object r84 = this.f12067k;
        monitor-enter(r84);
        C1117d r22 = new C1117d(this, r13);     // Catch: Throwable -> L16
        this.f12066i = r22;     // Catch: Throwable -> L16
        this.j = new O5.K(this, r22);     // Catch: Throwable -> L16
        monitor-exit(r84);     // Catch: Throwable -> L16
        CountDownLatch r85 = new CountDownLatch(1);
        this.f12072p.execute(new m0(this, r85, r02, 6));
        t();     // Catch: Throwable -> L13
        r85.countDown();
        this.f12072p.execute(new RunnableC0078c(this, 22));
        return null;
    L13:
        th = move-exception;
        r85.countDown();
        throw th;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // e5.InterfaceC1020A
    public final C0814b e() {
        return this.f12077u;
    }

    @Override // e5.Z0
    public final void f(j0 r32) {
        Object r02 = this.f12067k;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f12078v == null) goto L10;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L10:
        this.f12078v = r32;     // Catch: Throwable -> L8
        this.f12065h.q(r32);     // Catch: Throwable -> L8
        x();     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
    }

    public final p0 i(InetSocketAddress r20, String r21, String r22) {
        B.K r23 = new B.K(8, 0);
        r23.f294b = -1;
        r23.f295c = "https";
        String r42 = r20.getHostName();
        if (r42 == null) goto L187;
        int r6 = r42.length();
        int r7 = 0;
        int r8 = 0;
    L5:
        if (r8 >= r6) goto L22;
        if (r42.charAt(r8) == '%') goto L9;
        r8 = r8 + 1;
        goto L5
    L9:
        Y5.g r9 = new Y5.g();
        r9.L(0, r8, r42);
    L10:
        if (r8 >= r6) goto L21;
        int r11 = r42.codePointAt(r8);
        if (r11 != 37) goto L19;
        int r12 = r8 + 2;
        if (r12 >= r6) goto L19;
        int r13 = C1211a.a(r42.charAt(r8 + 1));
        int r14 = C1211a.a(r42.charAt(r12));
        if (r13 == (-1)) goto L19;
        if (r14 == (-1)) goto L19;
        r9.H((r13 << 4) + r14);
        r8 = r12;
    L20:
        r8 = r8 + Character.charCount(r11);
    L19:
        r9.N(r11);
        goto L20
    L21:
        String r62 = r9.z();
    L24:
        if (r62.startsWith("[") == false) goto L191;
        if (r62.endsWith("]") == false) goto L191;
        int r82 = r62.length() - 1;
        int r122 = 16;
        byte[] r132 = new byte[16];
        int r10 = -1;
        int r16 = -1;
        int r15 = 0;
        int r142 = 1;
    L28:
        if (r142 >= r82) goto L98;
        if (r15 == r122) goto L30;
        int r112 = r142 + 2;
        if (r112 <= r82) goto L35;
    L45:
        if (r15 == 0) goto L86;
        if (r62.regionMatches(r142, ":", r7, 1) == false) goto L50;
        r142 = r142 + 1;
        goto L86
    L50:
        if (r62.regionMatches(r142, ".", r7, 1) == false) goto L30;
        int r32 = r15 - 2;
        int r123 = r32;
        int r113 = r16;
    L52:
        if (r113 >= r82) goto L81;
        if (r123 == 16) goto L83;
        if (r123 != r32) goto L58;
    L61:
        int r72 = r113;
        int r143 = 0;
    L62:
        int r17 = r32;
        if (r72 >= r82) goto L76;
        char r33 = r62.charAt(r72);
        int r18 = r10;
        if (r33 < '0') goto L78;
        if (r33 > '9') goto L78;
        if (r143 != 0) goto L72;
        if (r113 != r72) goto L83;
    L72:
        r143 = ((r143 * 10) + r33) - 48;
        if (r143 > 255) goto L83;
        r72 = r72 + 1;
        r32 = r17;
        r10 = r18;
    L78:
        if ((r72 - r113) == 0) goto L83;
        r132[r123] = (byte) r143;
        r123 = r123 + 1;
        r113 = r72;
        r32 = r17;
        r10 = r18;
        goto L52
    L76:
        r18 = r10;
        goto L78
    L58:
        if (r62.charAt(r113) != '.') goto L83;
        r113 = r113 + 1;
    L83:
        int r34 = 0;
    L31:
        InetAddress r63 = null;
    L106:
        if (r63 != null) goto L108;
    L107:
        String r102 = null;
    L159:
        if (r102 == null) goto L185;
        r23.f296d = r102;
        int r35 = r20.getPort();
        if (r35 <= 0) goto L183;
        if (r35 > 65535) goto L183;
        r23.f294b = r35;
        if (((String) r23.f296d) == null) goto L181;
        C1211a r36 = new C1211a(r23);
        p0 r24 = new p0(9, false);
        r24.f10033c = new P0(2);
        r24.f10032b = r36;
        r24.j("Host", r36.f12620a + ":" + r36.f12621b);
        r24.j("User-Agent", this.f12061c);
        if (r21 == null) goto L175;
        if (r22 == null) goto L175;
        r24.j("Proxy-Authorization", "Basic " + Y5.j.g((r21 + ":" + r22).getBytes("ISO-8859-1")).a());
    L173:
        throw new AssertionError();
    L175:
        if (((C1211a) r24.f10032b) == null) goto L179;
        return new p0(r24);
    L179:
        throw new IllegalStateException("url == null");
    L181:
        throw new IllegalStateException("host == null");
    L183:
        throw new IllegalArgumentException(f.q(r35, "unexpected port: "));
    L185:
        throw new IllegalArgumentException("unexpected host: ".concat(r42));
    L108:
        byte[] r64 = r63.getAddress();
        int r83 = 16;
        if (r64.length != 16) goto L138;
        int r103 = r34;
        int r114 = r103;
        int r73 = -1;
    L112:
        if (r103 >= r64.length) goto L124;
        int r124 = r103;
    L114:
        if (r124 >= r83) goto L120;
        if (r64[r124] != 0) goto L120;
        if (r64[r124 + 1] != 0) goto L120;
        r124 = r124 + 2;
        r83 = 16;
    L120:
        int r84 = r124 - r103;
        if (r84 <= r114) goto L123;
        r114 = r84;
        r73 = r103;
    L123:
        r103 = r124 + 2;
        r83 = 16;
        goto L112
    L124:
        Y5.g r85 = new Y5.g();
    L126:
        if (r34 >= r64.length) goto L136;
        if (r34 == r73) goto L129;
        if (r34 <= 0) goto L135;
        r85.H(58);
    L135:
        r85.I(((r64[r34] & 255) << 8) | (r64[r34 + 1] & 255));
        r34 = r34 + 2;
        goto L126
    L129:
        r85.H(58);
        r34 = r34 + r114;
        if (r34 != 16) goto L126;
        r85.H(58);
        goto L126
    L136:
        r102 = r85.z();
        goto L159
    L138:
        throw new AssertionError();
    L81:
        int r182 = r10;
        if (r123 != (r15 + 2)) goto L83;
        r15 = r15 + 2;
        r10 = r182;
    L42:
        int r37 = 16;
    L99:
        if (r15 != r37) goto L101;
        r34 = 0;
    L193:
        r63 = InetAddress.getByAddress(r132);     // Catch: UnknownHostException -> L139
    L140:
        throw new AssertionError();
    L101:
        if (r10 == (-1)) goto L83;
        int r65 = r15 - r10;
        System.arraycopy(r132, r10, r132, 16 - r65, r65);
        r34 = 0;
        Arrays.fill(r132, r10, (16 - r15) + r10, (byte) 0);
    L86:
        int r74 = r142;
        int r115 = 0;
    L87:
        if (r74 >= r82) goto L92;
        int r38 = C1211a.a(r62.charAt(r74));
        if (r38 == (-1)) goto L92;
        r115 = (r115 << 4) + r38;
        r74 = r74 + 1;
    L92:
        int r39 = r74 - r142;
        if (r39 == 0) goto L83;
        if (r39 > 4) goto L83;
        int r310 = r15 + 1;
        r132[r15] = (byte) (255 & (r115 >>> 8));
        r15 = r15 + 2;
        r132[r310] = (byte) (r115 & 255);
        r16 = r142;
        r142 = r74;
        r7 = 0;
        r122 = 16;
        goto L28
    L35:
        if (r62.regionMatches(r142, "::", r7, 2) == false) goto L45;
        if (r10 != (-1)) goto L30;
        r15 = r15 + 2;
        if (r112 == r82) goto L41;
        r142 = r112;
        r10 = r15;
        goto L86
    L41:
        r10 = r15;
    L30:
        r34 = r7;
        goto L31
    L98:
        r37 = r122;
    L191:
        String r66 = IDN.toASCII(r62).toLowerCase(Locale.US);     // Catch: IllegalArgumentException -> L188
        if (r66.isEmpty() == true) goto L107;
        int r75 = 0;
    L146:
        if (r75 >= r66.length()) goto L158;
        char r311 = r66.charAt(r75);     // Catch: IllegalArgumentException -> L188
        if (r311 <= 31) goto L107;
        if (r311 >= 127) goto L107;
        if (" #%/:?@[\\]".indexOf(r311) != (-1)) goto L107;
        r75 = r75 + 1;
        goto L146
    L158:
        r102 = r66;
        goto L159
    L22:
        r62 = r42.substring(0, r6);
        goto L24
    L187:
        throw new IllegalArgumentException("host == null");
    }

    public final void j(int r42, j0 r52, EnumC1082u r6, boolean r7, EnumC1144a r8, Z r9) {
        Object r02 = this.f12067k;
        monitor-enter(r02);
        k r12 = (k) this.f12070n.remove(Integer.valueOf(r42));     // Catch: Throwable -> L8
        if (r12 == null) goto L19;
        if (r8 == null) goto L10;
        this.f12066i.e(r42, EnumC1144a.f12248n);     // Catch: Throwable -> L8
    L10:
        if (r52 == null) goto L17;
        j r43 = r12.f12037n;     // Catch: Throwable -> L8
        if (r9 != null) goto L15;
        r9 = new Z();     // Catch: Throwable -> L8
    L15:
        r43.g(r52, r6, r7, r9);     // Catch: Throwable -> L8
    L17:
        if (v() == true) goto L19;
        x();     // Catch: Throwable -> L8
        p(r12);     // Catch: Throwable -> L8
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final w[] k() {
        Object r02 = this.f12067k;
        monitor-enter(r02);
        w[] r12 = new w[this.f12070n.size()];     // Catch: Throwable -> L8
        Iterator r22 = this.f12070n.values().iterator();     // Catch: Throwable -> L8
        int r32 = 0;
    L6:
        if (r22.hasNext() == false) goto L10;
        r12[r32] = ((k) r22.next()).f12037n.o();     // Catch: Throwable -> L8
        r32 = r32 + 1;     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r02);     // Catch: Throwable -> L8
        return r12;
    L8:
        th = move-exception;
        throw th;
    }

    public final int l() {
        URI r02 = AbstractC1033d0.a(this.f12060b);
        if (r02.getPort() == (-1)) goto L7;
        return r02.getPort();
    L7:
        return this.f12059a.getPort();
    }

    public final k0 m() {
        Object r02 = this.f12067k;
        monitor-enter(r02);
        j0 r12 = this.f12078v;     // Catch: Throwable -> L9
        if (r12 == null) goto L11;
        k0 r22 = new k0(r12);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r22;
    L11:
        k0 r23 = new k0(j0.f9992n.g("Connection closed"));     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r23;
    L9:
        th = move-exception;
        throw th;
    }

    public final k n(int r32) {
        Object r02 = this.f12067k;
        monitor-enter(r02);
        k r33 = (k) this.f12070n.get(Integer.valueOf(r32));     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r33;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean o(int r32) {
        Object r02 = this.f12067k;
        monitor-enter(r02);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r32 >= this.f12069m) goto L9;
        boolean r12 = true;
        if ((r32 & 1) != 1) goto L9;
    L10:
        monitor-exit(r02);     // Catch: Throwable -> L12
        return r12;
    L9:
        r12 = false;
        goto L10
    }

    public final void p(k r52) {
        if (this.f12082z == false) goto L27;
        if (this.f12050D.isEmpty() == false) goto L27;
        if (this.f12070n.isEmpty() == false) goto L27;
        this.f12082z = false;
        C1098z0 r02 = this.f12052F;
        if (r02 == null) goto L27;
        monitor-enter(r02);
        int r22 = r02.f11858d;     // Catch: Throwable -> L20
        if (r22 != 2) goto L14;
    L15:
        r02.f11858d = 1;     // Catch: Throwable -> L20
    L17:
        if (r02.f11858d != 4) goto L22;
        r02.f11858d = 5;     // Catch: Throwable -> L20
    L22:
        monitor-exit(r02);
        goto L27
    L14:
        if (r22 != 3) goto L17;
    L20:
        th = move-exception;
        throw th;
    L27:
        if (r52.f11614e == false) goto L32;
        this.M.c(r52, false);
        return;
    }

    public final void q(Exception r32) {
        j0 r33 = j0.f9992n.f(r32);
        u(0, EnumC1144a.f12243d, r33);
    }

    public final void r(C1095y0 r9) {
        EnumC0732a r12 = EnumC0732a.f9539a;
        Object r22 = this.f12067k;
        monitor-enter(r22);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.f12066i == null) goto L27;
        if (this.f12081y == false) goto L17;
        k0 r02 = m();     // Catch: Throwable -> L15
        Logger r32 = C1048i0.g;     // Catch: Throwable -> L15
        r12.execute(new RunnableC1045h0(r9, r02));     // Catch: Throwable -> L11
    L13:
        monitor-exit(r22);     // Catch: Throwable -> L15
        return;
    L11:
        th = move-exception;
        C1048i0.g.log(Level.SEVERE, "Failed to execute PingCallback", th);     // Catch: Throwable -> L15
        goto L13
    L17:
        C1048i0 r13 = this.f12080x;     // Catch: Throwable -> L15
        if (r13 == null) goto L20;
        long r33 = 0;
        C1048i0 r52 = r13;
        boolean r14 = false;
    L21:
        if (r14 == false) goto L23;
        this.f12066i.d((int) (r33 >>> 32), (int) r33, false);     // Catch: Throwable -> L15
    L23:
        monitor-exit(r22);     // Catch: Throwable -> L15
        r52.a(r9);
        return;
    L20:
        r33 = this.f12062d.nextLong();     // Catch: Throwable -> L15
        this.f12063e.getClass();     // Catch: Throwable -> L15
        X2.f r15 = new X2.f(0);     // Catch: Throwable -> L15
        r15.b();     // Catch: Throwable -> L15
        r52 = new C1048i0(r33, r15);     // Catch: Throwable -> L15
        this.f12080x = r52;     // Catch: Throwable -> L15
        this.L.getClass();     // Catch: Throwable -> L15
        r14 = true;
        goto L21
    L27:
        throw new IllegalStateException();     // Catch: Throwable -> L15
    }

    public final void t() {
        Object r02 = this.f12067k;
        monitor-enter(r02);
        C1117d r12 = this.f12066i;     // Catch: Throwable -> L17
        r12.getClass();     // Catch: Throwable -> L17
        r12.f11981b.c();     // Catch: IOException -> L7 Throwable -> L17
    L9:
        C0139v r13 = new C0139v(2, false);     // Catch: Throwable -> L17
        r13.g(7, this.f12064f);     // Catch: Throwable -> L17
        C1117d r22 = this.f12066i;     // Catch: Throwable -> L17
        r22.f11982c.p(2, r13);     // Catch: Throwable -> L17
        r22.f11981b.h(r13);     // Catch: IOException -> L12 Throwable -> L17
    L15:
        if (this.f12064f <= 65535) goto L19;
        this.f12066i.h(0, r1 - 65535);     // Catch: Throwable -> L17
    L19:
        monitor-exit(r02);     // Catch: Throwable -> L17
        return;
    L12:
        e = move-exception;
        r22.f11980a.q(e);     // Catch: Throwable -> L17
        goto L15
    L7:
        e = move-exception;
        r12.f11980a.q(e);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public final String toString() {
        N r02 = AbstractC0984a.W(this);
        r02.b("logId", this.f12068l.f9879c);
        r02.a(this.f12059a, "address");
        return r02.toString();
    }

    public final void u(int r8, EnumC1144a r9, j0 r10) {
        Object r02 = this.f12067k;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f12078v != null) goto L10;
        this.f12078v = r10;     // Catch: Throwable -> L7
        this.f12065h.q(r10);     // Catch: Throwable -> L7
    L10:
        if (r9 != null) goto L12;
    L14:
        Iterator r92 = this.f12070n.entrySet().iterator();     // Catch: Throwable -> L7
    L16:
        if (r92.hasNext() == false) goto L20;
        Map.Entry r32 = (Map.Entry) r92.next();     // Catch: Throwable -> L7
        if (((Integer) r32.getKey()).intValue() <= r8) goto L16;
        r92.remove();     // Catch: Throwable -> L7
        ((k) r32.getValue()).f12037n.g(r10, EnumC1082u.f11817b, false, new Z());     // Catch: Throwable -> L7
        p((k) r32.getValue());     // Catch: Throwable -> L7
        goto L16
    L20:
        Iterator r82 = this.f12050D.iterator();     // Catch: Throwable -> L7
    L22:
        if (r82.hasNext() == false) goto L24;
        k r93 = (k) r82.next();     // Catch: Throwable -> L7
        r93.f12037n.g(r10, EnumC1082u.f11819d, true, new Z());     // Catch: Throwable -> L7
        p(r93);     // Catch: Throwable -> L7
        goto L22
    L24:
        this.f12050D.clear();     // Catch: Throwable -> L7
        x();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L12:
        if (this.f12079w == true) goto L14;
        this.f12079w = true;     // Catch: Throwable -> L7
        this.f12066i.c(r9, new byte[0]);     // Catch: Throwable -> L7
        goto L14
    }

    public final boolean v() {
        boolean r02 = false;
    L3:
        LinkedList r12 = this.f12050D;
        if (r12.isEmpty() == true) goto L8;
        if (this.f12070n.size() >= this.f12049C) goto L8;
        w((k) r12.poll());
        r02 = true;
    L8:
        return r02;
    }

    public final void w(k r8) {
        if (r8.f12037n.f12027K != (-1)) goto L5;
        boolean r22 = true;
    L6:
        v0.c.z("StreamId already assigned", r22);
        this.f12070n.put(Integer.valueOf(this.f12069m), r8);
        if (this.f12082z == true) goto L12;
        this.f12082z = true;
        C1098z0 r23 = this.f12052F;
        if (r23 == null) goto L12;
        r23.b();
    L12:
        if (r8.f11614e == false) goto L14;
        this.M.c(r8, true);
    L14:
        j r24 = r8.f12037n;
        int r42 = this.f12069m;
        if (r24.f12027K != (-1)) goto L17;
        boolean r32 = true;
    L19:
        if (r32 == false) goto L53;
        r24.f12027K = r42;
        O5.K r33 = r24.f12022F;
        r24.f12026J = new w(r33, r42, r33.f4657a, r24);
        j r34 = r24.L.f12037n;
        if (r34.j == null) goto L51;
        Object r43 = r34.f11576b;
        monitor-enter(r43);
        v0.c.z("Already allocated", !r34.f11580f);     // Catch: Throwable -> L47
        r34.f11580f = true;     // Catch: Throwable -> L47
        monitor-exit(r43);     // Catch: Throwable -> L47
        r34.f();
        g2 r35 = r34.f11577c;
        r35.getClass();
        ((e2) r35.f11680b).e();
        if (r24.f12024H == false) goto L35;
        r24.f12021E.f(r24.L.f12040q, r24.f12027K, r24.f12030x);
        AbstractC0819g[] r36 = r24.L.f12035l.f11625a;
        int r44 = r36.length;
        int r52 = 0;
    L29:
        if (r52 >= r44) goto L31;
        r36[r52].h();
        r52 = r52 + 1;
        goto L29
    L31:
        r24.f12030x = null;
        Y5.g r12 = r24.f12031y;
        if (r12.f7555b <= 0) goto L34;
        r24.f12022F.a(r24.f12032z, r24.f12026J, r12, r24.f12017A);
    L34:
        r24.f12024H = false;
    L35:
        a0 r02 = (a0) r8.j.f723c;
        if (r02 == a0.f9922a) goto L40;
        if (r02 == a0.f9923b) goto L40;
    L41:
        this.f12066i.flush();
    L42:
        int r82 = this.f12069m;
        if (r82 < 2147483645) goto L45;
        this.f12069m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        u(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, EnumC1144a.f12241b, j0.f9992n.g("Stream ids exhausted"));
        return;
    L45:
        this.f12069m = r82 + 2;
        return;
    L40:
        if (r8.f12040q == false) goto L42;
    L47:
        th = move-exception;
        throw th;
    L51:
        throw new IllegalStateException();
    L53:
        throw new IllegalStateException(D5.b.F("the stream has been started with id %s", new Object[]{Integer.valueOf(r42)}));
    L17:
        r32 = false;
        goto L19
    L5:
        r22 = false;
        goto L6
    }

    public final void x() {
        if (this.f12078v != null) goto L5;
        return;
    L5:
        if (this.f12070n.isEmpty() == true) goto L7;
        return;
    L7:
        if (this.f12050D.isEmpty() == true) goto L10;
        return;
    L10:
        if (this.f12081y == false) goto L12;
        return;
    L12:
        this.f12081y = true;
        C1098z0 r12 = this.f12052F;
        if (r12 == null) goto L29;
        monitor-enter(r12);
    L20:
        th = move-exception;
        throw th;
    L16:
        if (r12.f11858d == 6) goto L25;
        r12.f11858d = 6;     // Catch: Throwable -> L20
        ScheduledFuture r42 = r12.f11859e;     // Catch: Throwable -> L20
        if (r42 == null) goto L22;
        r42.cancel(false);     // Catch: Throwable -> L20
    L22:
        ScheduledFuture r43 = r12.f11860f;     // Catch: Throwable -> L20
        if (r43 == null) goto L25;
        r43.cancel(false);     // Catch: Throwable -> L20
        r12.f11860f = null;     // Catch: Throwable -> L20
    L25:
        monitor-exit(r12);
    L29:
        C1048i0 r13 = this.f12080x;
        if (r13 == null) goto L33;
        r13.c(m());
        this.f12080x = null;
    L33:
        if (this.f12079w == true) goto L35;
        this.f12079w = true;
        this.f12066i.c(EnumC1144a.f12241b, new byte[0]);
    L35:
        this.f12066i.close();
    }
}
