package v;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: v.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1795a extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f15960a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z.j f15961b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z.g f15962c;

    public C1795a(z.j r12, z.g r22, InterfaceC1690d r32) {
        this.f15961b = r12;
        this.f15962c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C1795a(this.f15961b, this.f15962c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1795a) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15960a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f15960a = 1;
        z.g r43 = this.f15962c;
        if (this.f15961b.a(r43, this) != r02) goto L12;
        return r02;
    }
}
