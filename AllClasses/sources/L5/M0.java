package L5;

import d4.AbstractC0984a;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class M0 implements InterfaceC1694h, InterfaceC1695i {

    /* renamed from: a, reason: collision with root package name */
    public static final M0 f3562a = null;

    static {
        f3562a = new M0();
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r12) {
        return AbstractC0984a.D(this, r12);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r12) {
        return AbstractC0984a.K(this, r12);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r12) {
        return AbstractC0984a.M(this, r12);
    }

    @Override // s5.InterfaceC1694h
    public final InterfaceC1695i getKey() {
        return this;
    }
}
