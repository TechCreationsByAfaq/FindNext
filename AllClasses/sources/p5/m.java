package P5;

import G.C0241m;
import L5.D;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class m extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5632a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5633b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f5634c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0383i f5635d;

    public m(n r12, InterfaceC0383i r22, InterfaceC1690d r32) {
        this.f5634c = r12;
        this.f5635d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        m r02 = new m(this.f5634c, this.f5635d, r52);
        r02.f5633b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((m) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5632a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r10);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r10);
        D r52 = (D) this.f5633b;
        kotlin.jvm.internal.x r42 = new kotlin.jvm.internal.x();
        n r6 = this.f5634c;
        InterfaceC0382h r102 = r6.f5622d;
        C0241m r13 = new C0241m(r42, r52, r6, this.f5635d, 1);
        this.f5632a = 1;
        if (r102.k(r13, this) != r02) goto L12;
        return r02;
    }
}
