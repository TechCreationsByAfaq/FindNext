package P;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class I0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4897a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z.j f4898b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0.q f4899c;

    public I0(z.j r12, c0.q r22, InterfaceC1690d r32) {
        this.f4898b = r12;
        this.f4899c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new I0(this.f4898b, this.f4899c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((I0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4897a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L8;
        K2.h.R(r6);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r6);
        O5.G r62 = this.f4898b.f17128a;
        C0425p r13 = new C0425p(this.f4899c, 1);
        this.f4897a = 1;
        r62.getClass();
        O5.G.i(r62, r13, this);
        return r02;
    }
}
