package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
public enum zzgn extends Enum implements zzaf {
    public static final zzgn zza = null;
    public static final zzgn zzb = null;
    public static final zzgn zzc = null;
    public static final zzgn zzd = null;
    public static final zzgn zze = null;
    public static final zzgn zzf = null;
    public static final zzgn zzg = null;
    public static final zzgn zzh = null;
    public static final zzgn zzi = null;
    public static final zzgn zzj = null;
    private static final /* synthetic */ zzgn[] zzk = null;
    private final int zzl;

    static {
        zzgn r02 = new zzgn("UNKNOWN_FORMAT", 0, 0);
        zza = r02;
        zzgn r12 = new zzgn("NV16", 1, 1);
        zzb = r12;
        zzgn r32 = new zzgn("NV21", 2, 2);
        zzc = r32;
        zzgn r52 = new zzgn("YV12", 3, 3);
        zzd = r52;
        zzgn r7 = new zzgn("YUV_420_888", 4, 7);
        zze = r7;
        zzgn r9 = new zzgn("JPEG", 5, 8);
        zzf = r9;
        zzgn r122 = new zzgn("BITMAP", 6, 4);
        zzg = r122;
        zzgn r15 = new zzgn("CM_SAMPLE_BUFFER_REF", 7, 5);
        zzh = r15;
        zzgn r10 = new zzgn("UI_IMAGE", 8, 6);
        zzi = r10;
        zzgn r11 = new zzgn("CV_PIXEL_BUFFER_REF", 9, 9);
        zzj = r11;
        zzk = new zzgn[]{r02, r12, r32, r52, r7, r9, r122, r15, r10, r11};
    }

    zzgn(String r12, int r22, int r32) {
        this.zzl = r32;
    }

    public static zzgn[] values() {
        return (zzgn[]) zzk.clone();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzaf
    public final int zza() {
        return this.zzl;
    }
}
