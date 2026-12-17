package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
enum zzale extends Enum<zzale> {
    public static final zzale zza = null;
    public static final zzale zzb = null;
    public static final zzale zzc = null;
    public static final zzale zzd = null;
    private static final /* synthetic */ zzale[] zze = null;

    static {
        zzale r02 = new zzale("SCALAR", 0, false);
        zza = r02;
        zzale r12 = new zzale("VECTOR", 1, true);
        zzb = r12;
        zzale r32 = new zzale("PACKED_VECTOR", 2, true);
        zzc = r32;
        zzale r52 = new zzale("MAP", 3, false);
        zzd = r52;
        zze = new zzale[]{r02, r12, r32, r52};
    }

    zzale(String r12, int r22, boolean r32) {
    }

    public static zzale[] values() {
        return (zzale[]) zze.clone();
    }
}
