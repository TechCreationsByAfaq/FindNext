package O5;

import o5.C1514n;
import s5.C1697k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class y extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4761a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f4762b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0382h f4763c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P5.b f4764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4765e;

    /* JADX WARN: Multi-variable type inference failed */
    public y(O r12, InterfaceC0382h r22, z r32, Object r42, InterfaceC1690d r52) {
        this.f4762b = r12;
        this.f4763c = r22;
        this.f4764d = (P5.b) r32;
        this.f4765e = r42;
        super(2, r52);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [O5.z, P5.b] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        ?? r32 = this.f4764d;
        Object r42 = this.f4765e;
        return new y(this.f4762b, this.f4763c, r32, r42, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((y) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [O5.i, O5.z, P5.b] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r20) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f4761a;
        C1514n r32 = C1514n.f14137a;
        InterfaceC0382h r42 = this.f4763c;
        ?? r52 = this.f4764d;
        if (r22 == 0) goto L13;
        if (r22 == 1) goto L12;
        if (r22 == 2) goto L11;
        if (r22 == 3) goto L12;
        if (r22 == 4) goto L12;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r20);
    L23:
        this.f4761a = 3;
        if (r42.k(r52, this) != r12) goto L35;
        return r12;
    L35:
        return r32;
    L12:
        K2.h.R(r20);
        goto L35
    L13:
        K2.h.R(r20);
        C0381g r23 = L.f4661a;
        O r10 = this.f4762b;
        if (r10 != r23) goto L19;
        this.f4761a = 1;
        if (r42.k(r52, this) != r12) goto L35;
        return r12;
    L19:
        if (r10 != L.f4662b) goto L26;
        P5.y r24 = r52.f();
        w r7 = new w(2, null);
        this.f4761a = 2;
        if (H.j(r24, r7, this) != r12) goto L23;
        return r12;
    L26:
        P5.y r122 = r52.f();
        M r11 = new M(r10, null);
        int r25 = AbstractC0392s.f4741a;
        C1697k r16 = C1697k.f15469a;
        N5.a r18 = N5.a.f4295a;
        InterfaceC0382h r15 = H.h(H.h(new I.v(new P5.n(r11, r122, r16, -2, r18), new N(2, null))));
        x r26 = new x(r42, r52, this.f4765e, null);
        this.f4761a = 4;
        Object r27 = H.e(new P5.n(new r(r26, null), r15, r16, -2, r18), 0).k(P5.s.f5641a, this);
        if (r27 == r12) goto L30;
        r27 = r32;
    L30:
        if (r27 == r12) goto L33;
        r27 = r32;
    L33:
        if (r27 != r12) goto L35;
        return r12;
    }
}
