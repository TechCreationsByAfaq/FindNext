package e5;

import c5.AbstractC0819g;
import c5.C0815c;
import c5.C0827o;

/* loaded from: classes.dex */
public final class J extends O {
    public final C1073q1 j;

    /* renamed from: k, reason: collision with root package name */
    public final C0827o f11307k;

    /* renamed from: l, reason: collision with root package name */
    public final AbstractC0819g[] f11308l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ K f11309m;

    public J(K r12, C1073q1 r22, AbstractC0819g[] r32) {
        this.f11309m = r12;
        this.f11307k = C0827o.b();
        this.j = r22;
        this.f11308l = r32;
    }

    @Override // e5.O, e5.InterfaceC1079t
    public final void h(S.P0 r32) {
        C0815c r02 = this.j.f11761a;
        if (Boolean.TRUE.equals(r02.f9940f) == false) goto L5;
        r32.f6391b.add("wait_for_ready");
    L5:
        super.h(r32);
    }

    @Override // e5.O, e5.InterfaceC1079t
    public final void i(c5.j0 r32) {
        super.i(r32);
        Object r33 = this.f11309m.f11316b;
        monitor-enter(r33);
        K r02 = this.f11309m;     // Catch: Throwable -> L12
        if (r02.g == null) goto L14;
        boolean r03 = r02.f11322i.remove(this);     // Catch: Throwable -> L12
        if (this.f11309m.h() == true) goto L14;
        if (r03 == false) goto L14;
        K r04 = this.f11309m;     // Catch: Throwable -> L12
        r04.f11318d.b(r04.f11320f);     // Catch: Throwable -> L12
        K r05 = this.f11309m;     // Catch: Throwable -> L12
        if (r05.j == null) goto L14;
        r05.f11318d.b(r05.g);     // Catch: Throwable -> L12
        this.f11309m.g = null;     // Catch: Throwable -> L12
    L14:
        monitor-exit(r33);     // Catch: Throwable -> L12
        this.f11309m.f11318d.a();
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // e5.O
    public final void q(c5.j0 r52) {
        AbstractC0819g[] r02 = this.f11308l;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02[r22].m(r52);
        r22 = r22 + 1;
        goto L3
    }
}
