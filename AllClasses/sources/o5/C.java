package O5;

import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class C implements P, InterfaceC0382h, P5.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S f4628a;

    public C(S r12) {
        this.f4628a = r12;
    }

    @Override // O5.P
    public final Object getValue() {
        return this.f4628a.getValue();
    }

    @Override // P5.q
    public final InterfaceC0382h j(InterfaceC1696j r22, int r32, N5.a r42) {
        if (r32 < 0) goto L7;
        if (r32 >= 2) goto L7;
    L9:
        if (r42 != N5.a.f4296b) goto L12;
        return this;
    L12:
        return H.m(this, r22, r32, r42);
    L7:
        if (r32 != (-2)) goto L12;
        goto L9
    }

    @Override // O5.InterfaceC0382h
    public final Object k(InterfaceC0383i r22, InterfaceC1690d r32) {
        this.f4628a.k(r22, r32);
        return EnumC1740a.f15587a;
    }
}
