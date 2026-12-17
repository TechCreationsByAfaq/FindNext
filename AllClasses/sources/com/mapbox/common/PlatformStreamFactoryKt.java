package com.mapbox.common;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class PlatformStreamFactoryKt {
    public static final ReadStream asReadStream(final InputStream r12) {
        l.g(r12, "<this>");
        return new AnonymousClass1(r12);
    }

    public static final ReadStream fileReadStream(String r12) {
        l.g(r12, "path");
        return asReadStream(new FileInputStream(new File(r12)));
    }

    public static final ReadStream memoryReadStream(String r22) {
        l.g(r22, "str");
        byte[] r23 = r22.getBytes(K5.a.f3495a);
        l.f(r23, "this as java.lang.String).getBytes(charset)");
        return asReadStream(new ByteArrayInputStream(r23));
    }
}
