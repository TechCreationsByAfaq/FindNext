package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Build;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzqn {
    public static final Charset zza = null;

    static {
        zza = Charset.forName("UTF-8");
    }

    public static int zza() {
        int r12 = 0;
    L3:
        if (r12 != 0) goto L5;
        byte[] r13 = zzqd.zza(4);
        r12 = (r13[3] & 255) | ((((r13[0] & 255) << 24) | ((r13[1] & 255) << 16)) | ((r13[2] & 255) << 8));
        goto L3
    L5:
        return r12;
    }

    public static final zzaaj zzb(String r42) {
        byte[] r02 = new byte[r42.length()];
        int r12 = 0;
    L4:
        if (r12 >= r42.length()) goto L13;
        char r22 = r42.charAt(r12);
        if (r22 < '!') goto L11;
        if (r22 > '~') goto L11;
        r02[r12] = (byte) r22;
        r12 = r12 + 1;
    L11:
        throw new zzql("Not a printable ASCII character: " + r22);
    L13:
        return zzaaj.zza(r02);
    }

    public static final zzaaj zza(String r42) {
        byte[] r02 = new byte[r42.length()];
        int r12 = 0;
    L4:
        if (r12 >= r42.length()) goto L13;
        char r22 = r42.charAt(r12);
        if (r22 < '!') goto L11;
        if (r22 > '~') goto L11;
        r02[r12] = (byte) r22;
        r12 = r12 + 1;
    L11:
        throw new GeneralSecurityException("Not a printable ASCII character: " + r22);
    L13:
        return zzaaj.zza(r02);
    }

    public static Integer zzb() {
        if (Objects.equals(System.getProperty("java.vendor"), "The Android Project") == true) goto L7;
        return null;
    L7:
        return Integer.valueOf(Build.VERSION.SDK_INT);
    }

    public static boolean zza(byte[] r42, byte[] r52) {
        if (r52.length >= r42.length) goto L5;
        return false;
    L5:
        int r02 = 0;
    L7:
        if (r02 >= r42.length) goto L12;
        if (r52[r02] != r42[r02]) goto L10;
        r02 = r02 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }
}
