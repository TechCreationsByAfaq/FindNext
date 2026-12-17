package okhttp3.internal.ws;

import A.AbstractC0028w;
import Y5.f;
import Y5.g;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class WebSocketProtocol {

    /* renamed from: a, reason: collision with root package name */
    public static final WebSocketProtocol f14829a = null;

    static {
        f14829a = new WebSocketProtocol();
    }

    private WebSocketProtocol() {
    }

    public static String a(int r22) {
        if (r22 < 1000) goto L19;
        if (r22 >= 5000) goto L19;
        if (1004 > r22) goto L13;
        if (r22 >= 1007) goto L13;
    L20:
        return AbstractC0028w.o("Code ", r22, " is reserved and may not be used.");
    L13:
        if (1015 <= r22) goto L15;
    L17:
        return null;
    L15:
        if (r22 >= 3000) goto L17;
    L19:
        return l.k(Integer.valueOf(r22), "Code must be in range [1000,5000): ");
    }

    public static void b(f r7, byte[] r8) {
        l.g(r7, "cursor");
        l.g(r8, "key");
        int r02 = r8.length;
        int r12 = 0;
    L3:
        byte[] r22 = r7.f7551e;
        int r32 = r7.f7552f;
        int r42 = r7.f7553l;
        if (r22 == null) goto L7;
    L5:
        if (r32 >= r42) goto L7;
        int r13 = r12 % r02;
        r22[r32] = (byte) (r22[r32] ^ r8[r13]);
        r32 = r32 + 1;
        r12 = r13 + 1;
    L7:
        long r23 = r7.f7550d;
        g r43 = r7.f7547a;
        l.d(r43);
        if (r23 == r43.f7555b) goto L18;
        long r24 = r7.f7550d;
        if (r24 != (-1)) goto L13;
        long r25 = 0;
    L15:
        if (r7.c(r25) != (-1)) goto L3;
        return;
    L13:
        r25 = r24 + (r7.f7553l - r7.f7552f);
        goto L15
    L18:
        throw new IllegalStateException("no more bytes");
    }
}
