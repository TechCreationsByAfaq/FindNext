package Q4;

import D1.C0162t;
import K.E;
import L5.D;
import O5.InterfaceC0382h;
import o.v1;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class c extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5874a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0382h f5875b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f5876c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f5877d;

    public c(InterfaceC0382h r12, r r22, v1 r32, InterfaceC1690d r42) {
        this.f5875b = r12;
        this.f5876c = r22;
        this.f5877d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        r r02 = this.f5876c;
        v1 r12 = this.f5877d;
        return new c(this.f5875b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((c) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5874a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L14:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        E r72 = new E(6, this.f5876c, this.f5877d);
        this.f5874a = 1;
        C0162t r13 = new C0162t(r72, 1);
        Object r73 = this.f5875b.k(r13, this);
        if (r73 == r02) goto L12;
        r73 = r22;
    L12:
        if (r73 != r02) goto L14;
        return r02;
    }
}
