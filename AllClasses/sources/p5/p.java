package P5;

import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class p implements InterfaceC1696j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1696j f5638a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f5639b;

    public p(Throwable r12, InterfaceC1696j r22) {
        this.f5638a = r22;
        this.f5639b = r12;
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r22, B5.e r32) {
        return this.f5638a.fold(r22, r32);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r22) {
        return this.f5638a.get(r22);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r22) {
        return this.f5638a.minusKey(r22);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r22) {
        return this.f5638a.plus(r22);
    }
}
