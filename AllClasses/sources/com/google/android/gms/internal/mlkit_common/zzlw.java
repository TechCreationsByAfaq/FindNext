package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public enum zzlw extends Enum implements zzbm {
    public static final zzlw zza = null;
    public static final zzlw zzb = null;
    public static final zzlw zzc = null;
    public static final zzlw zzd = null;
    public static final zzlw zze = null;
    public static final zzlw zzf = null;
    public static final zzlw zzg = null;
    public static final zzlw zzh = null;
    public static final zzlw zzi = null;
    public static final zzlw zzj = null;
    private static final /* synthetic */ zzlw[] zzk = null;
    private final int zzl;

    static {
        zzlw r02 = new zzlw("TYPE_UNKNOWN", 0, 0);
        zza = r02;
        zzlw r12 = new zzlw("CUSTOM", 1, 1);
        zzb = r12;
        zzlw r32 = new zzlw("AUTOML_IMAGE_LABELING", 2, 2);
        zzc = r32;
        zzlw r52 = new zzlw("BASE_TRANSLATE", 3, 3);
        zzd = r52;
        zzlw r7 = new zzlw("CUSTOM_OBJECT_DETECTION", 4, 4);
        zze = r7;
        zzlw r9 = new zzlw("CUSTOM_IMAGE_LABELING", 5, 5);
        zzf = r9;
        zzlw r11 = new zzlw("BASE_ENTITY_EXTRACTION", 6, 6);
        zzg = r11;
        zzlw r13 = new zzlw("BASE_DIGITAL_INK", 7, 7);
        zzh = r13;
        zzlw r15 = new zzlw("TOXICITY_DETECTION", 8, 8);
        zzi = r15;
        zzlw r14 = new zzlw("IMAGE_CAPTIONING", 9, 9);
        zzj = r14;
        zzk = new zzlw[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, r14};
    }

    zzlw(String r12, int r22, int r32) {
        this.zzl = r32;
    }

    public static zzlw[] values() {
        return (zzlw[]) zzk.clone();
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzbm
    public final int zza() {
        return this.zzl;
    }
}
