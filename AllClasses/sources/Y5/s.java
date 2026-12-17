package Y5;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class s implements h {

    /* renamed from: a, reason: collision with root package name */
    public final x f7577a;

    /* renamed from: b, reason: collision with root package name */
    public final g f7578b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7579c;

    public s(x r22) {
        kotlin.jvm.internal.l.g(r22, "sink");
        this.f7577a = r22;
        this.f7578b = new g();
    }

    @Override // Y5.x
    public final B a() {
        return this.f7577a.a();
    }

    public final h b() {
        if (this.f7579c == true) goto L9;
        g r02 = this.f7578b;
        long r12 = r02.d();
        if (r12 <= 0) goto L7;
        this.f7577a.i(r12, r02);
    L7:
        return this;
    L9:
        throw new IllegalStateException("closed");
    }

    public final h c(j r22) {
        kotlin.jvm.internal.l.g(r22, "byteString");
        if (this.f7579c == true) goto L7;
        this.f7578b.E(r22);
        b();
        return this;
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // Y5.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        x r02 = this.f7577a;
        if (this.f7579c == false) goto L19;
        return;
    L19:
        g r12 = this.f7578b;     // Catch: Throwable -> L8
        long r22 = r12.f7555b;     // Catch: Throwable -> L8
        if (r22 <= 0) goto L7;
        r02.i(r22, r12);     // Catch: Throwable -> L8
    L7:
        th = null;
    L21:
        r02.close();     // Catch: Throwable -> L11
    L14:
        this.f7579c = true;
        if (th == null) goto L23;
        throw th;
    L23:
        return;
    L11:
        th = move-exception;
        if (th != null) goto L14;
        th = th;
    L8:
        th = th;
        goto L21
    }

    public final h d(byte[] r22) {
        kotlin.jvm.internal.l.g(r22, "source");
        if (this.f7579c == true) goto L7;
        this.f7578b.F(r22);
        b();
        return this;
    L7:
        throw new IllegalStateException("closed");
    }

    public final h e(int r22) {
        if (this.f7579c == true) goto L7;
        this.f7578b.H(r22);
        b();
        return this;
    L7:
        throw new IllegalStateException("closed");
    }

    public final h f(int r22) {
        if (this.f7579c == true) goto L7;
        this.f7578b.J(r22);
        b();
        return this;
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // Y5.x, java.io.Flushable
    public final void flush() {
        if (this.f7579c == true) goto L10;
        g r02 = this.f7578b;
        long r12 = r02.f7555b;
        x r42 = this.f7577a;
        if (r12 <= 0) goto L7;
        r42.i(r12, r02);
    L7:
        r42.flush();
        return;
    L10:
        throw new IllegalStateException("closed");
    }

    public final h h(int r22) {
        if (this.f7579c == true) goto L7;
        this.f7578b.K(r22);
        b();
        return this;
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // Y5.x
    public final void i(long r22, g r42) {
        kotlin.jvm.internal.l.g(r42, "source");
        if (this.f7579c == true) goto L7;
        this.f7578b.i(r22, r42);
        b();
        return;
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f7579c;
    }

    @Override // Y5.h
    public final long j(z r7) {
        long r02 = 0;
    L3:
        long r22 = r7.g(8192, this.f7578b);
        if (r22 == (-1)) goto L6;
        r02 = r02 + r22;
        b();
        goto L3
    L6:
        return r02;
    }

    @Override // Y5.h
    public final h l(String r22) {
        kotlin.jvm.internal.l.g(r22, "string");
        if (this.f7579c == true) goto L7;
        this.f7578b.M(r22);
        b();
        return this;
    L7:
        throw new IllegalStateException("closed");
    }

    public final String toString() {
        return "buffer(" + this.f7577a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer r22) {
        kotlin.jvm.internal.l.g(r22, "source");
        if (this.f7579c == true) goto L7;
        int r23 = this.f7578b.write(r22);
        b();
        return r23;
    L7:
        throw new IllegalStateException("closed");
    }
}
