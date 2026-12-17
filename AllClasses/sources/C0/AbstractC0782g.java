package c0;

import B.O;

/* renamed from: c0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0782g {

    /* renamed from: a, reason: collision with root package name */
    public k f9669a;

    /* renamed from: b, reason: collision with root package name */
    public int f9670b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9671c;

    /* renamed from: d, reason: collision with root package name */
    public int f9672d;

    public AbstractC0782g(int r7, k r8) {
        this.f9669a = r8;
        this.f9670b = r7;
        if (r7 == 0) goto L22;
        k r82 = e();
        O r02 = m.f9688a;
        int[] r03 = r82.f9684d;
        if (r03 == null) goto L7;
        r7 = r03[0];
    L14:
        Object r83 = m.f9689b;
        monitor-enter(r83);
        int r72 = m.f9692e.a(r7);     // Catch: Throwable -> L19
        monitor-exit(r83);
    L23:
        this.f9672d = r72;
        return;
    L19:
        th = move-exception;
        throw th;
    L7:
        long r04 = r82.f9682b;
        int r52 = r82.f9683c;
        if (r04 == 0) goto L11;
        int r73 = Long.numberOfTrailingZeros(r04);
    L10:
        r7 = r73 + r52;
        goto L14
    L11:
        long r05 = r82.f9681a;
        if (r05 == 0) goto L14;
        r52 = r52 + 64;
        r73 = Long.numberOfTrailingZeros(r05);
        goto L10
    L22:
        r72 = -1;
        goto L23
    }

    public static void p(AbstractC0782g r12) {
        m.f9688a.J(r12);
    }

    public final void a() {
        Object r02 = m.f9689b;
        monitor-enter(r02);
        b();     // Catch: Throwable -> L7
        o();     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void b() {
        m.f9690c = m.f9690c.e(d());
    }

    public abstract void c();

    public int d() {
        return this.f9670b;
    }

    public k e() {
        return this.f9669a;
    }

    public abstract B5.c f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract B5.c i();

    public final AbstractC0782g j() {
        O r02 = m.f9688a;
        AbstractC0782g r12 = (AbstractC0782g) r02.get();
        r02.J(this);
        return r12;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(y r12);

    public void o() {
        int r02 = this.f9672d;
        if (r02 < 0) goto L6;
        m.v(r02);
        this.f9672d = -1;
        return;
    }

    public void q(int r12) {
        this.f9670b = r12;
    }

    public void r(k r12) {
        this.f9669a = r12;
    }

    public void s(int r22) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract AbstractC0782g t(B5.c r12);
}
