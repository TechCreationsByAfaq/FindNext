package o5;

import java.io.Serializable;

/* renamed from: o5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1511k implements InterfaceC1505e, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public B5.a f14130a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f14131b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f14132c;

    public C1511k(B5.a r22) {
        kotlin.jvm.internal.l.g(r22, "initializer");
        this.f14130a = r22;
        this.f14131b = C1513m.f14136a;
        this.f14132c = this;
    }

    @Override // o5.InterfaceC1505e
    public final boolean a() {
        if (this.f14131b == C1513m.f14136a) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // o5.InterfaceC1505e
    public final Object getValue() {
        Object r02 = this.f14131b;
        C1513m r12 = C1513m.f14136a;
        if (r02 == r12) goto L5;
        return r02;
    L5:
        Object r03 = this.f14132c;
        monitor-enter(r03);
        Object r22 = this.f14131b;     // Catch: Throwable -> L13
        if (r22 != r12) goto L11;
        B5.a r13 = this.f14130a;     // Catch: Throwable -> L13
        kotlin.jvm.internal.l.d(r13);     // Catch: Throwable -> L13
        r22 = r13.invoke();     // Catch: Throwable -> L13
        this.f14131b = r22;     // Catch: Throwable -> L13
        this.f14130a = null;     // Catch: Throwable -> L13
    L11:
        monitor-exit(r03);
        return r22;
    L13:
        th = move-exception;
        throw th;
    }

    public final String toString() {
        if (a() == true) goto L7;
        return "Lazy value not initialized yet.";
    L7:
        return String.valueOf(getValue());
    }
}
