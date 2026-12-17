package l5;

import c5.EnumC0823k;
import c5.J;
import c5.K;
import c5.M;
import c5.N;
import c5.j0;
import d4.AbstractC0984a;
import e5.C1038f;

/* renamed from: l5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1313e extends M {

    /* renamed from: o, reason: collision with root package name */
    public static final C1038f f13188o = null;

    /* renamed from: f, reason: collision with root package name */
    public final C1311c f13189f;
    public final AbstractC1309a g;

    /* renamed from: h, reason: collision with root package name */
    public N f13190h;

    /* renamed from: i, reason: collision with root package name */
    public M f13191i;
    public N j;

    /* renamed from: k, reason: collision with root package name */
    public M f13192k;

    /* renamed from: l, reason: collision with root package name */
    public EnumC0823k f13193l;

    /* renamed from: m, reason: collision with root package name */
    public K f13194m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f13195n;

    static {
        f13188o = new C1038f(1);
    }

    public C1313e(AbstractC1309a r22) {
        C1311c r02 = new C1311c(this);
        this.f13189f = r02;
        this.f13191i = r02;
        this.f13192k = r02;
        this.g = r22;
    }

    @Override // c5.M
    public final boolean b() {
        return g().b();
    }

    @Override // c5.M
    public final void c(j0 r22) {
        g().c(r22);
    }

    @Override // c5.M
    public final void d(J r22) {
        g().d(r22);
    }

    @Override // c5.M
    public final void e() {
        g().e();
    }

    @Override // c5.M
    public final void f() {
        this.f13192k.f();
        this.f13191i.f();
    }

    public final M g() {
        M r02 = this.f13192k;
        if (r02 == this.f13189f) goto L5;
        return r02;
    L5:
        return this.f13191i;
    }

    public final void h() {
        EnumC0823k r02 = this.f13193l;
        K r12 = this.f13194m;
        this.g.t(r02, r12);
        this.f13191i.f();
        this.f13191i = this.f13192k;
        this.f13190h = this.j;
        this.f13192k = this.f13189f;
        this.j = null;
    }

    public final void i(N r32) {
        v0.c.t(r32, "newBalancerFactory");
        if (r32.equals(this.j) == false) goto L5;
        return;
    L5:
        this.f13192k.f();
        this.f13192k = this.f13189f;
        this.j = null;
        this.f13193l = EnumC0823k.f9998a;
        this.f13194m = f13188o;
        if (r32.equals(this.f13190h) == false) goto L8;
        return;
    L8:
        C1312d r02 = new C1312d(this);
        M r12 = r32.b(r02);
        r02.f13186e = r12;
        this.f13192k = r12;
        this.j = r32;
        if (this.f13195n == true) goto L12;
        h();
        return;
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(g(), "delegate");
        return r02.toString();
    }
}
