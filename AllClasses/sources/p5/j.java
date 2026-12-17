package P5;

import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class j extends i {
    @Override // P5.g
    public final g b(InterfaceC1696j r32, int r42, N5.a r52) {
        return new j(r42, r52, this.f5622d, r32);
    }

    @Override // P5.g
    public final InterfaceC0382h c() {
        return this.f5622d;
    }

    @Override // P5.i
    public final Object d(InterfaceC0383i r22, InterfaceC1690d r32) {
        Object r23 = this.f5622d.k(r22, r32);
        if (r23 != EnumC1740a.f15587a) goto L6;
        return r23;
    L6:
        return C1514n.f14137a;
    }
}
