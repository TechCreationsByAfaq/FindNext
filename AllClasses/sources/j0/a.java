package J0;

import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class a extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f3066a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f3067b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f3068c;

    public a(f r12, Runnable r22, InterfaceC1690d r32) {
        this.f3067b = r12;
        this.f3068c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new a(this.f3067b, this.f3068c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((a) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3066a;
        f r22 = this.f3067b;
        C1514n r32 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L14:
        k r62 = r22.f3091c;
        Boolean r03 = Boolean.FALSE;
        r62.f3102a.setValue(r03);
        this.f3068c.run();
        return r32;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        i r63 = r22.f3093e;
        this.f3066a = 1;
        Object r64 = r63.b(0.0f - r63.f3100b, this);
        if (r64 == r02) goto L12;
        r64 = r32;
    L12:
        if (r64 != r02) goto L14;
        return r02;
    }
}
