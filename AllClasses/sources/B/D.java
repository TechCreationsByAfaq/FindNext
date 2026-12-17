package B;

import C.C0102d;
import C.C0111m;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.f0;

/* loaded from: classes.dex */
public final class D extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f272b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f273c;

    public D(E r12, int r22, InterfaceC1690d r32) {
        this.f272b = r12;
        this.f273c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new D(this.f272b, this.f273c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((D) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f271a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L17:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C0111m r62 = this.f272b.f275t;
        this.f271a = 1;
        C0102d r63 = r62.f832a;
        r63.getClass();
        C.L r13 = new C.L(r63, this.f273c, null);
        Object r64 = r63.e(f0.f16000a, r13, this);
        if (r64 == r02) goto L12;
        r64 = r22;
    L12:
        if (r64 == r02) goto L15;
        r64 = r22;
    L15:
        if (r64 != r02) goto L17;
        return r02;
    }
}
