package e5;

import B3.C0077b;
import B3.C0092q;
import B3.RunnableC0078c;
import c5.AbstractC0816d;
import c5.C0807A;
import c5.C0810D;
import c5.C0814b;
import c5.C0824l;
import c5.C0830s;
import c5.C0835x;
import c5.EnumC0823k;
import c5.InterfaceC0809C;
import d4.AbstractC0984a;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: e5.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1077s0 implements InterfaceC0809C {

    /* renamed from: a, reason: collision with root package name */
    public final C0810D f11789a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11790b;

    /* renamed from: c, reason: collision with root package name */
    public final e2 f11791c;

    /* renamed from: d, reason: collision with root package name */
    public final g2 f11792d;

    /* renamed from: e, reason: collision with root package name */
    public final C1053k f11793e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f11794f;
    public final C0807A g;

    /* renamed from: h, reason: collision with root package name */
    public final C0092q f11795h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC0816d f11796i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public final c5.q0 f11797k;

    /* renamed from: l, reason: collision with root package name */
    public final C1069p0 f11798l;

    /* renamed from: m, reason: collision with root package name */
    public volatile List f11799m;

    /* renamed from: n, reason: collision with root package name */
    public V f11800n;

    /* renamed from: o, reason: collision with root package name */
    public final X2.f f11801o;

    /* renamed from: p, reason: collision with root package name */
    public c5.p0 f11802p;

    /* renamed from: q, reason: collision with root package name */
    public c5.p0 f11803q;

    /* renamed from: r, reason: collision with root package name */
    public Z0 f11804r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f11805s;

    /* renamed from: t, reason: collision with root package name */
    public final C1051j0 f11806t;

    /* renamed from: u, reason: collision with root package name */
    public C1066o0 f11807u;

    /* renamed from: v, reason: collision with root package name */
    public volatile C1066o0 f11808v;

    /* renamed from: w, reason: collision with root package name */
    public volatile C0824l f11809w;

    /* renamed from: x, reason: collision with root package name */
    public c5.j0 f11810x;

    public C1077s0(List r8, String r9, e2 r10, C1053k r11, ScheduledExecutorService r12, e2 r13, c5.q0 r14, g2 r15, C0807A r16, C0092q r17, C1062n r18, C0810D r19, AbstractC0816d r20, ArrayList r21) {
        this.f11805s = new ArrayList();
        this.f11806t = new C1051j0(this, 0);
        this.f11809w = C0824l.a(EnumC0823k.f10001d);
        v0.c.t(r8, "addressGroups");
        v0.c.p("addressGroups is empty", !r8.isEmpty());
        Iterator r42 = r8.iterator();
    L4:
        if (r42.hasNext() == false) goto L6;
        v0.c.t(r42.next(), "addressGroups contains null entry");
        goto L4
    L6:
        List r110 = Collections.unmodifiableList(new ArrayList(r8));
        this.f11799m = r110;
        C1069p0 r43 = new C1069p0();
        r43.f11753a = r110;
        this.f11798l = r43;
        this.f11790b = r9;
        this.f11791c = r10;
        this.f11793e = r11;
        this.f11794f = r12;
        r13.getClass();
        this.f11801o = new X2.f(0);
        this.f11797k = r14;
        this.f11792d = r15;
        this.g = r16;
        this.f11795h = r17;
        v0.c.t(r18, "channelTracer");
        v0.c.t(r19, "logId");
        this.f11789a = r19;
        v0.c.t(r20, "channelLogger");
        this.f11796i = r20;
        this.j = r21;
    }

    public static void g(C1077s0 r12, EnumC0823k r22) {
        r12.f11797k.d();
        r12.i(C0824l.a(r22));
    }

    public static void h(C1077s0 r21) {
        c5.q0 r32 = r21.f11797k;
        r32.d();
        if (r21.f11802p != null) goto L5;
        boolean r42 = true;
    L6:
        v0.c.z("Should have no reconnectTask scheduled", r42);
        C1069p0 r43 = r21.f11798l;
        if (r43.f11754b == 0) goto L9;
    L11:
        SocketAddress r52 = (SocketAddress) ((C0830s) r43.f11753a.get(r43.f11754b)).f10046a.get(r43.f11755c);
        if ((r52 instanceof C0835x) == false) goto L14;
        C0835x r53 = (C0835x) r52;
        SocketAddress r6 = r53.f10054b;
    L15:
        C0814b r44 = ((C0830s) r43.f11753a.get(r43.f11754b)).f10047b;
        String r7 = (String) r44.f9927a.get(C0830s.f10045d);
        C1091x r8 = new C1091x();
        r8.f11833a = "unknown-authority";
        r8.f11834b = C0814b.f9926b;
        if (r7 != null) goto L19;
        r7 = r21.f11790b;
    L19:
        v0.c.t(r7, "authority");
        r8.f11833a = r7;
        r8.f11834b = r44;
        r8.f11835c = r53;
        C1074r0 r45 = new C1074r0();
        r45.f11766d = r21.f11789a;
        C1053k r72 = r21.f11793e;
        f5.g r15 = r72.f11713a;
        if (r15.f12003s == true) goto L30;
        C1035e r11 = r15.f11999o;
        long r13 = r11.f11655b.get();
        f5.n r112 = new f5.n(r15, (InetSocketAddress) r6, r8.f11833a, r8.f11834b, r8.f11835c, new RunnableC0078c(new C0077b(r13, r11), 21));
        if (r15.f11998n == false) goto L24;
        r112.f12053G = true;
        r112.f12054H = r13;
        r112.f12055I = r15.f12000p;
    L24:
        C1066o0 r54 = new C1066o0(new C1050j(r72, r112, r8.f11833a), r21.f11795h);
        r45.f11766d = r54.b();
        InterfaceC0809C r12 = (InterfaceC0809C) r21.g.f9874c.put(Long.valueOf(r54.b().f9879c), r54);
        r21.f11807u = r54;
        r21.f11805s.add(r54);
        Runnable r14 = r54.d(new K.K(r21, r54));
        if (r14 == null) goto L27;
        r32.b(r14);
    L27:
        r21.f11796i.n(2, "Started transport {0}", new Object[]{r45.f11766d});
        return;
    L30:
        throw new IllegalStateException("The transport factory is closed.");
    L14:
        r6 = r52;
        r53 = null;
        goto L15
    L9:
        if (r43.f11755c != 0) goto L11;
        X2.f r55 = r21.f11801o;
        r55.f7297b = false;
        r55.b();
        goto L11
    L5:
        r42 = false;
        goto L6
    }

    public static String j(c5.j0 r32) {
        StringBuilder r02 = new StringBuilder();
        r02.append(r32.f9995a);
        String r12 = r32.f9996b;
        if (r12 == null) goto L5;
        r02.append("(");
        r02.append(r12);
        r02.append(")");
    L5:
        Throwable r33 = r32.f9997c;
        if (r33 == null) goto L9;
        r02.append("[");
        r02.append(r33);
        r02.append("]");
    L9:
        return r02.toString();
    }

    @Override // c5.InterfaceC0809C
    public final C0810D b() {
        return this.f11789a;
    }

    public final void i(C0824l r42) {
        this.f11797k.d();
        if (this.f11809w.f10006a != r42.f10006a) goto L5;
        return;
    L5:
        if (this.f11809w.f10006a == EnumC0823k.f10002e) goto L7;
        boolean r02 = true;
    L8:
        v0.c.z("Cannot transition out of SHUTDOWN to " + r42, r02);
        this.f11809w = r42;
        ((c5.L) this.f11792d.f11680b).a(r42);
        return;
    L7:
        r02 = false;
        goto L8
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.b("logId", this.f11789a.f9879c);
        r02.a(this.f11799m, "addressGroups");
        return r02.toString();
    }
}
