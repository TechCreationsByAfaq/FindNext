package N3;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f4190a;

    public m(n r12) {
        this.f4190a = r12;
    }

    public final void a() {
        n r02 = this.f4190a;
        monitor-enter(r02);
        r02.f4196d = true;     // Catch: Throwable -> L9
        monitor-exit(r02);
        this.f4190a.g();
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
