package e5;

import c5.InterfaceC0809C;

/* renamed from: e5.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1051j0 extends P1.b {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11707c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0809C f11708d;

    public /* synthetic */ C1051j0(InterfaceC0809C r12, int r22) {
        this.f11707c = r22;
        this.f11708d = r12;
        super(2);
    }

    @Override // P1.b
    public final void a() {
        switch(this.f11707c) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        ((f5.n) this.f11708d).f12065h.p(true);
        return;
    L6:
        ((R0) this.f11708d).C();
        return;
    L8:
        C1077s0 r02 = (C1077s0) this.f11708d;
        ((Q0) r02.f11792d.f11681c).j.f11431c0.c(r02, true);
    }

    @Override // P1.b
    public final void b() {
        switch(this.f11707c) {
            case 0: goto L11;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        ((f5.n) this.f11708d).f12065h.p(false);
        return;
    L6:
        R0 r02 = (R0) this.f11708d;
        if (r02.f11415J.get() == true) goto L13;
        r02.E();
        return;
    L13:
        return;
    L11:
        C1077s0 r03 = (C1077s0) this.f11708d;
        ((Q0) r03.f11792d.f11681c).j.f11431c0.c(r03, false);
    }
}
