package I;

import E0.T0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class w extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2904a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f2905b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0258e f2906c;

    public w(x r12, C0258e r22, InterfaceC1690d r32) {
        this.f2905b = r12;
        this.f2906c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0258e r02 = this.f2906c;
        return new w(this.f2905b, r02, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((w) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2904a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L6;
        K2.h.R(r42);
        throw new I0.f();
    L6:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r42);
        this.f2904a = 1;
        C0258e r43 = this.f2906c;
        T0.a(this.f2905b, r43, this);
        return r02;
    }
}
