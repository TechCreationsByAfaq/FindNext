package s5;

import d4.AbstractC0984a;

/* renamed from: s5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1687a implements InterfaceC1694h {
    private final InterfaceC1695i key;

    public AbstractC1687a(InterfaceC1695i r12) {
        this.key = r12;
    }

    @Override // s5.InterfaceC1696j
    public <R> R fold(R r12, B5.e r22) {
        return (R) AbstractC0984a.C(this, r12, r22);
    }

    @Override // s5.InterfaceC1696j
    public InterfaceC1694h get(InterfaceC1695i r12) {
        return AbstractC0984a.D(this, r12);
    }

    @Override // s5.InterfaceC1694h
    public InterfaceC1695i getKey() {
        return this.key;
    }

    @Override // s5.InterfaceC1696j
    public InterfaceC1696j minusKey(InterfaceC1695i r12) {
        return AbstractC0984a.K(this, r12);
    }

    @Override // s5.InterfaceC1696j
    public InterfaceC1696j plus(InterfaceC1696j r12) {
        return AbstractC0984a.M(this, r12);
    }
}
