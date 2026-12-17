package okhttp3;

import K5.a;
import K5.m;
import Y5.h;
import Y5.j;
import java.io.File;
import java.nio.charset.Charset;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;
import okhttp3.MediaType;
import okhttp3.internal.Util;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public abstract class RequestBody {
    public static final Companion Companion = null;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static RequestBody$Companion$toRequestBody$2 a(String r10, MediaType r11) {
            l.g(r10, "<this>");
            Charset r22 = a.f3495a;
            if (r11 == null) goto L25;
            MediaType.Companion r23 = MediaType.f14252c;
            String[] r24 = r11.f14256b;
            int r42 = AbstractC1812s.c(0, r24.length - 1, 2);
            if (r42 < 0) goto L13;
            int r6 = 0;
        L7:
            int r7 = r6 + 2;
            if (m.d0(r24[r6], "charset") == true) goto L9;
            if (r6 == r42) goto L13;
            r6 = r7;
            goto L7
        L9:
            String r02 = r24[r6 + 1];
        L14:
            if (r02 != null) goto L29;
            r22 = null;
        L20:
            if (r22 != null) goto L25;
            r22 = a.f3495a;
            String r112 = r11 + "; charset=utf-8";
            MediaType.f14252c.getClass();
            l.g(r112, "<this>");
            r11 = MediaType.Companion.a(r112);     // Catch: IllegalArgumentException -> L24
        L24:
            r11 = null;
            goto L25
        L29:
            Charset r03 = Charset.forName(r02);     // Catch: IllegalArgumentException -> L18
        L19:
            r22 = r03;
        L18:
            r03 = null;
        L13:
            r02 = null;
        L25:
            byte[] r102 = r10.getBytes(r22);
            l.f(r102, "this as java.lang.String).getBytes(charset)");
            return b(r11, r102, 0, r102.length);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [okhttp3.RequestBody$Companion$toRequestBody$2] */
        public static RequestBody$Companion$toRequestBody$2 b(final MediaType r10, final byte[] r11, final int r12, final int r13) {
            l.g(r11, "<this>");
            long r02 = r11.length;
            long r22 = r12;
            long r42 = r13;
            byte[] r6 = Util.f14379a;
            if ((r22 | r42) < 0) goto L11;
            if (r22 > r02) goto L11;
            if ((r02 - r22) < r42) goto L11;
            return new RequestBody$Companion$toRequestBody$2(r10, r11, r13, r12);
        L11:
            throw new ArrayIndexOutOfBoundsException();
        }

        public static /* synthetic */ RequestBody$Companion$toRequestBody$2 c(Companion r12, byte[] r22, MediaType r32, int r42, int r52) {
            if ((r52 & 1) == 0) goto L6;
            r32 = null;
        L6:
            if ((r52 & 2) == 0) goto L8;
            r42 = 0;
        L8:
            int r53 = r22.length;
            r12.getClass();
            return b(r32, r22, r42, r53);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(0);
    }

    public RequestBody() {
    }

    public static final RequestBody create(String r12, MediaType r22) {
        Companion.getClass();
        return Companion.a(r12, r22);
    }

    public long contentLength() {
        return -1;
    }

    public abstract MediaType contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(h r12);

    @InterfaceC1501a
    public static final RequestBody create(MediaType r12, j r22) {
        Companion.getClass();
        l.g(r22, "content");
        return new RequestBody$Companion$toRequestBody$1(r12, r22);
    }

    @InterfaceC1501a
    public static final RequestBody create(MediaType r12, File r22) {
        Companion.getClass();
        l.g(r22, "file");
        return new RequestBody$Companion$asRequestBody$1(r12, r22);
    }

    @InterfaceC1501a
    public static final RequestBody create(MediaType r12, String r22) {
        Companion.getClass();
        l.g(r22, "content");
        return Companion.a(r22, r12);
    }

    @InterfaceC1501a
    public static final RequestBody create(MediaType r22, byte[] r32) {
        Companion.getClass();
        l.g(r32, "content");
        return Companion.b(r22, r32, 0, r32.length);
    }

    @InterfaceC1501a
    public static final RequestBody create(MediaType r12, byte[] r22, int r32) {
        Companion.getClass();
        l.g(r22, "content");
        return Companion.b(r12, r22, r32, r22.length);
    }

    public static final RequestBody create(byte[] r42) {
        Companion r02 = Companion;
        r02.getClass();
        l.g(r42, "<this>");
        return Companion.c(r02, r42, null, 0, 7);
    }

    public static final RequestBody create(byte[] r32, MediaType r42) {
        Companion r02 = Companion;
        r02.getClass();
        l.g(r32, "<this>");
        return Companion.c(r02, r32, r42, 0, 6);
    }

    public static final RequestBody create(byte[] r22, MediaType r32, int r42) {
        Companion r02 = Companion;
        r02.getClass();
        l.g(r22, "<this>");
        return Companion.c(r02, r22, r32, r42, 4);
    }

    public static final RequestBody create(byte[] r12, MediaType r22, int r32, int r42) {
        Companion.getClass();
        return Companion.b(r22, r12, r32, r42);
    }

    public static final RequestBody create(j r12, MediaType r22) {
        Companion.getClass();
        l.g(r12, "<this>");
        return new RequestBody$Companion$toRequestBody$1(r22, r12);
    }

    public static final RequestBody create(File r12, MediaType r22) {
        Companion.getClass();
        l.g(r12, "<this>");
        return new RequestBody$Companion$asRequestBody$1(r22, r12);
    }

    @InterfaceC1501a
    public static final RequestBody create(MediaType r12, byte[] r22, int r32, int r42) {
        Companion.getClass();
        l.g(r22, "content");
        return Companion.b(r12, r22, r32, r42);
    }
}
