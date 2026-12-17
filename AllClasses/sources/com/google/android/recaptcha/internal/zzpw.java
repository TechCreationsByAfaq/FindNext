package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public enum zzpw extends Enum {
    public static final zzpw zza = null;
    public static final zzpw zzb = null;
    public static final zzpw zzc = null;
    public static final zzpw zzd = null;
    public static final zzpw zze = null;
    public static final zzpw zzf = null;
    public static final zzpw zzg = null;
    public static final zzpw zzh = null;
    public static final zzpw zzi = null;
    public static final zzpw zzj = null;
    public static final zzpw zzk = null;
    public static final zzpw zzl = null;
    public static final zzpw zzm = null;
    public static final zzpw zzn = null;
    public static final zzpw zzo = null;
    public static final zzpw zzp = null;
    public static final zzpw zzq = null;
    public static final zzpw zzr = null;
    private static final /* synthetic */ zzpw[] zzs = null;
    private final zzpx zzt;

    static {
        zzpw r02 = new zzpw("DOUBLE", 0, zzpx.zzd, 1);
        zza = r02;
        zzpw r12 = new zzpw("FLOAT", 1, zzpx.zzc, 5);
        zzb = r12;
        zzpx r52 = zzpx.zzb;
        zzpw r22 = new zzpw("INT64", 2, r52, 0);
        zzc = r22;
        zzpw r7 = new zzpw("UINT64", 3, r52, 0);
        zzd = r7;
        zzpx r11 = zzpx.zza;
        zzpw r9 = new zzpw("INT32", 4, r11, 0);
        zze = r9;
        zzpw r122 = new zzpw("FIXED64", 5, r52, 1);
        zzf = r122;
        zzpw r14 = new zzpw("FIXED32", 6, r11, 5);
        zzg = r14;
        zzpw r15 = new zzpw("BOOL", 7, zzpx.zze, 0);
        zzh = r15;
        zzpw r42 = new zzpw("STRING", 8, zzpx.zzf, 2);
        zzi = r42;
        zzpx r6 = zzpx.zzi;
        zzpw r32 = new zzpw("GROUP", 9, r6, 3);
        zzj = r32;
        zzpw r13 = new zzpw("MESSAGE", 10, r6, 2);
        zzk = r13;
        zzpw r62 = new zzpw("BYTES", 11, zzpx.zzg, 2);
        zzl = r62;
        zzpw r33 = new zzpw("UINT32", 12, r11, 0);
        zzm = r33;
        zzpw r10 = new zzpw("ENUM", 13, zzpx.zzh, 0);
        zzn = r10;
        zzpw r34 = new zzpw("SFIXED32", 14, r11, 5);
        zzo = r34;
        zzpw r63 = new zzpw("SFIXED64", 15, r52, 1);
        zzp = r63;
        zzpw r35 = new zzpw("SINT32", 16, r11, 0);
        zzq = r35;
        zzpw r8 = new zzpw("SINT64", 17, r52, 0);
        zzr = r8;
        zzs = new zzpw[]{r02, r12, r22, r7, r9, r122, r14, r15, r42, r32, r13, r62, r33, r10, r34, r63, r35, r8};
    }

    zzpw(String r12, int r22, zzpx r32, int r42) {
        this.zzt = r32;
    }

    public static zzpw[] values() {
        return (zzpw[]) zzs.clone();
    }

    public final zzpx zza() {
        return this.zzt;
    }
}
