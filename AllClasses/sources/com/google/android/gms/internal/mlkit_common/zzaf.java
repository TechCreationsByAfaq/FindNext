package com.google.android.gms.internal.mlkit_common;

import f5.f;

/* loaded from: classes.dex */
public final class zzaf {
    public static int zza(int r52, int r6, String r7) {
        if (r52 < 0) goto L8;
        if (r52 >= r6) goto L8;
        return r52;
    L8:
        if (r52 < 0) goto L13;
        if (r6 < 0) goto L11;
        String r53 = zzag.zza("%s (%s) must be less than size (%s)", new Object[]{"index", Integer.valueOf(r52), Integer.valueOf(r6)});
    L15:
        throw new IndexOutOfBoundsException(r53);
    L11:
        throw new IllegalArgumentException(f.q(r6, "negative size: "));
    L13:
        r53 = zzag.zza("%s (%s) must not be negative", new Object[]{"index", Integer.valueOf(r52)});
        goto L15
    }

    public static int zzb(int r12, int r22, String r32) {
        if (r12 < 0) goto L6;
        if (r12 > r22) goto L6;
        return r12;
    L6:
        throw new IndexOutOfBoundsException(zzf(r12, r22, "index"));
    }

    public static Object zzc(Object r02, Object r12) {
        if (r02 == null) goto L5;
        return r02;
    L5:
        throw new NullPointerException((String) r12);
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
        String r23 = zzag.zza("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r32), Integer.valueOf(r22)});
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
        throw new IllegalStateException("A SourcePolicy can only set internal() or external() once.");
    }

    private static String zzf(int r42, int r52, String r6) {
        if (r42 < 0) goto L5;
        if (r52 < 0) goto L10;
        return zzag.zza("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r42), Integer.valueOf(r52)});
    L10:
        throw new IllegalArgumentException(f.q(r52, "negative size: "));
    L5:
        return zzag.zza("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r42)});
    }
}
