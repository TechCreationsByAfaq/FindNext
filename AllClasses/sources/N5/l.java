package N5;

import L5.D;
import o5.C1509i;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class l extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4338a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4339b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f4340c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4341d;

    public l(u r12, Object r22, InterfaceC1690d r32) {
        this.f4340c = r12;
        this.f4341d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        l r02 = new l(this.f4340c, this.f4341d, r52);
        r02.f4339b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((l) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4338a;
        Object r22 = C1514n.f14137a;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L10;
        K2.h.R(r52);     // Catch: Throwable -> L7
    L15:
        Object r53 = r22;
    L18:
        if ((r53 instanceof C1509i) == false) goto L22;
        r22 = new h(C1510j.a(r53));
    L22:
        return new j(r22);
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r52);
        D r54 = (D) this.f4339b;
        u r55 = this.f4340c;
        Object r13 = this.f4341d;
        this.f4338a = 1;     // Catch: Throwable -> L7
        if (r55.i(r13, this) != r02) goto L15;
        return r02;
    L7:
        th = move-exception;
        r53 = K2.h.s(th);
        goto L18
    }
}
