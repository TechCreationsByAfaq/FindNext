package v;

import L5.InterfaceC0302j0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1694h;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x.C1891m;
import x.C1895o;

/* loaded from: classes.dex */
public final class h0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public U5.a f16007a;

    /* renamed from: b, reason: collision with root package name */
    public Object f16008b;

    /* renamed from: c, reason: collision with root package name */
    public C1895o f16009c;

    /* renamed from: d, reason: collision with root package name */
    public i0 f16010d;

    /* renamed from: e, reason: collision with root package name */
    public int f16011e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f16012f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f0 f16013l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i0 f16014m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1891m f16015n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1895o f16016o;

    public h0(f0 r12, i0 r22, C1891m r32, C1895o r42, InterfaceC1690d r52) {
        this.f16013l = r12;
        this.f16014m = r22;
        this.f16015n = r32;
        this.f16016o = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        C1891m r32 = this.f16015n;
        C1895o r42 = this.f16016o;
        h0 r6 = new h0(this.f16013l, this.f16014m, r32, r42, r9);
        r6.f16012f = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((h0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        ?? r12 = this.f16011e;
        if (r12 == 0) goto L14;
        if (r12 == 1) goto L13;
        if (r12 != 2) goto L12;
        i0 r03 = (i0) this.f16008b;
        U5.a r13 = this.f16007a;
        g0 r22 = (g0) this.f16012f;
        K2.h.R(r11);     // Catch: Throwable -> L9
    L34:
        AtomicReference r04 = r03.f16020a;     // Catch: Throwable -> L51
    L36:
        if (r04.compareAndSet(r22, null) == true) goto L40;
        if (r04.get() == r22) goto L36;
    L40:
        ((U5.d) r13).e(null);
        return r11;
    L9:
        Throwable th = th;
    L44:
        AtomicReference r05 = r03.f16020a;     // Catch: Throwable -> L51
    L46:
        if (r05.compareAndSet(r22, null) == true) goto L50;
        if (r05.get() == r22) goto L46;
    L50:
        throw th;     // Catch: Throwable -> L51
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        i0 r14 = this.f16010d;
        C1895o r32 = this.f16009c;
        B5.e r52 = (B5.e) this.f16008b;
        U5.a r6 = this.f16007a;
        g0 r7 = (g0) this.f16012f;
        K2.h.R(r11);
        i0 r112 = r14;
        r13 = r6;
    L57:
        this.f16012f = r7;     // Catch: Throwable -> L42
        this.f16007a = r13;     // Catch: Throwable -> L42
        this.f16008b = r112;     // Catch: Throwable -> L42
        this.f16009c = null;     // Catch: Throwable -> L42
        this.f16010d = null;     // Catch: Throwable -> L42
        this.f16011e = 2;     // Catch: Throwable -> L42
        Object r23 = r52.invoke(r32, this);     // Catch: Throwable -> L42
        if (r23 != r02) goto L33;
        return r02;
    L33:
        r03 = r112;
        r11 = r23;
        r22 = r7;
    L42:
        th = move-exception;
        r22 = r7;
        r03 = r112;
        th = th;
        goto L44
    L14:
        K2.h.R(r11);
        InterfaceC1694h r113 = ((L5.D) this.f16012f).d().get(L5.A.f3530b);
        kotlin.jvm.internal.l.d(r113);
        f0 r53 = this.f16013l;
        g0 r15 = new g0(r53, (InterfaceC0302j0) r113);
    L15:
        r112 = this.f16014m;
        AtomicReference r54 = r112.f16020a;
        g0 r62 = (g0) r54.get();
        if (r62 == null) goto L23;
        if (r15.f16004a.compareTo(r62.f16004a) >= 0) goto L23;
        throw new CancellationException("Current mutation had a higher priority");
    L23:
        if (r54.compareAndSet(r62, r15) == true) goto L24;
        if (r54.get() == r62) goto L23;
    L24:
        if (r62 == null) goto L26;
        P5.o r55 = new P5.o("Mutation interrupted", 4);
        r62.f16005b.cancel(r55);
    L26:
        this.f16012f = r15;
        U5.d r56 = r112.f16021b;
        this.f16007a = r56;
        C1891m r63 = this.f16015n;
        this.f16008b = r63;
        C1895o r72 = this.f16016o;
        this.f16009c = r72;
        this.f16010d = r112;
        this.f16011e = 1;
        if (r56.c(this) != r02) goto L29;
        return r02;
    L29:
        r32 = r72;
        r7 = r15;
        r13 = r56;
        r52 = r63;
    L51:
        th = move-exception;
        ((U5.d) r12).e(null);
        throw th;
    }
}
