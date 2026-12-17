package P;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: P.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0427q extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5366a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z.j f5367b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0.q f5368c;

    public C0427q(z.j r12, c0.q r22, InterfaceC1690d r32) {
        this.f5367b = r12;
        this.f5368c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C0427q(this.f5367b, this.f5368c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0427q) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5366a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L8;
        K2.h.R(r6);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r6);
        O5.G r62 = this.f5367b.f17128a;
        C0425p r13 = new C0425p(this.f5368c, 0);
        this.f5366a = 1;
        r62.getClass();
        O5.G.i(r62, r13, this);
        return r02;
    }
}
