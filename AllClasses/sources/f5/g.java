package f5;

import e5.C1035e;
import e5.a2;
import e5.b2;
import e5.e2;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class g implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final C2.f f11990a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f11991b;

    /* renamed from: c, reason: collision with root package name */
    public final C2.f f11992c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f11993d;

    /* renamed from: e, reason: collision with root package name */
    public final e2 f11994e;

    /* renamed from: f, reason: collision with root package name */
    public final SSLSocketFactory f11995f;

    /* renamed from: l, reason: collision with root package name */
    public final g5.c f11996l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11997m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f11998n;

    /* renamed from: o, reason: collision with root package name */
    public final C1035e f11999o;

    /* renamed from: p, reason: collision with root package name */
    public final long f12000p;

    /* renamed from: q, reason: collision with root package name */
    public final int f12001q;

    /* renamed from: r, reason: collision with root package name */
    public final int f12002r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f12003s;

    public g(C2.f r12, C2.f r22, SSLSocketFactory r32, g5.c r42, int r52, boolean r6, long r7, long r9, int r11, int r122, e2 r13) {
        this.f11990a = r12;
        this.f11991b = (Executor) b2.a((a2) r12.f898b);
        this.f11992c = r22;
        this.f11993d = (ScheduledExecutorService) b2.a((a2) r22.f898b);
        this.f11995f = r32;
        this.f11996l = r42;
        this.f11997m = r52;
        this.f11998n = r6;
        this.f11999o = new C1035e(r7);
        this.f12000p = r9;
        this.f12001q = r11;
        this.f12002r = r122;
        v0.c.t(r13, "transportTracerFactory");
        this.f11994e = r13;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f12003s == false) goto L5;
        return;
    L5:
        this.f12003s = true;
        b2.b((a2) this.f11990a.f898b, this.f11991b);
        b2.b((a2) this.f11992c.f898b, this.f11993d);
    }
}
