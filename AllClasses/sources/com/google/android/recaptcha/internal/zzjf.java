package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzjf {
    public static void zza(boolean r02) {
        if (r02 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void zzb(boolean r02, Object r12) {
        if (r02 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException((String) r12);
    }

    public static void zzc(boolean r22, String r32, char r42) {
        if (r22 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(zzji.zza(r32, new Object[]{Character.valueOf(r42)}));
    }

    public static void zzd(int r22, int r32, int r42) {
        if (r22 < 0) goto L8;
        if (r32 < r22) goto L8;
        if (r32 > r42) goto L8;
        return;
    L8:
        if (r22 < 0) goto L15;
        if (r22 > r42) goto L15;
        if (r32 < 0) goto L14;
        if (r32 > r42) goto L14;
        String r23 = zzji.zza("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r32), Integer.valueOf(r22)});
    L17:
        throw new IndexOutOfBoundsException(r23);
    L14:
        r23 = zzf(r32, r42, "end index");
    L15:
        r23 = zzf(r22, r42, "start index");
        goto L17
    }

    public static void zze(boolean r02, Object r12) {
        if (r02 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException((String) r12);
    }

    private static String zzf(int r42, int r52, String r6) {
        if (r42 >= 0) goto L7;
        return zzji.zza("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r42)});
    L7:
        return zzji.zza("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r42), Integer.valueOf(r52)});
    }
}
