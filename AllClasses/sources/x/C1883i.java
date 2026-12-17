package x;

import C.C0109k;
import L5.InterfaceC0302j0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1883i extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16550a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16551b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S0 f16552c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1887k f16553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1873d f16554e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0302j0 f16555f;

    public C1883i(S0 r12, C1887k r22, InterfaceC1873d r32, InterfaceC0302j0 r42, InterfaceC1690d r52) {
        this.f16552c = r12;
        this.f16553d = r22;
        this.f16554e = r32;
        this.f16555f = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        InterfaceC1873d r32 = this.f16554e;
        InterfaceC0302j0 r42 = this.f16555f;
        C1883i r6 = new C1883i(this.f16552c, this.f16553d, r32, r42, r9);
        r6.f16551b = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1883i) create((C1898p0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16550a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r9);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r9);
        C1898p0 r92 = (C1898p0) this.f16551b;
        InterfaceC1873d r13 = this.f16554e;
        C1887k r32 = this.f16553d;
        float r42 = C1887k.u0(r32, r13);
        S0 r52 = this.f16552c;
        r52.f16499e = r42;
        A.e0 r43 = new A.e0(r32, this.f16555f, r92, 13);
        C0109k r93 = new C0109k(r32, r52, r13, 8);
        this.f16550a = 1;
        if (r52.a(r43, r93, this) != r02) goto L12;
        return r02;
    }
}
