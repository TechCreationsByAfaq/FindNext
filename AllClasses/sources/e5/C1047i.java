package e5;

import B3.RunnableC0078c;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: e5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1047i {

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f11686e = null;

    /* renamed from: a, reason: collision with root package name */
    public final P0 f11687a;

    /* renamed from: b, reason: collision with root package name */
    public final c5.q0 f11688b;

    /* renamed from: c, reason: collision with root package name */
    public V f11689c;

    /* renamed from: d, reason: collision with root package name */
    public c5.p0 f11690d;

    static {
        f11686e = Logger.getLogger(C1047i.class.getName());
    }

    public C1047i(e2 r12, P0 r22, c5.q0 r32) {
        this.f11687a = r22;
        this.f11688b = r32;
    }

    public final void a(RunnableC0078c r10) {
        this.f11688b.d();
        if (this.f11689c != null) goto L5;
        this.f11689c = e2.g();
    L5:
        c5.p0 r02 = this.f11690d;
        if (r02 == null) goto L12;
        c5.o0 r03 = (c5.o0) r02.f10032b;
        if (r03.f10023c == true) goto L12;
        if (r03.f10022b == true) goto L12;
        return;
    L12:
        long r7 = this.f11689c.a();
        TimeUnit r52 = TimeUnit.NANOSECONDS;
        P0 r6 = this.f11687a;
        this.f11690d = this.f11688b.c(r10, r7, r52, r6);
        Level r102 = Level.FINE;
        Long r04 = Long.valueOf(r7);
        f11686e.log(r102, "Scheduling DNS resolution backoff for {0}ns", r04);
    }
}
