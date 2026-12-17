package B;

import e0.InterfaceC1004o;
import e0.InterfaceC1006q;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.C1698l;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: B.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0035d implements InterfaceC1004o {

    /* renamed from: a, reason: collision with root package name */
    public boolean f337a;

    /* renamed from: b, reason: collision with root package name */
    public C1698l f338b;

    @Override // e0.InterfaceC1006q
    public final boolean b(B5.c r12) {
        return ((Boolean) r12.invoke(this)).booleanValue();
    }

    @Override // e0.InterfaceC1006q
    public final /* synthetic */ InterfaceC1006q e(InterfaceC1006q r12) {
        return S0.r.d(this, r12);
    }

    @Override // e0.InterfaceC1006q
    public final Object i(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    public final Object j(AbstractC1783c r6) {
        if ((r6 instanceof C0034c) == false) goto L7;
        C0034c r02 = (C0034c) r6;
        int r12 = r02.f336d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f336d = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.f334b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f336d;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        C1698l r03 = r02.f333a;
        K2.h.R(r62);
    L20:
        if (r03 == null) goto L22;
        r03.resumeWith(r32);
    L22:
        return r32;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r62);
        if (this.f337a == true) goto L22;
        C1698l r63 = this.f338b;
        r02.f333a = r63;
        r02.f336d = 1;
        C1698l r23 = new C1698l(AbstractC1693g.H(r02));
        this.f338b = r23;
        if (r23.a() != r13) goto L19;
        return r13;
    L19:
        r03 = r63;
    L7:
        r02 = new C0034c(this, r6);
        goto L8
    }
}
