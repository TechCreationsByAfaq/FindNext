package r1;

import j1.C1226c;

/* loaded from: classes.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final u0 f15332a;

    /* renamed from: b, reason: collision with root package name */
    public C1226c[] f15333b;

    public l0() {
        this(new u0());
    }

    public final void a() {
        C1226c[] r02 = this.f15333b;
        if (r02 == null) goto L19;
        C1226c r12 = r02[0];
        C1226c r03 = r02[1];
        u0 r32 = this.f15332a;
        if (r03 != null) goto L7;
        r03 = r32.f15355a.f(2);
    L7:
        if (r12 != null) goto L9;
        r12 = r32.f15355a.f(1);
    L9:
        g(C1226c.a(r12, r03));
        C1226c r04 = this.f15333b[D5.b.D(16)];
        if (r04 == null) goto L12;
        f(r04);
    L12:
        C1226c r05 = this.f15333b[D5.b.D(32)];
        if (r05 == null) goto L15;
        d(r05);
    L15:
        C1226c r06 = this.f15333b[D5.b.D(64)];
        if (r06 == null) goto L20;
        h(r06);
        return;
    L20:
        return;
    }

    public abstract u0 b();

    public void c(int r42, C1226c r52) {
        if (this.f15333b != null) goto L5;
        this.f15333b = new C1226c[9];
    L5:
        int r02 = 1;
    L7:
        if (r02 > 256) goto L13;
        if ((r42 & r02) == 0) goto L12;
        this.f15333b[D5.b.D(r02)] = r52;
    L12:
        r02 = r02 << 1;
        goto L7
    }

    public abstract void e(C1226c r12);

    public abstract void g(C1226c r12);

    public l0(u0 r12) {
        this.f15332a = r12;
    }

    public void d(C1226c r12) {
    }

    public void f(C1226c r12) {
    }

    public void h(C1226c r12) {
    }
}
