package w;

import i0.C1180c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x0.C1911A;

/* renamed from: w.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1835c extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16285a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16286b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f16287c;

    public C1835c(l r12, InterfaceC1690d r22) {
        this.f16287c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1835c r02 = new C1835c(this.f16287c, r42);
        r02.f16286b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1835c) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16285a;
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
        C1911A r72 = (C1911A) this.f16286b;
        C1180c r13 = new C1180c(this.f16287c, 10);
        this.f16285a = 1;
        Object r73 = AbstractC1816w.c(r72, new C1836d(r13, null), this);
        if (r73 == r02) goto L12;
        r73 = r22;
    L12:
        if (r73 != r02) goto L14;
        return r02;
    }
}
