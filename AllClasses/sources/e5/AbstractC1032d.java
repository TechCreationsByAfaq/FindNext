package e5;

import java.io.Closeable;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* renamed from: e5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1032d implements Closeable {
    public final void b(int r22) {
        if (n() < r22) goto L6;
        return;
    L6:
        throw new IndexOutOfBoundsException();
    }

    public boolean d() {
        return this instanceof C1081t1;
    }

    public abstract AbstractC1032d e(int r12);

    public abstract void f(OutputStream r12, int r22);

    public abstract void h(ByteBuffer r12);

    public abstract void k(byte[] r12, int r22, int r32);

    public abstract int m();

    public abstract int n();

    public void o() {
        throw new UnsupportedOperationException();
    }

    public abstract void p(int r12);

    public void c() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
