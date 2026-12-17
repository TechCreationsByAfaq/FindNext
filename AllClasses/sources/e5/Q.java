package e5;

/* loaded from: classes.dex */
public final class Q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11385a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f11386b;

    public Q(D r12, boolean r22) {
        this.f11386b = r12;
        this.f11385a = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        D r02 = this.f11386b;
        boolean r22 = this.f11385a;
        T r03 = (T) r02.f11235b;
        if (r22 == false) goto L7;
        r03.f11507o = true;
        if (r03.f11504l <= 0) goto L7;
        X2.f r23 = r03.f11506n;
        r23.f7297b = false;
        r23.b();
    L7:
        r03.f11512t = false;
    }
}
