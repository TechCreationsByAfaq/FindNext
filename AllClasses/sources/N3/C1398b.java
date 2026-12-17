package n3;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: n3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1398b extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13620a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f13621b;

    public C1398b(B5.c r12, InterfaceC1690d r22) {
        this.f13621b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1398b r02 = new C1398b(this.f13621b, r42);
        r02.f13620a = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C1398b r13 = (C1398b) create((H1.b) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r22);
        H1.b r23 = (H1.b) this.f13620a;
        this.f13621b.invoke(r23);
        return C1514n.f14137a;
    }
}
