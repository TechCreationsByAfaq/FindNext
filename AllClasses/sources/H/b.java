package H;

import B5.e;
import K2.h;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x0.C1911A;

/* loaded from: classes.dex */
public final class b extends AbstractC1789i implements e {

    /* renamed from: a, reason: collision with root package name */
    public int f2753a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2754b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f2755c;

    public b(c r12, InterfaceC1690d r22) {
        this.f2755c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        b r02 = new b(this.f2755c, r42);
        r02.f2754b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((b) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2753a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        h.R(r6);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        h.R(r6);
        C1911A r62 = (C1911A) this.f2754b;
        a r13 = new a(this.f2755c, null);
        this.f2753a = 1;
        if (AbstractC1816w.c(r62, r13, this) != r02) goto L12;
        return r02;
    }
}
