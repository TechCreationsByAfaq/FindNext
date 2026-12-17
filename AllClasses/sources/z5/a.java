package Z5;

import Y5.g;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f7624a = null;

    static {
        byte[] r02 = "0123456789abcdef".getBytes(K5.a.f3495a);
        l.f(r02, "this as java.lang.String).getBytes(charset)");
        f7624a = r02;
    }

    public static final String a(long r6, g r8) {
        l.g(r8, "<this>");
        if (r6 <= 0) goto L7;
        long r32 = r6 - 1;
        if (r8.n(r32) != 13) goto L7;
        String r62 = r8.y(r32, K5.a.f3495a);
        r8.A(2);
        return r62;
    L7:
        String r63 = r8.y(r6, K5.a.f3495a);
        r8.A(1);
        return r63;
    }
}
