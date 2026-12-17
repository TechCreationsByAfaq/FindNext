package com.google.gson.internal.bind.util;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class ISO8601Utils {
    private static final TimeZone TIMEZONE_UTC = null;
    private static final String UTC_ID = "UTC";

    static {
        TIMEZONE_UTC = TimeZone.getTimeZone(UTC_ID);
    }

    private ISO8601Utils() {
    }

    private static boolean checkOffset(String r12, int r22, char r32) {
        if (r22 < r12.length()) goto L5;
    L7:
        return false;
    L5:
        if (r12.charAt(r22) != r32) goto L7;
        return true;
    }

    public static String format(Date r22) {
        return format(r22, false, TIMEZONE_UTC);
    }

    private static int indexOfNonDigit(String r22, int r32) {
    L3:
        if (r32 >= r22.length()) goto L12;
        char r02 = r22.charAt(r32);
        if (r02 < '0') goto L10;
        if (r02 > '9') goto L10;
        r32 = r32 + 1;
    L10:
        return r32;
    L12:
        return r22.length();
    }

    private static void padInt(StringBuilder r12, int r22, int r32) {
        String r23 = Integer.toString(r22);
        int r33 = r32 - r23.length();
    L3:
        if (r33 <= 0) goto L5;
        r12.append('0');
        r33 = r33 - 1;
        goto L3
    L5:
        r12.append(r23);
    }

    public static Date parse(String r19, ParsePosition r20) {
        int r6 = r20.getIndex();     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r7 = r6 + 4;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r8 = parseInt(r19, r6, r7);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (checkOffset(r19, r7, '-') == false) goto L6;
        r7 = r6 + 5;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L6:
        int r62 = r7 + 2;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r10 = parseInt(r19, r7, r62);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (checkOffset(r19, r62, '-') == false) goto L9;
        r62 = r7 + 3;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L9:
        int r72 = r62 + 2;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r12 = parseInt(r19, r62, r72);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        boolean r13 = checkOffset(r19, r72, 'T');     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r13 == true) goto L20;
        if (r19.length() > r72) goto L20;
        GregorianCalendar r02 = new GregorianCalendar(r8, r10 - 1, r12);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r02.setLenient(false);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r20.setIndex(r72);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        return r02.getTime();
    L20:
        if (r13 == false) goto L50;
        int r132 = r62 + 5;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r73 = parseInt(r19, r62 + 3, r132);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (checkOffset(r19, r132, ':') == false) goto L24;
        r132 = r62 + 6;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L24:
        int r63 = r132 + 2;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r16 = parseInt(r19, r132, r63);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (checkOffset(r19, r63, ':') == false) goto L28;
        r63 = r132 + 3;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L28:
        if (r19.length() <= r63) goto L49;
        char r133 = r19.charAt(r63);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r133 == 'Z') goto L49;
        if (r133 == '+') goto L49;
        if (r133 == '-') goto L49;
        int r134 = r63 + 2;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r14 = parseInt(r19, r63, r134);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r14 <= 59) goto L39;
        if (r14 >= 63) goto L39;
        r14 = 59;
    L39:
        if (checkOffset(r19, r134, '.') == false) goto L48;
        int r9 = r63 + 3;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r135 = indexOfNonDigit(r19, r63 + 4);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r64 = Math.min(r135, r63 + 6);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r17 = parseInt(r19, r9, r64);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r65 = r64 - r9;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r65 != 1) goto L43;
        r17 = r17 * 100;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L47:
        int r66 = r73;
        r72 = r135;
        int r92 = r16;
        int r136 = r17;
    L52:
        if (r19.length() <= r72) goto L84;
        char r11 = r19.charAt(r72);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r11 != 'Z') goto L57;
        TimeZone r03 = TIMEZONE_UTC;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r74 = r72 + 1;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L81:
        GregorianCalendar r32 = new GregorianCalendar(r03);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r32.setLenient(false);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r32.set(1, r8);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r32.set(2, r10 - 1);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r32.set(5, r12);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r32.set(11, r66);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r32.set(12, r92);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r32.set(13, r14);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r32.set(14, r136);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r20.setIndex(r74);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        return r32.getTime();
    L57:
        if (r11 != '+') goto L59;
    L63:
        String r52 = r19.substring(r72);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r52.length() >= 5) goto L67;
        r52 = r52.concat("00");     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L67:
        r74 = r72 + r52.length();     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r52.equals("+0000") == false) goto L70;
    L80:
        r03 = TIMEZONE_UTC;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        goto L81
    L70:
        if (r52.equals("+00:00") == true) goto L80;
        String r33 = "GMT".concat(r52);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        TimeZone r42 = TimeZone.getTimeZone(r33);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        String r53 = r42.getID();     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r53.equals(r33) == false) goto L75;
    L79:
        r03 = r42;
        goto L81
    L75:
        if (r53.replace(":", "").equals(r33) == true) goto L79;
        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + r33 + " given, resolves to " + r42.getID());     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L59:
        if (r11 == '-') goto L63;
        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + r11 + "'");     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L84:
        throw new IllegalArgumentException("No time zone indicator");     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L43:
        if (r65 != 2) goto L47;
        r17 = r17 * 10;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        goto L47
    L48:
        r66 = r73;
        r72 = r134;
        r92 = r16;
        r136 = 0;
    L49:
        r92 = r16;
        r136 = 0;
        r14 = 0;
        r72 = r63;
        r66 = r73;
        goto L52
    L50:
        r66 = 0;
        r92 = 0;
        r136 = 0;
        r14 = 0;
    L15:
        e = e;
    L85:
        if (r19 != null) goto L87;
        String r15 = null;
    L88:
        String r34 = e.getMessage();
        if (r34 != null) goto L91;
    L92:
        r34 = "(" + e.getClass().getName() + ")";
    L93:
        ParseException r43 = new ParseException("Failed to parse date [" + r15 + "]: " + r34, r20.getIndex());
        r43.initCause(e);
        throw r43;
    L91:
        if (r34.isEmpty() == false) goto L93;
    L87:
        r15 = "\"" + r19 + '\"';
    L17:
        e = e;
        goto L85
    }

    private static int parseInt(String r52, int r6, int r7) {
        if (r6 < 0) goto L23;
        if (r7 > r52.length()) goto L23;
        if (r6 > r7) goto L23;
        if (r6 >= r7) goto L13;
        int r22 = r6 + 1;
        int r32 = Character.digit(r52.charAt(r6), 10);
        if (r32 < 0) goto L12;
        int r33 = -r32;
    L14:
        if (r22 >= r7) goto L21;
        int r42 = r22 + 1;
        int r23 = Character.digit(r52.charAt(r22), 10);
        if (r23 < 0) goto L19;
        r33 = (r33 * 10) - r23;
        r22 = r42;
        goto L14
    L19:
        throw new NumberFormatException("Invalid number: " + r52.substring(r6, r7));
    L21:
        return -r33;
    L12:
        throw new NumberFormatException("Invalid number: " + r52.substring(r6, r7));
    L13:
        r33 = 0;
        r22 = r6;
    L23:
        throw new NumberFormatException(r52);
    }

    public static String format(Date r12, boolean r22) {
        return format(r12, r22, TIMEZONE_UTC);
    }

    public static String format(Date r6, boolean r7, TimeZone r8) {
        GregorianCalendar r02 = new GregorianCalendar(r8, Locale.US);
        r02.setTime(r6);
        if (r7 == false) goto L5;
        int r12 = 4;
    L6:
        int r22 = 19 + r12;
        if (r8.getRawOffset() != 0) goto L9;
        int r13 = 1;
    L10:
        StringBuilder r14 = new StringBuilder(r22 + r13);
        padInt(r14, r02.get(1), 4);
        char r62 = '-';
        r14.append('-');
        padInt(r14, r02.get(2) + 1, 2);
        r14.append('-');
        padInt(r14, r02.get(5), 2);
        r14.append('T');
        padInt(r14, r02.get(11), 2);
        r14.append(':');
        padInt(r14, r02.get(12), 2);
        r14.append(':');
        padInt(r14, r02.get(13), 2);
        if (r7 == false) goto L13;
        r14.append('.');
        padInt(r14, r02.get(14), 3);
    L13:
        int r72 = r8.getOffset(r02.getTimeInMillis());
        if (r72 == 0) goto L20;
        int r82 = r72 / 60000;
        int r03 = Math.abs(r82 / 60);
        int r83 = Math.abs(r82 % 60);
        if (r72 < 0) goto L19;
        r62 = '+';
    L19:
        r14.append(r62);
        padInt(r14, r03, 2);
        r14.append(':');
        padInt(r14, r83, 2);
    L22:
        return r14.toString();
    L20:
        r14.append('Z');
        goto L22
    L9:
        r13 = 6;
        goto L10
    L5:
        r12 = 0;
        goto L6
    }
}
