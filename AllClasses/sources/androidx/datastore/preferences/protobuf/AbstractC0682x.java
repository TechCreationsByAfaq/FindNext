package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0682x {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f9305a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f9306b = null;

    static {
        Charset.forName("US-ASCII");
        f9305a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] r12 = new byte[0];
        f9306b = r12;
        ByteBuffer.wrap(r12);
        new C0667h(r12, 0, 0, false).e(0);     // Catch: C0684z -> L5
        return;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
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
