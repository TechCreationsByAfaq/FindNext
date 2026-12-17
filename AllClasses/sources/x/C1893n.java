package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1893n extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16609a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1897p f16610b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v.f0 f16611c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.e f16612d;

    public C1893n(C1897p r12, v.f0 r22, B5.e r32, InterfaceC1690d r42) {
        this.f16610b = r12;
        this.f16611c = r22;
        this.f16612d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        v.f0 r02 = this.f16611c;
        B5.e r12 = this.f16612d;
        return new C1893n(this.f16610b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1893n) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16609a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r10);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r10);
        C1897p r102 = this.f16610b;
        v.i0 r52 = r102.f16626c;
        C1895o r7 = r102.f16625b;
        C1891m r6 = new C1891m(r102, this.f16612d, null);
        this.f16609a = 1;
        r52.getClass();
        if (L5.F.h(new v.h0(this.f16611c, r52, r6, r7, null), this) != r02) goto L12;
        return r02;
    }
}
