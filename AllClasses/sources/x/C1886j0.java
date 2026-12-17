package x;

import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1886j0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16565a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f16566b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16567c;

    public C1886j0(C1888k0 r12, InterfaceC1690d r22) {
        this.f16567c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1886j0 r02 = new C1886j0(this.f16567c, r42);
        r02.f16566b = ((C1243c) r32).f12873a;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        long r02 = ((C1243c) r42).f12873a;
        C1888k0 r22 = this.f16567c;
        C1886j0 r43 = new C1886j0(r22, (InterfaceC1690d) r52);
        r43.f16566b = r02;
        return r43.invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16565a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L11:
        return r6;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        long r32 = this.f16566b;
        C1903s0 r62 = this.f16567c.f16585H;
        this.f16565a = 1;
        r6 = androidx.compose.foundation.gestures.a.a(r62, r32, this);
        if (r6 != r02) goto L11;
        return r02;
    }
}
