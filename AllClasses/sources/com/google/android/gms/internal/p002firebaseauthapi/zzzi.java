package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzzi extends Enum<zzzi> {
    public static final zzzi zza = null;
    public static final zzzi zzb = null;
    public static final zzzi zzc = null;
    private static final /* synthetic */ zzzi[] zzd = null;

    static {
        zzzi r02 = new zzzi("NIST_P256", 0);
        zza = r02;
        zzzi r12 = new zzzi("NIST_P384", 1);
        zzb = r12;
        zzzi r32 = new zzzi("NIST_P521", 2);
        zzc = r32;
        zzd = new zzzi[]{r02, r12, r32};
    }

    zzzi(String r12, int r22) {
    }

    public static zzzi[] values() {
        return (zzzi[]) zzd.clone();
    }
}
