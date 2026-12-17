package K5;

import s5.AbstractC1693g;

/* loaded from: classes.dex */
public abstract class m extends l {
    public static boolean d0(String r02, String r12) {
        if (r02 != null) goto L8;
        if (r12 != null) goto L5;
        return true;
    L5:
        return false;
    L8:
        return r02.equalsIgnoreCase(r12);
    }

    public static final boolean e0(int r6, int r7, int r8, String r9, String r10, boolean r11) {
        kotlin.jvm.internal.l.g(r9, "<this>");
        kotlin.jvm.internal.l.g(r10, "other");
        if (r11 == true) goto L6;
        return r9.regionMatches(r6, r10, r7, r8);
    L6:
        return r9.regionMatches(r11, r6, r10, r7, r8);
    }

    public static String f0(int r32, String r42) {
        if (r32 < 0) goto L23;
        if (r32 == 0) goto L26;
        int r12 = 1;
        if (r32 == 1) goto L21;
        int r22 = r42.length();
        if (r22 == 0) goto L27;
        if (r22 == 1) goto L16;
        StringBuilder r02 = new StringBuilder(r42.length() * r32);
        if (1 > r32) goto L15;
    L12:
        r02.append(r42);
        if (r12 == r32) goto L15;
        r12 = r12 + 1;
    L15:
        String r03 = r02.toString();
        kotlin.jvm.internal.l.d(r03);
        return r03;
    L16:
        int r04 = 0;
        char r43 = r42.charAt(0);
        char[] r13 = new char[r32];
    L17:
        if (r04 >= r32) goto L29;
        r13[r04] = r43;
        r04 = r04 + 1;
        goto L17
    L29:
        return new String(r13);
    L27:
        return "";
    L21:
        return r42.toString();
    L26:
        return "";
    L23:
        throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + r32 + '.').toString());
    }

    public static String g0(String r7, String r8, String r9) {
        kotlin.jvm.internal.l.g(r7, "<this>");
        kotlin.jvm.internal.l.g(r9, "newValue");
        int r12 = f.p0(0, r7, r8, false);
        if (r12 < 0) goto L23;
        int r22 = r8.length();
        int r32 = 1;
        if (r22 < 1) goto L9;
        r32 = r22;
    L9:
        int r52 = r9.length() + (r7.length() - r22);
        if (r52 < 0) goto L19;
        StringBuilder r42 = new StringBuilder(r52);
        int r53 = 0;
    L12:
        r42.append(r7, r53, r12);
        r42.append(r9);
        r53 = r12 + r22;
        if (r12 >= r7.length()) goto L16;
        r12 = f.p0(r12 + r32, r7, r8, false);
        if (r12 > 0) goto L12;
    L16:
        r42.append(r7, r53, r7.length());
        String r72 = r42.toString();
        kotlin.jvm.internal.l.f(r72, "toString(...)");
        return r72;
    L19:
        throw new OutOfMemoryError();
    L23:
        return r7;
    }

    public static boolean h0(String r6, String r7, int r8, boolean r9) {
        kotlin.jvm.internal.l.g(r6, "<this>");
        if (r9 == true) goto L7;
        return r6.startsWith(r7, r8);
    L7:
        return e0(r8, 0, r7.length(), r6, r7, r9);
    }

    public static boolean i0(String r6, String r7, boolean r8) {
        kotlin.jvm.internal.l.g(r6, "<this>");
        kotlin.jvm.internal.l.g(r7, "prefix");
        if (r8 == true) goto L7;
        return r6.startsWith(r7);
    L7:
        return e0(0, 0, r7.length(), r6, r7, r8);
    }

    public static Integer j0(String r11) {
        AbstractC1693g.p(10);
        int r12 = r11.length();
        if (r12 == 0) goto L42;
        int r32 = 0;
        char r42 = r11.charAt(0);
        int r6 = -2147483647;
        if (kotlin.jvm.internal.l.h(r42, 48) >= 0) goto L17;
        int r52 = 1;
        if (r12 != 1) goto L11;
        return null;
    L11:
        if (r42 != '+') goto L13;
        boolean r43 = false;
    L18:
        int r8 = -59652323;
    L19:
        if (r52 >= r12) goto L32;
        int r9 = Character.digit(r11.charAt(r52), 10);
        if (r9 < 0) goto L45;
        if (r32 >= r8) goto L28;
        if (r8 != (-59652323)) goto L46;
        r8 = r6 / 10;
        if (r32 >= r8) goto L28;
        return null;
    L46:
        return null;
    L28:
        int r33 = r32 * 10;
        if (r33 < (r6 + r9)) goto L48;
        r32 = r33 - r9;
        r52 = r52 + 1;
        goto L19
    L48:
        return null;
    L45:
        return null;
    L32:
        if (r43 == false) goto L35;
        Integer r112 = Integer.valueOf(r32);
    L36:
        return r112;
    L35:
        r112 = Integer.valueOf(-r32);
        goto L36
    L13:
        if (r42 != '-') goto L44;
        r6 = Integer.MIN_VALUE;
        r43 = true;
        goto L18
    L44:
        return null;
    L17:
        r43 = false;
        r52 = 0;
        goto L18
    L42:
        return null;
    }

    public static Long k0(String r19) {
        AbstractC1693g.p(10);
        int r22 = r19.length();
        if (r22 == 0) goto L44;
        int r42 = 0;
        char r52 = r19.charAt(0);
        long r7 = -9223372036854775807L;
        if (kotlin.jvm.internal.l.h(r52, 48) >= 0) goto L17;
        boolean r6 = true;
        if (r22 != 1) goto L11;
        return null;
    L11:
        if (r52 != '+') goto L13;
        r6 = false;
        r42 = 1;
    L18:
        long r9 = -256204778801521550L;
        long r11 = 0;
        long r13 = -256204778801521550L;
    L19:
        if (r42 >= r22) goto L34;
        int r53 = Character.digit(r19.charAt(r42), 10);
        if (r53 < 0) goto L47;
        if (r11 < r13) goto L26;
    L30:
        long r112 = r11 * 10;
        long r92 = r53;
        if (r112 < (r7 + r92)) goto L50;
        r11 = r112 - r92;
        r42 = r42 + 1;
        r9 = -256204778801521550L;
        goto L19
    L50:
        return null;
    L26:
        if (r13 != r9) goto L48;
        r13 = r7 / 10;
        if (r11 >= r13) goto L30;
        return null;
    L48:
        return null;
    L47:
        return null;
    L34:
        if (r6 == false) goto L37;
        Long r02 = Long.valueOf(r11);
    L38:
        return r02;
    L37:
        r02 = Long.valueOf(-r11);
        goto L38
    L13:
        if (r52 != '-') goto L46;
        r7 = Long.MIN_VALUE;
        r42 = 1;
        goto L18
    L46:
        return null;
    L17:
        r6 = false;
        goto L18
    L44:
        return null;
    }
}
