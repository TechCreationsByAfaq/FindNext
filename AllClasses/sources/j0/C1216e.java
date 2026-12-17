package j0;

import E0.C0206p;
import r.AbstractC1589G;
import r.C1585C;

/* renamed from: j0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1216e {

    /* renamed from: a, reason: collision with root package name */
    public final E0.r f12627a;

    /* renamed from: b, reason: collision with root package name */
    public final C0206p f12628b;

    /* renamed from: c, reason: collision with root package name */
    public final C1585C f12629c;

    /* renamed from: d, reason: collision with root package name */
    public final C1585C f12630d;

    /* renamed from: e, reason: collision with root package name */
    public final C1585C f12631e;

    /* renamed from: f, reason: collision with root package name */
    public final C1585C f12632f;

    public C1216e(E0.r r12, C0206p r22) {
        this.f12627a = r12;
        this.f12628b = r22;
        int r13 = AbstractC1589G.f15004a;
        this.f12629c = new C1585C();
        this.f12630d = new C1585C();
        this.f12631e = new C1585C();
        this.f12632f = new C1585C();
    }

    public final boolean a() {
        if (this.f12629c.h() == false) goto L5;
    L10:
        return true;
    L5:
        if (this.f12631e.h() == true) goto L10;
        if (this.f12630d.h() == true) goto L10;
        return false;
    }

    public final void b(C1585C r9, Object r10) {
        if (r9.a(r10) == true) goto L5;
        return;
    L5:
        if (((this.f12629c.f14999d + this.f12630d.f14999d) + this.f12631e.f14999d) != 1) goto L9;
        C0206p r92 = new C0206p(0, this, C1216e.class, "invalidateNodes", "invalidateNodes()V", 0, 6);
        this.f12627a.invoke(r92);
        return;
    }
}
