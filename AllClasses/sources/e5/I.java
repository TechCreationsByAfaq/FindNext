package e5;

/* loaded from: classes.dex */
public final class I implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x2.i f11297b;

    public /* synthetic */ I(x2.i r12, int r22) {
        this.f11296a = r22;
        this.f11297b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11296a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        R0 r02 = (R0) this.f11297b.f16851b;
        v0.c.z("Channel must have been shut down", r02.f11415J.get());
        r02.L = true;
        r02.F(false);
        R0.z(r02);
        R0.A(r02);
        return;
    L6:
        this.f11297b.I(false);
        return;
    L8:
        this.f11297b.I(true);
    }
}
