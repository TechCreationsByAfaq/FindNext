package S;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: S.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0487o0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f6480a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6481b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0492r0 f6482c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S f6483d;

    public C0487o0(C0492r0 r12, S r22, InterfaceC1690d r32) {
        this.f6482c = r12;
        this.f6483d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C0487o0 r02 = new C0487o0(this.f6482c, this.f6483d, r52);
        r02.f6481b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0487o0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f6480a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L8;
        K2.h.R(r42);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r42);
        L5.D r43 = (L5.D) this.f6481b;
        this.f6480a = 1;
        this.f6482c.invoke(r43, this.f6483d, this);
        return r02;
    }
}
