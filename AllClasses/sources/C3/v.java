package C3;

import c5.j0;
import c5.k0;
import com.google.protobuf.AbstractC0911k;
import java.security.SecureRandom;
import java.util.Iterator;
import s5.AbstractC1693g;
import t3.C1727o;
import t3.EnumC1726n;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final SecureRandom f960a = null;

    static {
        f960a = new SecureRandom();
    }

    public static Object a(Iterator r12) {
        if (r12.hasNext() == true) goto L7;
        return null;
    L7:
        return r12.next();
    }

    public static int b(byte[] r42, byte[] r52) {
        int r02 = Math.min(r42.length, r52.length);
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L13;
        int r22 = r42[r12] & 255;
        int r32 = r52[r12] & 255;
        if (r22 < r32) goto L6;
        if (r22 > r32) goto L9;
        r12 = r12 + 1;
        goto L3
    L9:
        return 1;
    L6:
        return -1;
    L13:
        return Integer.compare(r42.length, r52.length);
    }

    public static int c(AbstractC0911k r42, AbstractC0911k r52) {
        int r02 = Math.min(r42.size(), r52.size());
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L13;
        int r22 = r42.d(r12) & 255;
        int r32 = r52.d(r12) & 255;
        if (r22 < r32) goto L6;
        if (r22 > r32) goto L9;
        r12 = r12 + 1;
        goto L3
    L9:
        return 1;
    L6:
        return -1;
    L13:
        return Integer.compare(r42.size(), r52.size());
    }

    public static int d(double r42, long r6) {
        if (Double.isNaN(r42) == false) goto L6;
        return -1;
    L6:
        if (r42 >= (-9.223372036854776E18d)) goto L9;
        return -1;
    L9:
        if (r42 < 9.223372036854776E18d) goto L11;
        return 1;
    L11:
        int r12 = Long.compare((long) r42, r6);
        if (r12 == 0) goto L15;
        return r12;
    L15:
        return AbstractC1693g.A(r42, r6);
    }

    public static int e(String r42, String r52) {
        int r02 = 0;
        if (r42 != r52) goto L5;
        return 0;
    L5:
        int r12 = Math.min(r42.length(), r52.length());
    L6:
        if (r02 >= r12) goto L19;
        char r22 = r42.charAt(r02);
        char r32 = r52.charAt(r02);
        if (r22 != r32) goto L10;
        r02 = r02 + 1;
        goto L6
    L10:
        if (Character.isSurrogate(r22) != Character.isSurrogate(r32)) goto L13;
        return Character.compare(r22, r32);
    L13:
        if (Character.isSurrogate(r22) == false) goto L15;
        return 1;
    L15:
        return -1;
    L19:
        return Integer.compare(r42.length(), r52.length());
    }

    public static C1727o f(j0 r52) {
        r52.getClass();
        k0 r02 = new k0(r52);
        String r22 = r02.getMessage();
        int r53 = r52.f9995a.f9980a;
        return new C1727o(r22, (EnumC1726n) EnumC1726n.f15567r.get(r53, EnumC1726n.f15558d), r02);
    }

    public static StringBuilder g(CharSequence r22, int r32, String r42) {
        StringBuilder r02 = new StringBuilder();
        if (r32 == 0) goto L7;
        r02.append(r22);
        int r12 = 1;
    L5:
        if (r12 >= r32) goto L7;
        r02.append(r42);
        r02.append(r22);
        r12 = r12 + 1;
    L7:
        return r02;
    }

    public static String h(AbstractC0911k r6) {
        int r02 = r6.size();
        StringBuilder r12 = new StringBuilder(r02 * 2);
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L6;
        byte r32 = r6.d(r22);
        r12.append(Character.forDigit((r32 & 255) >>> 4, 16));
        r12.append(Character.forDigit(r32 & 15, 16));
        r22 = r22 + 1;
        goto L3
    L6:
        return r12.toString();
    }
}
