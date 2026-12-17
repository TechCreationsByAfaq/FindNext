package D1;

import java.util.concurrent.atomic.AtomicInteger;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class P extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.v f1389a;

    /* renamed from: b, reason: collision with root package name */
    public int f1390b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1391c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.v f1392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f1393e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1394f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f1395l;

    public P(kotlin.jvm.internal.v r12, Q r22, Object r32, boolean r42, InterfaceC1690d r52) {
        this.f1392d = r12;
        this.f1393e = r22;
        this.f1394f = r32;
        this.f1395l = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        P r6 = new P(this.f1392d, this.f1393e, this.f1394f, this.f1395l, r9);
        r6.f1391c = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((P) create((a0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1390b;
        kotlin.jvm.internal.v r22 = this.f1392d;
        Object r32 = this.f1394f;
        Q r42 = this.f1393e;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r9);
    L18:
        if (this.f1395l == false) goto L25;
        C2.f r92 = r42.f1402h;
        if (r32 == null) goto L22;
        int r13 = r32.hashCode();
    L23:
        r92.w(new C0147d(r32, r13, r22.f12979a));
        goto L25
    L22:
        r13 = 0;
    L25:
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        kotlin.jvm.internal.v r14 = this.f1389a;
        a0 r6 = (a0) this.f1391c;
        K2.h.R(r9);
    L14:
        r14.f12979a = ((Number) r9).intValue();
        this.f1391c = null;
        this.f1389a = null;
        this.f1390b = 2;
        if (r6.b(r32, this) != r02) goto L18;
        return r02;
    L10:
        K2.h.R(r9);
        a0 r93 = (a0) this.f1391c;
        j0 r15 = r42.h();
        this.f1391c = r93;
        this.f1389a = r22;
        this.f1390b = 1;
        Integer r62 = new Integer(((AtomicInteger) r15.f1488b.f3528b).incrementAndGet());
        if (r62 != r02) goto L13;
        return r02;
    L13:
        r14 = r22;
        r6 = r93;
        r9 = r62;
        goto L14
    }
}
