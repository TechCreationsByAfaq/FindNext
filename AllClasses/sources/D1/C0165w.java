package D1;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: D1.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0165w extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f1542a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f1543b;

    public C0165w(H r12, InterfaceC1690d r22) {
        this.f1543b = r12;
        super(1, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r32) {
        return new C0165w(this.f1543b, r32);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((C0165w) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1542a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L11:
        return r42;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f1542a = 1;
        r42 = this.f1543b.invoke(this);
        if (r42 != r02) goto L11;
        return r02;
    }
}
