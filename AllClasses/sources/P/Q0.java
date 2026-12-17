package P;

import E0.C0187g;
import E0.C0214t0;
import E0.InterfaceC0184f;
import L5.C0309n;
import android.os.Build;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.AbstractC1756i;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class Q0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4943a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0 f4944b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0184f f4945c;

    public Q0(T0 r12, InterfaceC0184f r22, InterfaceC1690d r32) {
        this.f4944b = r12;
        this.f4945c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new Q0(this.f4944b, this.f4945c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((Q0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4943a;
        T0 r32 = this.f4944b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r11);
    L37:
        C0309n r112 = r32.f4960b;
        if (r112.w() == false) goto L41;
        r112.resumeWith(e1.f5095a);
    L41:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r11);
        if (r32 == null) goto L41;
        r32.f4959a.getClass();
        int r113 = AbstractC1756i.e(1);
        long r42 = Long.MAX_VALUE;
        if (r113 == 0) goto L19;
        if (r113 != 1) goto L14;
        long r6 = 10000;
    L20:
        InterfaceC0184f r114 = this.f4945c;
        if (r114 == null) goto L34;
        C0187g r115 = (C0187g) r114;
        if (r6 >= 2147483647L) goto L34;
        if (Build.VERSION.SDK_INT < 29) goto L32;
        int r116 = C0214t0.f2121a.a(r115.f2041a, (int) r6, 3);
        if (r116 == Integer.MAX_VALUE) goto L33;
        r42 = r116;
    L33:
        r6 = r42;
        goto L34
    L32:
        r42 = r6;
    L34:
        this.f4943a = 1;
        if (L5.F.i(r6, this) != r02) goto L37;
        return r02;
    L14:
        if (r113 != 2) goto L17;
        r6 = Long.MAX_VALUE;
        goto L20
    L17:
        throw new I0.f();
    L19:
        r6 = 4000;
        goto L20
    }
}
