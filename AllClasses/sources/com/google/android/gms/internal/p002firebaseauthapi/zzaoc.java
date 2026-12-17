package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzaoc {
    private static boolean zza(byte r12) {
        if (r12 <= (-65)) goto L6;
        return true;
    L6:
        return false;
    }

    public static /* synthetic */ void zza(byte r22, byte r32, byte r42, byte r52, char[] r6, int r7) {
        if (zza(r32) == true) goto L13;
        int r12 = r32 + 112;
        if (((r12 + (r22 << 28)) >> 30) != 0) goto L13;
        if (zza(r42) == true) goto L13;
        if (zza(r52) == true) goto L13;
        int r23 = ((((r22 & 7) << 18) | ((r32 & 63) << 12)) | ((r42 & 63) << 6)) | (r52 & 63);
        r6[r7] = (char) ((r23 >>> 10) + 55232);
        r6[r7 + 1] = (char) ((r23 & 1023) + 56320);
        return;
    L13:
        throw zzall.zzd();
    }

    public static /* synthetic */ void zza(byte r02, char[] r12, int r22) {
        r12[r22] = (char) r02;
    }

    public static /* synthetic */ void zza(byte r22, byte r32, byte r42, char[] r52, int r6) {
        if (zza(r32) == true) goto L15;
        if (r22 != (-32)) goto L8;
        if (r32 < (-96)) goto L15;
    L8:
        if (r22 != (-19)) goto L11;
        if (r32 >= (-96)) goto L15;
    L11:
        if (zza(r42) == true) goto L15;
        r52[r6] = (char) ((((r22 & 15) << 12) | ((r32 & 63) << 6)) | (r42 & 63));
        return;
    L15:
        throw zzall.zzd();
    }

    public static /* synthetic */ void zza(byte r12, byte r22, char[] r32, int r42) {
        if (r12 < (-62)) goto L9;
        if (zza(r22) == true) goto L9;
        r32[r42] = (char) (((r12 & 31) << 6) | (r22 & 63));
        return;
    L9:
        throw zzall.zzd();
    }
}
