package Y5;

/* loaded from: classes.dex */
public abstract class l implements x {

    /* renamed from: a, reason: collision with root package name */
    public final x f7563a;

    public l(x r22) {
        kotlin.jvm.internal.l.g(r22, "delegate");
        this.f7563a = r22;
    }

    @Override // Y5.x
    public final B a() {
        return this.f7563a.a();
    }

    @Override // Y5.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7563a.close();
    }

    @Override // Y5.x, java.io.Flushable
    public void flush() {
        this.f7563a.flush();
    }

    @Override // Y5.x
    public void i(long r22, g r42) {
        this.f7563a.i(r22, r42);
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f7563a + ')';
    }
}
