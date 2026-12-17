package e5;

import B3.C0092q;
import B3.RunnableC0078c;
import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.EnumC0823k;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class J0 extends AbstractC0816d {

    /* renamed from: d, reason: collision with root package name */
    public C0092q f11310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ R0 f11311e;

    public J0(R0 r12) {
        this.f11311e = r12;
    }

    @Override // c5.AbstractC0816d
    public final AbstractC0834w h(c5.H r42) {
        R0 r02 = this.f11311e;
        r02.f11445p.d();
        v0.c.z("Channel is being terminated", !r02.L);
        return new Q0(r02, r42);
    }

    @Override // c5.AbstractC0816d
    public final AbstractC0816d i() {
        return this.f11311e.f11420R;
    }

    @Override // c5.AbstractC0816d
    public final ScheduledExecutorService j() {
        return this.f11311e.j;
    }

    @Override // c5.AbstractC0816d
    public final c5.q0 l() {
        return this.f11311e.f11445p;
    }

    @Override // c5.AbstractC0816d
    public final void q() {
        R0 r02 = this.f11311e;
        r02.f11445p.d();
        RunnableC0078c r12 = new RunnableC0078c(this, 13);
        r02.f11445p.execute(r12);
    }

    @Override // c5.AbstractC0816d
    public final void t(EnumC0823k r42, c5.K r52) {
        R0 r02 = this.f11311e;
        r02.f11445p.d();
        v0.c.t(r42, "newState");
        v0.c.t(r52, "newPicker");
        c5.m0 r12 = new c5.m0(this, r52, r42, 5);
        r02.f11445p.execute(r12);
    }
}
