package u;

import L5.InterfaceC0302j0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1694h;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class P extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public U5.a f15637a;

    /* renamed from: b, reason: collision with root package name */
    public Object f15638b;

    /* renamed from: c, reason: collision with root package name */
    public Q f15639c;

    /* renamed from: d, reason: collision with root package name */
    public int f15640d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f15641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f15642f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f15643l;

    /* JADX WARN: Multi-variable type inference failed */
    public P(Q r12, B5.c r22, InterfaceC1690d r32) {
        this.f15642f = r12;
        this.f15643l = (AbstractC1789i) r22;
        super(2, r32);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.c, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        ?? r12 = this.f15643l;
        P r02 = new P(this.f15642f, r12, r52);
        r02.f15641e = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((P) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [B5.c] */
    /* JADX WARN: Type inference failed for: r5v5, types: [U5.a] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        ?? r12 = this.f15640d;
        if (r12 == 0) goto L15;
        if (r12 == 1) goto L13;
        if (r12 != 2) goto L12;
        Q r03 = (Q) this.f15638b;
        U5.a r13 = this.f15637a;
        O r22 = (O) this.f15641e;
        K2.h.R(r11);     // Catch: Throwable -> L9
    L35:
        AtomicReference r04 = r03.f15644a;     // Catch: Throwable -> L52
    L37:
        if (r04.compareAndSet(r22, null) == true) goto L41;
        if (r04.get() == r22) goto L37;
    L41:
        ((U5.d) r13).e(null);
        return r11;
    L9:
        Throwable th = th;
    L45:
        AtomicReference r05 = r03.f15644a;     // Catch: Throwable -> L52
    L47:
        if (r05.compareAndSet(r22, null) == true) goto L51;
        if (r05.get() == r22) goto L47;
    L51:
        throw th;     // Catch: Throwable -> L52
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        Q r14 = this.f15639c;
        B5.c r23 = (B5.c) this.f15638b;
        ?? r52 = this.f15637a;
        O r6 = (O) this.f15641e;
        K2.h.R(r11);
        Q r112 = r14;
        ?? r24 = r23;
        U5.d r53 = r52;
    L14:
        r13 = r53;
        this.f15641e = r6;     // Catch: Throwable -> L43
        this.f15637a = r13;     // Catch: Throwable -> L43
        this.f15638b = r112;     // Catch: Throwable -> L43
        this.f15639c = null;     // Catch: Throwable -> L43
        this.f15640d = 2;     // Catch: Throwable -> L43
        Object r25 = r24.invoke(this);     // Catch: Throwable -> L43
        if (r25 != r02) goto L34;
        return r02;
    L34:
        r03 = r112;
        r11 = r25;
        r22 = r6;
    L43:
        th = move-exception;
        r22 = r6;
        r03 = r112;
        th = th;
        goto L45
    L15:
        K2.h.R(r11);
        InterfaceC1694h r113 = ((L5.D) this.f15641e).d().get(L5.A.f3530b);
        kotlin.jvm.internal.l.d(r113);
        O r15 = new O((InterfaceC0302j0) r113);
    L16:
        r112 = this.f15642f;
        AtomicReference r54 = r112.f15644a;
        O r62 = (O) r54.get();
        if (r62 == null) goto L24;
        if (AbstractC1756i.b(1, 1) >= 0) goto L24;
        throw new CancellationException("Current mutation had a higher priority");
    L24:
        if (r54.compareAndSet(r62, r15) == true) goto L25;
        if (r54.get() == r62) goto L24;
    L25:
        if (r62 == null) goto L27;
        P5.o r55 = new P5.o("Mutation interrupted", 3);
        r62.f15636a.cancel(r55);
    L27:
        this.f15641e = r15;
        U5.d r56 = r112.f15645b;
        this.f15637a = r56;
        AbstractC1789i r63 = this.f15643l;
        this.f15638b = r63;
        this.f15639c = r112;
        this.f15640d = 1;
        if (r56.c(this) != r02) goto L30;
        return r02;
    L30:
        r24 = r63;
        r6 = r15;
        r53 = r56;
    L52:
        th = move-exception;
        ((U5.d) r12).e(null);
        throw th;
    }
}
