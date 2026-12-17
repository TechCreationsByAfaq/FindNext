package n3;

import L5.D;
import O5.H;
import O5.InterfaceC0382h;
import o5.C1514n;
import p5.C1554t;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: n3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1400d extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f13625a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1404h f13626b;

    public C1400d(C1404h r12, InterfaceC1690d r22) {
        this.f13626b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new C1400d(this.f13626b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1400d) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f13625a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L11:
        H1.b r43 = (H1.b) r42;
        if (r43 == null) goto L15;
        return r43.a();
    L15:
        return C1554t.f14915a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        InterfaceC0382h r44 = this.f13626b.f13640c.b();
        this.f13625a = 1;
        r42 = H.k(r44, this);
        if (r42 != r02) goto L11;
        return r02;
    }
}
