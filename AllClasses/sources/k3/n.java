package k3;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class n implements E3.b {

    /* renamed from: a, reason: collision with root package name */
    public volatile Set f12949a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Set f12950b;

    public final synchronized void a() {
        monitor-enter(this);
        Iterator r02 = this.f12949a.iterator();     // Catch: Throwable -> L7
    L5:
        if (r02.hasNext() == false) goto L9;
        E3.b r12 = (E3.b) r02.next();     // Catch: Throwable -> L7
        this.f12950b.add(r12.get());     // Catch: Throwable -> L7
        goto L5
    L9:
        this.f12949a = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // E3.b
    public final Object get() {
        if (this.f12950b != null) goto L15;
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L6:
        if (this.f12950b != null) goto L10;
        this.f12950b = Collections.newSetFromMap(new ConcurrentHashMap());     // Catch: Throwable -> L8
        a();     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
    L15:
        return Collections.unmodifiableSet(this.f12950b);
    }
}
