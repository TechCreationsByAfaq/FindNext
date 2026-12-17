package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x.C1860K;
import x.O0;
import x.Q0;
import x0.C1911A;

/* loaded from: classes.dex */
public final class G extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2343a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f2344b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K.O f2345c;

    public G(C1911A r12, K.O r22, InterfaceC1690d r32) {
        this.f2344b = r12;
        this.f2345c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new G(this.f2344b, this.f2345c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((G) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2343a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L14:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        C0243o r72 = new C0243o(this.f2345c, 1);
        this.f2343a = 1;
        C1860K r13 = Q0.f16482a;
        Object r73 = L5.F.h(new O0(this.f2344b, r13, r72, null), this);
        if (r73 == r02) goto L12;
        r73 = r22;
    L12:
        if (r73 != r02) goto L14;
        return r02;
    }
}
