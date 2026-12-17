package v;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: v.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1819z extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public int f16106a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ x.T f16107b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f16108c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1790A f16109d;

    public C1819z(C1790A r12, InterfaceC1690d r22) {
        this.f16109d = r12;
        super(3, r22);
    }

    @Override // B5.f
    public final Object invoke(Object r42, Object r52, Object r6) {
        long r02 = ((C1243c) r52).f12873a;
        C1790A r22 = this.f16109d;
        C1819z r53 = new C1819z(r22, (InterfaceC1690d) r6);
        r53.f16107b = (x.T) r42;
        r53.f16108c = r02;
        return r53.invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16106a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r11);
    L18:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r11);
        x.T r42 = this.f16107b;
        long r52 = this.f16108c;
        C1790A r8 = this.f16109d;
        if (r8.f15898y == false) goto L18;
        this.f16106a = 1;
        z.j r7 = r8.f15894u;
        if (r7 == null) goto L15;
        Object r112 = L5.F.h(new C1798d(r42, r52, r7, r8, null), this);
        if (r112 != r02) goto L15;
    L16:
        if (r112 != r02) goto L18;
        return r02;
    L15:
        r112 = r22;
        goto L16
    }
}
