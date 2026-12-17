package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public enum zzls extends Enum implements zzbm {
    public static final zzls zza = null;
    public static final zzls zzb = null;
    public static final zzls zzc = null;
    public static final zzls zzd = null;
    public static final zzls zze = null;
    public static final zzls zzf = null;
    public static final zzls zzg = null;
    public static final zzls zzh = null;
    public static final zzls zzi = null;
    public static final zzls zzj = null;
    public static final zzls zzk = null;
    public static final zzls zzl = null;
    public static final zzls zzm = null;
    private static final /* synthetic */ zzls[] zzn = null;
    private final int zzo;

    static {
        zzls r02 = new zzls("UNKNOWN_STATUS", 0, 0);
        zza = r02;
        zzls r12 = new zzls("EXPLICITLY_REQUESTED", 1, 1);
        zzb = r12;
        zzls r32 = new zzls("IMPLICITLY_REQUESTED", 2, 2);
        zzc = r32;
        zzls r52 = new zzls("MODEL_INFO_RETRIEVAL_SUCCEEDED", 3, 3);
        zzd = r52;
        zzls r7 = new zzls("MODEL_INFO_RETRIEVAL_FAILED", 4, 4);
        zze = r7;
        zzls r9 = new zzls("SCHEDULED", 5, 5);
        zzf = r9;
        zzls r11 = new zzls("DOWNLOADING", 6, 6);
        zzg = r11;
        zzls r13 = new zzls("SUCCEEDED", 7, 7);
        zzh = r13;
        zzls r15 = new zzls("FAILED", 8, 8);
        zzi = r15;
        zzls r14 = new zzls("LIVE", 9, 9);
        zzj = r14;
        zzls r122 = new zzls("UPDATE_AVAILABLE", 10, 10);
        zzk = r122;
        zzls r10 = new zzls("DOWNLOADED", 11, 11);
        zzl = r10;
        zzls r8 = new zzls("STARTED", 12, 12);
        zzm = r8;
        zzn = new zzls[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, r14, r122, r10, r8};
    }

    zzls(String r12, int r22, int r32) {
        this.zzo = r32;
    }

    public static zzls[] values() {
        return (zzls[]) zzn.clone();
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbm
    public final int zza() {
        return this.zzo;
    }
}
