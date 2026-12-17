package v;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class J extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f15925a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z.j f15926b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z.i f15927c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ L5.S f15928d;

    public J(z.j r12, z.i r22, L5.S r32, InterfaceC1690d r42) {
        this.f15926b = r12;
        this.f15927c = r22;
        this.f15928d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        z.i r02 = this.f15927c;
        L5.S r12 = this.f15928d;
        return new J(this.f15926b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((J) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15925a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L11:
        L5.S r43 = this.f15928d;
        if (r43 == null) goto L15;
        r43.a();
    L15:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f15925a = 1;
        z.i r44 = this.f15927c;
        if (this.f15926b.a(r44, this) != r02) goto L11;
        return r02;
    }
}
