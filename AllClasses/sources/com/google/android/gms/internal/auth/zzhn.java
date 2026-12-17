package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
public enum zzhn extends Enum {
    public static final zzhn zza = null;
    public static final zzhn zzb = null;
    public static final zzhn zzc = null;
    public static final zzhn zzd = null;
    public static final zzhn zze = null;
    public static final zzhn zzf = null;
    public static final zzhn zzg = null;
    public static final zzhn zzh = null;
    public static final zzhn zzi = null;
    public static final zzhn zzj = null;
    public static final zzhn zzk = null;
    public static final zzhn zzl = null;
    public static final zzhn zzm = null;
    public static final zzhn zzn = null;
    public static final zzhn zzo = null;
    public static final zzhn zzp = null;
    public static final zzhn zzq = null;
    public static final zzhn zzr = null;
    private static final /* synthetic */ zzhn[] zzs = null;
    private final zzho zzt;

    static {
        zzhn r02 = new zzhn("DOUBLE", 0, zzho.zzd, 1);
        zza = r02;
        zzhn r12 = new zzhn("FLOAT", 1, zzho.zzc, 5);
        zzb = r12;
        zzho r52 = zzho.zzb;
        zzhn r22 = new zzhn("INT64", 2, r52, 0);
        zzc = r22;
        zzhn r7 = new zzhn("UINT64", 3, r52, 0);
        zzd = r7;
        zzho r11 = zzho.zza;
        zzhn r9 = new zzhn("INT32", 4, r11, 0);
        zze = r9;
        zzhn r122 = new zzhn("FIXED64", 5, r52, 1);
        zzf = r122;
        zzhn r14 = new zzhn("FIXED32", 6, r11, 5);
        zzg = r14;
        zzhn r15 = new zzhn("BOOL", 7, zzho.zze, 0);
        zzh = r15;
        zzhn r42 = new zzhn("STRING", 8, zzho.zzf, 2);
        zzi = r42;
        zzho r13 = zzho.zzi;
        zzhn r32 = new zzhn("GROUP", 9, r13, 3);
        zzj = r32;
        zzhn r6 = new zzhn("MESSAGE", 10, r13, 2);
        zzk = r6;
        zzhn r8 = new zzhn("BYTES", 11, zzho.zzg, 2);
        zzl = r8;
        zzhn r33 = new zzhn("UINT32", 12, r11, 0);
        zzm = r33;
        zzhn r62 = new zzhn("ENUM", 13, zzho.zzh, 0);
        zzn = r62;
        zzhn r34 = new zzhn("SFIXED32", 14, r11, 5);
        zzo = r34;
        zzhn r82 = new zzhn("SFIXED64", 15, r52, 1);
        zzp = r82;
        zzhn r35 = new zzhn("SINT32", 16, r11, 0);
        zzq = r35;
        zzhn r10 = new zzhn("SINT64", 17, r52, 0);
        zzr = r10;
        zzs = new zzhn[]{r02, r12, r22, r7, r9, r122, r14, r15, r42, r32, r6, r8, r33, r62, r34, r82, r35, r10};
    }

    zzhn(String r12, int r22, zzho r32, int r42) {
        this.zzt = r32;
    }

    public static zzhn[] values() {
        return (zzhn[]) zzs.clone();
    }

    public final zzho zza() {
        return this.zzt;
    }
}
