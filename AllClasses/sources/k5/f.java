package K5;

import A.AbstractC0028w;
import J5.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p5.AbstractC1547m;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public abstract class f extends m {
    public static String A0(String r32, String r42) {
        int r02 = u0(r32, '.', 0, 6);
        if (r02 == (-1)) goto L7;
        String r43 = r32.substring(r02 + 1, r32.length());
        kotlin.jvm.internal.l.f(r43, "substring(...)");
        return r43;
    L7:
        return r42;
    }

    public static String B0(int r12, String r22) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        if (r12 < 0) goto L10;
        int r02 = r22.length();
        if (r12 <= r02) goto L7;
        r12 = r02;
    L7:
        String r13 = r22.substring(0, r12);
        kotlin.jvm.internal.l.f(r13, "substring(...)");
        return r13;
    L10:
        throw new IllegalArgumentException(AbstractC0028w.o("Requested character count ", r12, " is less than zero.").toString());
    }

    public static CharSequence C0(CharSequence r52) {
        kotlin.jvm.internal.l.g(r52, "<this>");
        int r02 = r52.length() - 1;
        int r22 = 0;
        boolean r32 = false;
    L3:
        if (r22 > r02) goto L16;
        if (r32 == true) goto L6;
        int r42 = r22;
    L7:
        boolean r43 = AbstractC1693g.K(r52.charAt(r42));
        if (r32 == false) goto L9;
        if (r43 == false) goto L16;
        r02 = r02 - 1;
        goto L3
    L9:
        if (r43 == false) goto L10;
        r22 = r22 + 1;
        goto L3
    L10:
        r32 = true;
        goto L3
    L6:
        r42 = r02;
    L16:
        return r52.subSequence(r22, r02 + 1);
    }

    public static boolean l0(CharSequence r12, String r22, boolean r32) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r22, "other");
        if (q0(2, r12, r22, r32) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean m0(CharSequence r22, char r32) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        if (r0(r22, r32, 0, 2) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean n0(CharSequence r8, String r9) {
        if ((r8 instanceof String) == false) goto L6;
        return ((String) r8).endsWith(r9);
    L6:
        return w0(r8, r8.length() - r9.length(), r9, 0, r9.length(), false);
    }

    public static final int o0(CharSequence r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        return r12.length() - 1;
    }

    public static final int p0(int r9, CharSequence r10, String r11, boolean r12) {
        kotlin.jvm.internal.l.g(r10, "<this>");
        kotlin.jvm.internal.l.g(r11, "string");
        if (r12 == false) goto L5;
    L8:
        int r02 = r10.length();
        if (r9 >= 0) goto L11;
        r9 = 0;
    L11:
        int r22 = r10.length();
        if (r02 <= r22) goto L14;
        r02 = r22;
    L14:
        H5.g r13 = new H5.g(r9, r02, 1);
        boolean r03 = r10 instanceof String;
        int r23 = r13.f2833c;
        int r14 = r13.f2832b;
        if (r03 == false) goto L25;
        if (r23 <= 0) goto L18;
        if (r9 > r14) goto L18;
    L20:
        int r52 = r11.length();
        int r42 = r9;
        if (m.e0(0, r42, r52, r11, (String) r10, r12) == true) goto L43;
        if (r9 == r14) goto L34;
        r9 = r9 + r23;
    L34:
        return -1;
    L43:
        return r9;
    L18:
        if (r23 >= 0) goto L34;
        if (r14 > r9) goto L34;
    L25:
        if (r23 <= 0) goto L27;
        if (r9 > r14) goto L27;
    L29:
        int r6 = r9;
        if (w0(r11, 0, r10, r6, r11.length(), r12) == true) goto L44;
        if (r9 == r14) goto L34;
        r9 = r9 + r23;
        goto L29
    L44:
        return r9;
    L27:
        if (r23 >= 0) goto L34;
        if (r14 > r9) goto L34;
    L5:
        if ((r10 instanceof String) == false) goto L8;
        return ((String) r10).indexOf(r11, r9);
    }

    public static /* synthetic */ int q0(int r12, CharSequence r22, String r32, boolean r42) {
        if ((r12 & 4) == 0) goto L6;
        r42 = false;
    L6:
        return p0(0, r22, r32, r42);
    }

    public static int r0(CharSequence r12, char r22, int r32, int r42) {
        if ((r42 & 2) == 0) goto L5;
        r32 = 0;
    L5:
        kotlin.jvm.internal.l.g(r12, "<this>");
        if ((r12 instanceof String) == true) goto L9;
        return s0(r12, new char[]{r22}, r32, false);
    L9:
        return ((String) r12).indexOf(r22, r32);
    }

    public static final int s0(CharSequence r6, char[] r7, int r8, boolean r9) {
        kotlin.jvm.internal.l.g(r6, "<this>");
        if (r9 == true) goto L19;
        if (r7.length != 1) goto L19;
        if ((r6 instanceof String) == false) goto L19;
        int r92 = r7.length;
        if (r92 == 0) goto L17;
        if (r92 != 1) goto L15;
        return ((String) r6).indexOf(r7[0], r8);
    L15:
        throw new IllegalArgumentException("Array has more than one element.");
    L17:
        throw new NoSuchElementException("Array is empty.");
    L19:
        if (r8 >= 0) goto L21;
        r8 = 0;
    L21:
        int r12 = o0(r6);
        if (r8 > r12) goto L31;
    L23:
        char r22 = r6.charAt(r8);
        int r32 = r7.length;
        int r42 = 0;
    L24:
        if (r42 >= r32) goto L29;
        if (AbstractC1693g.y(r7[r42], r22, r9) == true) goto L27;
        r42 = r42 + 1;
        goto L24
    L27:
        return r8;
    L29:
        if (r8 == r12) goto L36;
        r8 = r8 + 1;
        goto L23
    L36:
        return -1;
    L31:
        return -1;
    }

    public static boolean t0(CharSequence r32) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        int r12 = 0;
    L4:
        if (r12 >= r32.length()) goto L9;
        if (AbstractC1693g.K(r32.charAt(r12)) == false) goto L13;
        r12 = r12 + 1;
        goto L4
    L13:
        return false;
    L9:
        return true;
    }

    public static int u0(String r02, char r12, int r22, int r32) {
        if ((r32 & 2) == 0) goto L6;
        r22 = o0(r02);
    L6:
        return r02.lastIndexOf(r12, r22);
    }

    public static String v0(int r22, String r32) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        if (r22 < 0) goto L16;
        if (r22 > r32.length()) goto L7;
        CharSequence r23 = r32.subSequence(0, r32.length());
    L14:
        return r23.toString();
    L7:
        StringBuilder r02 = new StringBuilder(r22);
        r02.append(r32);
        int r24 = r22 - r32.length();
        int r33 = 1;
        if (1 > r24) goto L12;
    L9:
        r02.append(' ');
        if (r33 == r24) goto L12;
        r33 = r33 + 1;
    L12:
        r23 = r02;
        goto L14
    L16:
        throw new IllegalArgumentException(AbstractC0028w.o("Desired length ", r22, " is less than zero."));
    }

    public static final boolean w0(CharSequence r42, int r52, CharSequence r6, int r7, int r8, boolean r9) {
        kotlin.jvm.internal.l.g(r42, "<this>");
        kotlin.jvm.internal.l.g(r6, "other");
        if (r7 < 0) goto L18;
        if (r52 < 0) goto L18;
        if (r52 > (r42.length() - r8)) goto L18;
        if (r7 > (r6.length() - r8)) goto L18;
        int r12 = 0;
    L11:
        if (r12 >= r8) goto L16;
        if (AbstractC1693g.y(r42.charAt(r52 + r12), r6.charAt(r7 + r12), r9) == false) goto L14;
        r12 = r12 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    L18:
        return false;
    }

    public static String x0(String r12, String r22) {
        if (m.i0(r12, r22, false) == false) goto L6;
        String r13 = r12.substring(r22.length());
        kotlin.jvm.internal.l.f(r13, "substring(...)");
        return r13;
    L6:
        return r12;
    }

    public static List y0(String r52, char[] r6) {
        kotlin.jvm.internal.l.g(r52, "<this>");
        if (r6.length != 1) goto L11;
        String r62 = String.valueOf(r6[0]);
        int r12 = p0(0, r52, r62, false);
        if (r12 == (-1)) goto L19;
        ArrayList r32 = new ArrayList(10);
        int r42 = 0;
    L7:
        r32.add(r52.subSequence(r42, r12).toString());
        r42 = r62.length() + r12;
        r12 = p0(r42, r52, r62, false);
        if (r12 != (-1)) goto L7;
        r32.add(r52.subSequence(r42, r52.length()).toString());
        return r32;
    L19:
        return v0.c.W(r52.toString());
    L11:
        p r63 = new p(new J5.g(r52, new n(0, r6)));
        ArrayList r33 = new ArrayList(AbstractC1547m.i0(r63));
        Iterator r64 = r63.iterator();
    L12:
        b r02 = (b) r64;
        if (r02.hasNext() == false) goto L20;
        H5.g r03 = (H5.g) r02.next();
        kotlin.jvm.internal.l.g(r03, "range");
        r33.add(r52.subSequence(r03.f2831a, r03.f2832b + 1).toString());
        goto L12
    L20:
        return r33;
    }

    public static String z0(String r22, String r32, String r42) {
        kotlin.jvm.internal.l.g(r32, "delimiter");
        int r02 = q0(6, r22, r32, false);
        if (r02 == (-1)) goto L7;
        String r43 = r22.substring(r32.length() + r02, r22.length());
        kotlin.jvm.internal.l.f(r43, "substring(...)");
        return r43;
    L7:
        return r42;
    }
}
