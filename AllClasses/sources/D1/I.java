package D1;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class I extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f1367a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q f1368b;

    public I(Q r12, InterfaceC1690d r22) {
        this.f1368b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new I(this.f1368b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((I) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1367a;
        Q r42 = this.f1368b;
        if (r12 == 0) goto L13;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r6);
    L23:
        return (k0) r6;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r6);     // Catch: Throwable -> L11
    L19:
        this.f1367a = 2;
        r6 = Q.f(r42, false, this);
        if (r6 != r02) goto L23;
        return r02;
    L13:
        K2.h.R(r6);
        if ((r42.f1402h.n() instanceof b0) == true) goto L28;
        this.f1367a = 1;     // Catch: Throwable -> L11
        if (r42.i(this) != r02) goto L19;
        return r02;
    L28:
        return r42.f1402h.n();
    L11:
        th = move-exception;
        return new d0(-1, th);
    }
}
