package c0;

import B.O;

/* renamed from: c0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0780e extends AbstractC0782g {

    /* renamed from: e, reason: collision with root package name */
    public final B5.c f9665e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0782g f9666f;

    public C0780e(int r12, k r22, B5.c r32, AbstractC0782g r42) {
        super(r12, r22);
        this.f9665e = r32;
        this.f9666f = r42;
        r42.k();
    }

    @Override // c0.AbstractC0782g
    public final void c() {
        if (this.f9671c == true) goto L17;
        int r02 = this.f9670b;
        AbstractC0782g r12 = this.f9666f;
        if (r02 == r12.d()) goto L7;
        a();
    L7:
        r12.l();
        this.f9671c = true;
        Object r03 = m.f9689b;
        monitor-enter(r03);
        int r13 = this.f9672d;     // Catch: Throwable -> L14
        if (r13 < 0) goto L12;
        m.v(r13);     // Catch: Throwable -> L14
        this.f9672d = -1;     // Catch: Throwable -> L14
    L12:
        monitor-exit(r03);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // c0.AbstractC0782g
    public final B5.c f() {
        return this.f9665e;
    }

    @Override // c0.AbstractC0782g
    public final boolean g() {
        return true;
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
    public final void n(y r22) {
        O r23 = m.f9688a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // c0.AbstractC0782g
    public final AbstractC0782g t(B5.c r6) {
        return new C0780e(this.f9670b, this.f9669a, m.l(r6, this.f9665e, true), this.f9666f);
    }

    @Override // c0.AbstractC0782g
    public final void m() {
    }
}
