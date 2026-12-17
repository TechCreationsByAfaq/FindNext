package v;

import D0.InterfaceC0133o;
import e0.AbstractC1005p;
import l0.C1292u;
import n0.C1387b;

/* renamed from: v.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1794E extends AbstractC1005p implements InterfaceC0133o {

    /* renamed from: s, reason: collision with root package name */
    public final z.j f15907s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f15908t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f15909u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f15910v;

    public C1794E(z.j r12) {
        this.f15907s = r12;
    }

    @Override // D0.InterfaceC0133o
    public final /* synthetic */ void a0() {
    }

    @Override // D0.InterfaceC0133o
    public final void c(D0.H r11) {
        r11.a();
        boolean r02 = this.f15908t;
        C1387b r12 = r11.f1091a;
        if (r02 == false) goto L6;
        f5.f.k(r11, C1292u.b(0.3f, C1292u.f13066b), r12.f13598b.z(), 122);
        return;
    L6:
        if (this.f15909u == false) goto L8;
    L9:
        f5.f.k(r11, C1292u.b(0.1f, C1292u.f13066b), r12.f13598b.z(), 122);
        return;
    L8:
        if (this.f15910v == true) goto L9;
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        L5.F.x(i0(), null, new C1793D(this, null), 3);
    }
}
