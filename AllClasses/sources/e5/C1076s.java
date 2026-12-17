package e5;

import B3.C0092q;
import b3.EnumC0732a;
import c5.AbstractC0817e;
import c5.AbstractC0819g;
import c5.AbstractC0834w;
import c5.C0815c;
import c5.C0820h;
import c5.C0822j;
import c5.C0827o;
import c5.C0828p;
import d4.AbstractC0984a;
import e.C0988a;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import m5.AbstractC1379b;
import m5.C1378a;
import m5.C1380c;

/* renamed from: e5.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1076s extends AbstractC0817e {

    /* renamed from: q, reason: collision with root package name */
    public static final Logger f11773q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final double f11774r = 0.0d;

    /* renamed from: a, reason: collision with root package name */
    public final C.G f11775a;

    /* renamed from: b, reason: collision with root package name */
    public final C1380c f11776b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f11777c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11778d;

    /* renamed from: e, reason: collision with root package name */
    public final C0092q f11779e;

    /* renamed from: f, reason: collision with root package name */
    public final C0827o f11780f;
    public volatile ScheduledFuture g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f11781h;

    /* renamed from: i, reason: collision with root package name */
    public C0815c f11782i;
    public InterfaceC1079t j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f11783k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11784l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11785m;

    /* renamed from: n, reason: collision with root package name */
    public final C0988a f11786n;

    /* renamed from: o, reason: collision with root package name */
    public final ScheduledExecutorService f11787o;

    /* renamed from: p, reason: collision with root package name */
    public c5.r f11788p;

    static {
        f11773q = Logger.getLogger(C1076s.class.getName());
        "gzip".getBytes(Charset.forName("US-ASCII"));
        f11774r = TimeUnit.SECONDS.toNanos(1) * 1.0d;
    }

    public C1076s(C.G r42, Executor r52, C0815c r6, C0988a r7, ScheduledExecutorService r8, C0092q r9) {
        this.f11788p = c5.r.f10040d;
        C0822j r02 = C0822j.f9982b;
        this.f11775a = r42;
        Object r03 = r42.f724d;
        System.identityHashCode(this);
        AbstractC1379b.f13436a.getClass();
        this.f11776b = C1378a.f13434a;
        boolean r12 = false;
        if (r52 != EnumC0732a.f9539a) goto L5;
        this.f11777c = new S1();
        this.f11778d = true;
    L6:
        this.f11779e = r9;
        this.f11780f = C0827o.b();
        c5.a0 r53 = c5.a0.f9922a;
        c5.a0 r43 = (c5.a0) r42.f723c;
        if (r43 != r53) goto L9;
    L10:
        r12 = true;
    L11:
        this.f11781h = r12;
        this.f11782i = r6;
        this.f11786n = r7;
        this.f11787o = r8;
        return;
    L9:
        if (r43 != c5.a0.f9923b) goto L11;
    L5:
        this.f11777c = new V1(r52);
        this.f11778d = false;
        goto L6
    }

    @Override // c5.AbstractC0817e
    public final void a(String r12, Throwable r22) {
        AbstractC1379b.c();
        AbstractC1379b.a();     // Catch: Throwable -> L6
        f(r12, r22);     // Catch: Throwable -> L6
        AbstractC1379b.f13436a.getClass();
        return;
    L6:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    @Override // c5.AbstractC0817e
    public final void b() {
        AbstractC1379b.c();
        AbstractC1379b.a();     // Catch: Throwable -> L10
        if (this.j == null) goto L6;
        boolean r02 = true;
    L7:
        v0.c.z("Not started", r02);     // Catch: Throwable -> L10
        v0.c.z("call was cancelled", !this.f11784l);     // Catch: Throwable -> L10
        v0.c.z("call already half-closed", !this.f11785m);     // Catch: Throwable -> L10
        this.f11785m = true;     // Catch: Throwable -> L10
        this.j.m();     // Catch: Throwable -> L10
        AbstractC1379b.f13436a.getClass();
        return;
    L6:
        r02 = false;
    L10:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L13
    L15:
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    }

    @Override // c5.AbstractC0817e
    public final void c(int r52) {
        AbstractC1379b.c();
        AbstractC1379b.a();     // Catch: Throwable -> L13
        boolean r12 = false;
        if (this.j == null) goto L6;
        boolean r02 = true;
    L7:
        v0.c.z("Not started", r02);     // Catch: Throwable -> L13
        if (r52 < 0) goto L10;
        r12 = true;
    L10:
        v0.c.p("Number requested must be non-negative", r12);     // Catch: Throwable -> L13
        this.j.c(r52);     // Catch: Throwable -> L13
        AbstractC1379b.f13436a.getClass();
        return;
    L6:
        r02 = false;
    L13:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L16
    L18:
        throw th;
    L16:
        th = move-exception;
        th.addSuppressed(th);
        goto L18
    }

    @Override // c5.AbstractC0817e
    public final void d(com.google.protobuf.D r22) {
        AbstractC1379b.c();
        AbstractC1379b.a();     // Catch: Throwable -> L6
        h(r22);     // Catch: Throwable -> L6
        AbstractC1379b.f13436a.getClass();
        return;
    L6:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    @Override // c5.AbstractC0817e
    public final void e(AbstractC0834w r12, c5.Z r22) {
        AbstractC1379b.c();
        AbstractC1379b.a();     // Catch: Throwable -> L6
        i(r12, r22);     // Catch: Throwable -> L6
        AbstractC1379b.f13436a.getClass();
        return;
    L6:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    public final void f(String r42, Throwable r52) {
        if (r42 != null) goto L6;
        if (r52 != null) goto L6;
        r52 = new CancellationException("Cancelled without a message or cause");
        Level r02 = Level.WARNING;
        f11773q.log(r02, "Cancelling without a message or cause is suboptimal", r52);
    L6:
        if (this.f11784l == false) goto L8;
        return;
    L8:
        this.f11784l = true;
    L14:
        th = move-exception;
        g();
        throw th;
    L10:
        if (this.j == null) goto L20;
        c5.j0 r03 = c5.j0.f9986f;     // Catch: Throwable -> L14
        if (r42 == null) goto L16;
        c5.j0 r43 = r03.g(r42);     // Catch: Throwable -> L14
    L17:
        if (r52 == null) goto L19;
        r43 = r43.f(r52);     // Catch: Throwable -> L14
    L19:
        this.j.i(r43);     // Catch: Throwable -> L14
        goto L20
    L16:
        r43 = r03.g("Call cancelled without message");     // Catch: Throwable -> L14
    L20:
        g();
    }

    public final void g() {
        this.f11780f.getClass();
        ScheduledFuture r02 = this.g;
        if (r02 == null) goto L6;
        r02.cancel(false);
        return;
    }

    public final void h(com.google.protobuf.D r42) {
        if (this.j == null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("Not started", r02);
        v0.c.z("call was cancelled", !this.f11784l);
        v0.c.z("call was half-closed", !this.f11785m);
        InterfaceC1079t r03 = this.j;     // Catch: Error -> L10 RuntimeException -> L12
        if ((r03 instanceof G0) == false) goto L14;
        ((G0) r03).w(r42);     // Catch: Error -> L10 RuntimeException -> L12
    L16:
        if (this.f11781h == true) goto L24;
        this.j.flush();
        return;
    L24:
        return;
    L14:
        r03.l(this.f11775a.d(r42));     // Catch: Error -> L10 RuntimeException -> L12
    L10:
        e = move-exception;
        this.j.i(c5.j0.f9986f.g("Client sendMessage() failed with Error"));
        throw e;
    L12:
        e = move-exception;
        this.j.i(c5.j0.f9986f.f(e).g("Failed to stream message"));
        return;
    L5:
        r02 = false;
        goto L6
    }

    public final void i(AbstractC0834w r16, c5.Z r17) {
        if (this.j != null) goto L5;
        boolean r22 = true;
    L6:
        v0.c.z("Already started", r22);
        v0.c.z("call was cancelled", !this.f11784l);
        this.f11780f.getClass();
        C0815c r23 = this.f11782i;
        L3.c r52 = V0.g;
        V0 r24 = (V0) r23.a(r52);
        if (r24 == null) goto L60;
        Long r8 = r24.f11530a;
        if (r8 == null) goto L25;
        long r82 = r8.longValue();
        TimeUnit r10 = TimeUnit.NANOSECONDS;
        C0820h r11 = C0828p.f10024d;
        if (r10 == null) goto L24;
        C0828p r112 = new C0828p(r10.toNanos(r82));
        C0815c r83 = this.f11782i;
        C0828p r9 = r83.f9935a;
        if (r9 == null) goto L22;
        C0820h r102 = r9.f10028a;
        C0820h r12 = r112.f10028a;
        if (r12 != r102) goto L21;
        if ((r112.f10029b - r9.f10029b) >= 0) goto L25;
    L21:
        throw new AssertionError("Tickers (" + r12 + " and " + r9.f10028a + ") don't match. Custom Ticker should only be used in tests!");
    L22:
        r83.getClass();
        D0.Y r84 = C0815c.b(r83);
        r84.f1201b = r112;
        this.f11782i = new C0815c(r84);
        goto L25
    L24:
        throw new NullPointerException("units");
    L25:
        Boolean r85 = r24.f11531b;
        if (r85 != null) goto L28;
    L32:
        Integer r86 = r24.f11532c;
        if (r86 == null) goto L46;
        C0815c r103 = this.f11782i;
        Integer r113 = r103.g;
        if (r113 == null) goto L41;
        int r87 = Math.min(r113.intValue(), r86.intValue());
        if (r87 < 0) goto L39;
        boolean r114 = true;
    L40:
        v0.c.o("invalid maxsize %s", r87, r114);
        D0.Y r104 = C0815c.b(r103);
        r104.f1206h = Integer.valueOf(r87);
        this.f11782i = new C0815c(r104);
        goto L46
    L39:
        r114 = false;
        goto L40
    L41:
        int r115 = r86.intValue();
        if (r115 < 0) goto L44;
        boolean r122 = true;
    L45:
        v0.c.o("invalid maxsize %s", r115, r122);
        D0.Y r105 = C0815c.b(r103);
        r105.f1206h = r86;
        this.f11782i = new C0815c(r105);
        goto L46
    L44:
        r122 = false;
    L46:
        Integer r25 = r24.f11533d;
        if (r25 == null) goto L60;
        C0815c r88 = this.f11782i;
        Integer r106 = r88.f9941h;
        if (r106 == null) goto L55;
        int r26 = Math.min(r106.intValue(), r25.intValue());
        if (r26 < 0) goto L53;
        boolean r107 = true;
    L54:
        v0.c.o("invalid maxsize %s", r26, r107);
        D0.Y r89 = C0815c.b(r88);
        r89.f1207i = Integer.valueOf(r26);
        this.f11782i = new C0815c(r89);
        goto L60
    L53:
        r107 = false;
        goto L54
    L55:
        int r108 = r25.intValue();
        if (r108 < 0) goto L58;
        boolean r116 = true;
    L59:
        v0.c.o("invalid maxsize %s", r108, r116);
        D0.Y r810 = C0815c.b(r88);
        r810.f1207i = r25;
        this.f11782i = new C0815c(r810);
        goto L60
    L58:
        r116 = false;
        goto L59
    L28:
        if (r85.booleanValue() == false) goto L30;
        C0815c r811 = this.f11782i;
        r811.getClass();
        D0.Y r812 = C0815c.b(r811);
        r812.g = Boolean.TRUE;
        C0815c r92 = new C0815c(r812);
    L31:
        this.f11782i = r92;
        goto L32
    L30:
        C0815c r813 = this.f11782i;
        r813.getClass();
        D0.Y r814 = C0815c.b(r813);
        r814.g = Boolean.FALSE;
        r92 = new C0815c(r814);
    L60:
        this.f11782i.getClass();
        C0820h r109 = C0820h.f9959b;
        c5.r r27 = this.f11788p;
        r17.a(AbstractC1033d0.f11633h);
        r17.a(AbstractC1033d0.f11630d);
        c5.W r815 = AbstractC1033d0.f11631e;
        r17.a(r815);
        byte[] r28 = r27.f10042b;
        if (r28.length == 0) goto L63;
        r17.f(r815, r28);
    L63:
        r17.a(AbstractC1033d0.f11632f);
        r17.a(AbstractC1033d0.g);
        C0828p r29 = this.f11782i.f9935a;
        this.f11780f.getClass();
        if (r29 != null) goto L66;
        C0828p r123 = null;
    L67:
        if (r123 != null) goto L69;
    L79:
        this.f11780f.getClass();
        C0828p r210 = this.f11782i.f9935a;
        Level r32 = Level.FINE;
        Logger r816 = f11773q;
        if (r816.isLoggable(r32) == false) goto L90;
        if (r123 == null) goto L90;
        if (r123.equals(null) == false) goto L90;
        TimeUnit r33 = TimeUnit.NANOSECONDS;
        long r6 = Math.max(0, r123.b(r33));
        Locale r13 = Locale.US;
        StringBuilder r93 = new StringBuilder("Call timeout set to '" + r6 + "' ns, due to context deadline.");
        if (r210 != null) goto L88;
        r93.append(" Explicit call timeout was not set.");
    L89:
        r816.fine(r93.toString());
        goto L90
    L88:
        r93.append(" Explicit call timeout was '" + r210.b(r33) + "' ns.");
    L90:
        C0988a r34 = this.f11786n;
        C.G r62 = this.f11775a;
        C0815c r7 = this.f11782i;
        C0827o r94 = this.f11780f;
        if (((R0) r34.f11133a).f11429a0 == true) goto L98;
        InterfaceC1088w r211 = r34.a(new C1073q1(r62, r17, r7));
        C0827o r35 = r94.a();
        InterfaceC1079t r02 = r211.c(r62, r17, r7, AbstractC1033d0.c(r7, r17, 0, false));     // Catch: Throwable -> L95
        r94.c(r35);
    L106:
        this.j = r02;
    L108:
        if (this.f11778d == false) goto L110;
        this.j.k();
    L110:
        this.f11782i.getClass();
        Integer r03 = this.f11782i.g;
        if (r03 == null) goto L113;
        this.j.d(r03.intValue());
    L113:
        Integer r04 = this.f11782i.f9941h;
        if (r04 == null) goto L116;
        this.j.b(r04.intValue());
    L116:
        if (r123 == null) goto L118;
        this.j.j(r123);
    L118:
        this.j.a(r109);
        this.j.f(this.f11788p);
        C0092q r05 = this.f11779e;
        ((B0) r05.f648b).m();
        ((e2) r05.f649c).e();
        this.j.e(new B.O(21, this, r16));
        this.f11780f.getClass();
        Logger r06 = C0827o.f10019a;
        if (r123 == null) goto L126;
        this.f11780f.getClass();
        if (r123.equals(null) == true) goto L126;
        if (this.f11787o == null) goto L126;
        TimeUnit r07 = TimeUnit.NANOSECONDS;
        long r212 = r123.b(r07);
        this.g = this.f11787o.schedule(new A0(new r(this, r212)), r212, r07);
    L126:
        if (this.f11783k == false) goto L131;
        g();
        return;
    L131:
        return;
    L95:
        th = move-exception;
        r94.c(r35);
        throw th;
    L98:
        V0 r213 = (V0) r7.a(r52);
        if (r213 != null) goto L101;
        N1 r817 = null;
    L102:
        if (r213 != null) goto L104;
        C1039f0 r132 = null;
    L105:
        r02 = new G0(r34, r62, r17, r7, r817, r132, r94);
        goto L106
    L104:
        r132 = r213.f11535f;
        goto L105
    L101:
        r817 = r213.f11534e;
        goto L102
    L69:
        if (r123.a() == false) goto L79;
        AbstractC0819g[] r08 = AbstractC1033d0.c(this.f11782i, r17, 0, false);
        C0828p r214 = this.f11782i.f9935a;
        this.f11780f.getClass();
        if (r214 != null) goto L73;
        String r215 = "Context";
    L74:
        Long r53 = (Long) this.f11782i.a(AbstractC0819g.f9955a);
        double r63 = r123.b(TimeUnit.NANOSECONDS);
        double r818 = f11774r;
        Double r64 = Double.valueOf(r63 / r818);
        if (r53 != null) goto L77;
        double r72 = 0.0d;
    L78:
        this.j = new W(c5.j0.f9987h.g(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", new Object[]{r215, r64, Double.valueOf(r72)})), EnumC1082u.f11816a, r08);
        goto L108
    L77:
        r72 = r53.longValue() / r818;
        goto L78
    L73:
        r215 = "CallOptions";
        goto L74
    L66:
        r123 = r29;
        goto L67
    L5:
        r22 = false;
        goto L6
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11775a, "method");
        return r02.toString();
    }
}
