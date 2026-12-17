package V2;

/* loaded from: classes.dex */
public final class h implements j {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f7119c = null;

    /* renamed from: a, reason: collision with root package name */
    public volatile i f7120a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f7121b;

    static {
        f7119c = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h b(i r22) {
        if ((r22 instanceof h) == true) goto L5;
        h r02 = new h();
        r02.f7121b = f7119c;
        r02.f7120a = r22;
        return r02;
    L5:
        return (h) r22;
    }

    @Override // V2.j
    public final Object a() {
        Object r12 = this.f7121b;
        Object r22 = f7119c;
        if (r12 != r22) goto L20;
        monitor-enter(this);
        r12 = this.f7121b;     // Catch: Throwable -> L13
        if (r12 != r22) goto L16;
        r12 = this.f7120a.a();     // Catch: Throwable -> L13
        Object r32 = this.f7121b;     // Catch: Throwable -> L13
        if (r32 == r22) goto L15;
        if (r32 == r12) goto L15;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r32 + " & " + r12 + ". This is likely due to a circular dependency.");     // Catch: Throwable -> L13
    L15:
        this.f7121b = r12;     // Catch: Throwable -> L13
        this.f7120a = null;     // Catch: Throwable -> L13
    L16:
        monitor-exit(this);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L20:
        return r12;
    }
}
