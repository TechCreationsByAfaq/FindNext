package c5;

/* loaded from: classes.dex */
public final class k0 extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f10004a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10005b;

    public k0(j0 r32) {
        super(j0.b(r32), r32.f9997c);
        this.f10004a = r32;
        this.f10005b = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f10005b == false) goto L9;
        Throwable r02 = super.fillInStackTrace();     // Catch: Throwable -> L7
    L10:
        monitor-exit(this);
        return r02;
    L9:
        r02 = this;
        goto L10
    }
}
