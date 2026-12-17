package K;

import D0.AbstractC0124f;
import G.f0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x0.C1911A;

/* renamed from: K.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0280v extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f3311a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3312b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L3.c f3313c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f3314d;

    public C0280v(L3.c r12, f0 r22, InterfaceC1690d r32) {
        this.f3313c = r12;
        this.f3314d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C0280v r02 = new C0280v(this.f3313c, this.f3314d, r52);
        r02.f3312b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0280v) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3311a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r8);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        C1911A r82 = (C1911A) this.f3312b;
        r82.getClass();
        B.K r13 = new B.K(AbstractC0124f.v(r82).f1081y);
        C0279u r32 = new C0279u(this.f3313c, r13, this.f3314d, null);
        this.f3311a = 1;
        if (AbstractC1816w.c(r82, r32, this) != r02) goto L12;
        return r02;
    }
}
