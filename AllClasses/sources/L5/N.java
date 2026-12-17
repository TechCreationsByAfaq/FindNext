package L5;

import java.util.concurrent.CancellationException;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public abstract class N extends S5.i {

    /* renamed from: c, reason: collision with root package name */
    public int f3563c;

    public N(int r42) {
        super(0, false);
        this.f3563c = r42;
    }

    public abstract InterfaceC1690d c();

    public Throwable d(Object r32) {
        if ((r32 instanceof C0318w) == false) goto L5;
        C0318w r33 = (C0318w) r32;
    L6:
        if (r33 != null) goto L8;
        return null;
    L8:
        return r33.f3650a;
    L5:
        r33 = null;
        goto L6
    }

    public final void g(Throwable r42) {
        F.q(new A5.a("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", r42), c().getContext());
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1690d r02 = c();     // Catch: Throwable -> L6 L -> L8
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");     // Catch: Throwable -> L6 L -> L8
        Q5.f r03 = (Q5.f) r02;     // Catch: Throwable -> L6 L -> L8
        InterfaceC1690d r12 = r03.f5968e;     // Catch: Throwable -> L6 L -> L8
        Object r04 = r03.f5970l;     // Catch: Throwable -> L6 L -> L8
        InterfaceC1696j r22 = r12.getContext();     // Catch: Throwable -> L6 L -> L8
        Object r05 = Q5.a.n(r22, r04);     // Catch: Throwable -> L6 L -> L8
        InterfaceC0302j0 r42 = null;
        if (r05 == Q5.a.f5958d) goto L10;
        L0 r32 = F.F(r12, r22, r05);     // Catch: Throwable -> L6 L -> L8
    L37:
        InterfaceC1696j r52 = r12.getContext();     // Catch: Throwable -> L16
        Object r6 = h();     // Catch: Throwable -> L16
        Throwable r7 = d(r6);     // Catch: Throwable -> L16
        if (r7 == null) goto L14;
    L18:
        if (r42 != null) goto L20;
    L22:
        if (r7 == null) goto L24;
        r12.resumeWith(K2.h.s(r7));     // Catch: Throwable -> L16
    L25:
        if (r32 != null) goto L27;
    L28:
        Q5.a.g(r22, r05);     // Catch: Throwable -> L6 L -> L8
        return;
    L27:
        if (r32.b0() == true) goto L28;
        return;
    L24:
        r12.resumeWith(e(r6));     // Catch: Throwable -> L16
        goto L25
    L20:
        if (r42.isActive() == true) goto L22;
        CancellationException r43 = r42.getCancellationException();     // Catch: Throwable -> L16
        b(r43);     // Catch: Throwable -> L16
        r12.resumeWith(K2.h.s(r43));     // Catch: Throwable -> L16
        goto L25
    L14:
        if (F.u(this.f3563c) == false) goto L18;
        r42 = (InterfaceC0302j0) r52.get(A.f3530b);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        if (r32 != null) goto L31;
    L32:
        Q5.a.g(r22, r05);     // Catch: Throwable -> L6 L -> L8
    L33:
        throw th;     // Catch: Throwable -> L6 L -> L8
    L31:
        if (r32.b0() == false) goto L33;
    L10:
        r32 = null;
    L8:
        e = move-exception;
        F.q(e.f3559a, c().getContext());
        return;
    L6:
        th = move-exception;
        g(th);
    }

    public void b(CancellationException r12) {
    }

    public Object e(Object r12) {
        return r12;
    }
}
