package okhttp3.internal.cache;

import Y5.g;
import Y5.l;
import java.io.IOException;

/* loaded from: classes.dex */
public class FaultHidingSink extends l {

    /* renamed from: b, reason: collision with root package name */
    public boolean f14392b;

    @Override // Y5.l, Y5.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f14392b == false) goto L9;
        return;
    L9:
        super.close();     // Catch: IOException -> L7
        return;
    L7:
        this.f14392b = true;
        throw null;
    }

    @Override // Y5.l, Y5.x, java.io.Flushable
    public final void flush() {
        if (this.f14392b == false) goto L9;
        return;
    L9:
        super.flush();     // Catch: IOException -> L7
        return;
    L7:
        this.f14392b = true;
        throw null;
    }

    @Override // Y5.l, Y5.x
    public final void i(long r22, g r42) {
        if (this.f14392b == false) goto L10;
        r42.A(r22);
        return;
    L10:
        this.f7563a.i(r22, r42);     // Catch: IOException -> L8
        return;
    L8:
        this.f14392b = true;
        throw null;
    }
}
