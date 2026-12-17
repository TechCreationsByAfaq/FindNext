package com.mapbox.common.module.okhttp;

import Y5.g;
import Y5.h;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Buffer;
import com.mapbox.common.ReadStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.l;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes.dex */
public final class StreamingRequestBody extends RequestBody {
    private final g buffer;
    private final MediaType contentType;
    private final ReadStream inputStream;

    public StreamingRequestBody(ReadStream r32, MediaType r42) {
        l.g(r32, "inputStream");
        this.inputStream = r32;
        this.contentType = r42;
        this.buffer = new g();
        ByteBuffer r33 = ByteBuffer.allocateDirect(4096);
        Buffer r43 = new Buffer(new DataRef(r33));
    L4:
        if (this.inputStream.isExhausted() == true) goto L10;
        r33.clear();
        Expected<String, Long> r02 = this.inputStream.read(r43);
        l.f(r02, "inputStream.read(commonBuffer)");
        if (r02.isValue() == false) goto L8;
        Long r03 = r02.getValue();
        l.d(r03);
        r33.limit((int) r03.longValue());
        this.buffer.write(r33);
        goto L4
    L8:
        String r44 = r02.getError();
        l.d(r44);
        throw new IOException(r44);
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return this.buffer.f7555b;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.contentType;
    }

    public final g getBuffer() {
        return this.buffer;
    }

    public final MediaType getContentType() {
        return this.contentType;
    }

    public final ReadStream getInputStream() {
        return this.inputStream;
    }

    @Override // okhttp3.RequestBody
    public boolean isOneShot() {
        return false;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(h r22) {
        l.g(r22, "sink");
        r22.j(this.buffer.f());
    }
}
