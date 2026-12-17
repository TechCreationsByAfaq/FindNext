package C3;

import B.O;
import B3.RunnableC0081f;
import java.util.Date;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final g f948a;

    /* renamed from: b, reason: collision with root package name */
    public final f f949b;

    /* renamed from: c, reason: collision with root package name */
    public final long f950c;

    /* renamed from: d, reason: collision with root package name */
    public final long f951d;

    /* renamed from: e, reason: collision with root package name */
    public long f952e;

    /* renamed from: f, reason: collision with root package name */
    public long f953f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public O f954h;

    public q(g r12, f r22, long r32, long r52) {
        this.f948a = r12;
        this.f949b = r22;
        this.f950c = r32;
        this.f951d = r52;
        this.f952e = r52;
        this.g = new Date().getTime();
        this.f953f = 0;
    }

    public final void a(Runnable r12) {
        O r13 = this.f954h;
        if (r13 == null) goto L5;
        r13.k();
        this.f954h = null;
    L5:
        long r14 = this.f953f + ((long) ((Math.random() - 0.5d) * this.f953f));
        long r32 = Math.max(0, new Date().getTime() - this.g);
        long r7 = Math.max(0, r14 - r32);
        if (this.f953f <= 0) goto L8;
        I2.b.z(1, q.class.getSimpleName(), "Backing off for %d ms (base delay: %d ms, delay with jitter: %d ms, last attempt: %d ms ago)", new Object[]{Long.valueOf(r7), Long.valueOf(this.f953f), Long.valueOf(r14), Long.valueOf(r32)});
    L8:
        this.f954h = this.f948a.a(this.f949b, r7, new RunnableC0081f(5, this, r12));
        long r02 = (long) (this.f953f * 1.5d);
        this.f953f = r02;
        long r22 = this.f950c;
        if (r02 >= r22) goto L11;
        this.f953f = r22;
    L14:
        this.f952e = this.f951d;
        return;
    L11:
        long r23 = this.f952e;
        if (r02 <= r23) goto L14;
        this.f953f = r23;
        goto L14
    }
}
