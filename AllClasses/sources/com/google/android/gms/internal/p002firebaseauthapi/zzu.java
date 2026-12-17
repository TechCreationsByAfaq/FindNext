package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;

/* loaded from: classes.dex */
public final class zzu {
    public static int zza(int r6, int r7) {
        if (r6 < 0) goto L8;
        if (r6 >= r7) goto L8;
        return r6;
    L8:
        if (r6 < 0) goto L13;
        if (r7 < 0) goto L11;
        String r62 = zzac.zza("%s (%s) must be less than size (%s)", new Object[]{"index", Integer.valueOf(r6), Integer.valueOf(r7)});
    L15:
        throw new IndexOutOfBoundsException(r62);
    L11:
        throw new IllegalArgumentException(f.q(r7, "negative size: "));
    L13:
        r62 = zzac.zza("%s (%s) must not be negative", new Object[]{"index", Integer.valueOf(r6)});
        goto L15
    }

    public static int zzb(int r22, int r32) {
        if (r22 < 0) goto L6;
        if (r22 > r32) goto L6;
        return r22;
    L6:
        throw new IndexOutOfBoundsException(zzb(r22, r32, "index"));
    }

    private static String zzb(int r42, int r52, String r6) {
        if (r42 < 0) goto L5;
        if (r52 < 0) goto L10;
        return zzac.zza("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r42), Integer.valueOf(r52)});
    L10:
        throw new IllegalArgumentException(f.q(r52, "negative size: "));
    L5:
        return zzac.zza("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r42)});
    }

    public static int zza(int r12, int r22, String r32) {
        if (r12 < 0) goto L6;
        if (r12 > r22) goto L6;
        return r12;
    L6:
        throw new IndexOutOfBoundsException(zzb(r12, r22, r32));
    }

    public static <T> T zza(T r02) {
        r02.getClass();
        return r02;
    }

    public static void zza(boolean r02, Object r12) {
        if (r02 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(zzp.zza(r12));
    }

    public static void zza(int r22, int r32, int r42) {
        if (r22 < 0) goto L8;
        if (r32 < r22) goto L8;
        if (r32 > r42) goto L8;
        return;
    L8:
        if (r22 < 0) goto L15;
        if (r22 > r42) goto L15;
        if (r32 < 0) goto L14;
        if (r32 > r42) goto L14;
        String r23 = zzac.zza("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r32), Integer.valueOf(r22)});
    L17:
        throw new IndexOutOfBoundsException(r23);
    L14:
        r23 = zzb(r32, r42, "end index");
    L15:
        r23 = zzb(r22, r42, "start index");
        goto L17
    }
}
