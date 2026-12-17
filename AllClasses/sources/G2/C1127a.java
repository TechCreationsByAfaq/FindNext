package g2;

import n5.InterfaceC1406a;

/* renamed from: g2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1127a implements InterfaceC1406a {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f12133c = null;

    /* renamed from: a, reason: collision with root package name */
    public volatile InterfaceC1128b f12134a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f12135b;

    static {
        f12133c = new Object();
    }

    public static InterfaceC1406a a(InterfaceC1128b r22) {
        if ((r22 instanceof C1127a) == false) goto L5;
        return r22;
    L5:
        C1127a r02 = new C1127a();
        r02.f12135b = f12133c;
        r02.f12134a = r22;
        return r02;
    }

    @Override // n5.InterfaceC1406a
    public final Object get() {
        Object r02 = this.f12135b;
        Object r12 = f12133c;
        if (r02 != r12) goto L20;
        monitor-enter(this);
        r02 = this.f12135b;     // Catch: Throwable -> L14
        if (r02 != r12) goto L16;
        r02 = this.f12134a.get();     // Catch: Throwable -> L14
        Object r22 = this.f12135b;     // Catch: Throwable -> L14
        if (r22 == r12) goto L13;
        if (r22 == r02) goto L13;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r22 + " & " + r02 + ". This is likely due to a circular dependency.");     // Catch: Throwable -> L14
    L13:
        this.f12135b = r02;     // Catch: Throwable -> L14
        this.f12134a = null;     // Catch: Throwable -> L14
    L16:
        monitor-exit(this);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L20:
        return r02;
    }
}
