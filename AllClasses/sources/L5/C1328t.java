package l5;

import c5.AbstractC0816d;
import c5.C0813a;
import c5.C0814b;
import c5.C0830s;
import c5.J;
import c5.M;
import c5.N;
import c5.j0;
import c5.m0;
import c5.n0;
import c5.o0;
import c5.p0;
import c5.q0;
import e5.e2;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: l5.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1328t extends M {

    /* renamed from: n, reason: collision with root package name */
    public static final C0813a f13242n = null;

    /* renamed from: f, reason: collision with root package name */
    public final C1320l f13243f;
    public final q0 g;

    /* renamed from: h, reason: collision with root package name */
    public final C1313e f13244h;

    /* renamed from: i, reason: collision with root package name */
    public final e2 f13245i;
    public final ScheduledExecutorService j;

    /* renamed from: k, reason: collision with root package name */
    public p0 f13246k;

    /* renamed from: l, reason: collision with root package name */
    public Long f13247l;

    /* renamed from: m, reason: collision with root package name */
    public final AbstractC0816d f13248m;

    static {
        f13242n = new C0813a("addressTrackerKey");
    }

    public C1328t(AbstractC0816d r52) {
        e2 r02 = e2.f11660b;
        AbstractC0816d r12 = r52.i();
        this.f13248m = r12;
        this.f13244h = new C1313e(new C1312d(this, r52));
        this.f13243f = new C1320l();
        q0 r22 = r52.l();
        v0.c.t(r22, "syncContext");
        this.g = r22;
        ScheduledExecutorService r53 = r52.j();
        v0.c.t(r53, "timeService");
        this.j = r53;
        this.f13245i = r02;
        r12.m(1, "OutlierDetection lb created.");
    }

    public static boolean g(List r42) {
        Iterator r43 = r42.iterator();
        int r12 = 0;
    L4:
        if (r43.hasNext() == false) goto L9;
        r12 = r12 + ((C0830s) r43.next()).f10046a.size();
        if (r12 <= 1) goto L4;
        return false;
    L9:
        return true;
    }

    public static ArrayList h(C1320l r6, int r7) {
        ArrayList r02 = new ArrayList();
        Iterator r62 = r6.f13217a.values().iterator();
    L4:
        if (r62.hasNext() == false) goto L8;
        C1319k r12 = (C1319k) r62.next();
        if (r12.c() < r7) goto L4;
        r02.add(r12);
        goto L4
    L8:
        return r02;
    }

    @Override // c5.M
    public final j0 a(J r23) {
        AbstractC0816d r52 = this.f13248m;
        r52.n(1, "Received resolution result: {0}", new Object[]{r23});
        C1323o r22 = (C1323o) r23.f9895c;
        ArrayList r32 = new ArrayList();
        Iterator r6 = r23.f9893a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r32.addAll(((C0830s) r6.next()).f10046a);
        goto L4
    L6:
        C1320l r62 = this.f13243f;
        r62.f13217a.keySet().retainAll(r32);
        Iterator r7 = r62.f13217a.values().iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        ((C1319k) r7.next()).f13211a = r22;
        goto L8
    L10:
        Iterator r33 = r32.iterator();
    L12:
        if (r33.hasNext() == false) goto L16;
        SocketAddress r72 = (SocketAddress) r33.next();
        HashMap r8 = r62.f13217a;
        if (r8.containsKey(r72) == true) goto L12;
        r8.put(r72, new C1319k(r22));
        goto L12
    L16:
        N r34 = r22.g.f11557a;
        C1313e r73 = this.f13244h;
        r73.i(r34);
        if (r22.f13229e == null) goto L19;
    L30:
        Long r35 = this.f13247l;
        Long r42 = r22.f13225a;
        if (r35 != null) goto L33;
        Long r36 = r42;
    L34:
        p0 r10 = this.f13246k;
        if (r10 == null) goto L40;
        r10.c();
        Iterator r63 = r62.f13217a.values().iterator();
    L38:
        if (r63.hasNext() == false) goto L40;
        C1319k r102 = (C1319k) r63.next();
        p0 r11 = r102.f13212b;
        ((AtomicLong) r11.f10032b).set(0);
        ((AtomicLong) r11.f10033c).set(0);
        p0 r103 = r102.f13213c;
        ((AtomicLong) r103.f10032b).set(0);
        ((AtomicLong) r103.f10033c).set(0);
    L40:
        m0 r14 = new m0(this, r22, r52, 8);
        long r17 = r36.longValue();
        long r19 = r42.longValue();
        TimeUnit r21 = TimeUnit.NANOSECONDS;
        q0 r12 = this.g;
        r12.getClass();
        o0 r37 = new o0(r14);
        this.f13246k = new p0(r37, this.j.scheduleWithFixedDelay(new n0(r12, r37, r14, r19), r17, r19, r21));
    L41:
        C0814b r38 = C0814b.f9926b;
        r73.d(new J(r23.f9893a, r23.f9894b, r22.g.f11558b));
        return j0.f9985e;
    L33:
        r36 = Long.valueOf(Math.max(0, r42.longValue() - (this.f13245i.e() - this.f13247l.longValue())));
        goto L34
    L19:
        if (r22.f13230f != null) goto L30;
        p0 r39 = this.f13246k;
        if (r39 == null) goto L41;
        r39.c();
        this.f13247l = null;
        Iterator r310 = r62.f13217a.values().iterator();
    L25:
        if (r310.hasNext() == false) goto L41;
        C1319k r53 = (C1319k) r310.next();
        if (r53.d() == false) goto L29;
        r53.e();
    L29:
        r53.f13215e = 0;
        goto L25
    }

    @Override // c5.M
    public final void c(j0 r22) {
        this.f13244h.c(r22);
    }

    @Override // c5.M
    public final void f() {
        this.f13244h.f();
    }
}
