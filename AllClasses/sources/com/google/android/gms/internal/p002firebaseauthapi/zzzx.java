package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzzx {
    public static String zza(byte[] r6) {
        StringBuilder r02 = new StringBuilder(r6.length * 2);
        int r12 = r6.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L6;
        int r32 = r6[r22] & 255;
        r02.append("0123456789abcdef".charAt(r32 / 16));
        r02.append("0123456789abcdef".charAt(r32 % 16));
        r22 = r22 + 1;
        goto L3
    L6:
        return r02.toString();
    }

    public static byte[] zza(String r6) {
        if ((r6.length() % 2) != 0) goto L14;
        int r02 = r6.length() / 2;
        byte[] r12 = new byte[r02];
        int r22 = 0;
    L5:
        if (r22 >= r02) goto L12;
        int r32 = r22 * 2;
        int r42 = Character.digit(r6.charAt(r32), 16);
        int r33 = Character.digit(r6.charAt(r32 + 1), 16);
        if (r42 == (-1)) goto L11;
        if (r33 == (-1)) goto L11;
        r12[r22] = (byte) ((r42 << 4) + r33);
        r22 = r22 + 1;
    L11:
        throw new IllegalArgumentException("input is not hexadecimal");
    L12:
        return r12;
    L14:
        throw new IllegalArgumentException("Expected a string of even length");
    }
}
