package n3;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: n3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1402f extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13630a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H1.e f13631b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f13632c;

    public C1402f(H1.e r12, Long r22, InterfaceC1690d r32) {
        this.f13631b = r12;
        this.f13632c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        Long r12 = this.f13632c;
        C1402f r02 = new C1402f(this.f13631b, r12, r52);
        r02.f13630a = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C1402f r13 = (C1402f) create((H1.b) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r32);
        H1.b r33 = (H1.b) this.f13630a;
        Long r03 = this.f13632c;
        r33.d(this.f13631b, r03);
        return C1514n.f14137a;
    }
}
