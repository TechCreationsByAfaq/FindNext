package e5;

import c5.AbstractC0816d;
import c5.C0813a;
import c5.C0815c;
import c5.C0828p;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import m5.AbstractC1379b;

/* renamed from: e5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1029c extends Y1 implements InterfaceC1079t {

    /* renamed from: i, reason: collision with root package name */
    public static final Logger f11611i = null;

    /* renamed from: c, reason: collision with root package name */
    public final g2 f11612c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1024a0 f11613d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f11614e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11615f;
    public c5.Z g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f11616h;

    static {
        f11611i = Logger.getLogger(AbstractC1029c.class.getName());
    }

    public AbstractC1029c(D3.f r22, c2 r32, g2 r42, c5.Z r52, C0815c r6, boolean r7) {
        v0.c.t(r52, "headers");
        v0.c.t(r42, "transportTracer");
        this.f11612c = r42;
        this.f11614e = !Boolean.TRUE.equals(r6.a(AbstractC1033d0.f11638n));
        this.f11615f = r7;
        if (r7 == true) goto L5;
        this.f11613d = new C1034d1(this, r22, r32);
        this.g = r52;
        return;
    L5:
        O.D r23 = new O.D();
        r23.f4362e = this;
        v0.c.t(r52, "headers");
        r23.f4359b = r52;
        r23.f4360c = r32;
        this.f11613d = r23;
    }

    @Override // e5.InterfaceC1079t
    public final void b(int r22) {
        this.f11613d.b(r22);
    }

    @Override // e5.InterfaceC1079t
    public final void d(int r22) {
        ((f5.k) this).f12037n.f11575a.f11590b = r22;
    }

    @Override // e5.InterfaceC1079t
    public final void e(InterfaceC1085v r52) {
        f5.k r02 = (f5.k) this;
        f5.j r12 = r02.f12037n;
        if (r12.j != null) goto L5;
        boolean r22 = true;
    L6:
        v0.c.z("Already called setListener", r22);
        v0.c.t(r52, "listener");
        r12.j = r52;
        if (this.f11615f == true) goto L10;
        c5.Z r53 = this.g;
        r02.f12038o.x(r53, null);
        this.g = null;
        return;
    L10:
        return;
    L5:
        r22 = false;
        goto L6
    }

    @Override // e5.InterfaceC1079t
    public final void f(c5.r r42) {
        f5.j r02 = ((f5.k) this).f12037n;
        if (r02.j != null) goto L5;
        boolean r12 = true;
    L6:
        v0.c.z("Already called start", r12);
        v0.c.t(r42, "decompressorRegistry");
        r02.f11583k = r42;
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // e5.d2
    public final boolean g() {
        if (((f5.k) this).f12037n.e() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f11616h == true) goto L7;
        return true;
    }

    @Override // e5.InterfaceC1079t
    public final void h(S.P0 r32) {
        C0813a r12 = AbstractC0816d.f9944a;
        r32.b(((f5.k) this).f12039p.f9927a.get(r12), "remote_addr");
    }

    @Override // e5.InterfaceC1079t
    public final void i(c5.j0 r52) {
        v0.c.p("Should not cancel with OK status", !r52.e());
        this.f11616h = true;
        C2.f r02 = ((f5.k) this).f12038o;
        r02.getClass();
        AbstractC1379b.c();
        Object r22 = ((f5.k) r02.f898b).f12037n.f12029w;     // Catch: Throwable -> L12
        monitor-enter(r22);     // Catch: Throwable -> L12
        ((f5.k) r02.f898b).f12037n.m(r52, true, null);     // Catch: Throwable -> L9
        monitor-exit(r22);     // Catch: Throwable -> L9
        AbstractC1379b.f13436a.getClass();
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L15
    L17:
        throw th;
    L15:
        th = move-exception;
        th.addSuppressed(th);
        goto L17
    }

    @Override // e5.InterfaceC1079t
    public final void j(C0828p r7) {
        c5.Z r02 = this.g;
        c5.U r12 = AbstractC1033d0.f11629c;
        r02.a(r12);
        long r22 = Math.max(0, r7.b(TimeUnit.NANOSECONDS));
        this.g.f(r12, Long.valueOf(r22));
    }

    @Override // e5.InterfaceC1079t
    public final void m() {
        f5.k r02 = (f5.k) this;
        if (r02.f12037n.f11586n == true) goto L6;
        r02.f12037n.f11586n = true;
        this.f11613d.close();
        return;
    }

    public final void v(f5.u r42, boolean r52, boolean r6, int r7) {
        if (r42 != null) goto L6;
        if (r52 == true) goto L6;
        boolean r02 = false;
    L7:
        v0.c.p("null frame before EOS", r02);
        C2.f r03 = ((f5.k) this).f12038o;
        r03.getClass();
        AbstractC1379b.c();
        if (r42 != null) goto L10;
        Y5.g r43 = f5.k.f12033r;     // Catch: Throwable -> L13
    L15:
        Object r12 = ((f5.k) r03.f898b).f12037n.f12029w;     // Catch: Throwable -> L13
        monitor-enter(r12);     // Catch: Throwable -> L13
        f5.j.l(((f5.k) r03.f898b).f12037n, r43, r52, r6);     // Catch: Throwable -> L24
        g2 r44 = ((f5.k) r03.f898b).f11612c;     // Catch: Throwable -> L24
        if (r7 != 0) goto L20;
        r44.getClass();     // Catch: Throwable -> L24
    L21:
        monitor-exit(r12);     // Catch: Throwable -> L24
        AbstractC1379b.f13436a.getClass();
        return;
    L20:
        r44.getClass();     // Catch: Throwable -> L24
        ((e2) r44.f11680b).e();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L13
    L10:
        r43 = r42.f12101a;     // Catch: Throwable -> L13
        int r13 = (int) r43.f7555b;     // Catch: Throwable -> L13
        if (r13 <= 0) goto L15;
        f5.k.w((f5.k) r03.f898b, r13);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L29
    L31:
        throw th;
    L29:
        th = move-exception;
        th.addSuppressed(th);
    L6:
        r02 = true;
        goto L7
    }
}
