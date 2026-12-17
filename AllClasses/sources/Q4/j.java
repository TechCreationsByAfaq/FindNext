package Q4;

import L5.D;
import L5.F;
import O5.InterfaceC0382h;
import o.v1;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class j extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5896a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f5897b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f5898c;

    public j(v1 r12, r r22, InterfaceC1690d r32) {
        this.f5897b = r12;
        this.f5898c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        j r02 = new j(this.f5897b, this.f5898c, r52);
        r02.f5896a = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        j r13 = (j) create((D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r7);
        D r72 = (D) this.f5896a;
        v1 r03 = this.f5897b;
        InterfaceC0382h r12 = (InterfaceC0382h) r03.f13962f;
        r r32 = this.f5898c;
        F.x(r72, null, new c(r12, r32, r03, null), 3);
        F.x(r72, null, new h(r12, r32, r03, null), 3);
        F.x(r72, null, new i(r12, r32, null), 3);
        return C1514n.f14137a;
    }
}
