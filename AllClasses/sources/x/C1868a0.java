package x;

import E0.C0173b0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u5.AbstractC1789i;

/* renamed from: x.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1868a0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16511a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1903s0 f16513c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f16514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.u f16515e;

    public C1868a0(C1903s0 r12, long r22, kotlin.jvm.internal.u r42, InterfaceC1690d r52) {
        this.f16513c = r12;
        this.f16514d = r22;
        this.f16515e = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        long r22 = this.f16514d;
        kotlin.jvm.internal.u r42 = this.f16515e;
        C1868a0 r6 = new C1868a0(this.f16513c, r22, r42, r9);
        r6.f16512b = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1868a0) create((C1898p0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16511a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r8);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        C1898p0 r82 = (C1898p0) this.f16512b;
        C1903s0 r13 = this.f16513c;
        float r32 = r13.f(this.f16514d);
        C0173b0 r42 = new C0173b0(this.f16515e, r13, r82, 7);
        this.f16511a = 1;
        if (AbstractC1751d.d(r32, null, r42, this, 12) != r02) goto L12;
        return r02;
    }
}
