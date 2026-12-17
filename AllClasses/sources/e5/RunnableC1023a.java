package e5;

import n.C1385e;

/* renamed from: e5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1023a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11565a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11566b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11567c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11569e;

    public /* synthetic */ RunnableC1023a(Object r12, Object r22, Object r32, Object r42, int r52) {
        this.f11565a = r52;
        this.f11569e = r12;
        this.f11566b = r22;
        this.f11567c = r32;
        this.f11568d = r42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11565a) {
            case 0: goto L37;
            case 1: goto L35;
            case 2: goto L33;
            case 3: goto L13;
            default: goto L4;
        };
    L4:
        C1385e r02 = (C1385e) this.f11566b;
        if (r02 == null) goto L7;
        x2.i r12 = (x2.i) this.f11569e;
        ((n.f) r12.f16851b).f13484E = true;
        r02.f13478b.c(false);
        ((n.f) r12.f16851b).f13484E = false;
    L7:
        n.n r03 = (n.n) this.f11567c;
        if (r03.isEnabled() == true) goto L10;
        return;
    L10:
        if (r03.hasSubMenu() == false) goto L43;
        ((n.l) this.f11568d).q(r03, null, 4);
        return;
    L43:
        return;
    L13:
        b2 r04 = (b2) this.f11569e;
        monitor-enter(r04);
    L22:
        th = move-exception;
        throw th;
    L16:
        if (((Z1) this.f11566b).f11563b == 0) goto L40;
    L29:
        monitor-exit(r04);     // Catch: Throwable -> L22
        return;
    L40:
        ((a2) this.f11567c).f(this.f11568d);     // Catch: Throwable -> L24
        ((b2) this.f11569e).f11608a.remove((a2) this.f11567c);     // Catch: Throwable -> L22
        if (((b2) this.f11569e).f11608a.isEmpty() == false) goto L29;
        ((b2) this.f11569e).f11610c.shutdown();     // Catch: Throwable -> L22
        ((b2) this.f11569e).f11610c = null;     // Catch: Throwable -> L22
        goto L29
    L24:
        th = move-exception;
        ((b2) this.f11569e).f11608a.remove((a2) this.f11567c);     // Catch: Throwable -> L22
        if (((b2) this.f11569e).f11608a.isEmpty() == false) goto L28;
        ((b2) this.f11569e).f11610c.shutdown();     // Catch: Throwable -> L22
        ((b2) this.f11569e).f11610c = null;     // Catch: Throwable -> L22
    L28:
        throw th;     // Catch: Throwable -> L22
    L33:
        G0 r05 = (G0) this.f11569e;
        r05.f11282z = true;
        InterfaceC1085v r06 = r05.f11277u;
        EnumC1082u r13 = (EnumC1082u) this.f11567c;
        c5.Z r22 = (c5.Z) this.f11568d;
        r06.e((c5.j0) this.f11566b, r13, r22);
        return;
    L35:
        InterfaceC1085v r07 = ((N) this.f11569e).f11346a;
        EnumC1082u r14 = (EnumC1082u) this.f11567c;
        c5.Z r23 = (c5.Z) this.f11568d;
        r07.e((c5.j0) this.f11566b, r14, r23);
        return;
    L37:
        ((AbstractC1026b) this.f11569e).b((c5.j0) this.f11566b, (EnumC1082u) this.f11567c, (c5.Z) this.f11568d);
    }
}
