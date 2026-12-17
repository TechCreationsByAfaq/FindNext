package u;

import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: u.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1748a extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public C1760m f15677a;

    /* renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.t f15678b;

    /* renamed from: c, reason: collision with root package name */
    public int f15679c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1750c f15680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15681e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f15682f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f15683l;

    public C1748a(C1750c r12, Object r22, a0 r32, long r42, InterfaceC1690d r6) {
        this.f15680d = r12;
        this.f15681e = r22;
        this.f15682f = r32;
        this.f15683l = r42;
        super(1, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r9) {
        a0 r32 = this.f15682f;
        return new C1748a(this.f15680d, this.f15681e, r32, this.f15683l, r9);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((C1748a) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15679c;
        int r10 = 1;
        C1750c r11 = this.f15680d;
        if (r12 == 0) goto L12;
        if (r12 != 1) goto L11;
        kotlin.jvm.internal.t r03 = this.f15678b;
        C1760m r13 = this.f15677a;
        K2.h.R(r22);     // Catch: CancellationException -> L8
    L20:
        if (r03.f12977a == true) goto L23;
        r10 = 2;
    L23:
        C1760m r04 = r11.f15698c;     // Catch: CancellationException -> L8
        r04.f15791c.d();     // Catch: CancellationException -> L8
        r04.f15792d = Long.MIN_VALUE;     // Catch: CancellationException -> L8
        Boolean r05 = Boolean.FALSE;     // Catch: CancellationException -> L8
        r11.f15699d.setValue(r05);     // Catch: CancellationException -> L8
        return new C1757j(r13, r10);
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        K2.h.R(r22);
        C1760m r14 = r11.f15698c;     // Catch: CancellationException -> L8
        r14.f15791c = (r) r11.f15696a.f15795a.invoke(this.f15681e);     // Catch: CancellationException -> L8
        a0 r23 = this.f15682f;
        Object r15 = r23.f15686c;     // Catch: CancellationException -> L8
        r11.f15700e.setValue(r15);     // Catch: CancellationException -> L8
        Boolean r16 = Boolean.TRUE;     // Catch: CancellationException -> L8
        r11.f15699d.setValue(r16);     // Catch: CancellationException -> L8
        C1760m r17 = r11.f15698c;     // Catch: CancellationException -> L8
        Object r142 = r17.f15790b.getValue();     // Catch: CancellationException -> L8
        r r152 = AbstractC1751d.h(r17.f15791c);     // Catch: CancellationException -> L8
        long r32 = r17.f15792d;     // Catch: CancellationException -> L8
        boolean r52 = r17.f15794f;     // Catch: CancellationException -> L8
        C1760m r6 = new C1760m(r17.f15789a, r142, r152, r32, Long.MIN_VALUE, r52);     // Catch: CancellationException -> L8
        kotlin.jvm.internal.t r122 = new kotlin.jvm.internal.t();     // Catch: CancellationException -> L8
        long r33 = this.f15683l;     // Catch: CancellationException -> L8
        A.e0 r53 = new A.e0(r11, r6, r122, 12);     // Catch: CancellationException -> L8
        this.f15677a = r6;     // Catch: CancellationException -> L8
        this.f15678b = r122;     // Catch: CancellationException -> L8
        this.f15679c = 1;     // Catch: CancellationException -> L8
        if (AbstractC1751d.c(r6, r23, r33, r53, this) != r02) goto L18;
        return r02;
    L18:
        r03 = r122;
        r13 = r6;
    L8:
        e = move-exception;
        C1760m r18 = r11.f15698c;
        r18.f15791c.d();
        r18.f15792d = Long.MIN_VALUE;
        Boolean r19 = Boolean.FALSE;
        r11.f15699d.setValue(r19);
        throw e;
    }
}
