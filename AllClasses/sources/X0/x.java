package x0;

import L5.C0309n;
import L5.D;
import L5.F;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class x extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16783a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f16784b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f16785c;

    public x(long r12, y r32, InterfaceC1690d r42) {
        this.f16784b = r12;
        this.f16785c = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new x(this.f16784b, this.f16785c, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((x) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16783a;
        long r42 = this.f16784b;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r11);
    L16:
        C0309n r112 = this.f16785c.f16788c;
        if (r112 == null) goto L20;
        r112.resumeWith(K2.h.s(new C1920i(r42)));
    L20:
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r11);
    L13:
        this.f16783a = 2;
        if (F.i(1, this) != r02) goto L16;
        return r02;
    L10:
        K2.h.R(r11);
        this.f16783a = 1;
        if (F.i(r42 - 1, this) != r02) goto L13;
        return r02;
    }
}
