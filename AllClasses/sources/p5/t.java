package P5;

import L5.C0319x;
import L5.F;
import O5.InterfaceC0383i;
import o5.C1510j;
import o5.C1514n;
import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import u5.InterfaceC1784d;

/* loaded from: classes.dex */
public final class t extends AbstractC1783c implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0383i f5642a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1696j f5643b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5644c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC1696j f5645d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1690d f5646e;

    public t(InterfaceC0383i r42, InterfaceC1696j r52) {
        super(r.f5640a, C1697k.f15469a);
        this.f5642a = r42;
        this.f5643b = r52;
        this.f5644c = ((Number) r52.fold(0, new C0319x(3, 0))).intValue();
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r22, InterfaceC1690d r32) {
        Object r23 = c(r32, r22);     // Catch: Throwable -> L8
        if (r23 != EnumC1740a.f15587a) goto L7;
        return r23;
    L7:
        return C1514n.f14137a;
    L8:
        th = move-exception;
        this.f5645d = new p(th, r32.getContext());
        throw th;
    }

    public final Object c(InterfaceC1690d r52, Object r6) {
        InterfaceC1696j r02 = r52.getContext();
        F.j(r02);
        InterfaceC1696j r12 = this.f5645d;
        if (r12 != r02) goto L5;
    L13:
        this.f5646e = r52;
        u r53 = v.f5648a;
        InterfaceC0383i r03 = this.f5642a;
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        r53.getClass();
        Object r54 = r03.b(r6, this);
        if (kotlin.jvm.internal.l.c(r54, EnumC1740a.f15587a) == true) goto L16;
        this.f5646e = null;
    L16:
        return r54;
    L5:
        if ((r12 instanceof p) == true) goto L12;
        if (((Number) r02.fold(0, new K5.n(1, this))).intValue() != this.f5644c) goto L10;
        this.f5645d = r02;
        goto L13
    L10:
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f5643b + ",\n\t\tbut emission happened in " + r02 + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    L12:
        throw new IllegalStateException(K5.g.b0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((p) r12).f5639b + ", but then emission attempt of value '" + r6 + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // u5.AbstractC1781a, u5.InterfaceC1784d
    public final InterfaceC1784d getCallerFrame() {
        InterfaceC1690d r02 = this.f5646e;
        if ((r02 instanceof InterfaceC1784d) == true) goto L7;
        return null;
    L7:
        return (InterfaceC1784d) r02;
    }

    @Override // u5.AbstractC1783c, s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        InterfaceC1696j r02 = this.f5645d;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return C1697k.f15469a;
    }

    @Override // u5.AbstractC1781a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        Throwable r02 = C1510j.a(r42);
        if (r02 == null) goto L5;
        this.f5645d = new p(r02, getContext());
    L5:
        InterfaceC1690d r03 = this.f5646e;
        if (r03 == null) goto L9;
        r03.resumeWith(r42);
    L9:
        return EnumC1740a.f15587a;
    }
}
