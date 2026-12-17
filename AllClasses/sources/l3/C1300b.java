package l3;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: l3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1300b implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13082a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f13083b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f13084c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f13085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13086e;

    public /* synthetic */ C1300b(g r12, Object r22, long r32, TimeUnit r52, int r6) {
        this.f13082a = r6;
        this.f13083b = r12;
        this.f13086e = r22;
        this.f13084c = r32;
        this.f13085d = r52;
    }

    @Override // l3.h
    public final ScheduledFuture a(C2.f r52) {
        switch(this.f13082a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        g r02 = this.f13083b;
        f r12 = new f(r02, (Callable) this.f13086e, r52, 0);
        long r22 = this.f13084c;
        TimeUnit r53 = this.f13085d;
        return r02.f13105b.schedule(r12, r22, r53);
    L6:
        g r03 = this.f13083b;
        e r13 = new e(r03, (Runnable) this.f13086e, r52, 1);
        long r23 = this.f13084c;
        TimeUnit r54 = this.f13085d;
        return r03.f13105b.schedule(r13, r23, r54);
    }
}
