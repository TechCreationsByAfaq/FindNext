package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public final /* synthetic */ class zzaer {
    public static String zza(zzaes r42, String r52) {
        String r02 = new String(MessageDigest.getInstance("SHA-256").digest(r52.getBytes()));     // Catch: NoSuchAlgorithmException -> L17
        int r53 = r02.length();     // Catch: NoSuchAlgorithmException -> L17
        int r12 = 0;
    L4:
        if (r12 >= r53) goto L16;
        if (zzg.zza(r02.charAt(r12)) == true) goto L7;
        r12 = r12 + 1;
        goto L4
    L7:
        char[] r03 = r02.toCharArray();     // Catch: NoSuchAlgorithmException -> L17
    L8:
        if (r12 >= r53) goto L13;
        char r22 = r03[r12];     // Catch: NoSuchAlgorithmException -> L17
        if (zzg.zza(r22) == false) goto L12;
        r03[r12] = (char) (r22 ^ ' ');     // Catch: NoSuchAlgorithmException -> L17
    L12:
        r12 = r12 + 1;     // Catch: NoSuchAlgorithmException -> L17
        goto L8
    L13:
        return String.valueOf(r03);
    L16:
        return r02;
    L17:
        zzaes.zza.c("Failed to get SHA-256 MessageDigest", new Object[0]);
        return null;
    }

    public static void zzb(zzaes r12, String r22) {
        r12.zza(r22, null);
    }
}
