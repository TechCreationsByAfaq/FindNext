package x;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1860K extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16439a;

    public /* synthetic */ C1860K(int r12, InterfaceC1690d r22, int r32) {
        this.f16439a = r32;
        super(r12, r22);
    }

    @Override // B5.f
    public final Object invoke(Object r22, Object r32, Object r42) {
        switch(this.f16439a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        T r23 = (T) r22;
        long r24 = ((C1243c) r32).f12873a;
        int r33 = 3;
        C1860K r25 = new C1860K(r33, (InterfaceC1690d) r42, 2);
        C1514n r34 = C1514n.f14137a;
        r25.invokeSuspend(r34);
        return r34;
    L6:
        L5.D r26 = (L5.D) r22;
        ((Number) r32).floatValue();
        int r35 = 3;
        C1860K r27 = new C1860K(r35, (InterfaceC1690d) r42, 1);
        C1514n r36 = C1514n.f14137a;
        r27.invokeSuspend(r36);
        return r36;
    L8:
        L5.D r28 = (L5.D) r22;
        long r29 = ((C1243c) r32).f12873a;
        int r37 = 3;
        C1860K r210 = new C1860K(r37, (InterfaceC1690d) r42, 0);
        C1514n r38 = C1514n.f14137a;
        r210.invokeSuspend(r38);
        return r38;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        C1514n r02 = C1514n.f14137a;
        switch(this.f16439a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        EnumC1740a r12 = EnumC1740a.f15587a;
        K2.h.R(r32);
        return r02;
    L6:
        EnumC1740a r13 = EnumC1740a.f15587a;
        K2.h.R(r32);
        return r02;
    L8:
        EnumC1740a r14 = EnumC1740a.f15587a;
        K2.h.R(r32);
        return r02;
    }
}
