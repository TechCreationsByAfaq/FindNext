package a6;

import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* loaded from: classes.dex */
public final class a extends UploadDataProvider {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f8716a;

    public a(ByteBuffer r12) {
        this.f8716a = r12;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.f8716a.limit();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink r52, ByteBuffer r6) {
        if (r6.hasRemaining() == false) goto L11;
        int r02 = r6.remaining();
        ByteBuffer r12 = this.f8716a;
        if (r02 < r12.remaining()) goto L7;
        r6.put(r12);
    L8:
        r52.onReadSucceeded(false);
        return;
    L7:
        int r03 = r12.limit();
        int r22 = r12.position();
        ByteBuffer r23 = (ByteBuffer) r12.limit(r6.remaining() + r22);
        r6.put(r12);
        ByteBuffer r62 = (ByteBuffer) r12.limit(r03);
        goto L8
    L11:
        throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink r32) {
        ByteBuffer r02 = (ByteBuffer) this.f8716a.position(0);
        r32.onRewindSucceeded();
    }
}
