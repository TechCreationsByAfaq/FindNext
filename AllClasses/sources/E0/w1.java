package E0;

import D1.C0168z;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class w1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2135a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O5.P f2136b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0 f2137c;

    public w1(O5.P r12, O0 r22, InterfaceC1690d r32) {
        this.f2136b = r12;
        this.f2137c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new w1(this.f2136b, this.f2137c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((w1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2135a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L6;
        K2.h.R(r52);
    L12:
        throw new I0.f();
    L6:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        C0168z r53 = new C0168z(this.f2137c, 1);
        this.f2135a = 1;
        if (this.f2136b.k(r53, this) != r02) goto L12;
        return r02;
    }
}
