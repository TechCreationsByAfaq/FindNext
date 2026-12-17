package G;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1911A;

/* loaded from: classes.dex */
public final class H extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f2347b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f2348c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K.O f2349d;

    public H(C1911A r12, f0 r22, K.O r32, InterfaceC1690d r42) {
        this.f2347b = r12;
        this.f2348c = r22;
        this.f2349d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        f0 r12 = this.f2348c;
        K.O r22 = this.f2349d;
        H r02 = new H(this.f2347b, r12, r22, r6);
        r02.f2346a = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        H r13 = (H) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r6);
        L5.D r62 = (L5.D) this.f2346a;
        L5.E r03 = L5.E.f3536a;
        C1911A r12 = this.f2347b;
        L5.F.x(r62, null, new F(r12, this.f2348c, null), 1);
        L5.F.x(r62, null, new G(r12, this.f2349d, null), 1);
        return C1514n.f14137a;
    }
}
