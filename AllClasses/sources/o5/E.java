package O5;

import L5.C0309n;

/* loaded from: classes.dex */
public final class E implements L5.S {

    /* renamed from: a, reason: collision with root package name */
    public final G f4629a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4630b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4631c;

    /* renamed from: d, reason: collision with root package name */
    public final C0309n f4632d;

    public E(G r12, long r22, Object r42, C0309n r52) {
        this.f4629a = r12;
        this.f4630b = r22;
        this.f4631c = r42;
        this.f4632d = r52;
    }

    @Override // L5.S
    public final void a() {
        G r02 = this.f4629a;
        monitor-enter(r02);
    L16:
        th = move-exception;
        throw th;
    L6:
        if (this.f4630b >= r02.q()) goto L9;
        monitor-exit(r02);
        return;
    L9:
        Object[] r12 = r02.f4643m;     // Catch: Throwable -> L16
        kotlin.jvm.internal.l.d(r12);     // Catch: Throwable -> L16
        long r22 = this.f4630b;     // Catch: Throwable -> L16
        if (r12[((int) r22) & (r12.length - 1)] == this) goto L13;
        monitor-exit(r02);
        return;
    L13:
        H.d(r12, r22, H.f4648a);     // Catch: Throwable -> L16
        r02.h();     // Catch: Throwable -> L16
        monitor-exit(r02);
    }
}
