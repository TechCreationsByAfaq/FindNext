package okhttp3;

import Y5.i;
import Y5.m;
import java.io.Closeable;
import java.io.Flushable;
import kotlin.jvm.internal.l;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.platform.Platform;

/* loaded from: classes.dex */
public final class Cache implements Closeable, Flushable {

    public static final class CacheResponseBody extends ResponseBody {

        /* renamed from: okhttp3.Cache$CacheResponseBody$1, reason: invalid class name */
        public final class AnonymousClass1 extends m {
            @Override // Y5.m, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                throw null;
            }
        }

        @Override // okhttp3.ResponseBody
        public final long b() {
            return -1;
        }

        @Override // okhttp3.ResponseBody
        public final i c() {
            return null;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Entry {

        public static final class Companion {
            public /* synthetic */ Companion(int r12) {
                this();
            }

            private Companion() {
            }
        }

        static {
            new Companion(0);
            Platform.f14741a.getClass();
            Platform.f14742b.getClass();
            l.k("-Sent-Millis", "OkHttp");
            Platform.f14742b.getClass();
            l.k("-Received-Millis", "OkHttp");
        }
    }

    public final class RealCacheRequest implements CacheRequest {

        /* renamed from: okhttp3.Cache$RealCacheRequest$1, reason: invalid class name */
        public final class AnonymousClass1 extends Y5.l {
            @Override // Y5.l, Y5.x, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                throw null;
            }
        }
    }

    static {
        new Companion(0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // java.io.Flushable
    public final void flush() {
        throw null;
    }
}
