package e5;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class U0 extends Z {

    /* renamed from: f, reason: collision with root package name */
    public static final ReferenceQueue f11522f = null;
    public static final ConcurrentHashMap g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final Logger f11523h = null;

    /* renamed from: e, reason: collision with root package name */
    public final T0 f11524e;

    static {
        f11522f = new ReferenceQueue();
        g = new ConcurrentHashMap();
        f11523h = Logger.getLogger(U0.class.getName());
    }

    public U0(R0 r42) {
        ReferenceQueue r02 = f11522f;
        ConcurrentHashMap r12 = g;
        super(r42);
        this.f11524e = new T0(this, r42, r02, r12);
    }

    @Override // c5.P
    public final c5.P x() {
        T0 r02 = this.f11524e;
        if (r02.f11519e.getAndSet(true) == true) goto L5;
        r02.clear();
    L5:
        R0 r03 = this.f11561d;
        r03.x();
        return r03;
    }
}
