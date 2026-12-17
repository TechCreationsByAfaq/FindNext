package okhttp3;

import W3.a;
import Y5.AbstractC0551b;
import Y5.B;
import Y5.g;
import Y5.j;
import Y5.z;
import java.io.Closeable;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MultipartReader implements Closeable {

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Part implements Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }
    }

    public final class PartSource implements z {
        @Override // Y5.z
        public final B a() {
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // Y5.z
        public final long g(long r32, g r52) {
            l.g(r52, "sink");
            if (r32 < 0) goto L7;
            throw null;
        L7:
            throw new IllegalArgumentException(l.k(Long.valueOf(r32), "byteCount < 0: ").toString());
        }
    }

    static {
        new Companion(0);
        j r02 = j.f7556d;
        AbstractC0551b.g(new j[]{a.g("\r\n"), a.g("--"), a.g(" "), a.g("\t")});
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
