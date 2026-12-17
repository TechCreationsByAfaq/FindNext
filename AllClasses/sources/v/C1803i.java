package v;

import i0.C1180c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x.A0;
import x.C1860K;
import x.Q0;
import x0.C1911A;

/* renamed from: v.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1803i extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16017a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16018b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1790A f16019c;

    public C1803i(C1790A r12, InterfaceC1690d r22) {
        this.f16019c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1803i r02 = new C1803i(this.f16019c, r42);
        r02.f16018b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1803i) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16017a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r11);
    L17:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r11);
        C1911A r52 = (C1911A) this.f16018b;
        this.f16017a = 1;
        C1790A r112 = this.f16019c;
        r112.getClass();
        C1819z r6 = new C1819z(r112, null);
        C1180c r7 = new C1180c(r112, 8);
        C1860K r113 = Q0.f16482a;
        Object r114 = L5.F.h(new A0(r52, r6, r7, new x.T(r52), null), this);
        if (r114 == r02) goto L12;
        r114 = r22;
    L12:
        if (r114 == r02) goto L15;
        r114 = r22;
    L15:
        if (r114 != r02) goto L17;
        return r02;
    }
}
