package P;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1750c;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class R0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4946a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1750c f4947b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4948c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u.l0 f4949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5.a f4950e;

    public R0(C1750c r12, boolean r22, u.l0 r32, B5.a r42, InterfaceC1690d r52) {
        this.f4947b = r12;
        this.f4948c = r22;
        this.f4949d = r32;
        this.f4950e = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        u.l0 r32 = this.f4949d;
        return new R0(this.f4947b, this.f4948c, r32, this.f4950e, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((R0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4946a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L15:
        this.f4950e.invoke();
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        if (this.f4948c == false) goto L11;
        float r43 = 1.0f;
    L12:
        Float r13 = new Float(r43);
        this.f4946a = 1;
        u.l0 r44 = this.f4949d;
        if (C1750c.b(this.f4947b, r13, r44, this) != r02) goto L15;
        return r02;
    L11:
        r43 = 0.0f;
        goto L12
    }
}
