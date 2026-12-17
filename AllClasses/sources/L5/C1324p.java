package l5;

import S.N;
import c5.AbstractC0819g;
import c5.C0814b;
import c5.Z;
import c5.j0;
import d4.AbstractC0984a;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: l5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1324p extends AbstractC0819g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0819g f13231b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1326r f13232c;

    public C1324p(C1326r r12, AbstractC0819g r22) {
        this.f13232c = r12;
        this.f13231b = r22;
    }

    @Override // c5.AbstractC0819g
    public final void a() {
        this.f13231b.a();
    }

    @Override // c5.AbstractC0819g
    public final void b() {
        this.f13231b.b();
    }

    @Override // c5.AbstractC0819g
    public final void c(int r22) {
        this.f13231b.c(r22);
    }

    @Override // c5.AbstractC0819g
    public final void d(int r22, long r32) {
        this.f13231b.d(r22, r32);
    }

    @Override // c5.AbstractC0819g
    public final void e(Z r22) {
        this.f13231b.e(r22);
    }

    @Override // c5.AbstractC0819g
    public final void f(long r22) {
        this.f13231b.f(r22);
    }

    @Override // c5.AbstractC0819g
    public final void g(long r22) {
        this.f13231b.g(r22);
    }

    @Override // c5.AbstractC0819g
    public final void h() {
        this.f13231b.h();
    }

    @Override // c5.AbstractC0819g
    public final void i(int r22) {
        this.f13231b.i(r22);
    }

    @Override // c5.AbstractC0819g
    public final void j(int r7, long r8, long r10) {
        this.f13231b.j(r7, r8, r10);
    }

    @Override // c5.AbstractC0819g
    public final void k(long r22) {
        this.f13231b.k(r22);
    }

    @Override // c5.AbstractC0819g
    public final void l(long r22) {
        this.f13231b.l(r22);
    }

    @Override // c5.AbstractC0819g
    public final void m(j0 r52) {
        C1319k r02 = this.f13232c.f13234a;
        boolean r12 = r52.e();
        C1323o r22 = r02.f13211a;
        if (r22.f13229e == null) goto L5;
    L7:
        if (r12 == false) goto L9;
        ((AtomicLong) r02.f13212b.f10032b).getAndIncrement();
    L10:
        this.f13231b.m(r52);
        return;
    L9:
        ((AtomicLong) r02.f13212b.f10033c).getAndIncrement();
        goto L10
    L5:
        if (r22.f13230f != null) goto L7;
        goto L7
    }

    @Override // c5.AbstractC0819g
    public final void n(C0814b r22, Z r32) {
        this.f13231b.n(r22, r32);
    }

    public final String toString() {
        N r02 = AbstractC0984a.W(this);
        r02.a(this.f13231b, "delegate");
        return r02.toString();
    }
}
