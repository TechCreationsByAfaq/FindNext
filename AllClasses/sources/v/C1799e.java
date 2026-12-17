package v;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: v.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1799e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f15993a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1790A f15994b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z.l f15995c;

    public C1799e(C1790A r12, z.l r22, InterfaceC1690d r32) {
        this.f15994b = r12;
        this.f15995c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C1799e(this.f15994b, this.f15995c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1799e) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15993a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L14:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        z.j r43 = this.f15994b.f15894u;
        if (r43 == null) goto L14;
        this.f15993a = 1;
        if (r43.a(this.f15995c, this) != r02) goto L14;
        return r02;
    }
}
