package e5;

import c5.AbstractC0834w;

/* loaded from: classes.dex */
public final class K0 extends AbstractC0834w {

    /* renamed from: a, reason: collision with root package name */
    public final J0 f11325a;

    /* renamed from: b, reason: collision with root package name */
    public final Q1 f11326b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R0 f11327c;

    public K0(R0 r12, J0 r22, Q1 r32) {
        this.f11327c = r12;
        this.f11325a = r22;
        v0.c.t(r32, "resolver");
        this.f11326b = r32;
    }

    @Override // c5.AbstractC0834w
    public final void h(c5.j0 r42) {
        v0.c.p("the error status must not be OK", !r42.e());
        this.f11327c.f11445p.execute(new D(16, this, r42));
    }

    @Override // c5.AbstractC0834w
    public final void l(c5.d0 r42) {
        this.f11327c.f11445p.execute(new D(17, this, r42));
    }
}
