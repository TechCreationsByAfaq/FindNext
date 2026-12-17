package x;

import L5.InterfaceC0302j0;
import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1885j extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16560a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16561b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1887k f16562c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S0 f16563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1873d f16564e;

    public C1885j(C1887k r12, S0 r22, InterfaceC1873d r32, InterfaceC1690d r42) {
        this.f16562c = r12;
        this.f16563d = r22;
        this.f16564e = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        S0 r12 = this.f16563d;
        InterfaceC1873d r22 = this.f16564e;
        C1885j r02 = new C1885j(this.f16562c, r12, r22, r6);
        r02.f16561b = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1885j) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r14) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16560a;
        C1887k r8 = this.f16562c;
        if (r12 == 0) goto L13;
        if (r12 != 1) goto L12;
        K2.h.R(r14);     // Catch: Throwable -> L7 CancellationException -> L9
    L17:
        r8.f16574w.y();     // Catch: Throwable -> L7 CancellationException -> L9
        r8.f16569B = false;
        r8.f16574w.i(null);
        r8.f16577z = false;
        return C1514n.f14137a;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        K2.h.R(r14);
        InterfaceC0302j0 r6 = L5.F.o(((L5.D) this.f16561b).d());
        r8.f16569B = true;     // Catch: Throwable -> L7 CancellationException -> L9
        C1903s0 r142 = r8.f16571t;     // Catch: Throwable -> L7 CancellationException -> L9
        v.f0 r13 = v.f0.f16000a;     // Catch: Throwable -> L7 CancellationException -> L9
        C1883i r122 = new C1883i(this.f16563d, r8, this.f16564e, r6, null);     // Catch: Throwable -> L7 CancellationException -> L9
        this.f16560a = 1;     // Catch: Throwable -> L7 CancellationException -> L9
        if (r142.e(r13, r122, this) != r02) goto L17;
        return r02;
    L7:
        th = move-exception;
        r8.f16569B = false;
        r8.f16574w.i(null);
        r8.f16577z = false;
        throw th;
    L9:
        e = move-exception;
        throw e;     // Catch: Throwable -> L7
    }
}
