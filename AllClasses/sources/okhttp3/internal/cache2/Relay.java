package okhttp3.internal.cache2;

import W3.a;
import Y5.B;
import Y5.g;
import Y5.j;
import Y5.z;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class Relay {

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public final class RelaySource implements z {
        @Override // Y5.z
        public final B a() {
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // Y5.z
        public final long g(long r12, g r32) {
            l.g(r32, "sink");
            throw new IllegalStateException("Check failed.");
        }
    }

    static {
        new Companion(0);
        j r02 = j.f7556d;
        a.g("OkHttp cache v1\n");
        a.g("OkHttp DIRTY :(\n");
    }
}
