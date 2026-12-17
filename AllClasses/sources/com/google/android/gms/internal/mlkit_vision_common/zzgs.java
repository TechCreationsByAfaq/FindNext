package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes.dex */
public enum zzgs extends Enum implements zzaf {
    public static final zzgs zza = null;
    public static final zzgs zzb = null;
    public static final zzgs zzc = null;
    public static final zzgs zzd = null;
    public static final zzgs zze = null;
    public static final zzgs zzf = null;
    private static final /* synthetic */ zzgs[] zzg = null;
    private final int zzh;

    static {
        zzgs r02 = new zzgs("SOURCE_UNKNOWN", 0, 0);
        zza = r02;
        zzgs r12 = new zzgs("BITMAP", 1, 1);
        zzb = r12;
        zzgs r32 = new zzgs("BYTEARRAY", 2, 2);
        zzc = r32;
        zzgs r52 = new zzgs("BYTEBUFFER", 3, 3);
        zzd = r52;
        zzgs r7 = new zzgs("FILEPATH", 4, 4);
        zze = r7;
        zzgs r9 = new zzgs("ANDROID_MEDIA_IMAGE", 5, 5);
        zzf = r9;
        zzg = new zzgs[]{r02, r12, r32, r52, r7, r9};
    }

    zzgs(String r12, int r22, int r32) {
        this.zzh = r32;
    }

    public static zzgs[] values() {
        return (zzgs[]) zzg.clone();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzaf
    public final int zza() {
        return this.zzh;
    }
}
