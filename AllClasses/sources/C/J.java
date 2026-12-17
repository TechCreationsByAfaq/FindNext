package C;

import e0.InterfaceC1004o;
import e0.InterfaceC1006q;

/* loaded from: classes.dex */
public final class J implements InterfaceC1004o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f733a;

    public J(N r12) {
        this.f733a = r12;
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
