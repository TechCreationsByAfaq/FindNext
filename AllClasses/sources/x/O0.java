package x;

import G.C0243o;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x0.C1911A;

/* loaded from: classes.dex */
public final class O0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16466a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16467b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1911A f16468c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.f f16469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0243o f16470e;

    public O0(C1911A r12, B5.f r22, C0243o r32, InterfaceC1690d r42) {
        this.f16468c = r12;
        this.f16469d = r22;
        this.f16470e = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        C0243o r12 = this.f16470e;
        O0 r02 = new O0(this.f16468c, this.f16469d, r12, r6);
        r02.f16467b = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((O0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16466a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r10);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r10);
        L5.D r42 = (L5.D) this.f16467b;
        C1911A r102 = this.f16468c;
        T r7 = new T(r102);
        C0243o r6 = this.f16470e;
        N0 r13 = new N0(r42, this.f16469d, r6, r7, null);
        this.f16466a = 1;
        if (AbstractC1816w.c(r102, r13, this) != r02) goto L12;
        return r02;
    }
}
