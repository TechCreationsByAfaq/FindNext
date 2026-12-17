package D1;

import O5.C0387m;
import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: D1.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0163u extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public C0147d f1533a;

    /* renamed from: b, reason: collision with root package name */
    public int f1534b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1535c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f1536d;

    public C0163u(Q r12, InterfaceC1690d r22) {
        this.f1536d = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0163u r02 = new C0163u(this.f1536d, r42);
        r02.f1535c = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0163u) create((InterfaceC0383i) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r13 = this.f1534b;
        C1514n r22 = C1514n.f14137a;
        Q r52 = this.f1536d;
        if (r13 == 0) goto L12;
        if (r13 == 1) goto L11;
        if (r13 == 2) goto L10;
        if (r13 != 3) goto L9;
        K2.h.R(r12);
    L36:
        return r22;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        k0 r14 = this.f1533a;
        InterfaceC0383i r42 = (InterfaceC0383i) this.f1535c;
        K2.h.R(r12);
    L28:
        O5.S r122 = (O5.S) r52.f1402h.f898b;
        int r10 = 20;
        int r8 = 22;
        C0387m r53 = new C0387m(new C.y(new I.v(new I.v(r8, new I.v(r10, new C0158o(r52, null), r122), new C0159p(2, null)), new C0160q(r14, null)), 1), new r(r52, null));
        this.f1535c = null;
        this.f1533a = null;
        this.f1534b = 3;
        if ((r42 instanceof O5.U) == true) goto L38;
        Object r123 = r53.k(r42, this);
        if (r123 == r02) goto L34;
        r123 = r22;
    L34:
        if (r123 != r02) goto L36;
        return r02;
    L38:
        throw ((O5.U) r42).f4680a;
    L11:
        InterfaceC0383i r15 = (InterfaceC0383i) this.f1535c;
        K2.h.R(r12);
        r42 = r15;
    L16:
        r14 = (k0) r12;
        if ((r14 instanceof C0147d) == false) goto L22;
        Object r124 = ((C0147d) r14).f1446b;
        this.f1535c = r42;
        this.f1533a = (C0147d) r14;
        this.f1534b = 2;
        if (r42.b(r124, this) != r02) goto L28;
        return r02;
    L22:
        if ((r14 instanceof l0) == true) goto L42;
        if ((r14 instanceof d0) == true) goto L40;
        if ((r14 instanceof b0) == false) goto L28;
        return r22;
    L40:
        throw ((d0) r14).f1448b;
    L42:
        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
    L12:
        K2.h.R(r12);
        InterfaceC0383i r125 = (InterfaceC0383i) this.f1535c;
        this.f1535c = r125;
        this.f1534b = 1;
        Object r16 = L5.F.G(r52.f1398c.d(), new I(r52, null), this);
        if (r16 != r02) goto L15;
        return r02;
    L15:
        r42 = r125;
        r12 = r16;
        goto L16
    }
}
