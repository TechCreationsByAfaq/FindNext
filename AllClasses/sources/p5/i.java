package P5;

import L5.C0319x;
import L5.F;
import O5.C0379e;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import o5.C1514n;
import s5.C1691e;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public abstract class i extends g {

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0382h f5622d;

    public i(int r12, N5.a r22, InterfaceC0382h r32, InterfaceC1696j r42) {
        super(r42, r12, r22);
        this.f5622d = r32;
    }

    @Override // P5.g
    public final Object a(N5.s r22, InterfaceC1690d r32) {
        Object r23 = d(new w(r22), r32);
        if (r23 != EnumC1740a.f15587a) goto L6;
        return r23;
    L6:
        return C1514n.f14137a;
    }

    public abstract Object d(InterfaceC0383i r12, InterfaceC1690d r22);

    @Override // P5.g, O5.InterfaceC0382h
    public final Object k(InterfaceC0383i r7, InterfaceC1690d r8) {
        C1514n r02 = C1514n.f14137a;
        if (this.f5617b != (-3)) goto L24;
        InterfaceC1696j r12 = r8.getContext();
        Boolean r22 = Boolean.FALSE;
        C0319x r32 = new C0319x(0, 0);
        InterfaceC1696j r42 = this.f5616a;
        if (((Boolean) r42.fold(r22, r32)).booleanValue() == true) goto L7;
        InterfaceC1696j r23 = r12.plus(r42);
    L9:
        if (kotlin.jvm.internal.l.c(r23, r12) == false) goto L13;
        Object r72 = d(r7, r8);
        if (r72 == EnumC1740a.f15587a) goto L28;
        return r02;
    L28:
        return r72;
    L13:
        C1691e r33 = C1691e.f15463a;
        if (kotlin.jvm.internal.l.c(r23.get(r33), r12.get(r33)) == false) goto L24;
        InterfaceC1696j r13 = r8.getContext();
        if ((r7 instanceof w) == false) goto L18;
    L21:
        h r14 = new h(this, null);
        r72 = c.b(r23, r7, Q5.a.m(r23), r14, r8);
        if (r72 == EnumC1740a.f15587a) goto L28;
        return r02;
    L18:
        if ((r7 instanceof s) == true) goto L21;
        r7 = new C0379e(r7, r13);
        goto L21
    L7:
        r23 = F.k(r12, r42, false);
    L24:
        r72 = super.k(r7, r8);
        if (r72 == EnumC1740a.f15587a) goto L28;
        return r02;
    }

    @Override // P5.g
    public final String toString() {
        return this.f5622d + " -> " + super.toString();
    }
}
