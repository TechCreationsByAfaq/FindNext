package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzzh extends Enum<zzzh> {
    public static final zzzh zza = null;
    public static final zzzh zzb = null;
    public static final zzzh zzc = null;
    private static final /* synthetic */ zzzh[] zzd = null;

    static {
        zzzh r02 = new zzzh("UNCOMPRESSED", 0);
        zza = r02;
        zzzh r12 = new zzzh("COMPRESSED", 1);
        zzb = r12;
        zzzh r32 = new zzzh("DO_NOT_USE_CRUNCHY_UNCOMPRESSED", 2);
        zzc = r32;
        zzd = new zzzh[]{r02, r12, r32};
    }

    zzzh(String r12, int r22) {
    }

    public static zzzh[] values() {
        return (zzzh[]) zzd.clone();
    }
}
