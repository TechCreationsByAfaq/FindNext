package D1;

import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class r extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1525a;

    /* renamed from: b, reason: collision with root package name */
    public int f1526b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1527c;

    public /* synthetic */ r(int r22, InterfaceC1690d r32) {
        this.f1525a = 1;
        super(r22, r32);
    }

    @Override // B5.f
    public final Object invoke(Object r22, Object r32, Object r42) {
        switch(this.f1525a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((Boolean) r32).getClass();
        int r02 = 3;
        r r33 = new r(r02, (InterfaceC1690d) r42);
        r33.f1527c = (T) r22;
        return r33.invokeSuspend(C1514n.f14137a);
    L6:
        InterfaceC0383i r23 = (InterfaceC0383i) r22;
        Throwable r34 = (Throwable) r32;
        Q r35 = (Q) this.f1527c;
        return new r(r35, (InterfaceC1690d) r42).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        switch(this.f1525a) {
            case 0: goto L15;
            default: goto L4;
        };
    L4:
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1526b;
        if (r12 == 0) goto L10;
        if (r12 != 1) goto L9;
        K2.h.R(r42);
    L14:
        return r42;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        K2.h.R(r42);
        T r43 = (T) this.f1527c;
        this.f1526b = 1;
        r43.getClass();
        r42 = T.a(r43, this);
        if (r42 != r02) goto L14;
        return r02;
    L15:
        EnumC1740a r03 = EnumC1740a.f15587a;
        int r13 = this.f1526b;
        if (r13 == 0) goto L21;
        if (r13 != 1) goto L20;
        K2.h.R(r42);
    L25:
        return C1514n.f14137a;
    L20:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L21:
        K2.h.R(r42);
        this.f1526b = 1;
        if (Q.c((Q) this.f1527c, this) != r03) goto L25;
        return r03;
    }

    public r(Q r22, InterfaceC1690d r32) {
        this.f1525a = 0;
        this.f1527c = r22;
        super(3, r32);
    }
}
