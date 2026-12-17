package S;

import o5.C1514n;
import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class L0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f6360a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6361b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1696j f6362c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O5.P f6363d;

    public L0(InterfaceC1696j r12, O5.P r22, InterfaceC1690d r32) {
        this.f6362c = r12;
        this.f6363d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        L0 r02 = new L0(this.f6362c, this.f6363d, r52);
        r02.f6361b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((L0) create((C0475i0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f6360a;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 == 2) goto L9;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r7);
    L19:
        return C1514n.f14137a;
    L10:
        K2.h.R(r7);
        C0475i0 r72 = (C0475i0) this.f6361b;
        C1697k r13 = C1697k.f15469a;
        InterfaceC1696j r42 = this.f6362c;
        boolean r14 = kotlin.jvm.internal.l.c(r42, r13);
        O5.P r52 = this.f6363d;
        if (r14 == false) goto L15;
        J0 r15 = new J0(r72, 0);
        this.f6360a = 1;
        if (r52.k(r15, this) != r02) goto L19;
        return r02;
    L15:
        K0 r16 = new K0(r52, r72, null);
        this.f6360a = 2;
        if (L5.F.G(r42, r16, this) != r02) goto L19;
        return r02;
    }
}
