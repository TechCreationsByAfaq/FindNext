package E0;

import S.C0459a0;
import S.C0464d;
import d4.AbstractC0984a;
import e0.C0991b;
import e0.InterfaceC1007r;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class O0 implements InterfaceC1007r {

    /* renamed from: a, reason: collision with root package name */
    public final C0459a0 f1917a;

    public O0() {
        this.f1917a = C0464d.K(1.0f);
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r12) {
        return AbstractC0984a.D(this, r12);
    }

    @Override // s5.InterfaceC1694h
    public final InterfaceC1695i getKey() {
        return C0991b.f11155u;
    }

    @Override // e0.InterfaceC1007r
    public final float h() {
        return this.f1917a.f();
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r12) {
        return AbstractC0984a.K(this, r12);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r12) {
        return AbstractC0984a.M(this, r12);
    }
}
