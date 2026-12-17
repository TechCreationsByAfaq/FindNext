package l0;

/* loaded from: classes.dex */
public final class O implements Y0.b {

    /* renamed from: a, reason: collision with root package name */
    public int f13001a;

    /* renamed from: b, reason: collision with root package name */
    public float f13002b;

    /* renamed from: c, reason: collision with root package name */
    public float f13003c;

    /* renamed from: d, reason: collision with root package name */
    public float f13004d;

    /* renamed from: e, reason: collision with root package name */
    public float f13005e;

    /* renamed from: f, reason: collision with root package name */
    public long f13006f;

    /* renamed from: l, reason: collision with root package name */
    public long f13007l;

    /* renamed from: m, reason: collision with root package name */
    public float f13008m;

    /* renamed from: n, reason: collision with root package name */
    public long f13009n;

    /* renamed from: o, reason: collision with root package name */
    public S f13010o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13011p;

    /* renamed from: q, reason: collision with root package name */
    public long f13012q;

    /* renamed from: r, reason: collision with root package name */
    public Y0.b f13013r;

    /* renamed from: s, reason: collision with root package name */
    public Y0.k f13014s;

    /* renamed from: t, reason: collision with root package name */
    public K f13015t;

    @Override // Y0.b
    public final /* synthetic */ int G(float r12) {
        return S0.r.c(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ long O(long r12) {
        return S0.r.h(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ float Q(long r12) {
        return S0.r.g(r12, this);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return S0.r.i(f0(r32), this);
    }

    public final void a(float r22) {
        if (this.f13004d == r22) goto L7;
        this.f13001a |= 4;
        this.f13004d = r22;
        return;
    }

    @Override // Y0.b
    public final float b() {
        return this.f13013r.b();
    }

    public final void c(long r32) {
        if (C1292u.c(this.f13006f, r32) == true) goto L6;
        this.f13001a |= 64;
        this.f13006f = r32;
        return;
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return r22 / b();
    }

    public final void d(float r22) {
        if (this.f13002b == r22) goto L7;
        this.f13001a |= 1;
        this.f13002b = r22;
        return;
    }

    public final void f(float r22) {
        if (this.f13003c == r22) goto L7;
        this.f13001a |= 2;
        this.f13003c = r22;
        return;
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / b();
    }

    public final void g(float r22) {
        if (this.f13005e == r22) goto L7;
        this.f13001a |= 32;
        this.f13005e = r22;
        return;
    }

    public final void h(S r22) {
        if (kotlin.jvm.internal.l.c(this.f13010o, r22) == true) goto L6;
        this.f13001a |= 8192;
        this.f13010o = r22;
        return;
    }

    public final void j(long r32) {
        if (C1292u.c(this.f13007l, r32) == true) goto L6;
        this.f13001a |= 128;
        this.f13007l = r32;
        return;
    }

    public final void k(long r42) {
        long r02 = this.f13009n;
        int r22 = W.f13036c;
        if (r02 == r42) goto L7;
        this.f13001a |= 4096;
        this.f13009n = r42;
        return;
    }

    @Override // Y0.b
    public final float n() {
        return this.f13013r.n();
    }

    @Override // Y0.b
    public final /* synthetic */ long s(long r12) {
        return S0.r.f(r12, this);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return b() * r22;
    }

    @Override // Y0.b
    public final /* synthetic */ float z(long r12) {
        return S0.r.e(r12, this);
    }
}
