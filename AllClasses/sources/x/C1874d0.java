package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1874d0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16528a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16529b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f16530c;

    public C1874d0(C1888k0 r12, long r22, InterfaceC1690d r42) {
        this.f16529b = r12;
        this.f16530c = r22;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new C1874d0(this.f16529b, this.f16530c, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1874d0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16528a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r9);
    L26:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r9);
        C1903s0 r92 = this.f16529b.f16585H;
        this.f16528a = 1;
        EnumC1865P r13 = r92.f16645d;
        EnumC1865P r42 = EnumC1865P.f16472b;
        long r6 = this.f16530c;
        if (r13 != r42) goto L11;
        long r32 = Y0.o.a(r6, 0.0f, 0.0f, 1);
    L12:
        C1900q0 r14 = new C1900q0(r92, null);
        v.m0 r52 = r92.f16643b;
        if (r52 != null) goto L15;
    L22:
        C1900q0 r93 = new C1900q0(r14.f16635d, this);
        r93.f16634c = r32;
        Object r94 = r93.invokeSuspend(r22);
        if (r94 == r02) goto L24;
    L21:
        r94 = r22;
    L24:
        if (r94 != r02) goto L26;
        return r02;
    L15:
        if (r92.f16642a.c() == false) goto L17;
    L18:
        r94 = r52.c(r32, r14, this);
        if (r94 != r02) goto L21;
    L17:
        if (r92.f16642a.a() == false) goto L22;
    L11:
        r32 = Y0.o.a(r6, 0.0f, 0.0f, 2);
        goto L12
    }
}
