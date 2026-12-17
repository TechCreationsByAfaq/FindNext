package okhttp3;

import Y5.i;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public abstract class ResponseBody implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public static final Companion f14365a = null;

    public static final class BomAwareReader extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // java.io.Reader
        public final int read(char[] r12, int r22, int r32) {
            l.g(r12, "cbuf");
            throw new IOException("Stream closed");
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14365a = new Companion(0);
    }

    public ResponseBody() {
    }

    public abstract long b();

    public abstract i c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Util.c(c());
    }
}
