package e5;

import b3.EnumC0732a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: e5.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1048i0 {
    public static final Logger g = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f11691a;

    /* renamed from: b, reason: collision with root package name */
    public final X2.f f11692b;

    /* renamed from: c, reason: collision with root package name */
    public LinkedHashMap f11693c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11694d;

    /* renamed from: e, reason: collision with root package name */
    public c5.k0 f11695e;

    /* renamed from: f, reason: collision with root package name */
    public long f11696f;

    static {
        g = Logger.getLogger(C1048i0.class.getName());
    }

    public C1048i0(long r22, X2.f r42) {
        this.f11693c = new LinkedHashMap();
        this.f11691a = r22;
        this.f11692b = r42;
    }

    public final void a(C1095y0 r52) {
        EnumC0732a r02 = EnumC0732a.f9539a;
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f11694d == true) goto L11;
        this.f11693c.put(r52, r02);     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L11:
        c5.k0 r12 = this.f11695e;     // Catch: Throwable -> L9
        if (r12 == null) goto L14;
        RunnableC1045h0 r22 = new RunnableC1045h0(r52, r12);     // Catch: Throwable -> L9
    L15:
        monitor-exit(this);     // Catch: Throwable -> L9
        r02.execute(r22);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        Level r03 = Level.SEVERE;
        g.log(r03, "Failed to execute PingCallback", th);
        return;
    L14:
        r22 = new RunnableC1045h0(r52, this.f11696f);     // Catch: Throwable -> L9
        goto L15
    }

    public final void b() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f11694d == false) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L9:
        this.f11694d = true;     // Catch: Throwable -> L7
        long r02 = this.f11692b.a(TimeUnit.NANOSECONDS);     // Catch: Throwable -> L7
        this.f11696f = r02;     // Catch: Throwable -> L7
        LinkedHashMap r22 = this.f11693c;     // Catch: Throwable -> L7
        this.f11693c = null;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        Iterator r23 = r22.entrySet().iterator();
    L13:
        if (r23.hasNext() == false) goto L19;
        Map.Entry r32 = (Map.Entry) r23.next();
        ((Executor) r32.getValue()).execute(new RunnableC1045h0((C1095y0) r32.getKey(), r02));     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        Level r42 = Level.SEVERE;
        g.log(r42, "Failed to execute PingCallback", th);
        goto L13
    }

    public final void c(c5.k0 r6) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f11694d == false) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L9:
        this.f11694d = true;     // Catch: Throwable -> L7
        this.f11695e = r6;     // Catch: Throwable -> L7
        LinkedHashMap r02 = this.f11693c;     // Catch: Throwable -> L7
        this.f11693c = null;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        Iterator r03 = r02.entrySet().iterator();
    L13:
        if (r03.hasNext() == false) goto L19;
        Map.Entry r12 = (Map.Entry) r03.next();
        C1095y0 r22 = (C1095y0) r12.getKey();
        ((Executor) r12.getValue()).execute(new RunnableC1045h0(r22, r6));     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        Level r23 = Level.SEVERE;
        g.log(r23, "Failed to execute PingCallback", th);
        goto L13
    }
}
