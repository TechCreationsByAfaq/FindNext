package O;

import O5.G;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class g extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4392a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4393b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z.j f4394c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0344a f4395d;

    public g(z.j r12, C0344a r22, InterfaceC1690d r32) {
        this.f4394c = r12;
        this.f4395d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        g r02 = new g(this.f4394c, this.f4395d, r52);
        r02.f4393b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((g) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4392a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L8;
        K2.h.R(r7);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r7);
        L5.D r72 = (L5.D) this.f4393b;
        G r13 = this.f4394c.f17128a;
        K.E r32 = new K.E(1, this.f4395d, r72);
        this.f4392a = 1;
        r13.getClass();
        G.i(r13, r32, this);
        return r02;
    }
}
