package e5;

import c5.AbstractC0817e;
import c5.AbstractC0819g;
import c5.AbstractC0834w;
import c5.C0815c;
import c5.C0827o;
import c5.C0828p;
import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class N0 extends AbstractC0817e {

    /* renamed from: o, reason: collision with root package name */
    public static final F f11349o = null;

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f11350a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f11351b;

    /* renamed from: c, reason: collision with root package name */
    public final C0827o f11352c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f11353d;

    /* renamed from: e, reason: collision with root package name */
    public AbstractC0834w f11354e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC0817e f11355f;
    public c5.j0 g;

    /* renamed from: h, reason: collision with root package name */
    public List f11356h;

    /* renamed from: i, reason: collision with root package name */
    public H f11357i;
    public final C0827o j;

    /* renamed from: k, reason: collision with root package name */
    public final C.G f11358k;

    /* renamed from: l, reason: collision with root package name */
    public final C0815c f11359l;

    /* renamed from: m, reason: collision with root package name */
    public final long f11360m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ O0 f11361n;

    static {
        Logger.getLogger(N0.class.getName());
        f11349o = new F(0);
    }

    public N0(O0 r16, C0827o r17, C.G r18, C0815c r19) {
        int r32 = 0;
        this.f11361n = r16;
        R0 r42 = r16.g;
        Logger r52 = R0.f11398g0;
        r42.getClass();
        Executor r53 = r19.f9936b;
        if (r53 != null) goto L5;
        r53 = r42.f11440k;
    L5:
        R0 r12 = r16.g;
        P0 r43 = r12.j;
        this.f11356h = new ArrayList();
        v0.c.t(r53, "callExecutor");
        this.f11351b = r53;
        v0.c.t(r43, "scheduler");
        C0827o r54 = C0827o.b();
        this.f11352c = r54;
        r54.getClass();
        C0828p r55 = r19.f9935a;
        if (r55 != null) goto L8;
        ScheduledFuture<?> r33 = null;
    L13:
        this.f11350a = r33;
        this.j = r17;
        this.f11358k = r18;
        this.f11359l = r19;
        r12.f11430b0.getClass();
        this.f11360m = System.nanoTime();
        return;
    L8:
        TimeUnit r6 = TimeUnit.NANOSECONDS;
        long r7 = r55.b(r6);
        long r9 = Math.abs(r7);
        TimeUnit r56 = TimeUnit.SECONDS;
        long r92 = r9 / r56.toNanos(1);
        long r13 = Math.abs(r7) % r56.toNanos(1);
        StringBuilder r57 = new StringBuilder();
        if (r7 >= 0) goto L11;
        r57.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
    L12:
        r57.append(r92);
        r57.append(String.format(Locale.US, ".%09d", new Object[]{Long.valueOf(r13)}));
        r57.append("s. ");
        r33 = r43.f11382a.schedule(new D(r32, this, r57), r7, r6);
        goto L13
    L11:
        r57.append("Deadline CallOptions will be exceeded in ");
        goto L12
    }

    @Override // c5.AbstractC0817e
    public final void a(String r22, Throwable r32) {
        c5.j0 r02 = c5.j0.f9986f;
        if (r22 == null) goto L5;
        c5.j0 r23 = r02.g(r22);
    L6:
        if (r32 == null) goto L8;
        r23 = r23.f(r32);
    L8:
        f(r23, false);
        return;
    L5:
        r23 = r02.g("Call cancelled without message");
        goto L6
    }

    @Override // c5.AbstractC0817e
    public final void b() {
        g(new E(this, 0));
    }

    @Override // c5.AbstractC0817e
    public final void c(int r32) {
        if (this.f11353d == false) goto L5;
        this.f11355f.c(r32);
        return;
    L5:
        g(new I1.h(this, r32, 3));
    }

    @Override // c5.AbstractC0817e
    public final void d(com.google.protobuf.D r32) {
        if (this.f11353d == false) goto L5;
        this.f11355f.d(r32);
        return;
    L5:
        g(new D(2, this, r32));
    }

    @Override // c5.AbstractC0817e
    public final void e(AbstractC0834w r42, c5.Z r52) {
        if (this.f11354e != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("already started", r02);
        monitor-enter(this);
        this.f11354e = r42;     // Catch: Throwable -> L11
        c5.j0 r03 = this.g;     // Catch: Throwable -> L11
        boolean r12 = this.f11353d;     // Catch: Throwable -> L11
        if (r12 == true) goto L13;
        H r22 = new H(r42);     // Catch: Throwable -> L11
        this.f11357i = r22;     // Catch: Throwable -> L11
        r42 = r22;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L11
        if (r03 == null) goto L17;
        this.f11351b.execute(new G(this, r42, r03));
        return;
    L17:
        if (r12 == false) goto L19;
        this.f11355f.e(r42, r52);
        return;
    L19:
        g(new c5.m0(this, r42, r52, 2));
        return;
    L11:
        th = move-exception;
        throw th;
    L5:
        r02 = false;
        goto L6
    }

    public final void f(c5.j0 r52, boolean r6) {
        monitor-enter(this);
        AbstractC0817e r02 = this.f11355f;     // Catch: Throwable -> L13
        boolean r12 = true;
        if (r02 != null) goto L15;
        F r62 = f11349o;     // Catch: Throwable -> L13
        if (r02 == null) goto L9;
        r12 = false;
    L9:
        v0.c.y(r02, "realCall already set to %s", r12);     // Catch: Throwable -> L13
        ScheduledFuture r03 = this.f11350a;     // Catch: Throwable -> L13
        if (r03 == null) goto L12;
        r03.cancel(false);     // Catch: Throwable -> L13
    L12:
        this.f11355f = r62;     // Catch: Throwable -> L13
        AbstractC0834w r63 = this.f11354e;     // Catch: Throwable -> L13
        this.g = r52;     // Catch: Throwable -> L13
        r12 = false;
    L19:
        monitor-exit(this);     // Catch: Throwable -> L13
        if (r12 == false) goto L22;
        g(new D(1, this, r52));
    L25:
        this.f11361n.g.f11445p.execute(new E(this, 1));
        return;
    L22:
        if (r63 == null) goto L24;
        this.f11351b.execute(new G(this, r63, r52));
    L24:
        h();
        goto L25
    L15:
        if (r6 == false) goto L18;
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L18:
        r63 = null;
    L13:
        th = move-exception;
        throw th;
    }

    public final void g(Runnable r22) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f11353d == true) goto L10;
        this.f11356h.add(r22);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        r22.run();
    }

    public final void h() {
        List r02 = new ArrayList();
    L3:
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.f11356h.isEmpty() == true) goto L6;
        List r12 = this.f11356h;     // Catch: Throwable -> L11
        this.f11356h = r02;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        Iterator r03 = r12.iterator();
    L17:
        if (r03.hasNext() == false) goto L19;
        ((Runnable) r03.next()).run();
        goto L17
    L19:
        r12.clear();
        r02 = r12;
        goto L3
    L6:
        this.f11356h = null;     // Catch: Throwable -> L11
        this.f11353d = true;     // Catch: Throwable -> L11
        H r04 = this.f11357i;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        if (r04 == null) goto L26;
        this.f11351b.execute(new C1071q(this, r04));
        return;
    }

    public final void i() {
        C0827o r02 = this.j.a();
        C0815c r12 = this.f11359l;     // Catch: Throwable -> L31
        L3.c r22 = AbstractC0819g.f9955a;     // Catch: Throwable -> L31
        this.f11361n.g.f11430b0.getClass();     // Catch: Throwable -> L31
        AbstractC0817e r13 = this.f11361n.u(this.f11358k, r12.c(r22, Long.valueOf(System.nanoTime() - this.f11360m)));     // Catch: Throwable -> L31
        this.j.c(r02);
        monitor-enter(this);
        AbstractC0817e r03 = this.f11355f;     // Catch: Throwable -> L10
        if (r03 == null) goto L13;
        monitor-exit(this);     // Catch: Throwable -> L10
        C1071q r04 = null;
    L22:
        if (r04 != null) goto L24;
        this.f11361n.g.f11445p.execute(new E(this, 1));
        return;
    L24:
        R0 r14 = this.f11361n.g;
        C0815c r23 = this.f11359l;
        r14.getClass();
        Executor r24 = r23.f9936b;
        if (r24 != null) goto L27;
        r24 = r14.f11440k;
    L27:
        r24.execute(new D(19, this, r04));
        return;
    L13:
        if (r03 != null) goto L15;
        boolean r32 = true;
    L16:
        v0.c.y(r03, "realCall already set to %s", r32);     // Catch: Throwable -> L10
        ScheduledFuture r05 = this.f11350a;     // Catch: Throwable -> L10
        if (r05 == null) goto L19;
        r05.cancel(false);     // Catch: Throwable -> L10
    L19:
        this.f11355f = r13;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        r04 = new C1071q(this, this.f11352c);
        goto L22
    L15:
        r32 = false;
    L10:
        th = move-exception;
        throw th;
    L31:
        th = move-exception;
        this.j.c(r02);
        throw th;
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11355f, "realCall");
        return r02.toString();
    }
}
