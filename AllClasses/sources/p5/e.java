package P5;

import L5.D;
import L5.E;
import L5.F;
import O5.H;
import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5609a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5610b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0383i f5611c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f5612d;

    public e(InterfaceC0383i r12, g r22, InterfaceC1690d r32) {
        this.f5611c = r12;
        this.f5612d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        e r02 = new e(this.f5611c, this.f5612d, r52);
        r02.f5610b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((e) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5609a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r10);
    L17:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r10);
        D r102 = (D) this.f5610b;
        g r13 = this.f5612d;
        int r42 = r13.f5617b;
        if (r42 != (-3)) goto L11;
        r42 = -2;
    L11:
        E r52 = E.f3538c;
        B5.e r6 = new f(r13, null);
        N5.c r43 = I2.b.b(r42, 4, r13.f5618c);
        N5.r r14 = new N5.r(F.y(r102, r13.f5616a), r43);
        r14.Z(r52, r14, r6);
        this.f5609a = 1;
        Object r103 = H.i(this.f5611c, r14, true, this);
        if (r103 == r02) goto L15;
        r103 = r22;
    L15:
        if (r103 != r02) goto L17;
        return r02;
    }
}
