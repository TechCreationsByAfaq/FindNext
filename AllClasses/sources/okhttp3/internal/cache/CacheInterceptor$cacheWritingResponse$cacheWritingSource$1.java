package okhttp3.internal.cache;

import Y5.B;
import Y5.g;
import Y5.z;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class CacheInterceptor$cacheWritingResponse$cacheWritingSource$1 implements z {

    /* renamed from: a, reason: collision with root package name */
    public boolean f14388a;

    @Override // Y5.z
    public final B a() {
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f14388a == false) goto L5;
        throw null;
    L5:
        if (Util.h(this, TimeUnit.MILLISECONDS) == true) goto L9;
        this.f14388a = true;
        throw null;
    L9:
        throw null;
    }

    @Override // Y5.z
    public final long g(long r12, g r32) {
        l.g(r32, "sink");
        throw null;
    }
}
