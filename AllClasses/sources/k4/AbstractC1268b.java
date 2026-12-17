package k4;

import B3.C0093s;
import G.A0;
import j4.C1232b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import u.AbstractC1756i;

/* renamed from: k4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1268b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f12960a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f12961b = null;

    static {
        f12960a = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
        f12961b = StandardCharsets.ISO_8859_1;
    }

    public static boolean a(int r6, C1232b r7, int r8) {
        int r02 = r7.f12799c;
        C0093s r72 = r7.f12798b[AbstractC1756i.e(r8)];
        A0[] r82 = (A0[]) r72.f658c;
        int r12 = r82.length;
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r32 >= r12) goto L6;
        r42 = r42 + r82[r32].f2317a;
        r32 = r32 + 1;
        goto L3
    L6:
        if ((r02 - (r42 * r72.f657b)) < ((r6 + 7) / 8)) goto L10;
        return true;
    L10:
        return false;
    }
}
