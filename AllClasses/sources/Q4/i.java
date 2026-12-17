package Q4;

import L5.D;
import O5.InterfaceC0382h;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class i extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5893a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0382h f5894b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f5895c;

    public i(InterfaceC0382h r12, r r22, InterfaceC1690d r32) {
        this.f5894b = r12;
        this.f5895c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new i(this.f5894b, this.f5895c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((i) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5893a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        d r53 = new d(this.f5895c, 1);
        this.f5893a = 1;
        if (this.f5894b.k(r53, this) != r02) goto L12;
        return r02;
    }
}
