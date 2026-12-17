package k3;

import B3.D;

/* loaded from: classes.dex */
public final class p implements E3.b {

    /* renamed from: c, reason: collision with root package name */
    public static final o f12952c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final M3.h f12953d = null;

    /* renamed from: a, reason: collision with root package name */
    public E3.a f12954a;

    /* renamed from: b, reason: collision with root package name */
    public volatile E3.b f12955b;

    static {
        f12952c = new o(0);
        f12953d = new M3.h(2);
    }

    public p(o r12, E3.b r22) {
        this.f12954a = r12;
        this.f12955b = r22;
    }

    public final void a(E3.a r52) {
        E3.b r02 = this.f12955b;
        M3.h r12 = f12953d;
        if (r02 == r12) goto L6;
        r52.a(r02);
        return;
    L6:
        monitor-enter(this);
        E3.b r03 = this.f12955b;     // Catch: Throwable -> L15
        if (r03 == r12) goto L10;
        E3.b r13 = r03;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r13 == null) goto L20;
        r52.a(r03);
        return;
    L20:
        return;
    L10:
        int r32 = 7;
        this.f12954a = new D(r32, this.f12954a, r52);     // Catch: Throwable -> L15
        r13 = null;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // E3.b
    public final Object get() {
        return this.f12955b.get();
    }
}
