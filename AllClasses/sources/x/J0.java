package x;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1927p;

/* loaded from: classes.dex */
public final class J0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16435a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.f f16436b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f16437c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1927p f16438d;

    public J0(B5.f r12, T r22, C1927p r32, InterfaceC1690d r42) {
        this.f16436b = r12;
        this.f16437c = r22;
        this.f16438d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        T r02 = this.f16437c;
        C1927p r12 = this.f16438d;
        return new J0(this.f16436b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((J0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16435a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C1243c r13 = new C1243c(this.f16438d.f16750c);
        this.f16435a = 1;
        T r62 = this.f16437c;
        if (this.f16436b.invoke(r62, r13, this) != r02) goto L12;
        return r02;
    }
}
