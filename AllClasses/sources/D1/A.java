package D1;

import L5.C0316u;
import O5.InterfaceC0382h;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class A extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f1327a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q f1328b;

    public A(Q r12, InterfaceC1690d r22) {
        this.f1328b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new A(this.f1328b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((A) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1327a;
        C1514n r22 = C1514n.f14137a;
        Q r32 = this.f1328b;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r7);
    L19:
        return r22;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r7);
    L16:
        InterfaceC0382h r72 = O5.H.e(r32.h().f1489c, -1);
        C0168z r13 = new C0168z(r32, 0);
        this.f1327a = 2;
        if (r72.k(r13, this) != r02) goto L19;
        return r02;
    L10:
        K2.h.R(r7);
        this.f1327a = 1;
        Object r73 = ((C0316u) r32.f1403i.f650d).p(this);
        if (r73 == r02) goto L14;
        r73 = r22;
    L14:
        if (r73 != r02) goto L16;
        return r02;
    }
}
