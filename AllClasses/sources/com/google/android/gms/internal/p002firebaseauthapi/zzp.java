package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzp {
    private static final zzq zza = null;

    static {
        zza = new zzs(null);
    }

    public static zzl zza(String r12) {
        zzu.zza(r12);
        return zza.zza(r12);
    }

    public static String zzb(String r12) {
        if (zzd(r12) == false) goto L6;
        return null;
    L6:
        return r12;
    }

    public static String zzc(String r02) {
        if (r02 != null) goto L5;
        return "";
    L5:
        return r02;
    }

    public static boolean zzd(String r02) {
        if (r02 != null) goto L4;
        return true;
    L4:
        if (r02.isEmpty() == true) goto L10;
        return false;
    L10:
        return true;
    }

    public static String zza(String r02, Object... r12) {
        return zzac.zza(r02, r12);
    }

    public static String zza(Object r02) {
        return String.valueOf(r02);
    }
}
