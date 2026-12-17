package l5;

import S.N;
import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.EnumC0823k;
import c5.H;
import c5.K;
import c5.q0;
import d4.AbstractC0984a;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: l5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1309a extends AbstractC0816d {
    @Override // c5.AbstractC0816d
    public AbstractC0834w h(H r22) {
        return u().h(r22);
    }

    @Override // c5.AbstractC0816d
    public final AbstractC0816d i() {
        return u().i();
    }

    @Override // c5.AbstractC0816d
    public final ScheduledExecutorService j() {
        return u().j();
    }

    @Override // c5.AbstractC0816d
    public final q0 l() {
        return u().l();
    }

    @Override // c5.AbstractC0816d
    public final void q() {
        u().q();
    }

    @Override // c5.AbstractC0816d
    public void t(EnumC0823k r22, K r32) {
        u().t(r22, r32);
    }

    public final String toString() {
        N r02 = AbstractC0984a.W(this);
        r02.a(u(), "delegate");
        return r02.toString();
    }

    public abstract AbstractC0816d u();
}
