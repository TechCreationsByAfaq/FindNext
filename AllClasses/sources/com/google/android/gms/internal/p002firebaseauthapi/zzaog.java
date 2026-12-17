package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public enum zzaog extends Enum<zzaog> {
    public static final zzaog zza = null;
    public static final zzaog zzb = null;
    public static final zzaog zzc = null;
    public static final zzaog zzd = null;
    public static final zzaog zze = null;
    public static final zzaog zzf = null;
    public static final zzaog zzg = null;
    public static final zzaog zzh = null;
    public static final zzaog zzi = null;
    public static final zzaog zzj = null;
    public static final zzaog zzk = null;
    public static final zzaog zzl = null;
    public static final zzaog zzm = null;
    public static final zzaog zzn = null;
    public static final zzaog zzo = null;
    public static final zzaog zzp = null;
    public static final zzaog zzq = null;
    public static final zzaog zzr = null;
    private static final /* synthetic */ zzaog[] zzs = null;
    private final zzaoj zzt;
    private final int zzu;

    static {
        zzaog r02 = new zzaog("DOUBLE", 0, zzaoj.zzd, 1);
        zza = r02;
        zzaog r12 = new zzaog("FLOAT", 1, zzaoj.zzc, 5);
        zzb = r12;
        zzaoj r52 = zzaoj.zzb;
        zzaog r22 = new zzaog("INT64", 2, r52, 0);
        zzc = r22;
        zzaog r7 = new zzaog("UINT64", 3, r52, 0);
        zzd = r7;
        zzaoj r11 = zzaoj.zza;
        zzaog r9 = new zzaog("INT32", 4, r11, 0);
        zze = r9;
        zzaog r122 = new zzaog("FIXED64", 5, r52, 1);
        zzf = r122;
        zzaog r14 = new zzaog("FIXED32", 6, r11, 5);
        zzg = r14;
        zzaog r15 = new zzaog("BOOL", 7, zzaoj.zze, 0);
        zzh = r15;
        int r20 = 2;
        zzaom r21 = null;
        zzaof r8 = new zzaof("STRING", 8, zzaoj.zzf, r20, r21);
        zzi = r8;
        zzaoj r19 = zzaoj.zzi;
        zzaoi r10 = new zzaoi("GROUP", 9, r19, 3, null);
        zzj = r10;
        zzaoh r222 = new zzaoh("MESSAGE", 10, r19, r20, r21);
        zzk = r222;
        zzaok r16 = new zzaok("BYTES", 11, zzaoj.zzg, 2, null);
        zzl = r16;
        zzaog r13 = new zzaog("UINT32", 12, r11, 0);
        zzm = r13;
        zzaog r42 = new zzaog("ENUM", 13, zzaoj.zzh, 0);
        zzn = r42;
        zzaog r102 = new zzaog("SFIXED32", 14, r11, 5);
        zzo = r102;
        zzaog r32 = new zzaog("SFIXED64", 15, r52, 1);
        zzp = r32;
        zzaog r103 = new zzaog("SINT32", 16, r11, 0);
        zzq = r103;
        zzaog r112 = new zzaog("SINT64", 17, r52, 0);
        zzr = r112;
        zzs = new zzaog[]{r02, r12, r22, r7, r9, r122, r14, r15, r8, r10, r222, r16, r13, r42, r102, r32, r103, r112};
    }

    /* synthetic */ zzaog(String r12, int r22, zzaoj r32, int r42, zzaom r52) {
        this(r12, r22, r32, r42);
    }

    public static zzaog[] values() {
        return (zzaog[]) zzs.clone();
    }

    public final int zza() {
        return this.zzu;
    }

    public final zzaoj zzb() {
        return this.zzt;
    }

    zzaog(String r12, int r22, zzaoj r32, int r42) {
        this.zzt = r32;
        this.zzu = r42;
    }
}
