package V2;

/* renamed from: V2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0548c extends A {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f7102l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f7103m;

    public /* synthetic */ C0548c(Object r12, int r22) {
        this.f7102l = r22;
        this.f7103m = r12;
    }

    @Override // V2.A
    public final void b() {
        switch(this.f7102l) {
            case 0: goto L23;
            default: goto L4;
        };
    L4:
        Object r02 = ((e) this.f7103m).f7111f;
        monitor-enter(r02);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (((e) this.f7103m).f7115l.get() > 0) goto L9;
    L15:
        e r12 = (e) this.f7103m;     // Catch: Throwable -> L13
        if (r12.f7117n == null) goto L18;
        r12.f7107b.b("Unbind from service.", new Object[0]);     // Catch: Throwable -> L13
        e r13 = (e) this.f7103m;     // Catch: Throwable -> L13
        r13.f7106a.unbindService(r13.f7116m);     // Catch: Throwable -> L13
        e r14 = (e) this.f7103m;     // Catch: Throwable -> L13
        r14.g = false;     // Catch: Throwable -> L13
        r14.f7117n = null;     // Catch: Throwable -> L13
        r14.f7116m = null;     // Catch: Throwable -> L13
    L18:
        ((e) this.f7103m).e();     // Catch: Throwable -> L13
        monitor-exit(r02);     // Catch: Throwable -> L13
        return;
    L9:
        if (((e) this.f7103m).f7115l.decrementAndGet() <= 0) goto L15;
        ((e) this.f7103m).f7107b.b("Leaving the connection open for other ongoing calls.", new Object[0]);     // Catch: Throwable -> L13
        monitor-exit(r02);     // Catch: Throwable -> L13
        return;
    L23:
        e r03 = ((ServiceConnectionC0549d) this.f7103m).f7104a;
        r03.f7107b.b("unlinkToDeath", new Object[0]);
        r03.f7117n.asBinder().unlinkToDeath(r03.f7114k, 0);
        r03.f7117n = null;
        r03.g = false;
    }
}
