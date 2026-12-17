package E0;

import L5.C0309n;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: E0.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0185f0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2038a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2039b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0188g0 f2040c;

    public C0185f0(C0188g0 r12, InterfaceC1690d r22) {
        this.f2040c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0185f0 r02 = new C0185f0(this.f2040c, r42);
        r02.f2039b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((C0185f0) create((L0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2038a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L6;
        L0 r03 = (L0) this.f2039b;
        K2.h.R(r7);
    L12:
        throw new I0.f();
    L6:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        L0 r72 = (L0) this.f2039b;
        this.f2039b = r72;
        C0188g0 r13 = this.f2040c;
        this.f2038a = 1;
        C0309n r32 = new C0309n(1, AbstractC1693g.H(this));
        r32.s();
        S0.C r22 = r13.f2043b;
        S0.w r42 = r22.f6628a;
        r42.b();
        S0.I r52 = new S0.I(r22, r42);
        r22.f6629b.set(r52);
        r32.u(new A.x0(7, r72, r13));
        if (r32.r() != r02) goto L12;
        return r02;
    }
}
