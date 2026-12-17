package okhttp3.internal.cache;

import Y5.m;

/* loaded from: classes.dex */
public final class DiskLruCache$Entry$newSource$1 extends m {

    /* renamed from: b, reason: collision with root package name */
    public boolean f14391b;

    @Override // Y5.m, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        if (this.f14391b == false) goto L5;
        return;
    L5:
        this.f14391b = true;
        throw null;
    }
}
