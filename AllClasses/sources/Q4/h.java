package Q4;

import L5.D;
import O5.AbstractC0392s;
import O5.InterfaceC0382h;
import O5.S;
import o.v1;
import o5.C1514n;
import s5.C1697k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class h extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5889a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f5890b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0382h f5891c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f5892d;

    public h(InterfaceC0382h r12, r r22, v1 r32, InterfaceC1690d r42) {
        this.f5890b = r32;
        this.f5891c = r12;
        this.f5892d = r22;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new h(this.f5891c, this.f5892d, this.f5890b, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((h) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5889a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r10);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r10);
        v1 r102 = this.f5890b;
        S r52 = (S) r102.f13960d;
        f r42 = new f(null, r102, this.f5891c);
        int r103 = AbstractC0392s.f4741a;
        P5.n r104 = new P5.n(r42, r52, C1697k.f15469a, -2, N5.a.f4295a);
        d r13 = new d(this.f5892d, 0);
        this.f5889a = 1;
        if (r104.k(r13, this) != r02) goto L12;
        return r02;
    }
}
