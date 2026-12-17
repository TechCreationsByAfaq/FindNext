package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1878f0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16538a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16539b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f16540c;

    public C1878f0(C1888k0 r12, long r22, InterfaceC1690d r42) {
        this.f16539b = r12;
        this.f16540c = r22;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new C1878f0(this.f16539b, this.f16540c, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1878f0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16538a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r8);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        C1903s0 r82 = this.f16539b.f16585H;
        v.f0 r13 = v.f0.f16001b;
        C1876e0 r32 = new C1876e0(this.f16540c, null);
        this.f16538a = 1;
        if (r82.e(r13, r32, this) != r02) goto L12;
        return r02;
    }
}
