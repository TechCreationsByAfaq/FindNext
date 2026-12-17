package v;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: v.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1800f extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f15997a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1790A f15998b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z.l f15999c;

    public C1800f(C1790A r12, z.l r22, InterfaceC1690d r32) {
        this.f15998b = r12;
        this.f15999c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C1800f(this.f15998b, this.f15999c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1800f) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15997a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L14:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        z.j r53 = this.f15998b.f15894u;
        if (r53 == null) goto L14;
        z.m r13 = new z.m(this.f15999c);
        this.f15997a = 1;
        if (r53.a(r13, this) != r02) goto L14;
        return r02;
    }
}
