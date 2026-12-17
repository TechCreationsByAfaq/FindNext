package com.mapbox.common;

import Y5.g;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class ResponseReadStream implements ReadStream {
    private boolean exhausted;
    private final g okioBuffer;
    private long readBytes;

    public ResponseReadStream(g r22) {
        l.g(r22, "okioBuffer");
        this.okioBuffer = r22;
    }

    public final boolean getExhausted() {
        return this.exhausted;
    }

    public final g getOkioBuffer() {
        return this.okioBuffer;
    }

    public final long getReadBytes() {
        return this.readBytes;
    }

    @Override // com.mapbox.common.ReadStream
    public boolean isExhausted() {
        return this.exhausted;
    }

    @Override // com.mapbox.common.ReadStream
    public boolean isReadable() {
        if (this.okioBuffer.f7555b <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.mapbox.common.ReadStream
    public Expected<String, Long> read(Buffer r7) {
        l.g(r7, "commonBuffer");
        ByteBuffer r72 = r7.getData().getBuffer();     // Catch: Exception -> L13
        l.f(r72, "commonBuffer.data.buffer");     // Catch: Exception -> L13
        long r02 = 0;
    L6:
        if (isReadable() == false) goto L16;
        if (r72.hasRemaining() == false) goto L16;
        int r22 = this.okioBuffer.read(r72);     // Catch: Exception -> L13
        if (r22 == (-1)) goto L11;
        long r23 = r22;
        r02 = r02 + r23;     // Catch: Exception -> L13
        this.readBytes += r23;
        goto L6
    L11:
        this.exhausted = true;     // Catch: Exception -> L13
        Expected<String, Long> r73 = ExpectedFactory.createValue(Long.valueOf(r02));     // Catch: Exception -> L13
        l.f(r73, "createValue(totalRead)");     // Catch: Exception -> L13
        return r73;
    L16:
        Expected<String, Long> r74 = ExpectedFactory.createValue(Long.valueOf(r02));     // Catch: Exception -> L13
        l.f(r74, "createValue(totalRead)");     // Catch: Exception -> L13
        return r74;
    L13:
        e = move-exception;
        String r75 = e.getMessage();
        if (r75 != null) goto L21;
        r75 = "Unknown stream error";
    L21:
        Expected<String, Long> r76 = ExpectedFactory.createError(r75);
        l.f(r76, "createError(e.message ?: \"Unknown stream error\")");
        return r76;
    }

    @Override // com.mapbox.common.ReadStream
    public long readBytes() {
        return this.readBytes;
    }

    public final void setExhausted(boolean r12) {
        this.exhausted = r12;
    }

    public final void setReadBytes(long r12) {
        this.readBytes = r12;
    }
}
