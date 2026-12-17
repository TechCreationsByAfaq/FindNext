package n3;

import D1.InterfaceC0152i;
import H1.i;
import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: n3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1403g extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f13633a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1404h f13634b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H1.e f13635c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f13636d;

    public C1403g(C1404h r12, H1.e r22, Long r32, InterfaceC1690d r42) {
        this.f13634b = r12;
        this.f13635c = r22;
        this.f13636d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        Long r02 = this.f13636d;
        return new C1403g(this.f13634b, this.f13635c, r02, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1403g) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f13633a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L11:
        return r7;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        InterfaceC0152i r72 = this.f13634b.f13640c;
        Long r32 = this.f13636d;
        C1402f r13 = new C1402f(this.f13635c, r32, null);
        this.f13633a = 1;
        r7 = r72.a(new i(r13, null), this);
        if (r7 != r02) goto L11;
        return r02;
    }
}
