package e5;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* renamed from: e5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1035e {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f11653c = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f11654a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f11655b;

    static {
        f11653c = Logger.getLogger(C1035e.class.getName());
    }

    public C1035e(long r42) {
        AtomicLong r02 = new AtomicLong();
        this.f11655b = r02;
        if (r42 <= 0) goto L5;
        boolean r12 = true;
    L6:
        v0.c.p("value must be positive", r12);
        this.f11654a = "keepalive time nanos";
        r02.set(r42);
        return;
    L5:
        r12 = false;
        goto L6
    }
}
