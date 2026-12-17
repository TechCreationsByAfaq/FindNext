package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class g0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2471a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.o f2472b;

    public g0(I.o r12, InterfaceC1690d r22) {
        this.f2472b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new g0(this.f2472b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((g0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2471a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L14:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        this.f2471a = 1;
        I.o r53 = this.f2472b;
        r53.getClass();
        Object r54 = L5.F.h(new I.n(r53, null), this);
        if (r54 == r02) goto L12;
        r54 = r22;
    L12:
        if (r54 != r02) goto L14;
        return r02;
    }
}
