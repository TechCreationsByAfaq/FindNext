package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1900q0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public long f16632a;

    /* renamed from: b, reason: collision with root package name */
    public int f16633b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f16634c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1903s0 f16635d;

    public C1900q0(C1903s0 r12, InterfaceC1690d r22) {
        this.f16635d = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1900q0 r02 = new C1900q0(this.f16635d, r42);
        r02.f16634c = ((Y0.o) r32).f7368a;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        long r02 = ((Y0.o) r42).f7368a;
        C1903s0 r22 = this.f16635d;
        C1900q0 r43 = new C1900q0(r22, (InterfaceC1690d) r52);
        r43.f16634c = r02;
        return r43.invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r6 = EnumC1740a.f15587a;
        int r02 = this.f16633b;
        C1903s0 r42 = this.f16635d;
        if (r02 == 0) goto L12;
        if (r02 == 1) goto L11;
        if (r02 == 2) goto L10;
        if (r02 != 3) goto L9;
        long r03 = this.f16632a;
        long r22 = this.f16634c;
        K2.h.R(r12);
        long r9 = r03;
        Object r04 = r12;
    L24:
        return new Y0.o(Y0.o.d(r22, Y0.o.d(r9, ((Y0.o) r04).f7368a)));
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        long r23 = this.f16632a;
        long r7 = this.f16634c;
        K2.h.R(r12);
        Object r05 = r12;
    L19:
        r9 = ((Y0.o) r05).f7368a;
        w0.d r06 = r42.f16647f;
        long r24 = Y0.o.d(r23, r9);
        this.f16634c = r7;
        this.f16632a = r9;
        this.f16633b = 3;
        r04 = r06.a(r24, r9, this);
        if (r04 != r6) goto L22;
        return r6;
    L22:
        r22 = r7;
        goto L24
    L11:
        r7 = this.f16634c;
        K2.h.R(r12);
        Object r07 = r12;
    L15:
        long r92 = Y0.o.d(r7, ((Y0.o) r07).f7368a);
        this.f16634c = r7;
        this.f16632a = r92;
        this.f16633b = 2;
        r05 = r42.b(r92, this);
        if (r05 != r6) goto L18;
        return r6;
    L18:
        r23 = r92;
        goto L19
    L12:
        K2.h.R(r12);
        r7 = this.f16634c;
        w0.d r08 = r42.f16647f;
        this.f16634c = r7;
        this.f16633b = 1;
        r07 = r08.b(r7, this);
        if (r07 != r6) goto L15;
        return r6;
    }
}
