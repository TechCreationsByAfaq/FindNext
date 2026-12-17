package v;

import e0.InterfaceC1006q;
import i0.InterfaceC1183f;

/* loaded from: classes.dex */
public final class Y implements InterfaceC1183f {

    /* renamed from: a, reason: collision with root package name */
    public final W f15958a;

    public Y(W r12) {
        this.f15958a = r12;
    }

    @Override // e0.InterfaceC1006q
    public final boolean b(B5.c r12) {
        return ((Boolean) r12.invoke(this)).booleanValue();
    }

    @Override // i0.InterfaceC1183f
    public final void c(D0.H r22) {
        this.f15958a.d(r22);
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
