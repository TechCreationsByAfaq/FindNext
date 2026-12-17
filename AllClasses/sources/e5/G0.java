package e5;

import B3.C0092q;
import B3.RunnableC0078c;
import c5.AbstractC0819g;
import c5.C0815c;
import c5.C0820h;
import c5.C0827o;
import c5.C0828p;
import c5.InterfaceC0821i;
import e.C0988a;
import j5.C1233a;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class G0 implements InterfaceC1079t {

    /* renamed from: E, reason: collision with root package name */
    public static final c5.U f11251E = null;

    /* renamed from: F, reason: collision with root package name */
    public static final c5.U f11252F = null;

    /* renamed from: G, reason: collision with root package name */
    public static final c5.j0 f11253G = null;

    /* renamed from: H, reason: collision with root package name */
    public static final Random f11254H = null;

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ C.G f11255A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ C0815c f11256B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ C0827o f11257C;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ C0988a f11258D;

    /* renamed from: a, reason: collision with root package name */
    public final C.G f11259a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f11260b;

    /* renamed from: c, reason: collision with root package name */
    public final c5.q0 f11261c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f11262d;

    /* renamed from: e, reason: collision with root package name */
    public final c5.Z f11263e;

    /* renamed from: f, reason: collision with root package name */
    public final N1 f11264f;
    public final C1039f0 g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f11265h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f11266i;
    public final C.y j;

    /* renamed from: k, reason: collision with root package name */
    public final long f11267k;

    /* renamed from: l, reason: collision with root package name */
    public final long f11268l;

    /* renamed from: m, reason: collision with root package name */
    public final M1 f11269m;

    /* renamed from: n, reason: collision with root package name */
    public final S.P0 f11270n;

    /* renamed from: o, reason: collision with root package name */
    public volatile I1 f11271o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f11272p;

    /* renamed from: q, reason: collision with root package name */
    public final AtomicInteger f11273q;

    /* renamed from: r, reason: collision with root package name */
    public final AtomicInteger f11274r;

    /* renamed from: s, reason: collision with root package name */
    public B.O f11275s;

    /* renamed from: t, reason: collision with root package name */
    public long f11276t;

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC1085v f11277u;

    /* renamed from: v, reason: collision with root package name */
    public K.K f11278v;

    /* renamed from: w, reason: collision with root package name */
    public K.K f11279w;

    /* renamed from: x, reason: collision with root package name */
    public long f11280x;

    /* renamed from: y, reason: collision with root package name */
    public c5.j0 f11281y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f11282z;

    static {
        C0820h r02 = c5.Z.f9917d;
        BitSet r12 = c5.W.f9911d;
        f11251E = new c5.U("grpc-previous-rpc-attempts", r02);
        f11252F = new c5.U("grpc-retry-pushback-ms", r02);
        f11253G = c5.j0.f9986f.g("Stream thrown away because RetriableStream committed");
        f11254H = new Random();
    }

    public G0(C0988a r24, C.G r25, c5.Z r26, C0815c r27, N1 r28, C1039f0 r29, C0827o r30) {
        this.f11258D = r24;
        this.f11255A = r25;
        this.f11256B = r27;
        this.f11257C = r30;
        R0 r6 = (R0) r24.f11133a;
        C.y r7 = r6.f11426X;
        long r8 = r6.f11427Y;
        long r10 = r6.f11428Z;
        Executor r32 = r27.f9936b;
        if (r32 != null) goto L5;
        r32 = r6.f11440k;
    L5:
        ScheduledExecutorService r62 = r6.f11439i.f11713a.f11993d;
        M1 r12 = (M1) r24.f11134b;
        this.f11261c = new c5.q0(new C1096y1());
        this.f11266i = new Object();
        this.f11270n = new S.P0(1);
        this.f11271o = new I1(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);
        this.f11272p = new AtomicBoolean();
        this.f11273q = new AtomicInteger();
        this.f11274r = new AtomicInteger();
        this.f11259a = r25;
        this.j = r7;
        this.f11267k = r8;
        this.f11268l = r10;
        this.f11260b = r32;
        this.f11262d = r62;
        this.f11263e = r26;
        this.f11264f = r28;
        if (r28 == null) goto L8;
        this.f11280x = r28.f11363b;
    L8:
        this.g = r29;
        boolean r22 = true;
        if (r28 == null) goto L13;
        if (r29 == null) goto L13;
        boolean r42 = false;
    L14:
        v0.c.p("Should not provide both retryPolicy and hedgingPolicy", r42);
        if (r29 != null) goto L18;
        r22 = false;
    L18:
        this.f11265h = r22;
        this.f11269m = r12;
        return;
    L13:
        r42 = true;
        goto L14
    }

    public static void n(G0 r42, Integer r52) {
        r42.getClass();
        if (r52 != null) goto L6;
        return;
    L6:
        if (r52.intValue() >= 0) goto L8;
        r42.s();
        return;
    L8:
        Object r02 = r42.f11266i;
        monitor-enter(r02);
        K.K r12 = r42.f11279w;     // Catch: Throwable -> L14
        if (r12 != null) goto L16;
        monitor-exit(r02);     // Catch: Throwable -> L14
    L24:
        return;
    L16:
        r12.f3186b = true;     // Catch: Throwable -> L14
        ScheduledFuture r13 = (ScheduledFuture) r12.f3188d;     // Catch: Throwable -> L14
        K.K r22 = new K.K(r42.f11266i);     // Catch: Throwable -> L14
        r42.f11279w = r22;     // Catch: Throwable -> L14
        monitor-exit(r02);     // Catch: Throwable -> L14
        if (r13 == null) goto L20;
        r13.cancel(false);
    L20:
        r22.o(r42.f11262d.schedule(new D(21, r42, r22), r52.intValue(), TimeUnit.MILLISECONDS));
    L14:
        th = move-exception;
        throw th;
    }

    @Override // e5.d2
    public final void a(InterfaceC0821i r32) {
        q(new A1(r32, 0));
    }

    @Override // e5.InterfaceC1079t
    public final void b(int r32) {
        q(new C1(r32, 1));
    }

    @Override // e5.d2
    public final void c(int r32) {
        I1 r02 = this.f11271o;
        if (r02.f11300a == false) goto L6;
        r02.f11305f.f11334a.c(r32);
        return;
    L6:
        q(new C1(r32, 2));
    }

    @Override // e5.InterfaceC1079t
    public final void d(int r32) {
        q(new C1(r32, 0));
    }

    @Override // e5.InterfaceC1079t
    public final void e(InterfaceC1085v r7) {
        this.f11277u = r7;
        c5.j0 r72 = u();
        if (r72 == null) goto L6;
        i(r72);
        return;
    L6:
        Object r73 = this.f11266i;
        monitor-enter(r73);
        this.f11271o.f11301b.add(new H1(this));     // Catch: Throwable -> L36
        monitor-exit(r73);     // Catch: Throwable -> L36
        boolean r74 = false;
        L1 r02 = p(0, false);
        if (r02 != null) goto L14;
        return;
    L14:
        if (this.f11265h == false) goto L34;
        Object r12 = this.f11266i;
        monitor-enter(r12);
        this.f11271o = this.f11271o.a(r02);     // Catch: Throwable -> L26
        if (t(this.f11271o) == false) goto L28;
        M1 r22 = this.f11269m;     // Catch: Throwable -> L26
        if (r22 != null) goto L22;
    L25:
        K.K r75 = new K.K(this.f11266i);     // Catch: Throwable -> L26
        this.f11279w = r75;     // Catch: Throwable -> L26
    L29:
        monitor-exit(r12);     // Catch: Throwable -> L26
        if (r75 == null) goto L34;
        r75.o(this.f11262d.schedule(new D(21, this, r75), this.g.f11664b, TimeUnit.NANOSECONDS));
        goto L34
    L22:
        if (r22.f11345d.get() <= r22.f11343b) goto L24;
        r74 = true;
    L24:
        if (r74 == true) goto L25;
    L28:
        r75 = null;
    L26:
        th = move-exception;
        throw th;
    L34:
        r(r02);
        return;
    L36:
        th = move-exception;
        throw th;
    }

    @Override // e5.InterfaceC1079t
    public final void f(c5.r r32) {
        q(new A1(r32, 2));
    }

    @Override // e5.d2
    public final void flush() {
        I1 r02 = this.f11271o;
        if (r02.f11300a == false) goto L6;
        r02.f11305f.f11334a.flush();
        return;
    L6:
        q(new B1(0));
    }

    @Override // e5.d2
    public final boolean g() {
        Iterator r02 = this.f11271o.f11302c.iterator();
    L4:
        if (r02.hasNext() == false) goto L9;
        if (((L1) r02.next()).f11334a.g() == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // e5.InterfaceC1079t
    public final void h(S.P0 r6) {
        Object r02 = this.f11266i;
        monitor-enter(r02);
        r6.b(this.f11270n, "closed");     // Catch: Throwable -> L15
        I1 r12 = this.f11271o;     // Catch: Throwable -> L15
        monitor-exit(r02);     // Catch: Throwable -> L15
        if (r12.f11305f == null) goto L9;
        S.P0 r03 = new S.P0(1);
        r12.f11305f.f11334a.h(r03);
        r6.b(r03, "committed");
        return;
    L9:
        S.P0 r04 = new S.P0(1);
        Iterator r13 = r12.f11302c.iterator();
    L11:
        if (r13.hasNext() == false) goto L13;
        L1 r22 = (L1) r13.next();
        S.P0 r32 = new S.P0(1);
        r22.f11334a.h(r32);
        r04.f6391b.add(String.valueOf(r32));
        goto L11
    L13:
        r6.b(r04, "open");
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // e5.InterfaceC1079t
    public final void i(c5.j0 r14) {
        L1 r02 = new L1(0);
        r02.f11334a = new C1037e1();
        RunnableC1099z1 r12 = o(r02);
        if (r12 == null) goto L13;
        Object r22 = this.f11266i;
        monitor-enter(r22);
        this.f11271o = this.f11271o.e(r02);     // Catch: Throwable -> L10
        monitor-exit(r22);     // Catch: Throwable -> L10
        r12.run();
        v(r14, EnumC1082u.f11816a, new c5.Z());
        return;
    L10:
        th = move-exception;
        throw th;
    L13:
        Object r03 = this.f11266i;
        monitor-enter(r03);
    L18:
        th = move-exception;
        throw th;
    L16:
        if (this.f11271o.f11302c.contains(this.f11271o.f11305f) == false) goto L20;
        L1 r13 = this.f11271o.f11305f;     // Catch: Throwable -> L18
    L21:
        I1 r23 = this.f11271o;     // Catch: Throwable -> L18
        boolean r10 = r23.f11306h;     // Catch: Throwable -> L18
        int r11 = r23.f11304e;     // Catch: Throwable -> L18
        this.f11271o = new I1(r23.f11301b, r23.f11302c, r23.f11303d, r23.f11305f, true, r23.f11300a, r10, r11);     // Catch: Throwable -> L18
        monitor-exit(r03);     // Catch: Throwable -> L18
        if (r13 == null) goto L32;
        r13.f11334a.i(r14);
        return;
    L32:
        return;
    L20:
        this.f11281y = r14;     // Catch: Throwable -> L18
        r13 = null;
        goto L21
    }

    @Override // e5.InterfaceC1079t
    public final void j(C0828p r32) {
        q(new A1(r32, 1));
    }

    @Override // e5.d2
    public final void k() {
        q(new B1(2));
    }

    @Override // e5.d2
    public final void l(C1233a r22) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // e5.InterfaceC1079t
    public final void m() {
        q(new B1(1));
    }

    public final RunnableC1099z1 o(L1 r19) {
        Object r8 = this.f11266i;
        monitor-enter(r8);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f11271o.f11305f == null) goto L10;
        monitor-exit(r8);     // Catch: Throwable -> L8
        return null;
    L10:
        Collection r32 = this.f11271o.f11302c;     // Catch: Throwable -> L8
        I1 r02 = this.f11271o;     // Catch: Throwable -> L8
        if (r02.f11305f != null) goto L13;
        boolean r22 = true;
    L14:
        v0.c.z("Already committed", r22);     // Catch: Throwable -> L8
        if (r02.f11302c.contains(r19) == false) goto L17;
        List r10 = null;
        Collection r11 = Collections.singleton(r19);     // Catch: Throwable -> L8
        boolean r15 = true;
    L18:
        this.f11271o = new I1(r10, r11, r02.f11303d, r19, r02.g, r15, r02.f11306h, r02.f11304e);     // Catch: Throwable -> L8
        C.y r03 = this.j;     // Catch: Throwable -> L8
        ((AtomicLong) r03.f877b).addAndGet(-this.f11276t);     // Catch: Throwable -> L8
        K.K r04 = this.f11278v;     // Catch: Throwable -> L8
        if (r04 == null) goto L21;
        r04.f3186b = true;     // Catch: Throwable -> L8
        ScheduledFuture r05 = (ScheduledFuture) r04.f3188d;     // Catch: Throwable -> L8
        this.f11278v = null;     // Catch: Throwable -> L8
        ScheduledFuture r52 = r05;
    L22:
        K.K r06 = this.f11279w;     // Catch: Throwable -> L8
        if (r06 == null) goto L25;
        r06.f3186b = true;     // Catch: Throwable -> L8
        ScheduledFuture r07 = (ScheduledFuture) r06.f3188d;     // Catch: Throwable -> L8
        this.f11279w = null;     // Catch: Throwable -> L8
    L26:
        RunnableC1099z1 r9 = new RunnableC1099z1(this, r32, r19, r52, r07);     // Catch: Throwable -> L8
        monitor-exit(r8);     // Catch: Throwable -> L8
        return r9;
    L25:
        r07 = null;
        goto L26
    L21:
        r52 = null;
        goto L22
    L17:
        r11 = Collections.emptyList();     // Catch: Throwable -> L8
        r15 = false;
        r10 = r02.f11301b;     // Catch: Throwable -> L8
        goto L18
    L13:
        r22 = false;
        goto L14
    }

    public final L1 p(int r8, boolean r9) {
    L2:
        AtomicInteger r02 = this.f11274r;
        int r12 = r02.get();
        if (r12 < 0) goto L4;
        if (r02.compareAndSet(r12, r12 + 1) == false) goto L2;
        L1 r03 = new L1(r8);
        E1 r22 = new E1(new G1(this, r03));
        c5.Z r13 = new c5.Z();
        r13.d(this.f11263e);
        if (r8 <= 0) goto L11;
        r13.f(f11251E, String.valueOf(r8));
    L11:
        C0815c r32 = this.f11256B;
        r32.getClass();
        List r52 = r32.f9939e;
        ArrayList r42 = new ArrayList(r52.size() + 1);
        r42.addAll(r52);
        r42.add(r22);
        D0.Y r23 = C0815c.b(r32);
        r23.f1205f = Collections.unmodifiableList(r42);
        C0815c r33 = new C0815c(r23);
        AbstractC0819g[] r82 = AbstractC1033d0.c(r33, r13, r8, r9);
        C.G r24 = this.f11255A;
        C1073q1 r92 = new C1073q1(r24, r13, r33);
        InterfaceC1088w r93 = this.f11258D.a(r92);
        C0827o r43 = this.f11257C;
        C0827o r53 = r43.a();
        InterfaceC1079t r83 = r93.c(r24, r13, r33, r82);     // Catch: Throwable -> L15
        r43.c(r53);
        r03.f11334a = r83;
        return r03;
    L15:
        th = move-exception;
        r43.c(r53);
        throw th;
    L4:
        return null;
    }

    public final void q(F1 r32) {
        Object r02 = this.f11266i;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f11271o.f11300a == true) goto L9;
        this.f11271o.f11301b.add(r32);     // Catch: Throwable -> L7
    L9:
        Collection r12 = this.f11271o.f11302c;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        Iterator r03 = r12.iterator();
    L13:
        if (r03.hasNext() == false) goto L15;
        r32.a((L1) r03.next());
        goto L13
    }

    public final void r(L1 r9) {
        int r02 = 0;
        RunnableC0078c r12 = null;
        boolean r22 = false;
        ArrayList r32 = null;
    L3:
        Object r42 = this.f11266i;
        monitor-enter(r42);
        I1 r52 = this.f11271o;     // Catch: Throwable -> L10
        L1 r6 = r52.f11305f;     // Catch: Throwable -> L10
        if (r6 == null) goto L13;
        if (r6 == r9) goto L13;
        monitor-exit(r42);     // Catch: Throwable -> L10
    L24:
        if (r12 == null) goto L27;
        this.f11261c.execute(r12);
        return;
    L27:
        if (r22 == true) goto L29;
        r9.f11334a.e(new g2(4, this, r9));
    L29:
        InterfaceC1079t r03 = r9.f11334a;
        if (this.f11271o.f11305f != r9) goto L32;
        c5.j0 r92 = this.f11281y;
    L33:
        r03.i(r92);
        return;
    L32:
        r92 = f11253G;
    L13:
        if (r52.g == true) goto L14;
        if (r02 == r52.f11301b.size()) goto L18;
        if (r9.f11335b == true) goto L37;
        int r62 = Math.min(r02 + 128, r52.f11301b.size());     // Catch: Throwable -> L10
        if (r32 != null) goto L42;
        r32 = new ArrayList(r52.f11301b.subList(r02, r62));     // Catch: Throwable -> L10
    L43:
        monitor-exit(r42);     // Catch: Throwable -> L10
        Iterator r04 = r32.iterator();
    L46:
        if (r04.hasNext() == false) goto L56;
        F1 r43 = (F1) r04.next();
        r43.a(r9);
        if ((r43 instanceof H1) == false) goto L50;
        r22 = true;
    L50:
        I1 r44 = this.f11271o;
        L1 r53 = r44.f11305f;
        if (r53 == null) goto L55;
        if (r53 != r9) goto L56;
    L55:
        if (r44.g == false) goto L46;
    L56:
        r02 = r62;
        goto L3
    L42:
        r32.clear();     // Catch: Throwable -> L10
        r32.addAll(r52.f11301b.subList(r02, r62));     // Catch: Throwable -> L10
        goto L43
    L37:
        monitor-exit(r42);     // Catch: Throwable -> L10
        return;
    L18:
        this.f11271o = r52.e(r9);     // Catch: Throwable -> L10
        if (g() == true) goto L22;
        monitor-exit(r42);     // Catch: Throwable -> L10
        return;
    L22:
        r12 = new RunnableC0078c(this, 17);     // Catch: Throwable -> L10
        monitor-exit(r42);     // Catch: Throwable -> L10
        goto L24
    L14:
        monitor-exit(r42);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public final void s() {
        Object r02 = this.f11266i;
        monitor-enter(r02);
        K.K r12 = this.f11279w;     // Catch: Throwable -> L7
        ScheduledFuture r22 = null;
        if (r12 == null) goto L9;
        r12.f3186b = true;     // Catch: Throwable -> L7
        ScheduledFuture r13 = (ScheduledFuture) r12.f3188d;     // Catch: Throwable -> L7
        this.f11279w = null;     // Catch: Throwable -> L7
        r22 = r13;
    L9:
        I1 r14 = this.f11271o;     // Catch: Throwable -> L7
        if (r14.f11306h == true) goto L13;
        boolean r9 = r14.g;     // Catch: Throwable -> L7
        boolean r10 = r14.f11300a;     // Catch: Throwable -> L7
        r14 = new I1(r14.f11301b, r14.f11302c, r14.f11303d, r14.f11305f, r9, r10, true, r14.f11304e);     // Catch: Throwable -> L7
    L13:
        this.f11271o = r14;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        if (r22 == null) goto L22;
        r22.cancel(false);
        return;
    L22:
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean t(I1 r32) {
        if (r32.f11305f != null) goto L9;
        int r02 = this.g.f11663a;
        if (r32.f11304e >= r02) goto L9;
        if (r32.f11306h == true) goto L9;
        return true;
    L9:
        return false;
    }

    public final c5.j0 u() {
        C0092q r02 = ((R0) this.f11258D.f11133a).f11414I;
        Object r12 = r02.f649c;
        monitor-enter(r12);
        c5.j0 r22 = (c5.j0) r02.f650d;     // Catch: Throwable -> L8
        if (r22 == null) goto L10;
        monitor-exit(r12);     // Catch: Throwable -> L8
        return r22;
    L10:
        ((HashSet) r02.f648b).add(this);     // Catch: Throwable -> L8
        monitor-exit(r12);     // Catch: Throwable -> L8
        return null;
    L8:
        th = move-exception;
        throw th;
    }

    public final void v(c5.j0 r9, EnumC1082u r10, c5.Z r11) {
        this.f11275s = new B.O(r9, r10, r11, 23);
        if (this.f11274r.addAndGet(Integer.MIN_VALUE) != Integer.MIN_VALUE) goto L6;
        RunnableC1023a r02 = new RunnableC1023a(this, r9, r10, r11, 2);
        this.f11261c.execute(r02);
        return;
    }

    public final void w(com.google.protobuf.D r32) {
        I1 r02 = this.f11271o;
        if (r02.f11300a == false) goto L6;
        r02.f11305f.f11334a.l(this.f11259a.d(r32));
        return;
    L6:
        q(new D1(this, r32));
    }
}
