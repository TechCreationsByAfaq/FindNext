package a2;

import S.C0475i0;
import android.content.Context;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class F extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f7745a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f7746b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7747c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f7748d;

    public F(String r12, Context r22, InterfaceC1690d r32) {
        this.f7747c = r12;
        this.f7748d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        F r02 = new F(this.f7747c, this.f7748d, r52);
        r02.f7746b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((F) create((C0475i0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f7745a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        C0475i0 r03 = (C0475i0) this.f7746b;
        K2.h.R(r8);
    L14:
        r03.setValue(r8);
    L16:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        C0475i0 r82 = (C0475i0) this.f7746b;
        r82.setValue(null);
        String r32 = this.f7747c;
        if (r32 == null) goto L16;
        S5.e r42 = L5.P.f3565a;
        S5.d r43 = S5.d.f6792a;
        E r52 = new E(r32, this.f7748d, null);
        this.f7746b = r82;
        this.f7745a = 1;
        Object r13 = L5.F.G(r43, r52, this);
        if (r13 != r02) goto L13;
        return r02;
    L13:
        r03 = r82;
        r8 = r13;
        goto L14
    }
}
