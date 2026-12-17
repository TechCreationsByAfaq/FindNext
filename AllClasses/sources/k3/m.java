package k3;

/* loaded from: classes.dex */
public final class m implements E3.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f12946c = null;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f12947a;

    /* renamed from: b, reason: collision with root package name */
    public volatile E3.b f12948b;

    static {
        f12946c = new Object();
    }

    public m(E3.b r22) {
        this.f12947a = f12946c;
        this.f12948b = r22;
    }

    @Override // E3.b
    public final Object get() {
        Object r02 = this.f12947a;
        Object r12 = f12946c;
        if (r02 != r12) goto L14;
        monitor-enter(this);
        r02 = this.f12947a;     // Catch: Throwable -> L8
        if (r02 != r12) goto L10;
        r02 = this.f12948b.get();     // Catch: Throwable -> L8
        this.f12947a = r02;     // Catch: Throwable -> L8
        this.f12948b = null;     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    L14:
        return r02;
    }
}
