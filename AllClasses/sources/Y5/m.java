package Y5;

/* loaded from: classes.dex */
public abstract class m implements z {

    /* renamed from: a, reason: collision with root package name */
    public final z f7564a;

    public m(z r22) {
        kotlin.jvm.internal.l.g(r22, "delegate");
        this.f7564a = r22;
    }

    @Override // Y5.z
    public final B a() {
        return this.f7564a.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7564a.close();
    }

    @Override // Y5.z
    public long g(long r22, g r42) {
        kotlin.jvm.internal.l.g(r42, "sink");
        return this.f7564a.g(r22, r42);
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f7564a + ')';
    }
}
