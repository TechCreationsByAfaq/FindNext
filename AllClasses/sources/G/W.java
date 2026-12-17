package G;

import B0.InterfaceC0066p;
import E0.InterfaceC0183e1;
import M0.AbstractC0328g;
import M0.C0327f;
import S.C0464d;
import S.C0467e0;
import S.C0481l0;
import S0.C0513j;
import l0.C1292u;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public e0 f2381a;

    /* renamed from: b, reason: collision with root package name */
    public final C0481l0 f2382b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0183e1 f2383c;

    /* renamed from: d, reason: collision with root package name */
    public final I.v f2384d;

    /* renamed from: e, reason: collision with root package name */
    public S0.I f2385e;

    /* renamed from: f, reason: collision with root package name */
    public final C0467e0 f2386f;
    public final C0467e0 g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC0066p f2387h;

    /* renamed from: i, reason: collision with root package name */
    public final C0467e0 f2388i;
    public C0327f j;

    /* renamed from: k, reason: collision with root package name */
    public final C0467e0 f2389k;

    /* renamed from: l, reason: collision with root package name */
    public final C0467e0 f2390l;

    /* renamed from: m, reason: collision with root package name */
    public final C0467e0 f2391m;

    /* renamed from: n, reason: collision with root package name */
    public final C0467e0 f2392n;

    /* renamed from: o, reason: collision with root package name */
    public final C0467e0 f2393o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2394p;

    /* renamed from: q, reason: collision with root package name */
    public final C0467e0 f2395q;

    /* renamed from: r, reason: collision with root package name */
    public final B.O f2396r;

    /* renamed from: s, reason: collision with root package name */
    public B5.c f2397s;

    /* renamed from: t, reason: collision with root package name */
    public final C0248u f2398t;

    /* renamed from: u, reason: collision with root package name */
    public final C0248u f2399u;

    /* renamed from: v, reason: collision with root package name */
    public final O5.K f2400v;

    /* renamed from: w, reason: collision with root package name */
    public long f2401w;

    /* renamed from: x, reason: collision with root package name */
    public final C0467e0 f2402x;

    /* renamed from: y, reason: collision with root package name */
    public final C0467e0 f2403y;

    public W(e0 r8, C0481l0 r9, InterfaceC0183e1 r10) {
        this.f2381a = r8;
        this.f2382b = r9;
        this.f2383c = r10;
        I.v r82 = new I.v(25, false);
        C0327f r02 = AbstractC0328g.f3743a;
        long r12 = M0.I.f3712b;
        S0.B r92 = new S0.B(r02, r12, null);
        r82.f2902b = r92;
        r82.f2903c = new C0513j(r02, r92.f6626b);
        this.f2384d = r82;
        Boolean r83 = Boolean.FALSE;
        S.Q r93 = S.Q.f6396f;
        this.f2386f = C0464d.M(r83, r93);
        this.g = C0464d.M(new Y0.e(0), r93);
        this.f2388i = C0464d.M(null, r93);
        this.f2389k = C0464d.M(M.f2360a, r93);
        this.f2390l = C0464d.M(r83, r93);
        this.f2391m = C0464d.M(r83, r93);
        this.f2392n = C0464d.M(r83, r93);
        this.f2393o = C0464d.M(r83, r93);
        this.f2394p = true;
        this.f2395q = C0464d.M(Boolean.TRUE, r93);
        this.f2396r = new B.O(r10);
        this.f2397s = C0236h.f2476e;
        this.f2398t = new C0248u(this, 5);
        this.f2399u = new C0248u(this, 4);
        this.f2400v = l0.M.g();
        this.f2401w = C1292u.g;
        this.f2402x = C0464d.M(new M0.I(r12), r93);
        this.f2403y = C0464d.M(new M0.I(r12), r93);
    }

    public final M a() {
        return (M) this.f2389k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f2386f.getValue()).booleanValue();
    }

    public final InterfaceC0066p c() {
        InterfaceC0066p r02 = this.f2387h;
        if (r02 == null) goto L8;
        if (r02.E() == false) goto L8;
        return r02;
    L8:
        return null;
    }

    public final y0 d() {
        return (y0) this.f2388i.getValue();
    }

    public final void e(long r22) {
        M0.I r02 = new M0.I(r22);
        this.f2403y.setValue(r02);
    }

    public final void f(long r22) {
        M0.I r02 = new M0.I(r22);
        this.f2402x.setValue(r02);
    }
}
