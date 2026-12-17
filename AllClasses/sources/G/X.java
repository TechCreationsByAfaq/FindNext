package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x0.C1911A;

/* loaded from: classes.dex */
public final class X extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2404a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f2405b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f2406c;

    public X(C1911A r12, f0 r22, InterfaceC1690d r32) {
        this.f2405b = r12;
        this.f2406c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new X(this.f2405b, this.f2406c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((X) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2404a;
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
        this.f2404a = 1;
        c0 r53 = new c0(this.f2406c, null);
        Object r54 = AbstractC1816w.c(this.f2405b, r53, this);
        if (r54 == r02) goto L12;
        r54 = r22;
    L12:
        if (r54 != r02) goto L14;
        return r02;
    }
}
