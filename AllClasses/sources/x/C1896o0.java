package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1896o0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public C1903s0 f16616a;

    /* renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.w f16617b;

    /* renamed from: c, reason: collision with root package name */
    public long f16618c;

    /* renamed from: d, reason: collision with root package name */
    public int f16619d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f16620e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1903s0 f16621f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.w f16622l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f16623m;

    public C1896o0(C1903s0 r12, kotlin.jvm.internal.w r22, long r32, InterfaceC1690d r52) {
        this.f16621f = r12;
        this.f16622l = r22;
        this.f16623m = r32;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        kotlin.jvm.internal.w r22 = this.f16622l;
        long r32 = this.f16623m;
        C1896o0 r6 = new C1896o0(this.f16621f, r22, r32, r9);
        r6.f16620e = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1896o0) create((C1898p0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r13 = this.f16619d;
        EnumC1865P r22 = EnumC1865P.f16472b;
        if (r13 == 0) goto L8;
        if (r13 != 1) goto L7;
        long r03 = this.f16618c;
        kotlin.jvm.internal.w r42 = this.f16617b;
        C1903s0 r52 = this.f16616a;
        C1903s0 r6 = (C1903s0) this.f16620e;
        K2.h.R(r12);
    L16:
        float r122 = r6.c(((Number) r12).floatValue());
        if (r52.f16645d != r22) goto L19;
        long r04 = Y0.o.a(r03, r122, 0.0f, 2);
    L20:
        r42.f12980a = r04;
        return C1514n.f14137a;
    L19:
        r04 = Y0.o.a(r03, 0.0f, r122, 1);
        goto L20
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r12);
        C1898p0 r123 = (C1898p0) this.f16620e;
        r52 = this.f16621f;
        C1894n0 r14 = new C1894n0(r52, r123);
        InterfaceC1862M r124 = r52.f16644c;
        r42 = this.f16622l;
        long r62 = r42.f12980a;
        EnumC1865P r8 = r52.f16645d;
        long r9 = this.f16623m;
        if (r8 != r22) goto L11;
        float r82 = Y0.o.b(r9);
    L12:
        float r83 = r52.c(r82);
        this.f16620e = r52;
        this.f16616a = r52;
        this.f16617b = r42;
        this.f16618c = r62;
        this.f16619d = 1;
        r12 = r124.a(r14, r83, this);
        if (r12 != r02) goto L15;
        return r02;
    L15:
        r03 = r62;
        r6 = r52;
        goto L16
    L11:
        r82 = Y0.o.c(r9);
        goto L12
    }
}
