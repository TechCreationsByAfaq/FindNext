package e5;

import c5.AbstractC0819g;
import c5.C0820h;
import c5.C0829q;
import c5.InterfaceC0821i;

/* renamed from: e5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1026b {

    /* renamed from: a, reason: collision with root package name */
    public C1028b1 f11575a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11576b;

    /* renamed from: c, reason: collision with root package name */
    public final g2 f11577c;

    /* renamed from: d, reason: collision with root package name */
    public final C1028b1 f11578d;

    /* renamed from: e, reason: collision with root package name */
    public int f11579e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11580f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final c2 f11581h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f11582i;
    public InterfaceC1085v j;

    /* renamed from: k, reason: collision with root package name */
    public c5.r f11583k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11584l;

    /* renamed from: m, reason: collision with root package name */
    public RunnableC1023a f11585m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f11586n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11587o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11588p;

    public AbstractC1026b(int r22, c2 r32, g2 r42) {
        this.f11576b = new Object();
        v0.c.t(r42, "transportTracer");
        this.f11577c = r42;
        C1028b1 r02 = new C1028b1(this, r22, r32, r42);
        this.f11578d = r02;
        this.f11575a = r02;
        this.f11583k = c5.r.f10040d;
        this.f11584l = false;
        this.f11581h = r32;
    }

    public abstract void a(int r12);

    public final void b(c5.j0 r52, EnumC1082u r6, c5.Z r7) {
        if (this.f11582i == true) goto L15;
        this.f11582i = true;
        c2 r12 = this.f11581h;
        int r32 = 0;
        if (r12.f11626b.compareAndSet(false, true) == false) goto L10;
        AbstractC0819g[] r02 = r12.f11625a;
        int r13 = r02.length;
    L7:
        if (r32 >= r13) goto L10;
        r02[r32].m(r52);
        r32 = r32 + 1;
    L10:
        if (this.f11577c == null) goto L12;
        r52.e();
    L12:
        this.j.e(r52, r6, r7);
        return;
    }

    public abstract void c(boolean r12);

    public final void d(c5.Z r52) {
        v0.c.z("Received headers on closed stream", !this.f11587o);
        AbstractC0819g[] r02 = this.f11581h.f11625a;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02[r22].b();
        r22 = r22 + 1;
        goto L3
    L5:
        String r03 = (String) r52.c(AbstractC1033d0.f11632f);
        C0820h r04 = C0820h.f9959b;
        String r13 = (String) r52.c(AbstractC1033d0.f11630d);
        if (r13 == null) goto L16;
        C0829q r23 = (C0829q) this.f11583k.f10041a.get(r13);
        if (r23 == null) goto L10;
        InterfaceC0821i r24 = r23.f10034a;
    L11:
        if (r24 != null) goto L14;
        ((f5.j) this).n(new c5.l0(c5.j0.f9991m.g("Can't find decompressor for ".concat(r13))));
        return;
    L14:
        if (r24 == r04) goto L16;
        C1028b1 r05 = this.f11575a;
        r05.getClass();
        v0.c.z("Already set full stream decompressor", true);
        r05.f11593e = r24;
        goto L16
    L10:
        r24 = null;
    L16:
        this.j.b(r52);
    }

    public final boolean e() {
        Object r02 = this.f11576b;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.f11580f == true) goto L7;
    L13:
        boolean r12 = false;
    L14:
        monitor-exit(r02);     // Catch: Throwable -> L11
        return r12;
    L7:
        if (this.f11579e >= 32768) goto L13;
        if (this.g == true) goto L13;
        r12 = true;
        goto L14
    }

    public final void f() {
        Object r02 = this.f11576b;
        monitor-enter(r02);
        boolean r12 = e();     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        if (r12 == false) goto L14;
        this.j.a();
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void g(c5.j0 r8, EnumC1082u r9, boolean r10, c5.Z r11) {
        v0.c.t(r8, "status");
        if (this.f11587o == false) goto L6;
        if (r10 == true) goto L6;
        return;
    L6:
        this.f11587o = true;
        this.f11588p = r8.e();
        Object r12 = this.f11576b;
        monitor-enter(r12);
        this.g = true;     // Catch: Throwable -> L27
        monitor-exit(r12);     // Catch: Throwable -> L27
        if (this.f11584l == false) goto L13;
        this.f11585m = null;
        b(r8, r9, r11);
        return;
    L13:
        this.f11585m = new RunnableC1023a(this, r8, r9, r11, 0);
        if (r10 == false) goto L16;
        this.f11575a.close();
        return;
    L16:
        C1028b1 r82 = this.f11575a;
        if (r82.c() == false) goto L20;
        return;
    L20:
        if (r82.f11600q.f11852c != 0) goto L22;
        boolean r102 = true;
    L23:
        if (r102 == false) goto L25;
        r82.close();
        return;
    L25:
        r82.f11605v = true;
        return;
    L22:
        r102 = false;
    L27:
        th = move-exception;
        throw th;
    }

    public final void h(c5.j0 r22, boolean r32, c5.Z r42) {
        g(r22, EnumC1082u.f11816a, r32, r42);
    }
}
