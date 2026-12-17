package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1891m extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16601a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16602b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1897p f16603c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.e f16604d;

    public C1891m(C1897p r12, B5.e r22, InterfaceC1690d r32) {
        this.f16603c = r12;
        this.f16604d = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C1891m r02 = new C1891m(this.f16603c, this.f16604d, r52);
        r02.f16602b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1891m) create((U) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16601a;
        C1897p r32 = this.f16603c;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L10;
        K2.h.R(r6);     // Catch: Throwable -> L7
    L15:
        r32.f16627d.setValue(Boolean.FALSE);
        return C1514n.f14137a;
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r6);
        U r62 = (U) this.f16602b;
        r32.f16627d.setValue(Boolean.TRUE);
        B5.e r13 = this.f16604d;     // Catch: Throwable -> L7
        this.f16601a = 1;     // Catch: Throwable -> L7
        if (r13.invoke(r62, this) != r02) goto L15;
        return r02;
    L7:
        th = move-exception;
        r32.f16627d.setValue(Boolean.FALSE);
        throw th;
    }
}
