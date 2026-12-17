package l3;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f13091b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f13092c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f13093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f13094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f13095f;

    public /* synthetic */ d(g r12, Runnable r22, long r32, long r52, TimeUnit r7, int r8) {
        this.f13090a = r8;
        this.f13091b = r12;
        this.f13092c = r22;
        this.f13093d = r32;
        this.f13094e = r52;
        this.f13095f = r7;
    }

    @Override // l3.h
    public final ScheduledFuture a(C2.f r9) {
        switch(this.f13090a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        g r02 = this.f13091b;
        e r22 = new e(r02, this.f13092c, r9, 2);
        long r52 = this.f13094e;
        TimeUnit r7 = this.f13095f;
        return r02.f13105b.scheduleWithFixedDelay(r22, this.f13093d, r52, r7);
    L6:
        g r03 = this.f13091b;
        e r23 = new e(r03, this.f13092c, r9, 0);
        long r53 = this.f13094e;
        TimeUnit r72 = this.f13095f;
        return r03.f13105b.scheduleAtFixedRate(r23, this.f13093d, r53, r72);
    }
}
