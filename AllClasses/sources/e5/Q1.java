package e5;

import B3.RunnableC0079d;
import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0813a;
import d4.AbstractC0984a;

/* loaded from: classes.dex */
public final class Q1 extends AbstractC0816d {
    public static final C0813a g = null;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0816d f11395d;

    /* renamed from: e, reason: collision with root package name */
    public final C1047i f11396e;

    /* renamed from: f, reason: collision with root package name */
    public final c5.q0 f11397f;

    static {
        g = new C0813a("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");
    }

    public Q1(T r12, C1047i r22, c5.q0 r32) {
        this.f11395d = r12;
        this.f11396e = r22;
        this.f11397f = r32;
    }

    @Override // c5.AbstractC0816d
    public String k() {
        return this.f11395d.k();
    }

    @Override // c5.AbstractC0816d
    public final void p() {
        this.f11395d.p();
    }

    @Override // c5.AbstractC0816d
    public final void r() {
        this.f11395d.r();
        C1047i r02 = this.f11396e;
        c5.q0 r12 = r02.f11688b;
        r12.d();
        r12.execute(new RunnableC0079d(r02, 20));
    }

    @Override // c5.AbstractC0816d
    public final void s(AbstractC0834w r22) {
        P1 r02 = new P1(this, r22);
        this.f11395d.s(r02);
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11395d, "delegate");
        return r02.toString();
    }
}
