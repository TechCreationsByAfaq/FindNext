package c0;

import B.C0045n;
import S.T;

/* renamed from: c0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0777b extends C0778c {
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public C0777b(int r6, k r7) {
        Object r02 = m.f9689b;
        monitor-enter(r02);
        ?? r12 = m.f9694h;     // Catch: Throwable -> L12
        kotlin.jvm.internal.l.g(r12, "<this>");     // Catch: Throwable -> L12
        if (r12.size() != 1) goto L7;
        Object r22 = r12.get(0);     // Catch: Throwable -> L12
    L8:
        B5.c r23 = (B5.c) r22;     // Catch: Throwable -> L12
        if (r23 != null) goto L14;
        r23 = new C0045n(r12, 27);     // Catch: Throwable -> L12
    L14:
        monitor-exit(r02);
        super(r6, r7, null, r23);
        return;
    L7:
        r22 = null;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // c0.C0778c
    public final C0778c C(B5.c r32, B5.c r42) {
        return (C0778c) ((AbstractC0782g) m.f(new T(new C0776a(r32, r42, 0), 1)));
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final void c() {
        Object r02 = m.f9689b;
        monitor-enter(r02);
        int r12 = this.f9672d;     // Catch: Throwable -> L9
        if (r12 < 0) goto L7;
        m.v(r12);     // Catch: Throwable -> L9
        this.f9672d = -1;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r02);
        return;
    L9:
        th = move-exception;
        throw th;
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
        m.a();
    }

    @Override // c0.C0778c, c0.AbstractC0782g
    public final AbstractC0782g t(B5.c r32) {
        return (AbstractC0782g) m.f(new T(new C0045n(r32, 28), 1));
    }

    @Override // c0.C0778c
    public final r v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
