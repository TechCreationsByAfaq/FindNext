package b1;

import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class f extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f9480a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f9481b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9482c;

    public f(i r12, long r22, InterfaceC1690d r42) {
        this.f9481b = r12;
        this.f9482c = r22;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new f(this.f9481b, this.f9482c, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((f) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f9480a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        i r43 = this.f9481b;
        this.f9480a = 1;
        long r13 = this.f9482c;
        if (r43.f9490a.b(r13, this) != r02) goto L12;
        return r02;
    }
}
