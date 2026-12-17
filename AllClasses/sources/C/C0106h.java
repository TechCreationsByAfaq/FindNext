package C;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x0.C1911A;

/* renamed from: C.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0106h extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f819b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0102d f820c;

    public C0106h(C1911A r12, C0102d r22, InterfaceC1690d r32) {
        this.f819b = r12;
        this.f820c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C0106h(this.f819b, this.f820c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0106h) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f818a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        C0105g r53 = new C0105g(this.f820c, null);
        this.f818a = 1;
        if (AbstractC1816w.c(this.f819b, r53, this) != r02) goto L12;
        return r02;
    }
}
