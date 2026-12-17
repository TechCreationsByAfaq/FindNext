package Q5;

import L5.AbstractC0284a0;
import L5.AbstractC0321z;
import L5.C0318w;
import L5.F;
import L5.G0;
import L5.N;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1510j;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import u5.InterfaceC1784d;

/* loaded from: classes.dex */
public final class f extends N implements InterfaceC1784d, InterfaceC1690d {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5966m = null;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0321z f5967d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1690d f5968e;

    /* renamed from: f, reason: collision with root package name */
    public Object f5969f;

    /* renamed from: l, reason: collision with root package name */
    public final Object f5970l;

    static {
        f5966m = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation$volatile");
    }

    public f(AbstractC0321z r22, InterfaceC1690d r32) {
        super(-1);
        this.f5967d = r22;
        this.f5968e = r32;
        this.f5969f = a.f5956b;
        this.f5970l = a.m(r32.getContext());
    }

    @Override // u5.InterfaceC1784d
    public final InterfaceC1784d getCallerFrame() {
        InterfaceC1690d r02 = this.f5968e;
        if ((r02 instanceof InterfaceC1784d) == true) goto L7;
        return null;
    L7:
        return (InterfaceC1784d) r02;
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return this.f5968e.getContext();
    }

    @Override // L5.N
    public final Object h() {
        Object r02 = this.f5969f;
        this.f5969f = a.f5956b;
        return r02;
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r6) {
        Throwable r02 = C1510j.a(r6);
        if (r02 != null) goto L5;
        Object r22 = r6;
    L6:
        InterfaceC1690d r03 = this.f5968e;
        InterfaceC1696j r32 = r03.getContext();
        AbstractC0321z r42 = this.f5967d;
        if (a.j(r42, r32) == false) goto L9;
        this.f5969f = r22;
        this.f3563c = 0;
        a.i(r42, r03.getContext(), this);
        return;
    L9:
        AbstractC0284a0 r33 = G0.a();
        if (r33.o() == false) goto L12;
        this.f5969f = r22;
        this.f3563c = 0;
        r33.f(this);
        return;
    L12:
        r33.n(true);
        InterfaceC1696j r23 = r03.getContext();     // Catch: Throwable -> L19
        Object r43 = a.n(r23, this.f5970l);     // Catch: Throwable -> L19
        r03.resumeWith(r6);     // Catch: Throwable -> L21
        a.g(r23, r43);     // Catch: Throwable -> L19
    L17:
        if (r33.q() == true) goto L17;
    L18:
        r33.e(true);
        return;
    L21:
        th = move-exception;
        a.g(r23, r43);     // Catch: Throwable -> L19
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        g(th);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        r33.e(true);
        throw th;
    L5:
        r22 = new C0318w(r02, false);
        goto L6
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f5967d + ", " + F.D(this.f5968e) + ']';
    }

    @Override // L5.N
    public final InterfaceC1690d c() {
        return this;
    }
}
