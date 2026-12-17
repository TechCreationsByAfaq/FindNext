package c5;

/* loaded from: classes.dex */
public final class l0 extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f10008a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10009b;

    public l0(j0 r32) {
        super(j0.b(r32), r32.f9997c);
        this.f10008a = r32;
        this.f10009b = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f10009b == false) goto L9;
        Throwable r02 = super.fillInStackTrace();     // Catch: Throwable -> L7
    L10:
        monitor-exit(this);
        return r02;
    L9:
        r02 = this;
        goto L10
    }
}
