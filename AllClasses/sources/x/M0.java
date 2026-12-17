package x;

import G.C0243o;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x0.C1927p;
import x0.EnumC1919h;

/* loaded from: classes.dex */
public final class M0 extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int f16443b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16444c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ L5.D f16445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0243o f16446e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f16447f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ T f16448l;

    public M0(L5.D r12, C0243o r22, kotlin.jvm.internal.x r32, T r42, InterfaceC1690d r52) {
        this.f16445d = r12;
        this.f16446e = r22;
        this.f16447f = r32;
        this.f16448l = r42;
        super(r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        T r42 = this.f16448l;
        C0243o r22 = this.f16446e;
        M0 r6 = new M0(this.f16445d, r22, this.f16447f, r42, r9);
        r6.f16444c = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((M0) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16443b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L11:
        C1927p r62 = (C1927p) r6;
        C1514n r03 = C1514n.f14137a;
        T r13 = this.f16448l;
        L5.D r22 = this.f16445d;
        if (r62 != null) goto L15;
        L5.F.x(r22, null, new L0(r13, null), 3);
        C0243o r63 = this.f16446e;
        long r14 = ((C1927p) this.f16447f.f12981a).f16750c;
        r63.f2562b.o();
        return r03;
    L15:
        r62.a();
        L5.F.x(r22, null, new K0(r13, null), 3);
        throw null;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        x0.y r64 = (x0.y) this.f16444c;
        this.f16443b = 1;
        r6 = Q0.d(r64, EnumC1919h.f16739b, this);
        if (r6 != r02) goto L11;
        return r02;
    }
}
