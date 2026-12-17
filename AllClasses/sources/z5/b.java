package Z5;

import Y5.w;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f7625a = null;

    static {
        f7625a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static final int a(char r32) {
        if ('0' > r32) goto L8;
        if (r32 >= ':') goto L8;
        return r32 - '0';
    L8:
        if ('a' > r32) goto L13;
        if (r32 >= 'g') goto L13;
        return r32 - 'W';
    L13:
        if ('A' > r32) goto L19;
        if (r32 >= 'G') goto L19;
        return r32 - '7';
    L19:
        throw new IllegalArgumentException("Unexpected hex digit: " + r32);
    }

    public static final int b(w r42, int r52) {
        l.g(r42, "<this>");
        int r53 = r52 + 1;
        int r12 = r42.f7592e.length;
        int[] r43 = r42.f7593f;
        l.g(r43, "<this>");
        int r13 = r12 - 1;
        int r02 = 0;
    L3:
        if (r02 > r13) goto L9;
        int r22 = (r02 + r13) >>> 1;
        int r32 = r43[r22];
        if (r32 < r53) goto L6;
        if (r32 <= r53) goto L10;
        r13 = r22 - 1;
    L10:
        if (r22 < 0) goto L13;
        return r22;
    L13:
        return ~r22;
    L6:
        r02 = r22 + 1;
        goto L3
    L9:
        r22 = (-r02) - 1;
        goto L10
    }
}
