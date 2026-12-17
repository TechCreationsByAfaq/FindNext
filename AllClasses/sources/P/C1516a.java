package p;

import a.AbstractC0552a;
import android.os.Looper;

/* renamed from: p.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1516a extends AbstractC0552a {

    /* renamed from: x, reason: collision with root package name */
    public static volatile C1516a f14861x;

    /* renamed from: w, reason: collision with root package name */
    public final C1517b f14862w;

    public C1516a() {
        this.f14862w = new C1517b();
    }

    public static C1516a a0() {
        if (f14861x == null) goto L7;
        return f14861x;
    L7:
        monitor-enter(C1516a.class);
    L11:
        th = move-exception;
        throw th;
    L9:
        if (f14861x != null) goto L13;
        f14861x = new C1516a();     // Catch: Throwable -> L11
    L13:
        monitor-exit(C1516a.class);     // Catch: Throwable -> L11
        return f14861x;
    }

    public final void b0(Runnable r42) {
        C1517b r02 = this.f14862w;
        if (r02.f14865y != null) goto L15;
        Object r12 = r02.f14863w;
        monitor-enter(r12);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (r02.f14865y != null) goto L11;
        r02.f14865y = C1517b.a0(Looper.getMainLooper());     // Catch: Throwable -> L9
    L11:
        monitor-exit(r12);     // Catch: Throwable -> L9
    L15:
        r02.f14865y.post(r42);
    }
}
