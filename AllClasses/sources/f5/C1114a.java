package f5;

import e5.AbstractRunnableC1022C;
import m5.AbstractC1379b;
import m5.C1378a;

/* renamed from: f5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1114a extends AbstractRunnableC1022C {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11962c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1116c f11963d;

    public C1114a(C1116c r12, int r22) {
        this.f11962c = r22;
        switch(r22) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f11963d = r12;
        super(r12, 1);
        AbstractC1379b.b();
        return;
    L6:
        this.f11963d = r12;
        super(r12, 1);
        AbstractC1379b.b();
    }

    private final void c() {
        Y5.g r02 = new Y5.g();
        AbstractC1379b.c();
        C1378a r12 = AbstractC1379b.f13436a;     // Catch: Throwable -> L16
        r12.getClass();     // Catch: Throwable -> L16
        Object r22 = this.f11963d.f11966a;     // Catch: Throwable -> L16
        monitor-enter(r22);     // Catch: Throwable -> L16
        Y5.g r32 = this.f11963d.f11967b;     // Catch: Throwable -> L18
        r02.i(r32.d(), r32);     // Catch: Throwable -> L18
        C1116c r33 = this.f11963d;     // Catch: Throwable -> L18
        r33.f11971f = false;     // Catch: Throwable -> L18
        int r42 = r33.f11978r;     // Catch: Throwable -> L18
        monitor-exit(r22);     // Catch: Throwable -> L18
        r33.f11974n.i(r02.f7555b, r02);     // Catch: Throwable -> L16
        Object r03 = this.f11963d.f11966a;     // Catch: Throwable -> L16
        monitor-enter(r03);     // Catch: Throwable -> L16
        this.f11963d.f11978r -= r42;
        monitor-exit(r03);     // Catch: Throwable -> L13
        r12.getClass();
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L23
    L25:
        throw th;
    L23:
        th = move-exception;
        th.addSuppressed(th);
        goto L25
    }

    @Override // e5.AbstractRunnableC1022C
    public final void a() {
        switch(this.f11962c) {
            case 0: goto L22;
            default: goto L4;
        };
    L4:
        Y5.g r02 = new Y5.g();
        AbstractC1379b.c();
        C1378a r12 = AbstractC1379b.f13436a;     // Catch: Throwable -> L12
        r12.getClass();     // Catch: Throwable -> L12
        Object r22 = this.f11963d.f11966a;     // Catch: Throwable -> L12
        monitor-enter(r22);     // Catch: Throwable -> L12
        Y5.g r32 = this.f11963d.f11967b;     // Catch: Throwable -> L14
        r02.i(r32.f7555b, r32);     // Catch: Throwable -> L14
        C1116c r33 = this.f11963d;     // Catch: Throwable -> L14
        r33.f11972l = false;     // Catch: Throwable -> L14
        monitor-exit(r22);     // Catch: Throwable -> L14
        r33.f11974n.i(r02.f7555b, r02);     // Catch: Throwable -> L12
        this.f11963d.f11974n.flush();     // Catch: Throwable -> L12
        r12.getClass();
        return;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L19
    L21:
        throw th;
    L19:
        th = move-exception;
        th.addSuppressed(th);
        goto L21
    L22:
        c();
    }
}
