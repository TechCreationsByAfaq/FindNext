package x;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1927p;

/* loaded from: classes.dex */
public final class D0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16396a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.f f16397b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f16398c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1927p f16399d;

    public D0(B5.f r12, T r22, C1927p r32, InterfaceC1690d r42) {
        this.f16397b = r12;
        this.f16398c = r22;
        this.f16399d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        T r02 = this.f16398c;
        C1927p r12 = this.f16399d;
        return new D0(this.f16397b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((D0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16396a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C1243c r13 = new C1243c(this.f16399d.f16750c);
        this.f16396a = 1;
        T r62 = this.f16398c;
        if (this.f16397b.invoke(r62, r13, this) != r02) goto L12;
        return r02;
    }
}
