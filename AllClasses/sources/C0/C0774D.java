package c0;

import S.C0464d;
import r.C1585C;

/* renamed from: c0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0774D extends C0778c {

    /* renamed from: o, reason: collision with root package name */
    public final C0778c f9643o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f9644p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f9645q;

    /* renamed from: r, reason: collision with root package name */
    public B5.c f9646r;

    /* renamed from: s, reason: collision with root package name */
    public B5.c f9647s;

    /* renamed from: t, reason: collision with root package name */
    public final long f9648t;

    public C0774D(C0778c r32, B5.c r42, B5.c r52, boolean r6, boolean r7) {
        k r02 = k.f9680e;
        if (r32 == null) goto L6;
        B5.c r12 = r32.x();
        if (r12 == null) goto L6;
    L7:
        B5.c r43 = m.l(r42, r12, r6);
        if (r32 == null) goto L11;
        B5.c r13 = r32.i();
        if (r13 == null) goto L11;
    L12:
        super(0, r02, r43, m.b(r52, r13));
        this.f9643o = r32;
        this.f9644p = r6;
        this.f9645q = r7;
        this.f9646r = this.f9656e;
        this.f9647s = this.f9657f;
        this.f9648t = C0464d.B();
        return;
    L11:
        r13 = ((C0777b) m.f9695i.get()).f9657f;
    L6:
        r12 = ((C0777b) m.f9695i.get()).f9656e;
        goto L7
    }

    @Override // c0.C0778c
    public final void B(C1585C r12) {
        r.i();
        throw null;
    }

    @Override // c0.C0778c
    public final C0778c C(B5.c r9, B5.c r10) {
        B5.c r42 = m.l(r9, this.f9646r, true);
        B5.c r52 = m.b(r10, this.f9647s);
        if (this.f9644p == true) goto L6;
        return new C0774D(D().C(null, r52), r42, r52, false, true);
    L6:
        return D().C(r42, r52);
    }

    public final C0778c D() {
        C0778c r02 = this.f9643o;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return (C0778c) m.f9695i.get();
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final void c() {
        this.f9671c = true;
        if (this.f9645q == false) goto L8;
        C0778c r02 = this.f9643o;
        if (r02 == null) goto L9;
        r02.c();
        return;
    L9:
        return;
    }

    @Override // c0.AbstractC0782g
    public final int d() {
        return D().d();
    }

    @Override // c0.AbstractC0782g
    public final k e() {
        return D().e();
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final B5.c f() {
        return this.f9646r;
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final boolean g() {
        return D().g();
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final int h() {
        return D().h();
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final B5.c i() {
        return this.f9647s;
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final void k() {
        r.i();
        throw null;
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final void l() {
        r.i();
        throw null;
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final void m() {
        D().m();
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final void n(y r22) {
        D().n(r22);
    }

    @Override // c0.AbstractC0782g
    public final void q(int r12) {
        r.i();
        throw null;
    }

    @Override // c0.AbstractC0782g
    public final void r(k r12) {
        r.i();
        throw null;
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final void s(int r22) {
        D().s(r22);
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final AbstractC0782g t(B5.c r42) {
        B5.c r43 = m.l(r42, this.f9646r, true);
        if (this.f9644p == true) goto L6;
        return m.h(D().t(null), r43, true);
    L6:
        return D().t(r43);
    }

    @Override // c0.C0778c
    public final r v() {
        return D().v();
    }

    @Override // c0.C0778c
    public final C1585C w() {
        return D().w();
    }

    @Override // c0.C0778c
    public final B5.c x() {
        return this.f9646r;
    }
}
