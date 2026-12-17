package L5;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* renamed from: L5.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0288c0 extends AbstractC0321z implements Closeable, AutoCloseable {
    public static final C0286b0 Key = null;

    static {
        Key = new C0286b0(AbstractC0321z.Key, new J5.o(3));
    }

    public abstract Executor getExecutor();
}
