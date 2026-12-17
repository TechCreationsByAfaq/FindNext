package x;

import l0.C1286n;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1872c0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16523a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16524b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1858I f16525c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1903s0 f16526d;

    public C1872c0(C1858I r12, C1903s0 r22, InterfaceC1690d r32) {
        this.f16525c = r12;
        this.f16526d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C1872c0 r02 = new C1872c0(this.f16525c, this.f16526d, r52);
        r02.f16524b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1872c0) create((C1898p0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16523a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C1286n r13 = new C1286n(10, (C1898p0) this.f16524b, this.f16526d);
        this.f16523a = 1;
        if (this.f16525c.invoke(r13, this) != r02) goto L12;
        return r02;
    }
}
