package com.google.gson.internal;

/* loaded from: classes.dex */
public final class JavaVersion {
    private static final int majorJavaVersion = 0;

    static {
        majorJavaVersion = determineMajorJavaVersion();
    }

    private JavaVersion() {
    }

    private static int determineMajorJavaVersion() {
        return parseMajorJavaVersion(System.getProperty("java.version"));
    }

    private static int extractBeginningInt(String r42) {
        StringBuilder r02 = new StringBuilder();     // Catch: NumberFormatException -> L10
        int r12 = 0;
    L4:
        if (r12 >= r42.length()) goto L8;
        char r22 = r42.charAt(r12);     // Catch: NumberFormatException -> L10
        if (Character.isDigit(r22) == false) goto L8;
        r02.append(r22);     // Catch: NumberFormatException -> L10
        r12 = r12 + 1;     // Catch: NumberFormatException -> L10
    L8:
        return Integer.parseInt(r02.toString());
    L10:
        return -1;
    }

    public static int getMajorJavaVersion() {
        return majorJavaVersion;
    }

    public static boolean isJava9OrLater() {
        if (majorJavaVersion < 9) goto L5;
        return true;
    L5:
        return false;
    }

    private static int parseDotted(String r32) {
        String[] r33 = r32.split("[._]", 3);     // Catch: NumberFormatException -> L9
        int r02 = Integer.parseInt(r33[0]);     // Catch: NumberFormatException -> L9
        if (r02 == 1) goto L5;
    L8:
        return r02;
    L5:
        if (r33.length <= 1) goto L8;
        return Integer.parseInt(r33[1]);
    L9:
        return -1;
    }

    public static int parseMajorJavaVersion(String r22) {
        int r02 = parseDotted(r22);
        if (r02 != (-1)) goto L5;
        r02 = extractBeginningInt(r22);
    L5:
        if (r02 != (-1)) goto L8;
        return 6;
    L8:
        return r02;
    }
}
