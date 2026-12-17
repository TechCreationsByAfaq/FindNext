package Y5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class n extends B {

    /* renamed from: e, reason: collision with root package name */
    public B f7565e;

    public n(B r22) {
        kotlin.jvm.internal.l.g(r22, "delegate");
        this.f7565e = r22;
    }

    @Override // Y5.B
    public final B a() {
        return this.f7565e.a();
    }

    @Override // Y5.B
    public final B b() {
        return this.f7565e.b();
    }

    @Override // Y5.B
    public final long c() {
        return this.f7565e.c();
    }

    @Override // Y5.B
    public final B d(long r22) {
        return this.f7565e.d(r22);
    }

    @Override // Y5.B
    public final boolean e() {
        return this.f7565e.e();
    }

    @Override // Y5.B
    public final void f() {
        this.f7565e.f();
    }

    @Override // Y5.B
    public final B g(long r22, TimeUnit r42) {
        kotlin.jvm.internal.l.g(r42, "unit");
        return this.f7565e.g(r22, r42);
    }

    @Override // Y5.B
    public final long h() {
        return this.f7565e.h();
    }
}
