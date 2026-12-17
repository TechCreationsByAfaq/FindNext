package S;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class I0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f6345a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6346b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.e f6347c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X f6348d;

    public I0(B5.e r12, X r22, InterfaceC1690d r32) {
        this.f6347c = r12;
        this.f6348d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        I0 r02 = new I0(this.f6347c, this.f6348d, r52);
        r02.f6346b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((I0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f6345a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        L5.D r53 = (L5.D) this.f6346b;
        C0475i0 r13 = new C0475i0(this.f6348d, r53.d());
        this.f6345a = 1;
        if (this.f6347c.invoke(r13, this) != r02) goto L12;
        return r02;
    }
}
