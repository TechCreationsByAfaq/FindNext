package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public enum zzlx extends Enum implements zzbm {
    public static final zzlx zza = null;
    public static final zzlx zzb = null;
    public static final zzlx zzc = null;
    public static final zzlx zzd = null;
    public static final zzlx zze = null;
    public static final zzlx zzf = null;
    private static final /* synthetic */ zzlx[] zzg = null;
    private final int zzh;

    static {
        zzlx r02 = new zzlx("SOURCE_UNKNOWN", 0, 0);
        zza = r02;
        zzlx r12 = new zzlx("APP_ASSET", 1, 1);
        zzb = r12;
        zzlx r32 = new zzlx("LOCAL", 2, 2);
        zzc = r32;
        zzlx r52 = new zzlx("CLOUD", 3, 3);
        zzd = r52;
        zzlx r7 = new zzlx("SDK_BUILT_IN", 4, 4);
        zze = r7;
        zzlx r9 = new zzlx("URI", 5, 5);
        zzf = r9;
        zzg = new zzlx[]{r02, r12, r32, r52, r7, r9};
    }

    zzlx(String r12, int r22, int r32) {
        this.zzh = r32;
    }

    public static zzlx[] values() {
        return (zzlx[]) zzg.clone();
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbm
    public final int zza() {
        return this.zzh;
    }
}
