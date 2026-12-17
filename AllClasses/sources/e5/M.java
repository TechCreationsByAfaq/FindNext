package e5;

/* loaded from: classes.dex */
public final class M implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f11339b;

    public /* synthetic */ M(O r12, int r22) {
        this.f11338a = r22;
        this.f11339b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11338a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        this.f11339b.f11370c.m();
        return;
    L6:
        this.f11339b.f11370c.flush();
        return;
    L8:
        this.f11339b.o();
        return;
    L10:
        this.f11339b.f11370c.k();
    }
}
