package S;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class K0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f6355a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O5.P f6356b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0475i0 f6357c;

    public K0(O5.P r12, C0475i0 r22, InterfaceC1690d r32) {
        this.f6356b = r12;
        this.f6357c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new K0(this.f6356b, this.f6357c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((K0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f6355a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        J0 r53 = new J0(this.f6357c, 1);
        this.f6355a = 1;
        if (this.f6356b.k(r53, this) != r02) goto L12;
        return r02;
    }
}
