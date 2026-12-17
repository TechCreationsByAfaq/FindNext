package e5;

/* renamed from: e5.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1045h0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1095y0 f11683b;

    public RunnableC1045h0(C1095y0 r12, long r22) {
        this.f11682a = 0;
        this.f11683b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11682a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((f5.n) this.f11683b.f11844a.f898b).a(c5.j0.f9992n.g("Keepalive failed. The connection is likely gone"));
        return;
    L6:
        this.f11683b.getClass();
    }

    public RunnableC1045h0(C1095y0 r12, c5.k0 r22) {
        this.f11682a = 1;
        this.f11683b = r12;
    }
}
