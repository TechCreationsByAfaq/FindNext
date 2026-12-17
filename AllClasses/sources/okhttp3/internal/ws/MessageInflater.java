package okhttp3.internal.ws;

import Y5.g;
import Y5.p;
import Y5.t;
import java.io.Closeable;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class MessageInflater implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14786a;

    /* renamed from: b, reason: collision with root package name */
    public final g f14787b;

    /* renamed from: c, reason: collision with root package name */
    public final Inflater f14788c;

    /* renamed from: d, reason: collision with root package name */
    public final p f14789d;

    public MessageInflater(boolean r42) {
        this.f14786a = r42;
        g r43 = new g();
        this.f14787b = r43;
        Inflater r02 = new Inflater(true);
        this.f14788c = r02;
        this.f14789d = new p(new t(r43), r02);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f14789d.close();
    }
}
