package x0;

import B.K;
import e0.InterfaceC1004o;
import e0.InterfaceC1006q;

/* loaded from: classes.dex */
public final class t implements InterfaceC1004o {

    /* renamed from: a, reason: collision with root package name */
    public b1.c f16773a;

    /* renamed from: b, reason: collision with root package name */
    public N5.q f16774b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16775c;

    /* renamed from: d, reason: collision with root package name */
    public final K f16776d;

    public t() {
        this.f16776d = new K(this);
    }

    @Override // e0.InterfaceC1006q
    public final boolean b(B5.c r12) {
        return ((Boolean) r12.invoke(this)).booleanValue();
    }

    @Override // e0.InterfaceC1006q
    public final /* synthetic */ InterfaceC1006q e(InterfaceC1006q r12) {
        return S0.r.d(this, r12);
    }

    @Override // e0.InterfaceC1006q
    public final Object i(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }
}
