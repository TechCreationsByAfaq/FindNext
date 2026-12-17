package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzpt {
    public static /* bridge */ /* synthetic */ void zza(byte r22, byte r32, byte r42, byte r52, char[] r6, int r7) {
        if (zze(r32) == true) goto L13;
        int r12 = r32 + 112;
        if (((r12 + (r22 << 28)) >> 30) != 0) goto L13;
        if (zze(r42) == true) goto L13;
        if (zze(r52) == true) goto L13;
        int r23 = (((r22 & 7) << 18) | ((r32 & 63) << 12)) | ((r42 & 63) << 6);
        int r24 = r23 | (r52 & 63);
        r6[r7] = (char) ((r24 >>> 10) + 55232);
        r6[r7 + 1] = (char) ((r24 & 1023) + 56320);
        return;
    L13:
        throw new zznn("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void zzb(byte r22, byte r32, byte r42, char[] r52, int r6) {
        if (zze(r32) == true) goto L17;
        if (r22 != (-32)) goto L9;
        if (r32 < (-96)) goto L17;
        r22 = -32;
    L9:
        if (r22 != (-19)) goto L13;
        if (r32 >= (-96)) goto L17;
        r22 = -19;
    L13:
        if (zze(r42) == true) goto L17;
        r52[r6] = (char) ((((r22 & 15) << 12) | ((r32 & 63) << 6)) | (r42 & 63));
        return;
    L17:
        throw new zznn("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void zzc(byte r12, byte r22, char[] r32, int r42) {
        if (r12 < (-62)) goto L9;
        if (zze(r22) == true) goto L9;
        r32[r42] = (char) (((r12 & 31) << 6) | (r22 & 63));
        return;
    L9:
        throw new zznn("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ boolean zzd(byte r02) {
        if (r02 < 0) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean zze(byte r12) {
        if (r12 <= (-65)) goto L6;
        return true;
    L6:
        return false;
    }
}
