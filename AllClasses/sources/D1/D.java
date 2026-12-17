package D1;

import o5.C1507g;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class D extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public Throwable f1340a;

    /* renamed from: b, reason: collision with root package name */
    public int f1341b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f1342c;

    public D(Q r12, InterfaceC1690d r22) {
        this.f1342c = r12;
        super(1, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r32) {
        return new D(this.f1342c, r32);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((D) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1341b;
        Q r22 = this.f1342c;
        if (r12 == 0) goto L13;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        Throwable r03 = this.f1340a;
        K2.h.R(r6);
    L23:
        k0 r62 = new d0(((Number) r6).intValue(), r03);
    L25:
        return new C1507g(r62, Boolean.TRUE);
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r6);     // Catch: Throwable -> L11
    L17:
        r62 = (k0) r6;     // Catch: Throwable -> L11
        goto L25
    L13:
        K2.h.R(r6);
        this.f1341b = 1;     // Catch: Throwable -> L11
        r6 = Q.g(r22, true, this);     // Catch: Throwable -> L11
        if (r6 != r02) goto L17;
        return r02;
    L11:
        th = move-exception;
        j0 r13 = r22.h();
        this.f1340a = th;
        this.f1341b = 2;
        Integer r14 = r13.a();
        if (r14 != r02) goto L22;
        return r02;
    L22:
        r03 = th;
        r6 = r14;
        goto L23
    }
}
