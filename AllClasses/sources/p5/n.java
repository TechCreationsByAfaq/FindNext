package P5;

import L5.F;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class n extends i {

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC1789i f5636e;

    /* JADX WARN: Multi-variable type inference failed */
    public n(B5.f r12, InterfaceC0382h r22, InterfaceC1696j r32, int r42, N5.a r52) {
        super(r42, r52, r22, r32);
        this.f5636e = (AbstractC1789i) r12;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.f, u5.i] */
    @Override // P5.g
    public final g b(InterfaceC1696j r8, int r9, N5.a r10) {
        return new n(this.f5636e, this.f5622d, r8, r9, r10);
    }

    @Override // P5.i
    public final Object d(InterfaceC0383i r32, InterfaceC1690d r42) {
        Object r33 = F.h(new m(this, r32, null), r42);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }
}
