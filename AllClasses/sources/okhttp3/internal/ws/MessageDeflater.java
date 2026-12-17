package okhttp3.internal.ws;

import Y5.g;
import Y5.k;
import java.io.Closeable;
import java.util.zip.Deflater;

/* loaded from: classes.dex */
public final class MessageDeflater implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14781a;

    /* renamed from: b, reason: collision with root package name */
    public final g f14782b;

    /* renamed from: c, reason: collision with root package name */
    public final Deflater f14783c;

    /* renamed from: d, reason: collision with root package name */
    public final k f14784d;

    public MessageDeflater(boolean r42) {
        this.f14781a = r42;
        g r43 = new g();
        this.f14782b = r43;
        Deflater r02 = new Deflater(-1, true);
        this.f14783c = r02;
        this.f14784d = new k(r43, r02);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f14784d.close();
    }
}
