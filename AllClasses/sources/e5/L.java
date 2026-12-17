package e5;

/* loaded from: classes.dex */
public final class L implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11330a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11331b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O f11332c;

    public /* synthetic */ L(O r12, int r22, int r32) {
        this.f11330a = r32;
        this.f11332c = r12;
        this.f11331b = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11330a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f11332c.f11370c.b(this.f11331b);
        return;
    L6:
        this.f11332c.f11370c.d(this.f11331b);
        return;
    L8:
        this.f11332c.f11370c.c(this.f11331b);
    }
}
