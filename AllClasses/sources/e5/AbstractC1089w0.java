package e5;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: e5.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1089w0 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f11830a = 0;

    static {
        f11830a = TimeUnit.SECONDS.toNanos(1);
    }

    public static void a(List r7) {
        int r22 = 0;
    L4:
        if (r22 >= r7.size()) goto L10;
        if ((r7.get(r22) instanceof Map) == false) goto L9;
        r22 = r22 + 1;
        goto L4
    L9:
        throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", new Object[]{r7.get(r22), Integer.valueOf(r22), r7}));
    }

    public static Boolean b(Map r52, String r6) {
        if (r52.containsKey(r6) == true) goto L6;
        return null;
    L6:
        Object r02 = r52.get(r6);
        if ((r02 instanceof Boolean) == false) goto L11;
        return (Boolean) r02;
    L11:
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", new Object[]{r02, r6, r52}));
    }

    public static List c(Map r52, String r6) {
        if (r52.containsKey(r6) == true) goto L6;
        return null;
    L6:
        Object r02 = r52.get(r6);
        if ((r02 instanceof List) == false) goto L11;
        return (List) r02;
    L11:
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", new Object[]{r02, r6, r52}));
    }

    public static List d(Map r6, String r7) {
        List r62 = c(r6, r7);
        if (r62 != null) goto L6;
        return null;
    L6:
        int r72 = 0;
    L8:
        if (r72 >= r62.size()) goto L14;
        if ((r62.get(r72) instanceof String) == false) goto L13;
        r72 = r72 + 1;
        goto L8
    L13:
        throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", new Object[]{r62.get(r72), Integer.valueOf(r72), r62}));
    L14:
        return r62;
    }

    public static Double e(Map r7, String r8) {
        if (r7.containsKey(r8) == true) goto L6;
        return null;
    L6:
        Object r32 = r7.get(r8);
        if ((r32 instanceof Double) == false) goto L11;
        return (Double) r32;
    L11:
        if ((r32 instanceof String) == false) goto L17;
        return Double.valueOf(Double.parseDouble((String) r32));
    L15:
        throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", new Object[]{r32, r8}));
    L17:
        throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", new Object[]{r32, r8, r7}));
    }

    public static Integer f(Map r52, String r6) {
        if (r52.containsKey(r6) == true) goto L6;
        return null;
    L6:
        Object r53 = r52.get(r6);
        if ((r53 instanceof Double) == false) goto L15;
        Double r54 = (Double) r53;
        int r62 = r54.intValue();
        if (r62 != r54.doubleValue()) goto L13;
        return Integer.valueOf(r62);
    L13:
        throw new ClassCastException("Number expected to be integer: " + r54);
    L15:
        if ((r53 instanceof String) == false) goto L21;
        return Integer.valueOf(Integer.parseInt((String) r53));
    L19:
        throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", new Object[]{r53, r6}));
    L21:
        throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", new Object[]{r53, r6}));
    }

    public static Map g(Map r52, String r6) {
        if (r52.containsKey(r6) == true) goto L6;
        return null;
    L6:
        Object r02 = r52.get(r6);
        if ((r02 instanceof Map) == false) goto L11;
        return (Map) r02;
    L11:
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", new Object[]{r02, r6, r52}));
    }

    public static String h(Map r52, String r6) {
        if (r52.containsKey(r6) == true) goto L6;
        return null;
    L6:
        Object r02 = r52.get(r6);
        if ((r02 instanceof String) == false) goto L11;
        return (String) r02;
    L11:
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", new Object[]{r02, r6, r52}));
    }

    public static Long i(Map r02, String r12) {
        String r03 = h(r02, r12);
        if (r03 != null) goto L11;
        return null;
    L11:
        return Long.valueOf(k(r03));
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static long j(int r18, long r19) {
        int r02 = r18;
        long r32 = r02;
        long r52 = f11830a;
        boolean r8 = true;
        if (r32 > (-r52)) goto L5;
    L8:
        long r12 = r32 / r52;
        long r14 = r19 + r12;
        if ((r19 ^ r12) >= 0) goto L11;
        boolean r03 = true;
    L13:
        if ((r19 ^ r14) < 0) goto L15;
        boolean r7 = true;
    L17:
        if ((r03 | r7) == false) goto L56;
        r02 = (int) (r32 % r52);
    L20:
        if (r14 <= 0) goto L24;
        if (r02 >= 0) goto L24;
        r02 = (int) (r02 + r52);
        r14 = r14 - 1;
    L24:
        if (r14 >= 0) goto L28;
        if (r02 <= 0) goto L28;
        r02 = (int) (r02 - r52);
        r14 = r14 + 1;
    L28:
        if (r14 < (-315576000000L)) goto L54;
        if (r14 > 315576000000L) goto L54;
        long r122 = r02;
        if (r122 < (-999999999)) goto L54;
        if (r122 >= r52) goto L54;
        if (r14 < 0) goto L38;
        if (r02 < 0) goto L38;
    L40:
        long r42 = TimeUnit.SECONDS.toNanos(r14);
        long r04 = r02;
        long r6 = r42 + r04;
        if ((r04 ^ r42) >= 0) goto L43;
        boolean r05 = true;
    L45:
        if ((r42 ^ r6) >= 0) goto L49;
        r8 = false;
    L49:
        if ((r05 | r8) == false) goto L52;
        return r6;
    L52:
        return ((r6 >>> 63) ^ 1) + Long.MAX_VALUE;
    L43:
        r05 = false;
    L38:
        if (r14 > 0) goto L54;
        if (r02 <= 0) goto L40;
    L54:
        throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + r14 + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + r02 + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
    L56:
        throw new ArithmeticException("overflow: checkedAdd(" + r19 + ", " + r12 + ")");
    L15:
        r7 = false;
        goto L17
    L11:
        r03 = false;
        goto L13
    L5:
        if (r32 >= r52) goto L8;
        r14 = r19;
        goto L20
    }

    public static long k(String r11) {
        if (r11.isEmpty() == true) goto L41;
        if (r11.charAt(r11.length() - 1) != 's') goto L41;
        if (r11.charAt(0) != '-') goto L9;
        r11 = r11.substring(1);
        boolean r02 = true;
    L10:
        String r32 = r11.substring(0, r11.length() - 1);
        int r42 = r32.indexOf(46);
        if (r42 == (-1)) goto L13;
        String r52 = r32.substring(r42 + 1);
        r32 = r32.substring(0, r42);
    L14:
        long r33 = Long.parseLong(r32);
        if (r52.isEmpty() == false) goto L17;
        int r7 = 0;
    L31:
        if (r33 < 0) goto L39;
        if (r02 == false) goto L42;
        r33 = -r33;
        r7 = -r7;
    L42:
        return j(r7, r33);
    L37:
        throw new ParseException("Duration value is out of range.", 0);
    L39:
        throw new ParseException("Invalid duration string: ".concat(r11), 0);
    L17:
        int r6 = 0;
        r7 = 0;
    L19:
        if (r6 >= 9) goto L31;
        r7 = r7 * 10;
        if (r6 >= r52.length()) goto L29;
        if (r52.charAt(r6) < '0') goto L28;
        if (r52.charAt(r6) > '9') goto L28;
        r7 = (r52.charAt(r6) - '0') + r7;
    L28:
        throw new ParseException("Invalid nanoseconds.", 0);
    L29:
        r6 = r6 + 1;
        goto L19
    L13:
        r52 = "";
        goto L14
    L9:
        r02 = false;
    L41:
        throw new ParseException("Invalid duration string: ".concat(r11), 0);
    }
}
