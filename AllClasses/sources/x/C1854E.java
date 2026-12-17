package x;

import A.C0023q;
import l0.C1286n;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x0.C1911A;
import y0.C1955c;

/* renamed from: x.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1854E extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16400a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16401b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16402c;

    public C1854E(C1888k0 r12, InterfaceC1690d r22) {
        this.f16402c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1854E r02 = new C1854E(this.f16402c, r42);
        r02.f16401b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1854E) create((C1911A) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r13) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16400a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r13);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r13);
        C1911A r52 = (C1911A) this.f16401b;
        C1955c r132 = new C1955c();
        C1888k0 r42 = this.f16402c;
        C1852C r133 = new C1852C(r42, r52, new C.r(6, r42, r132), new C1286n(9, r132, r42), new C1853D(r42, 0), new C1853D(r42, 1), new C0023q(16, r132, r42), null);
        this.f16400a = 1;
        if (L5.F.h(r133, this) != r02) goto L12;
        return r02;
    }
}
