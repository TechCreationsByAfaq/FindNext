package S;

import d4.AbstractC0984a;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class w0 implements S {

    /* renamed from: a, reason: collision with root package name */
    public static final w0 f6595a = null;

    static {
        f6595a = new w0();
    }

    @Override // S.S
    public final Object b(B5.c r42, AbstractC1783c r52) {
        S5.e r02 = L5.P.f3565a;
        return L5.F.G(Q5.m.f5990a, new v0(r42, null), r52);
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
        return Q.f6392b;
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
