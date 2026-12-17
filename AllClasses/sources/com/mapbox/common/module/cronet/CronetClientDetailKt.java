package com.mapbox.common.module.cronet;

import Y5.g;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Buffer;
import com.mapbox.common.ReadStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CronetClientDetailKt {
    public static final /* synthetic */ g access$toOkioBuffer(ReadStream r02) {
        return toOkioBuffer(r02);
    }

    private static final g toOkioBuffer(ReadStream r52) {
        g r02 = new g();
        ByteBuffer r12 = ByteBuffer.allocateDirect(4096);
        Buffer r22 = new Buffer(new DataRef(r12));
    L4:
        if (r52.isExhausted() == true) goto L10;
        r12.clear();
        Expected<String, Long> r32 = r52.read(r22);
        l.f(r32, "this.read(commonBuffer)");
        if (r32.isValue() == false) goto L8;
        Long r33 = r32.getValue();
        l.d(r33);
        r12.limit((int) r33.longValue());
        r02.write(r12);
        goto L4
    L8:
        String r03 = r32.getError();
        l.d(r03);
        throw new IOException(r03);
    L10:
        return r02;
    }
}
