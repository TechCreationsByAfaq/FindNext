package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class K {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f10723a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f10724b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final ByteBuffer f10725c = null;

    static {
        Charset.forName("US-ASCII");
        f10723a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] r12 = new byte[0];
        f10724b = r12;
        f10725c = ByteBuffer.wrap(r12);
        AbstractC0919o.f(r12, 0, 0, false);
    }

    public static void a(Object r02, String r12) {
        if (r02 == null) goto L5;
        return;
    L5:
        throw new NullPointerException(r12);
    }

    public static int b(long r22) {
        return (int) (r22 ^ (r22 >>> 32));
    }
}
