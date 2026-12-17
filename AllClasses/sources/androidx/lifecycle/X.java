package androidx.lifecycle;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class X {

    /* renamed from: a, reason: collision with root package name */
    public final Q1.a f9379a;

    public X() {
        this.f9379a = new Q1.a();
    }

    public final void a() {
        Q1.a r02 = this.f9379a;
        if (r02 != null) goto L5;
    L24:
        b();
        return;
    L5:
        if (r02.f5748d == true) goto L24;
        r02.f5748d = true;
        Q1.b r12 = r02.f5745a;
        monitor-enter(r12);
        Iterator r22 = r02.f5746b.values().iterator();     // Catch: Throwable -> L13
    L11:
        if (r22.hasNext() == false) goto L15;
        Q1.a.a((AutoCloseable) r22.next());     // Catch: Throwable -> L13
        goto L11
    L15:
        Iterator r23 = r02.f5747c.iterator();     // Catch: Throwable -> L13
    L17:
        if (r23.hasNext() == false) goto L19;
        Q1.a.a((AutoCloseable) r23.next());     // Catch: Throwable -> L13
        goto L17
    L19:
        r02.f5747c.clear();     // Catch: Throwable -> L13
        monitor-exit(r12);
    L13:
        th = move-exception;
        throw th;
    }

    public void b() {
    }
}
