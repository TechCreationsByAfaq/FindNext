package G;

import A.C0016j;
import i0.C1180c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x.AbstractC1851B;
import x.C1909y;
import x.C1910z;
import x0.C1911A;

/* loaded from: classes.dex */
public final class Y extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2407a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1911A f2408b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f2409c;

    public Y(C1911A r12, f0 r22, InterfaceC1690d r32) {
        this.f2408b = r12;
        this.f2409c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new Y(this.f2408b, this.f2409c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((Y) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r18) {
        EnumC1740a r32 = EnumC1740a.f15587a;
        int r42 = this.f2407a;
        C1514n r52 = C1514n.f14137a;
        if (r42 == 0) goto L8;
        if (r42 != 1) goto L7;
        K2.h.R(r18);
    L20:
        return r52;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r18);
        this.f2407a = 1;
        f0 r6 = this.f2409c;
        C0228a0 r43 = new C0228a0(r6, 0);
        C0230b0 r7 = new C0230b0(r6, 0);
        C0230b0 r14 = new C0230b0(r6, 1);
        C0016j r13 = new C0016j(r6, 9);
        float r12 = AbstractC1851B.f16381a;
        A.A0 r122 = new A.A0(r43, 4);
        C1180c r15 = new C1180c(r7, 11);
        C1910z r16 = new C1910z(C1909y.f16680a, new kotlin.jvm.internal.w(), null, r122, r13, r14, r15, null);
        Object r17 = AbstractC1816w.c(this.f2408b, r16, this);
        if (r17 == r32) goto L12;
        r17 = r52;
    L12:
        if (r17 == r32) goto L15;
        r17 = r52;
    L15:
        if (r17 == r32) goto L18;
        r17 = r52;
    L18:
        if (r17 != r32) goto L20;
        return r32;
    }
}
