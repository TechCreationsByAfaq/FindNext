package h5;

import Y5.t;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f12294a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Y5.j f12295b = null;

    static {
        f12294a = Logger.getLogger(AbstractC1150g.class.getName());
        Y5.j r02 = Y5.j.f7556d;
        f12295b = W3.a.g("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    public static int a(t r22) {
        int r02 = ((r22.d() & 255) << 16) | ((r22.d() & 255) << 8);
        return (r22.d() & 255) | r02;
    }

    public static int b(int r12, byte r22, short r32) {
        if ((r22 & 8) == 0) goto L5;
        r12 = r12 - 1;
    L5:
        if (r32 <= r12) goto L7;
        c("PROTOCOL_ERROR padding %s > remaining length %s", new Object[]{Short.valueOf(r32), Integer.valueOf(r12)});
        throw null;
    L7:
        return (short) (r12 - r32);
    }

    public static void c(String r22, Object... r32) {
        throw new IOException(String.format(Locale.US, r22, r32));
    }
}
