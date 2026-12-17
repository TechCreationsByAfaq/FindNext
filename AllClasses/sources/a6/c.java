package a6;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* loaded from: classes.dex */
public final class c extends UploadDataProvider {

    /* renamed from: a, reason: collision with root package name */
    public volatile FileChannel f8717a;

    /* renamed from: b, reason: collision with root package name */
    public final b f8718b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8719c;

    public c(b r22) {
        this.f8719c = new Object();
        this.f8718b = r22;
    }

    public final FileChannel b() {
        if (this.f8717a != null) goto L16;
        Object r02 = this.f8719c;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.f8717a != null) goto L11;
        this.f8717a = this.f8718b.q();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r02);     // Catch: Throwable -> L9
    L16:
        return this.f8717a;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileChannel r02 = this.f8717a;
        if (r02 == null) goto L6;
        r02.close();
        return;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return b().size();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink r6, ByteBuffer r7) {
        if (r7.hasRemaining() == false) goto L13;
        FileChannel r02 = b();
        int r22 = 0;
    L5:
        if (r22 != 0) goto L10;
        int r32 = r02.read(r7);
        if (r32 == (-1)) goto L10;
        r22 = r22 + r32;
    L10:
        r6.onReadSucceeded(false);
        return;
    L13:
        throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink r42) {
        b().position(0);
        r42.onRewindSucceeded();
    }
}
