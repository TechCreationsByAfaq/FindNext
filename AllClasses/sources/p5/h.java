package P5;

import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class h extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5619a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5620b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f5621c;

    public h(i r12, InterfaceC1690d r22) {
        this.f5621c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        h r02 = new h(this.f5621c, r42);
        r02.f5620b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((h) create((InterfaceC0383i) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5619a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        InterfaceC0383i r43 = (InterfaceC0383i) this.f5620b;
        this.f5619a = 1;
        if (this.f5621c.d(r43, this) != r02) goto L12;
        return r02;
    }
}
