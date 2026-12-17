package l3;

import d1.AbstractFutureC0976h;
import d1.C0969a;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class i extends AbstractFutureC0976h implements ScheduledFuture {

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledFuture f13106m;

    public i(h r32) {
        this.f13106m = r32.a(new C2.f(this, 19));
    }

    @Override // d1.AbstractFutureC0976h
    public final void b() {
        ScheduledFuture r02 = this.f13106m;
        Object r12 = this.f11043a;
        if ((r12 instanceof C0969a) == true) goto L5;
    L7:
        boolean r13 = false;
    L8:
        r02.cancel(r13);
        return;
    L5:
        if (((C0969a) r12).f11027a == false) goto L7;
        r13 = true;
        goto L8
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed r22) {
        ScheduledFuture r02 = this.f13106m;
        return r02.compareTo(r22);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit r32) {
        return this.f13106m.getDelay(r32);
    }
}
