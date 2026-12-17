package K;

import G.Z;
import G.f0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1911A;

/* loaded from: classes.dex */
public final class Q extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f3222a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3223b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f3224c;

    public Q(f0 r12, InterfaceC1690d r22) {
        this.f3224c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        Q r02 = new Q(this.f3224c, r42);
        r02.f3223b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((Q) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3222a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L14:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C1911A r62 = (C1911A) this.f3223b;
        this.f3222a = 1;
        Object r63 = L5.F.h(new Z(r62, this.f3224c, null), this);
        if (r63 == r02) goto L12;
        r63 = r22;
    L12:
        if (r63 != r02) goto L14;
        return r02;
    }
}
