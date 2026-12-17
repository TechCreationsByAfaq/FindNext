package e5;

import java.util.concurrent.TimeUnit;

/* renamed from: e5.w1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1090w1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11831a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1093x1 f11832b;

    public /* synthetic */ RunnableC1090w1(C1093x1 r12, int r22) {
        this.f11831a = r22;
        this.f11832b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11831a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C1093x1 r02 = this.f11832b;
        r02.f11839b.execute(new RunnableC1090w1(r02, 0));
        return;
    L6:
        C1093x1 r03 = this.f11832b;
        if (r03.f11843f == true) goto L9;
        r03.g = null;
        return;
    L9:
        TimeUnit r12 = TimeUnit.NANOSECONDS;
        long r32 = r03.f11841d.a(r12);
        long r52 = r03.f11842e - r32;
        if (r52 <= 0) goto L12;
        RunnableC1090w1 r22 = new RunnableC1090w1(r03, 1);
        r03.g = r03.f11838a.schedule(r22, r52, r12);
        return;
    L12:
        r03.f11843f = false;
        r03.g = null;
        r03.f11840c.run();
    }
}
