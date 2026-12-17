package Y5;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class B {

    /* renamed from: d, reason: collision with root package name */
    public static final A f7529d = null;

    /* renamed from: a, reason: collision with root package name */
    public boolean f7530a;

    /* renamed from: b, reason: collision with root package name */
    public long f7531b;

    /* renamed from: c, reason: collision with root package name */
    public long f7532c;

    static {
        f7529d = new A();
    }

    public B a() {
        this.f7530a = false;
        return this;
    }

    public B b() {
        this.f7532c = 0;
        return this;
    }

    public long c() {
        if (this.f7530a == false) goto L7;
        return this.f7531b;
    L7:
        throw new IllegalStateException("No deadline");
    }

    public B d(long r22) {
        this.f7530a = true;
        this.f7531b = r22;
        return this;
    }

    public boolean e() {
        return this.f7530a;
    }

    public void f() {
        if (Thread.currentThread().isInterrupted() == true) goto L13;
        if (this.f7530a == true) goto L7;
        return;
    L7:
        if ((this.f7531b - System.nanoTime()) <= 0) goto L10;
        return;
    L10:
        throw new InterruptedIOException("deadline reached");
    L13:
        throw new InterruptedIOException("interrupted");
    }

    public B g(long r32, TimeUnit r52) {
        kotlin.jvm.internal.l.g(r52, "unit");
        if (r32 < 0) goto L7;
        this.f7532c = r52.toNanos(r32);
        return this;
    L7:
        throw new IllegalArgumentException(S0.r.p("timeout < 0: ", r32).toString());
    }

    public long h() {
        return this.f7532c;
    }
}
