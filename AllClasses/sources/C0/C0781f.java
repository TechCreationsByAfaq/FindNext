package c0;

import B.O;

/* renamed from: c0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0781f extends AbstractC0782g {

    /* renamed from: e, reason: collision with root package name */
    public final B5.c f9667e;

    /* renamed from: f, reason: collision with root package name */
    public int f9668f;

    public C0781f(int r12, k r22, B5.c r32) {
        super(r12, r22);
        this.f9667e = r32;
        this.f9668f = 1;
    }

    @Override // c0.AbstractC0782g
    public final void c() {
        if (this.f9671c == true) goto L14;
        l();
        this.f9671c = true;
        Object r02 = m.f9689b;
        monitor-enter(r02);
        int r12 = this.f9672d;     // Catch: Throwable -> L11
        if (r12 < 0) goto L9;
        m.v(r12);     // Catch: Throwable -> L11
        this.f9672d = -1;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r02);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // c0.AbstractC0782g
    public final B5.c f() {
        return this.f9667e;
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
        this.f9668f++;
    }

    @Override // c0.AbstractC0782g
    public final void l() {
        int r02 = this.f9668f - 1;
        this.f9668f = r02;
        if (r02 != 0) goto L6;
        a();
        return;
    }

    @Override // c0.AbstractC0782g
    public final void n(y r22) {
        O r23 = m.f9688a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // c0.AbstractC0782g
    public final AbstractC0782g t(B5.c r6) {
        m.d(this);
        return new C0780e(this.f9670b, this.f9669a, m.l(r6, this.f9667e, true), this);
    }

    @Override // c0.AbstractC0782g
    public final void m() {
    }
}
