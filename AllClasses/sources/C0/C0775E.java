package c0;

import S.C0464d;

/* renamed from: c0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0775E extends AbstractC0782g {

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0782g f9649e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9650f;
    public B5.c g;

    /* renamed from: h, reason: collision with root package name */
    public final long f9651h;

    public C0775E(AbstractC0782g r32, B5.c r42, boolean r52) {
        super(0, k.f9680e);
        this.f9649e = r32;
        this.f9650f = r52;
        if (r32 == null) goto L6;
        B5.c r33 = r32.f();
        if (r33 == null) goto L6;
    L7:
        this.g = m.l(r42, r33, false);
        this.f9651h = C0464d.B();
        return;
    L6:
        r33 = ((C0777b) m.f9695i.get()).f9656e;
        goto L7
    }

    @Override // c0.AbstractC0782g
    public final void c() {
        this.f9671c = true;
        if (this.f9650f == false) goto L8;
        AbstractC0782g r02 = this.f9649e;
        if (r02 == null) goto L9;
        r02.c();
        return;
    L9:
        return;
    }

    @Override // c0.AbstractC0782g
    public final int d() {
        return u().d();
    }

    @Override // c0.AbstractC0782g
    public final k e() {
        return u().e();
    }

    @Override // c0.AbstractC0782g
    public final B5.c f() {
        return this.g;
    }

    @Override // c0.AbstractC0782g
    public final boolean g() {
        return u().g();
    }

    @Override // c0.AbstractC0782g
    public final B5.c i() {
        return null;
    }

    @Override // c0.AbstractC0782g
    public final void k() {
        r.i();
        throw null;
    }

    @Override // c0.AbstractC0782g
    public final void l() {
        r.i();
        throw null;
    }

    @Override // c0.AbstractC0782g
    public final void m() {
        u().m();
    }

    @Override // c0.AbstractC0782g
    public final void n(y r22) {
        u().n(r22);
    }

    @Override // c0.AbstractC0782g
    public final AbstractC0782g t(B5.c r42) {
        B5.c r43 = m.l(r42, this.g, true);
        return m.h(u().t(null), r43, true);
    }

    public final AbstractC0782g u() {
        AbstractC0782g r02 = this.f9649e;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return (AbstractC0782g) m.f9695i.get();
    }
}
