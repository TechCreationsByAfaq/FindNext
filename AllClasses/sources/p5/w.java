package P5;

import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class w implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final N5.s f5649a;

    public w(N5.s r12) {
        this.f5649a = r12;
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r22, InterfaceC1690d r32) {
        Object r23 = ((N5.r) this.f5649a).f4348d.i(r22, r32);
        if (r23 != EnumC1740a.f15587a) goto L6;
        return r23;
    L6:
        return C1514n.f14137a;
    }
}
