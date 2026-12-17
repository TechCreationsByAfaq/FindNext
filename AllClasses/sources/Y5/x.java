package Y5;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes.dex */
public interface x extends Closeable, Flushable {
    B a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    void i(long r12, g r32);
}
