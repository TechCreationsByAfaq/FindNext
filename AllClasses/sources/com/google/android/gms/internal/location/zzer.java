package com.google.android.gms.internal.location;

/* loaded from: classes.dex */
public final class zzer {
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

    public static int zzc(int r52, int r6, String r7) {
        if (r52 < 0) goto L8;
        if (r52 >= r6) goto L8;
        return r52;
    L8:
        if (r52 < 0) goto L13;
        if (r6 >= 0) goto L12;
        StringBuilder r02 = new StringBuilder(String.valueOf(r6).length() + 15);
        r02.append("negative size: ");
        r02.append(r6);
        throw new IllegalArgumentException(r02.toString());
    L12:
        String r53 = zzes.zza("%s (%s) must be less than size (%s)", new Object[]{"index", Integer.valueOf(r52), Integer.valueOf(r6)});
    L15:
        throw new IndexOutOfBoundsException(r53);
    L13:
        r53 = zzes.zza("%s (%s) must not be negative", new Object[]{"index", Integer.valueOf(r52)});
        goto L15
    }

    public static int zzd(int r12, int r22, String r32) {
        if (r12 < 0) goto L6;
        if (r12 > r22) goto L6;
        return r12;
    L6:
        throw new IndexOutOfBoundsException(zzf(r12, r22, "index"));
    }

    public static void zze(int r22, int r32, int r42) {
        if (r22 < 0) goto L8;
        if (r32 < r22) goto L8;
        if (r32 > r42) goto L8;
        return;
    L8:
        if (r22 < 0) goto L15;
        if (r22 > r42) goto L15;
        if (r32 < 0) goto L14;
        if (r32 > r42) goto L14;
        String r23 = zzes.zza("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r32), Integer.valueOf(r22)});
    L17:
        throw new IndexOutOfBoundsException(r23);
    L14:
        r23 = zzf(r32, r42, "end index");
    L15:
        r23 = zzf(r22, r42, "start index");
        goto L17
    }

    private static String zzf(int r42, int r52, String r6) {
        if (r42 < 0) goto L5;
        if (r52 >= 0) goto L8;
        StringBuilder r02 = new StringBuilder(String.valueOf(r52).length() + 15);
        r02.append("negative size: ");
        r02.append(r52);
        throw new IllegalArgumentException(r02.toString());
    L8:
        return zzes.zza("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r42), Integer.valueOf(r52)});
    L5:
        return zzes.zza("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r42)});
    }
}
